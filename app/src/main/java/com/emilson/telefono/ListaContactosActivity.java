package com.emilson.telefono;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ListaContactosActivity extends AppCompatActivity {
    ListView listView;
    EditText txtBuscar;
    DatabaseHelper db;
    ContactoAdapter adapter;
    int idSel = -1;
    String nomSel, telSel, notaSel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_contactos);

        db = new DatabaseHelper(this);
        listView = findViewById(R.id.listViewContactos);
        txtBuscar = findViewById(R.id.txtBuscar);

        cargarDatos(null);


        txtBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                cargarDatos(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });


        listView.setOnItemClickListener((adp, view, i, l) -> {
            listView.setItemChecked(i, true);
            view.setSelected(true);

            Cursor c = (Cursor) adp.getItemAtPosition(i);
            idSel = c.getInt(0);
            nomSel = c.getString(2);
            telSel = c.getString(3);
            notaSel = c.getString(4);

            Toast.makeText(this, "Seleccionado: " + nomSel, Toast.LENGTH_SHORT).show();

            new AlertDialog.Builder(this)
                    .setTitle("Acción")
                    .setMessage("¿Desea llamar a " + nomSel + "?")
                    .setPositiveButton("Si", (dialog, which) -> {
                        Intent intentVisual = new Intent(this, LlamadaActivity.class);
                        intentVisual.putExtra("numero", telSel);
                        startActivity(intentVisual);

                        try {
                            Intent callIntent = new Intent(Intent.ACTION_CALL);
                            callIntent.setData(Uri.parse("tel:" + telSel));

                            if (androidx.core.app.ActivityCompat.checkSelfPermission(this,
                                    android.Manifest.permission.CALL_PHONE) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                                startActivity(callIntent);
                            }
                            else
                            {
                                Toast.makeText(this, "Debe aceptar el permiso de Teléfono en Ajustes", Toast.LENGTH_LONG).show();
                            }
                        }
                        catch (Exception e)
                        {
                            e.printStackTrace();
                        }
                    })
                    .setNegativeButton("No", null).show();
        });

        findViewById(R.id.btnCompartir).setOnClickListener(v -> {
            if(idSel != -1) {
                Intent s = new Intent(Intent.ACTION_SEND);
                s.setType("text/plain");
                s.putExtra(Intent.EXTRA_TEXT, "Contacto: " + nomSel + " Tel: " + telSel);
                startActivity(Intent.createChooser(s, "Compartir con:"));
            } else { Toast.makeText(this, "Seleccione un contacto", Toast.LENGTH_SHORT).show(); }
        });

        findViewById(R.id.btnEliminar).setOnClickListener(v -> {
            if(idSel != -1) {
                db.eliminar(idSel);
                cargarDatos(txtBuscar.getText().toString());
                idSel = -1;
                Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnActualizar).setOnClickListener(v -> {
            if(idSel != -1) {
                Intent i = new Intent(this, MainActivity.class);
                i.putExtra("id", idSel);
                i.putExtra("nombre", nomSel);
                i.putExtra("telefono", telSel);
                i.putExtra("nota", notaSel);
                startActivity(i);
            }
        });

        findViewById(R.id.btnAtrasLista).setOnClickListener(v -> finish());
    }

    private void cargarDatos(String filtro) {
        Cursor cursor;
        if (filtro == null || filtro.isEmpty()) {
            cursor = db.obtenerTodos();
        }
        else
        {
            cursor = db.getReadableDatabase().rawQuery(
                    "SELECT * FROM contactos WHERE nombre LIKE ?", new String[]{"%" + filtro + "%"});
        }

        String[] de = {"nombre", "telefono"};
        int[] a = {android.R.id.text1, android.R.id.text2};

        adapter = new ContactoAdapter(this, cursor, 0);
        listView.setAdapter(adapter);
    }
}

