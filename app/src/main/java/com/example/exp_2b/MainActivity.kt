package com.example.exp_2b

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etValue1 = findViewById<EditText>(R.id.et_value1)
        val etValue2 = findViewById<EditText>(R.id.et_value2)
        val tvResult = findViewById<TextView>(R.id.tv_result)

        val btnAdd = findViewById<Button>(R.id.btn_add)
        val btnSub = findViewById<Button>(R.id.btn_sub)
        val btnMul = findViewById<Button>(R.id.btn_mul)
        val btnDiv = findViewById<Button>(R.id.btn_div)
        val btnMod = findViewById<Button>(R.id.btn_mod)

        fun calculate(operation: (Double, Double) -> Double) {
            val val1Str = etValue1.text.toString()
            val val2Str = etValue2.text.toString()

            if (val1Str.isEmpty() || val2Str.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_empty_values), Toast.LENGTH_SHORT).show()
                return
            }

            val val1 = val1Str.toDoubleOrNull() ?: 0.0
            val val2 = val2Str.toDoubleOrNull() ?: 0.0

            val result = operation(val1, val2)
            tvResult.text = result.toString()
        }

        btnAdd.setOnClickListener { calculate { a, b -> a + b } }
        btnSub.setOnClickListener { calculate { a, b -> a - b } }
        btnMul.setOnClickListener { calculate { a, b -> a * b } }
        btnDiv.setOnClickListener {
            calculate { a, b ->
                if (b == 0.0) {
                    Toast.makeText(this, getString(R.string.error_div_zero), Toast.LENGTH_SHORT).show()
                    0.0
                } else {
                    a / b
                }
            }
        }
        btnMod.setOnClickListener {
            calculate { a, b ->
                if (b == 0.0) {
                    Toast.makeText(this, getString(R.string.error_mod_zero), Toast.LENGTH_SHORT).show()
                    0.0
                } else {
                    a % b
                }
            }
        }
    }
}
