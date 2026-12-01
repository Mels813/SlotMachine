
package com.example.slotmachine;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    //dichiarazioni
    ImageView slot1, slot2, slot3;
    Button btnGira, btnIndietro;
    TextView txtVincita, txtPunteggio;
    SharedPreferences preferences;
    int punti;

    Random random = new Random();

    //creo l'array con le immagini che cambieranno in modo casuale
    private int[] simboli = {
            R.raw.ciliegia,
            R.raw.limone,
            R.raw.uva,
            R.raw.sette,
            R.raw.stella
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferences = getSharedPreferences("DatiGioco", MODE_PRIVATE);

        // Recupero il saldo scelto nella Home
        punti = preferences.getInt("saldo", 100);

        slot1 = findViewById(R.id.slot1);
        slot2 = findViewById(R.id.slot2);
        slot3 = findViewById(R.id.slot3);

        btnGira = findViewById(R.id.btnGira);
        txtVincita = findViewById(R.id.txtVincita);
        txtPunteggio = findViewById(R.id.txtPunteggio);
        btnIndietro = findViewById(R.id.btnIndietro);

        aggiornaPunti();

        btnGira.setOnClickListener(v -> gira());

        btnIndietro.setOnClickListener(v -> finish());
    }

    private void gira() {

        int primo = random.nextInt(simboli.length);
        int secondo = random.nextInt(simboli.length);
        int terzo = random.nextInt(simboli.length);

        slot1.setImageResource(simboli[primo]);
        slot2.setImageResource(simboli[secondo]);
        slot3.setImageResource(simboli[terzo]);

        if (primo == secondo && secondo == terzo) {

            punti += 10;
            txtVincita.setText("TRE SIMBOLI UGUALI! +10 PUNTI");

        } else if (primo == secondo || primo == terzo || secondo == terzo) {

            punti += 3;
            txtVincita.setText("DUE SIMBOLI UGUALI! +3 PUNTI");

        } else {

            txtVincita.setText("RITENTA!");

        }

        // Salvo il nuovo saldo
        preferences.edit().putInt("saldo", punti).apply();

        aggiornaPunti();
    }

    private void aggiornaPunti() {
        txtPunteggio.setText("PUNTI: " + punti);
    }
}
