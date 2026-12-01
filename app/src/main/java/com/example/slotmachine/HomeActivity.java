package com.example.slotmachine;

import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView txtSaldo;
    Button btnAggiungi, btnPreleva, btnGioca;

    SharedPreferences preferences;

    int saldo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtSaldo = findViewById(R.id.txtSaldo);
        btnAggiungi = findViewById(R.id.btnAggiungi);
        btnPreleva = findViewById(R.id.btnPreleva);
        btnGioca = findViewById(R.id.btnGioca);

        preferences = getSharedPreferences("DatiGioco", MODE_PRIVATE);

        saldo = preferences.getInt("saldo", 100);

        aggiornaSaldo();

        btnAggiungi.setOnClickListener(v -> {
            saldo += 20;
            salvaSaldo();
        });

        btnPreleva.setOnClickListener(v -> {
            if (saldo >= 20) {
                saldo -= 20;
                salvaSaldo();
            }
        });

        btnGioca.setOnClickListener(v -> {
            startActivity(new android.content.Intent(
                    HomeActivity.this, MainActivity.class));
        });
    }

    private void salvaSaldo() {
        preferences.edit().putInt("saldo", saldo).apply();
        aggiornaSaldo();
    }

    private void aggiornaSaldo() {
        txtSaldo.setText("Saldo: " + saldo + " crediti");
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferences != null) {
            saldo = preferences.getInt("saldo", 100);
            aggiornaSaldo();
        }
    }
}