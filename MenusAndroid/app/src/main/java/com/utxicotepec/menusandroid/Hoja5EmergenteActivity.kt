package com.utxicotepec.menusandroid

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class Hoja5EmergenteActivity: AppCompatActivity() {

    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja5_emergente    )

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }
        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))
        txtResultado = findViewById(R.id.txtResultado)
        // ZONA A: aquí van las instrucciones del tutorial que van dentro de onCreate
        // Conectar el botón del menú emergente
        val btnMenuEmergente =
            findViewById<android.view.View>(R.id.btnMenuEmergente)
        // Mostrar el PopupMenu al presionar el botón
        btnMenuEmergente.setOnClickListener { view ->
            mostrarMenuEmergente(view)
        }
        // Mensaje inicial
        txtResultado.text = "Selecciona una opción del menú"
    }
    // ZONA B: aquí van las funciones del tutorial que van FUERA de onCreate
    // Crear y mostrar el menú emergente
    private fun mostrarMenuEmergente(
        anchor: android.view.View
    ) {
        // Crear el PopupMenu
        val popup = androidx.appcompat.widget.PopupMenu(
            this,
            anchor
        )
        // Cargar las opciones del XML
        popup.menuInflater.inflate(
            R.menu.menu_hoja5,
            popup.menu
        )
        // Detectar la opción seleccionada
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                // VER DETALLES
                R.id.popup_detalles -> {

                    txtResultado.text =
                        "Estás visualizando los detalles del elemento."

                    mostrarMensaje(
                        "Seleccionaste Ver detalles"
                    )
                    true
                }
                // COMPARTIR
                R.id.popup_compartir -> {

                    compartirTexto(
                        txtResultado.text.toString()
                    )
                    true
                }
                // ACTUALIZAR
                R.id.popup_actualizar -> {
                    txtResultado.text =
                        "Contenido actualizado correctamente."
                    mostrarMensaje(
                        "Contenido actualizado"
                    )
                    true
                }
                // RESTABLECER
                R.id.popup_restaurar -> {

                    txtResultado.text =
                        "Selecciona una opción del menú"
                    mostrarMensaje(
                        "Contenido restablecido"
                    )
                    true
                }
                else -> false
            }
        }
        // Mostrar el menú
        popup.show()
    }
    // Compartir texto
    private fun compartirTexto(texto: String) {
        val intent = android.content.Intent(
            android.content.Intent.ACTION_SEND
        ).apply {

            type = "text/plain"

            putExtra(
                android.content.Intent.EXTRA_TEXT,
                texto
            )
        }
        startActivity(
            android.content.Intent.createChooser(
                intent,
                "Compartir contenido"
            )
        )
    }
    // Mostrar mensajes Toast
    private fun mostrarMensaje(mensaje: String) {

        android.widget.Toast.makeText(
            this,
            mensaje,
            android.widget.Toast.LENGTH_SHORT
        ).show()
    }

}
