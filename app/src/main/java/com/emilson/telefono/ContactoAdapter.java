package com.emilson.telefono;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class ContactoAdapter extends CursorAdapter {

    public ContactoAdapter(Context context, Cursor c, int flags)
    {
        super(context, c, flags);
    }

    @Override
    public View newView(Context context, Cursor cursor, ViewGroup parent)
    {
        return LayoutInflater.from(context).inflate(R.layout.item_contacto, parent, false);
    }

    @Override
    public void bindView(View view, Context context, Cursor cursor) {
        LinearLayout layoutItem = view.findViewById(R.id.lytItemContacto);
        TextView txtDatos = view.findViewById(R.id.txtDatos);
        ImageView imgIcono = view.findViewById(R.id.imgIcono);
        String nombre = cursor.getString(2);
        String telefono = cursor.getString(3);
        txtDatos.setText(nombre + " | " + telefono);

        int position = cursor.getPosition();
        if (position % 2 == 0)
        {
            layoutItem.setBackgroundColor(Color.parseColor("#4A90E2"));
            txtDatos.setTextColor(Color.WHITE);
            imgIcono.setColorFilter(Color.WHITE);
        }
        else
        {
            layoutItem.setBackgroundColor(Color.WHITE);
            txtDatos.setTextColor(Color.BLACK);
            imgIcono.setColorFilter(Color.BLACK);
        }
    }
}