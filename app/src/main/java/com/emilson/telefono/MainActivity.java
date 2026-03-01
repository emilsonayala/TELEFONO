package com.emilson.telefono;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Spinner spnPais;
    EditText txtNombre, txtTelefono, txtNota;
    Button btnSalvar, btnVer;
    DatabaseHelper db;
    int idUpdate = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        spnPais = findViewById(R.id.spnPais);
        txtNombre = findViewById(R.id.txtNombre);
        txtTelefono = findViewById(R.id.txtTelefono);
        txtNota = findViewById(R.id.txtNota);
        btnSalvar = findViewById(R.id.btnSalvar);
        btnVer = findViewById(R.id.btnVer);

        if (getIntent().hasExtra("id")) {
            idUpdate = getIntent().getIntExtra("id", -1);
            txtNombre.setText(getIntent().getStringExtra("nombre"));
            txtTelefono.setText(getIntent().getStringExtra("telefono"));
            txtNota.setText(getIntent().getStringExtra("nota"));
            btnSalvar.setText("Actualizar Contacto");
        }

        btnSalvar.setOnClickListener(v -> {
            String nom = txtNombre.getText().toString().trim();
            String tel = txtTelefono.getText().toString().trim();
            String nota = txtNota.getText().toString().trim();

            if(nom.isEmpty())
            {
                txtNombre.setError("debe escribir un nombre");
                return; }

            if(!nom.matches("[a-zA-Z ]+"))
            { txtNombre.setError("Solo letras permitidas");
                return; }

            if(tel.isEmpty())
            { txtTelefono.setError("debe escribir un telefono");
                return; }
            if(nota.isEmpty())
            { txtNota.setError("debe escribir una nota");
                return; }

            boolean exito;
            if (idUpdate == -1)
            {
                exito = db.insertar(spnPais.getSelectedItem().toString(), nom, tel, nota);
            }
            else
            {
                exito = db.actualizar(idUpdate, spnPais.getSelectedItem().toString(), nom, tel, nota);
            }

            if(exito) {
                Toast.makeText(this, idUpdate == -1 ? "Guardado" : "Actualizado", Toast.LENGTH_SHORT).show();
                if(idUpdate != -1) finish();
                limpiar();
            }
        });

        btnVer.setOnClickListener(v -> startActivity(new Intent(this, ListaContactosActivity.class)));
    }

    private void limpiar() {
        txtNombre.setText(""); txtTelefono.setText(""); txtNota.setText("");
    }
}