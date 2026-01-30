package com.example.pt7_bbdd_locals_liu_yiyi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;


public class ManegadorDades extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    //NOM DE LA BASE DE DADES
    private static final String DATABASE_NAME = "conductores";
    // NOM DE LA TAULA
    private static final String TABLE_CONDUCTORES = "registre";
    //CAMPS DE LA BASE DE DADES
    private static final String KEY_ID = "id";
    private static final String KEY_NOM = "nom";
    private static final String KEY_APELLIDO = "apellido";
    private static final String KEY_MARCA = "marca";
    private static final String KEY_MODELO = "modelo";
    private static final String KEY_MATRICULA = "matricula";


    public ManegadorDades(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String Create_Table = "CREATE TABLE " + TABLE_CONDUCTORES + "(" + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + KEY_NOM + " TEXT, " + KEY_MARCA + " TEXT, " + KEY_MODELO + " TEXT, " + KEY_MATRICULA + " TEXT, " +KEY_APELLIDO + " TEXT " + ")";
        db.execSQL(Create_Table);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        //DROP SI EXISTEIX
        db.execSQL("DROP TABLE  IF EXISTS " + TABLE_CONDUCTORES);
        // CREAR LA TABLA DE NOU
        onCreate(db);

    }

    //AFEGIS UN Conductor NOU
    public void addConductor(Conductor conductor) {
        //

            SQLiteDatabase db = this.getWritableDatabase();

            ContentValues valors = new ContentValues();
            valors.put(KEY_NOM, conductor.getNombre());
            valors.put(KEY_APELLIDO, conductor.getApellido());
            valors.put(KEY_MARCA, conductor.getMarca());
            valors.put(KEY_MODELO, conductor.getModelo());
            valors.put(KEY_MATRICULA, conductor.getMatricula());

            //Instertar a un registre
            db.insert(TABLE_CONDUCTORES, null, valors);
            // tancar  conexio base de dades
            db.close();

    }

    //Query que retorna tots els  registres de la taula
    public List<Conductor> getAllConductores(){
        List<Conductor> cd = new ArrayList<>();
        // QUERY DE TOTS ELS REGISTRES DE LA TAULA
        String selectTots ="SELECT * FROM "+ TABLE_CONDUCTORES;
        //Executem la query  //CUANDO SOLO RETORNA UN REGISTRO ES getReadableDatabase si son mas de uno seria getWritableDatabase()
        SQLiteDatabase db = this.getWritableDatabase();
        // guarda los resultados en la variable "cursor"
        Cursor cursor = db.rawQuery(selectTots, null);
        //desplaçament pel cursor

        if (cursor.moveToFirst()) {
            do{
                //creamos el objeto "game" de la clase VideoGame
                Conductor conductor = new Conductor();
                //creamos los atributos de la clase game
                conductor.setId(Integer.parseInt(cursor.getString(0)));
                conductor.setNombre(cursor.getString(1));
                conductor.setMarca(cursor.getString(2));
                conductor.setModelo(cursor.getString(3));
                conductor.setMatricula(cursor.getString(4));

                //añadimos ala LISTA el objeto "game"
                cd.add(conductor);

            } while (cursor.moveToNext());
        }

        return cd;

    }

    //Query que retorna un sol registre de la taula
    public Conductor cd(String matricula){
        SQLiteDatabase db =this.getReadableDatabase();
        //Creem un cursor per desplaçarse pels registres per localitzar l'element en concrete
        Cursor cursor = db.query(TABLE_CONDUCTORES, new String[]{KEY_ID, KEY_NOM, KEY_APELLIDO, KEY_MARCA,KEY_MODELO,KEY_MATRICULA},
                KEY_MATRICULA+ "= ?",new String[]{String.valueOf(matricula)}, null, null, null, null);

        if(cursor != null) {
            cursor.moveToFirst();
        }

        Conductor cd = new Conductor(Integer.parseInt(cursor.getString(0)), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4), cursor.getString(5));

        return cd;
    }

    //Query per actualitzar un registre de la Taula
    public int updateConductor(Conductor cd){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues valors = new ContentValues();
        valors.put(KEY_NOM, cd.getNombre());
        valors.put(KEY_APELLIDO, cd.getApellido());
        valors.put(KEY_MODELO, cd.getModelo());
        valors.put(KEY_MARCA, cd.getMarca());
        valors.put(KEY_MATRICULA, cd.getMatricula());

        //Actualitzem a la Base de dades
        return db.update(TABLE_CONDUCTORES, valors, KEY_ID+"=?",
                new String[]{String.valueOf(cd.getMatricula())});

    }

    //Query per esborrar un registre de la Taula
    public void deleteConductor(Conductor cd){
        SQLiteDatabase db =this.getWritableDatabase();
        db.delete(TABLE_CONDUCTORES, KEY_MATRICULA+ "= ?",
                new String[]{String.valueOf(cd.getMatricula())});
        db.close();
    }
}

