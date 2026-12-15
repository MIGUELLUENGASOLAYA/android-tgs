package com.tgs.fotos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class FotoDbHelper extends SQLiteOpenHelper {

    public FotoDbHelper(Context context) {
        super(context, "fotos.db", null, 1);     // nombre del archivo y versión
    }

    // Se ejecuta una sola vez, cuando la base todavía no existe
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE fotos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, "
                + "descripcion TEXT, "
                + "ruta TEXT NOT NULL)");
    }

    // Solo se ejecuta si algún día cambia la versión de la base
    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        db.execSQL("DROP TABLE IF EXISTS fotos");
        onCreate(db);
    }

    // INSERT: devuelve el id nuevo, o -1 si falló
    public long insertar(String nombre, String descripcion, String ruta) {
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("descripcion", descripcion);
        valores.put("ruta", ruta);
        return getWritableDatabase().insert("fotos", null, valores);
    }

    // SELECT: convierte cada fila en un objeto Foto
    public List<Foto> listar() {
        List<Foto> fotos = new ArrayList<>();
        try (Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT id, nombre, descripcion, ruta FROM fotos ORDER BY id", null)) {
            while (cursor.moveToNext()) {
                fotos.add(new Foto(
                        cursor.getLong(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3)));
            }
        }
        return fotos;
    }
}