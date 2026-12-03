package com.utxicotepec.menusandroid

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class Hoja2GruposActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView

    // Variables para controlar el grupo
    private var grupoVisible = true
    private var grupoHabilitado = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja2_grupos)

        // Ajustar los espacios de la pantalla
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                barras.left,
                barras.top,
                barras.right,
                barras.bottom
            )

            insets
        }

        // Configurar Toolbar
        setSupportActionBar(
            findViewById<MaterialToolbar>(R.id.toolbar)
        )

        // Conectar TextView
        txtResultado = findViewById(R.id.txtResultado)

        txtResultado.text = "Selecciona una opción del menú"
    }

    // ZONA B: Crear el menú desde XML
    override fun onCreateOptionsMenu(menu: Menu): Boolean {

        menuInflater.inflate(R.menu.menu_hoja2, menu)

        return true
    }

    // Preparar las opciones del grupo
    override fun onPrepareOptionsMenu(menu: Menu): Boolean {

        super.onPrepareOptionsMenu(menu)

        // Controlar visibilidad del grupo
        menu.setGroupVisible(
            R.id.grupo_acciones,
            grupoVisible
        )

        // Controlar habilitación del grupo
        menu.setGroupEnabled(
            R.id.grupo_acciones,
            grupoHabilitado
        )

        // Cambiar el texto de las opciones
        menu.findItem(R.id.menu_visibilidad)?.title =
            if (grupoVisible) {
                "Ocultar grupo"
            } else {
                "Mostrar grupo"
            }

        menu.findItem(R.id.menu_habilitar)?.title =
            if (grupoHabilitado) {
                "Deshabilitar grupo"
            } else {
                "Habilitar grupo"
            }

        return true
    }

    // Detectar qué opción seleccionó el usuario
    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            R.id.menu_visibilidad -> {

                grupoVisible = !grupoVisible

                txtResultado.text =
                    if (grupoVisible) {
                        "El grupo ahora está visible"
                    } else {
                        "El grupo ahora está oculto"
                    }

                invalidateOptionsMenu()

                return true
            }

            R.id.menu_habilitar -> {

                grupoHabilitado = !grupoHabilitado

                txtResultado.text =
                    if (grupoHabilitado) {
                        "El grupo está habilitado"
                    } else {
                        "El grupo está deshabilitado"
                    }

                invalidateOptionsMenu()

                return true
            }

            R.id.accion_editar -> {

                txtResultado.text = "Seleccionaste: EDITAR"

                return true
            }

            R.id.accion_compartir -> {

                txtResultado.text = "Seleccionaste: COMPARTIR"

                return true
            }

            R.id.accion_eliminar -> {

                txtResultado.text = "Seleccionaste: ELIMINAR"

                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }
}