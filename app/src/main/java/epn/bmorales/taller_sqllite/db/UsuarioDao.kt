package epn.bmorales.taller_sqllite.db

import android.content.ContentValues
import android.content.Context
import epn.bmorales.taller_sqllite.model.Usuario

class UsuarioDao (context : Context) {
    private val dbHelper = DbHelper(context)
    // 🔹 CREATE - Insertar usuario
    fun insertar(usuario: Usuario): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("nombre", usuario.nombre)
            put("cedula", usuario.cedula)
        }
        return db.insert("usuario", null, values)
    }

    // 🔹 READ - Listar usuarios
    fun listar(): List<Usuario> {
        val lista = mutableListOf<Usuario>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM usuario", null)

        while (cursor.moveToNext()) {
            lista.add(
                Usuario(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                    cedula = cursor.getString(cursor.getColumnIndexOrThrow("cedula"))
                )
            )
        }
        cursor.close()
        return lista
    }

    // 🔹 UPDATE - Actualizar usuario
    fun actualizar(usuario: Usuario): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("nombre", usuario.nombre)
            put("cedula", usuario.cedula)
        }
        return db.update(
            "usuario",
            values,
            "id = ?",
            arrayOf(usuario.id.toString())
        )
    }

    // 🔹 DELETE - Eliminar usuario
    fun eliminar(id: Int): Int {
        val db = dbHelper.writableDatabase
        return db.delete(
            "usuario",
            "id = ?",
            arrayOf(id.toString())
        )
    }
}