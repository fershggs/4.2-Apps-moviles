package com.example.controles

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.controles.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding
    val CONTADOR_KEY = "contador_key"
    var contador = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)  // ← SOLO CAMBIÉ ESTA LÍNEA
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        contador = savedInstanceState?.getInt(CONTADOR_KEY) ?:0

        binding.textView2.text = "contador $contador"
        binding.button2.setOnClickListener {
            contador ++
            binding.textView2.text = "contador $contador"
            Toast.makeText(this@MainActivity, "Hola", Toast.LENGTH_SHORT).show()

        }
        /*
        * Al rotar el dispositivo, la Activity se destruye y recrea. La variable contador se reinicia a
        * 0 porque es una variable de instancia que se pierde con la Activity original
        * */
    }
    override fun onSaveInstanceState(outState: Bundle){
        super.onSaveInstanceState(outState)
        outState.putInt(CONTADOR_KEY, contador)

    }
}