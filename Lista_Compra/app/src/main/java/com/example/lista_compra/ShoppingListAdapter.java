package com.example.lista_compra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    private final Context context;
    private final ArrayList<Item> items;
    private final LayoutInflater inflater;

    public ShoppingListAdapter(Context context, ArrayList<Item> items) {
        this.context = context;
        this.items = items;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Item getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_shopping, parent, false);
        }

        ImageView imagen = convertView.findViewById(R.id.imgArticulo);
        TextView nombre = convertView.findViewById(R.id.tvNombre);
        TextView cantidad = convertView.findViewById(R.id.tvCantidad);
        Button btnEliminar = convertView.findViewById(R.id.btnEliminar);

        Item item = items.get(position);

        try {
            imagen.setImageResource(item.getImagenResId());
        } catch (Exception e) {
            imagen.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        nombre.setText(item.getNombre());
        cantidad.setText(context.getString(R.string.hint_cantidad) + ": " + item.getCantidad());

        btnEliminar.setOnClickListener(v -> eliminar(position));

        return convertView;
    }

    public void agregar(Item item) {
        items.add(item);
        notifyDataSetChanged();
    }

    public void eliminar(int position) {
        if (position < 0 || position >= items.size()) return;
        Item eliminado = items.remove(position);
        notifyDataSetChanged();
        Toast.makeText(context, eliminado.getNombre() + " - " + context.getString(R.string.eliminar),
                Toast.LENGTH_SHORT).show();
    }

    public void sumarUnidad(int position) {
        if (position < 0 || position >= items.size()) return;
        Item item = items.get(position);
        item.setCantidad(item.getCantidad() + 1);
        notifyDataSetChanged();
    }
}