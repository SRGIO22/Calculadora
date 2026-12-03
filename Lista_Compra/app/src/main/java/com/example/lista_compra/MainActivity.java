package com.example.lista_compra;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lista_compra.Item;
import com.example.lista_compra.R;
import com.example.lista_compra.ShoppingListAdapter;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String CLAVE_LISTA = "lista_compra";

    private static final int[] IMAGENES_PRODUCTOS = {
            android.R.drawable.ic_menu_gallery,
            R.drawable.manzana,
            R.drawable.platano,
            R.drawable.pan,
            R.drawable.leche,
            R.drawable.huevos,
            R.drawable.queso
    };

    private EditText etNombre;
    private EditText etCantidad;
    private Spinner spinnerProductos;
    private ListView listView;

    private ArrayList<Item> listaCompra;
    private ShoppingListAdapter adapter;
    private String[] nombresProductos;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etCantidad = findViewById(R.id.etCantidad);
        spinnerProductos = findViewById(R.id.spinnerProductos);
        listView = findViewById(R.id.listaCompra);
        Button btnAgregar = findViewById(R.id.btnAgregar);
        TextView tvVacia = findViewById(R.id.tvListaVacia);

        listaCompra = recuperarLista(savedInstanceState);

        adapter = new ShoppingListAdapter(this, listaCompra);
        listView.setAdapter(adapter);
        listView.setEmptyView(tvVacia);

        registerForContextMenu(listView);

        nombresProductos = getResources().getStringArray(R.array.productos);
        spinnerProductos.setAdapter(
                new ProductoSpinnerAdapter(this, nombresProductos, IMAGENES_PRODUCTOS));
        spinnerProductos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    etNombre.setText(nombresProductos[position]);
                    etNombre.setSelection(etNombre.getText().length());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        btnAgregar.setOnClickListener(v -> agregarArticulo());
    }

    @SuppressLint("StringFormatInvalid")
    private void agregarArticulo() {
        String nombre = etNombre.getText().toString().trim();
        String textoCantidad = etCantidad.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombre.setError(getString(R.string.error_nombre));
            etNombre.requestFocus();
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(textoCantidad);
        } catch (NumberFormatException e) {
            cantidad = 0;
        }
        if (cantidad <= 0) {
            etCantidad.setError(getString(R.string.error_cantidad));
            etCantidad.requestFocus();
            return;
        }

        int imagen = IMAGENES_PRODUCTOS[spinnerProductos.getSelectedItemPosition()];
        adapter.agregar(new Item(nombre, cantidad, imagen));

        Toast.makeText(this, getString(R.string.articulo_anadido, nombre),
                Toast.LENGTH_SHORT).show();

        etNombre.setText("");
        etCantidad.setText("");
        spinnerProductos.setSelection(0);
        etNombre.requestFocus();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.listaCompra) {
            AdapterView.AdapterContextMenuInfo info =
                    (AdapterView.AdapterContextMenuInfo) menuInfo;
            menu.setHeaderTitle(listaCompra.get(info.position).getNombre());
            getMenuInflater().inflate(R.menu.menu_contextual, menu);
        }
    }

    @SuppressLint("StringFormatInvalid")
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null) return super.onContextItemSelected(item);

        int posicion = info.position;
        int id = item.getItemId();

        if (id == R.id.menu_anadir) {
            adapter.sumarUnidad(posicion);
            Toast.makeText(this,
                    getString(R.string.unidad_anadida, listaCompra.get(posicion).getNombre()),
                    Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_eliminar) {
            adapter.eliminar(posicion);
            return true;
        }
        return super.onContextItemSelected(item);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(CLAVE_LISTA, listaCompra);
    }

    @SuppressWarnings("unchecked")
    private ArrayList<Item> recuperarLista(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            Object guardada = savedInstanceState.getSerializable(CLAVE_LISTA);
            if (guardada instanceof ArrayList) {
                return (ArrayList<Item>) guardada;
            }
        }
        return new ArrayList<>();
    }
}