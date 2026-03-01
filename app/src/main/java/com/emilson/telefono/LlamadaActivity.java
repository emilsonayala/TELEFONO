package com.emilson.telefono;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LlamadaActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_llamada);

        TextView tvNumero = findViewById(R.id.tvNumeroLlamando);
        Button btnAtras = findViewById(R.id.btnAtrasLlamada);
        String numero = getIntent().getStringExtra("numero");
        tvNumero.setText(numero);
        btnAtras.setOnClickListener(v -> finish());
    }
}
