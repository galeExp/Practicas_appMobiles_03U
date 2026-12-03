package com.utxicotepec.menusandroid

import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class Hoja3ContextualActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja3_contextual)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))

        txtResultado = findViewById(R.id.txtResultado)

        // ZONA A: aquí van las instrucciones del tutorial que van dentro de onCreate
        // Registrar la vista para el menú contextual
        registerForContextMenu(txtResultado)
    }
    // ZONA B: aquí van las funciones del tutorial que van FUERA de onCreate
    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)

        if (v.id == R.id.txtResultado) {
            menu.setHeaderTitle("Acciones del menu")
            menuInflater.inflate(
                R.menu.menu_hoja3,
                menu
            )
        }
    }
    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.context_editar -> {
                txtResultado.text =
                    "Texto modificado desde el menú contextual"
                true
            }
            R.id.context_copiar -> {
                val texto = txtResultado.text.toString()
                val clipboard =
                    getSystemService(CLIPBOARD_SERVICE)
                            as android.content.ClipboardManager
                val clip = android.content.ClipData.newPlainText(
                    "Texto",
                    texto
                )
                clipboard.setPrimaryClip(clip)
                txtResultado.text = "Texto copiado"
                true
            }
            R.id.context_restaurar -> {
                txtResultado.text =
                    "Mantén presionado aquí"
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

}