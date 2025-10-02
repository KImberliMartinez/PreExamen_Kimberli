package martinez.kimberli.pre_examen

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistrarContactoActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etApellido: EditText
    private lateinit var etFechaNacimiento: EditText
    private lateinit var etNumero: EditText
    private lateinit var btnGuardar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_contacto)

        // Inicializar vistas
        etNombre = findViewById(R.id.et_nombre)
        etApellido = findViewById(R.id.et_apellido)
        etFechaNacimiento = findViewById(R.id.et_fecha_nacimiento)
        etNumero = findViewById(R.id.et_numero)
        btnGuardar = findViewById(R.id.btn_guardar_contacto)

        // Configurar el listener del botón
        btnGuardar.setOnClickListener {
            guardarContacto()
        }

        title = "Nuevo Contacto"
    }

    private fun guardarContacto() {
        val nombre = etNombre.text.toString().trim()
        val apellido = etApellido.text.toString().trim()
        val fechaNacimiento = etFechaNacimiento.text.toString().trim()
        val numero = etNumero.text.toString().trim()

        // Validación simple
        if (nombre.isEmpty() || apellido.isEmpty() || fechaNacimiento.isEmpty() || numero.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos.", Toast.LENGTH_SHORT).show()
            return
        }

        val nuevoContacto = Contacto(nombre, apellido, fechaNacimiento, numero)

        ContactosActivity.contactos.add(nuevoContacto)

        Toast.makeText(this, "Contacto '$nombre $apellido' guardado.", Toast.LENGTH_SHORT).show()

        setResult(RESULT_OK)
        finish()
    }
}