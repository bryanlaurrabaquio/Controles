package com.example.controles
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.controles.databinding.ActivityMainBinding
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class MainViewModel(private val state: SavedStateHandle) : ViewModel() {

    companion object {
        private const val KEY_CONTADOR = "contador"
    }

    var contador: Int
        get() = state[KEY_CONTADOR] ?: 0
        set(value) {
            state[KEY_CONTADOR] = value
        }
}
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // ViewModel conectado a la Activity
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Mostrar valor inicial
        actualizarUI()

        // Botón incrementar
        binding.button3.setOnClickListener {
            viewModel.contador += 1
            actualizarUI()
        }

        // (Opcional) mostrar URL de repo
        binding.button3.setOnLongClickListener {
            Toast.makeText(
                this,
                "https://github.com/tu_usuario/tu_repo",
                Toast.LENGTH_LONG
            ).show()
            true
        }
    }

    private fun actualizarUI() {
        binding.textView3.text = "Contador: ${viewModel.contador}"
    }
}