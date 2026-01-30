package com.example.pt7_bbdd_locals_liu_yiyi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class DarAltaBaja extends AppCompatActivity implements View.OnClickListener {

    public List<Conductor> conductores = new ArrayList<>();
    public EditText etNom;
    public EditText etApellido;
    public EditText etMarca;
    public EditText etModelo;
    public EditText etMatricula;
    public Button btnInserir;
    public RecyclerView viewLlista;
    ManegadorDades db = new ManegadorDades(DarAltaBaja.this);


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dar_alta_baja);

        conductores = db.getAllConductores();
        MyRecyclerViewAdapter adapter = new MyRecyclerViewAdapter(conductores);
        viewLlista = (RecyclerView) findViewById(R.id.viewLlista);
        viewLlista.setAdapter(adapter);

        etNom = (EditText) findViewById(R.id.etNom);
        etApellido = (EditText) findViewById(R.id.etApellido);
        etMarca = (EditText) findViewById(R.id.etMarca);
        etModelo = (EditText) findViewById(R.id.etModelo);
        etMatricula = (EditText) findViewById(R.id.etMatricula);

        btnInserir = (Button) findViewById(R.id.add);


        btnInserir.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        List<Conductor> listaCond = db.getAllConductores();
        if (v.getId() == R.id.add ) {
            for (Conductor cond : listaCond){
                if (!cond.getMatricula().equals(etMatricula.getText().toString()) ) {
                    Conductor cd = new Conductor();
                    cd.setNombre(etNom.getText().toString());
                    cd.setApellido(etApellido.getText().toString());
                    cd.setMarca(etMarca.getText().toString());
                    cd.setModelo(etModelo.getText().toString());
                    cd.setMatricula(etMatricula.getText().toString());

                    db.addConductor(cd);
                    etNom.setText("");
                    etApellido.setText("");
                    etMarca.setText("");
                    etModelo.setText("");
                    etMatricula.setText("");
                    conductores.add(cd);
                    //Notificar que s'ha afegit un element
                    viewLlista.getAdapter().notifyItemInserted(conductores.size() - 1);
                }
            }

        }
    }


}