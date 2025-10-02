package martinez.kimberli.pre_examen

import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.os.Bundle
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ContactosActivity: AppCompatActivity() {
    private var adapter: ContactoAdapter? = null


    companion object {
        val contactos = ArrayList<Contacto>()
        const val ADD_CONTACT_REQUEST_CODE = 1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_contactos)

        if (contactos.isEmpty()) {
            cargarContactosIniciales()
        }

        val recyclerView: RecyclerView = findViewById(R.id.recycler_contactos)
        adapter = ContactoAdapter(this, contactos)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val fabAddContact: FloatingActionButton = findViewById(R.id.fab_add_contact)
        fabAddContact.setOnClickListener {
            val intent = Intent(this, RegistrarContactoActivity::class.java)
            startActivityForResult(intent, ADD_CONTACT_REQUEST_CODE)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == ADD_CONTACT_REQUEST_CODE && resultCode == RESULT_OK) {
            adapter?.notifyDataSetChanged()
        }
    }

    fun cargarContactosIniciales() {
        contactos.add(
            Contacto("Karina", "García", "15/05/1990", "5512345678")
        )
        contactos.add(
            Contacto("Carlos", "Fernandez", "03/12/2004", "5598765432")
        )
        contactos.add(
            Contacto("Sofia", "Martinez", "20/08/2001", "5511223344")
        )
    }
}