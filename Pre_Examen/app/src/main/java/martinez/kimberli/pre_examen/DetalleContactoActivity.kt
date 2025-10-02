package martinez.kimberli.pre_examen

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class DetalleContactoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_contacto)

        val bundle = intent.extras

        if (bundle != null) {
            val nombre = bundle.getString("nombre") ?: "N/A"
            val apellido = bundle.getString("apellido") ?: "N/A"
            val fechaNacimiento = bundle.getString("fechaNacimiento") ?: "N/A"
            val numero = bundle.getString("numero") ?: "N/A"

            // Asignar los datos a los TextViews
            findViewById<TextView>(R.id.detail_nombre).text = "Nombre: $nombre"
            findViewById<TextView>(R.id.detail_apellido).text = "Apellido: $apellido"
            findViewById<TextView>(R.id.detail_fecha_nacimiento).text = "Nacimiento: $fechaNacimiento"
            findViewById<TextView>(R.id.detail_numero).text = "Número: $numero"

            title = "$nombre $apellido  $numero"
        }
    }
}