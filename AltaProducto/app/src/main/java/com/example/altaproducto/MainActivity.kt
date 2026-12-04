package com.example.altaproducto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.altaproducto.ui.componentes.AntDialogInfo
import com.example.altaproducto.ui.theme.AltaProductoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AltaProductoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    var isClean by remember { mutableStateOf(false) }
                    var productoFilled by remember { mutableStateOf<Producto?>(null) }
                    var errorMsg by remember { mutableStateOf<String?>(null) }

                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        isClean = isClean,
                        onCleaned = { isClean = false },
                        onError = { errorMsg = it },
                        onSave = { productoFilled = it }
                    )

                    productoFilled?.let { p ->
                        AntDialogInfo(
                            info = productoFormatter(p),
                            titleRes = R.string.dialog_title,
                            confirmRes = R.string.dialog_clean,
                            onDismissRequest = { ok ->
                                if (ok) isClean = true
                                productoFilled = null
                            }
                        )
                    }
                }
            }
        }
    }
}