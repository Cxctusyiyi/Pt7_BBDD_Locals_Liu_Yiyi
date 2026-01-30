package com.example.pt7_bbdd_locals_liu_yiyi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast; // Importa Toast per donar feedback

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager; // Necessari per al RecyclerView
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections; // Per crear una llista d'un sol element fàcilment

public class ConsultarVehiculo extends AppCompatActivity {

    // 1. Declara les variables de les vistes aquí
    private EditText etMatricula;
    private Button btnBuscar;
    private RecyclerView viewLlista;
    private ManegadorDades db;
    private MyRecyclerViewAdapter adapter; // Declara l'adapter com a variable de la classe

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this); // Pots comentar això si et dona problemes de layout
        setContentView(R.layout.activity_consultar_vehiculo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 2. Inicialitza les variables DESPRÉS de setContentView()
        etMatricula = findViewById(R.id.etMatricula); // Assegura't que l'ID sigui correcte en el teu XML
        btnBuscar = findViewById(R.id.buscar);
        viewLlista = findViewById(R.id.viewLlista); // Assegura't que l'ID sigui correcte

        // Inicialitza la base de dades
        db = new ManegadorDades(ConsultarVehiculo.this);

        // 3. Configura el RecyclerView
        configurarRecyclerView();

        // 4. Configura el listener del botó
        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String matricula = etMatricula.getText().toString().trim(); // Aconsegueix la matrícula i treu espais

                if (matricula.isEmpty()) {
                    Toast.makeText(ConsultarVehiculo.this, "Si us plau, introdueix una matrícula", Toast.LENGTH_SHORT).show();
                    return; // No continuis si no hi ha text
                }

                // Cerca el conductor a la BBDD
                Conductor conductor = db.cd(matricula);

                // 5. Actualitza la llista del RecyclerView amb el resultat
                if (conductor != null) {
                    // Si el trobes, mostra'l a la llista
                    adapter.actualitzarDades(Collections.singletonList(conductor));
                } else {
                    // Si no el trobes, buida la llista i mostra un missatge
                    adapter.actualitzarDades(new ArrayList<>()); // Passa una llista buida
                    Toast.makeText(ConsultarVehiculo.this, "No s'ha trobat cap conductor amb aquesta matrícula", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void configurarRecyclerView() {
        // Afegeix un LayoutManager, que és obligatori. Decideix com es mostraran els elements.
        viewLlista.setLayoutManager(new LinearLayoutManager(this));

        // Crea l'adapter amb una llista inicialment buida
        adapter = new ConductorAdapter(new ArrayList<>(), this);

        // Assigna l'adapter al RecyclerView
        viewLlista.setAdapter(adapter);
    }
}
