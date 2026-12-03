package com.example.lista_compra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class ProductoSpinnerAdapter extends BaseAdapter {

    private final String[] nombres;
    private final int[] imagenes;
    private final LayoutInflater inflater;

    public ProductoSpinnerAdapter(Context context, String[] nombres, int[] imagenes) {
        this.nombres = nombres;
        this.imagenes = imagenes;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return nombres.length;
    }

    @Override
    public String getItem(int position) {
        return nombres[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, convertView, parent);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, convertView, parent);
    }

    public int getImagen(int position) {
        if (position >= 0 && position < imagenes.length) {
            return imagenes[position];
        }
        return android.R.drawable.ic_menu_gallery;
    }

    private View crearVista(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_spinner, parent, false);
        }
        ImageView imagen = convertView.findViewById(R.id.imgSpinner);
        TextView texto = convertView.findViewById(R.id.tvSpinner);

        texto.setText(nombres[position]);
        try {
            imagen.setImageResource(getImagen(position));
        } catch (Exception e) {
            imagen.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        return convertView;
    }
}