package martinez.kimberli.pre_examen

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactoAdapter(
    private val context: Context,
    private val contactos_list: ArrayList<Contacto>
) : RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder>() {

    inner class ContactoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombreCompleto: TextView = itemView.findViewById(R.id.text_nombre_completo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.cell_contacto, parent, false)
        return ContactoViewHolder(itemView)
    }

    override fun onBindViewHolder(
        holder: ContactoViewHolder,
        position: Int
    ) {
        val contacto: Contacto = contactos_list[position]

        holder.nombreCompleto.text = "${contacto.nombre} ${contacto.apellido}"

        holder.itemView.setOnClickListener {
            val intento = Intent(context, DetalleContactoActivity::class.java).apply {
                putExtra("nombre", contacto.nombre)
                putExtra("apellido", contacto.apellido)
                putExtra("fechaNacimiento", contacto.fechaNacimiento)
                putExtra("numero", contacto.numero)
            }
            context.startActivity(intento)
        }
    }

    override fun getItemCount(): Int {
        return contactos_list.size
    }
}