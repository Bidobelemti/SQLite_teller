package epn.bmorales.taller_sqllite.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView
import epn.bmorales.taller_sqllite.db.UsuarioDao
import epn.bmorales.taller_sqllite.model.Usuario
import epn.bmorales.taller_sqllite.R

class UsuarioAdapter(
    private val context: Context,
    private val lista: MutableList<Usuario>,
    private val dao: UsuarioDao
) : BaseAdapter() {

    override fun getCount() = lista.size
    override fun getItem(position: Int) = lista[position]
    override fun getItemId(position: Int) = lista[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_usuario, parent, false)

        val txtUsuario = view.findViewById<TextView>(R.id.txtUsuario)
        val btnEliminar = view.findViewById<Button>(R.id.btnEliminar)

        val usuario = lista[position]
        txtUsuario.text = "${usuario.nombre} - ${usuario.cedula}"

        btnEliminar.setOnClickListener {
            dao.eliminar(usuario.id)
            lista.removeAt(position)
            notifyDataSetChanged()
        }

        return view
    }
}
