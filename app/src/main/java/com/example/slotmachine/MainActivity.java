
package com.example.slotmachine;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    //dichiarazioni
    ImageView slot1, slot2, slot3;
    Button btnGira;
    TextView txtVincita, txtPunteggio;

    Random random = new Random();

    int punti = 100;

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

        slot1 = findViewById(R.id.slot1);
        slot2 = findViewById(R.id.slot2);
        slot3 = findViewById(R.id.slot3);

        btnGira = findViewById(R.id.btnGira);
        txtVincita = findViewById(R.id.txtVincita);
        txtPunteggio = findViewById(R.id.txtPunteggio);

        aggiornaPunti();

        btnGira.setOnClickListener(v -> gira());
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

        aggiornaPunti();
    }

    private void aggiornaPunti() {
        txtPunteggio.setText("PUNTI: " + punti);
    }
}
