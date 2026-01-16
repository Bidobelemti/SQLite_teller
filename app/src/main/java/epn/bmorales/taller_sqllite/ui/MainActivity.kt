package epn.bmorales.taller_sqllite.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import android.widget.ListView

import epn.bmorales.taller_sqllite.R
import epn.bmorales.taller_sqllite.db.UsuarioDao
import epn.bmorales.taller_sqllite.model.Usuario

class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCedula: EditText
    private lateinit var btnGuardar: Button
    private lateinit var listView: ListView

    private lateinit var usuarioDao: UsuarioDao
    private lateinit var adapter: UsuarioAdapter
    private lateinit var listaUsuarios: MutableList<Usuario>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNombre = findViewById(R.id.etNombre)
        etCedula = findViewById(R.id.etCedula)
        btnGuardar = findViewById(R.id.btnGuardar)
        listView = findViewById(R.id.listView)

        usuarioDao = UsuarioDao(this)

        cargarLista()

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val cedula = etCedula.text.toString()

            if (nombre.isNotEmpty() && cedula.isNotEmpty()) {
                usuarioDao.insertar(
                    Usuario(nombre = nombre, cedula = cedula)
                )
                etNombre.text.clear()
                etCedula.text.clear()
                cargarLista()
            }
        }
    }

    private fun cargarLista() {
        listaUsuarios = usuarioDao.listar().toMutableList()
        adapter = UsuarioAdapter(this, listaUsuarios, usuarioDao)
        listView.adapter = adapter
    }
}


