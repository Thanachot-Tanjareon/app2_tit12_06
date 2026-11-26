package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var result = 0.0
    private var isNewOperator = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        display = findViewById<TextView>(R.id.display)

        var numberButtons = listOf<Int>(
            R.id.number0Btn,
            R.id.number1Btn,
            R.id.number2Btn,
            R.id.number3Btn,
            R.id.number4Btn,
            R.id.number5Btn,
            R.id.number6Btn,
            R.id.number7Btn,
            R.id.number8Btn,
            R.id.number9Btn,
        )

        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }


        findViewById<Button>(R.id.addBtn).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.subBtn).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.mulBtn).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.divBtn).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.modBtn).setOnClickListener { operatorClicked("%") }
        findViewById<Button>(R.id.equalBtn).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.clearBtn).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.pointBtn).setOnClickListener { addDot() }
        findViewById<Button>(R.id.plusMinusBtn).setOnClickListener { toggleSigned() }

        findViewById<Button>(R.id.delBtn).setOnClickListener { delete() }
    }

    private fun numberClicked(value: String) {
        if (isNewOperator) {
            display.text = ""
            current = value
            isNewOperator = false
        } else current += value
        display.text = current
    }

    private fun operatorClicked(value: String) {
        if (current.isNotEmpty()) {
            firstNumber = current.toDouble();
            operator = value
            current = ""
            display.append(value)
        }
    }

    private fun calculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber.toInt() != 0) firstNumber / secondNumber else Double.NaN
                "%" -> if (secondNumber.toInt() != 0) firstNumber % secondNumber else Double.NaN
                else -> 0.0
            }
        }

        display.text = if (secondNumber == 0.0) {
            firstNumber.toString()
        } else if (result.isNaN()) "Undefined!" else result.toString()
        current = result.toString()
        isNewOperator = true
    }

    private fun clearAll() {
        display.text = "0"
        current = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        operator = ""
        isNewOperator = true
    }

    private fun addDot() {
        if (!current.contains(".")) {
            if (current.isEmpty()) current = "0"
            current += "."
            display.text = current
        }
    }

    private fun toggleSigned() {
        if (current.isNotEmpty() && current != "0") {
            current = if (current.startsWith("-")) {
                current.substring(1)
            } else "-$current"
            display.text = current
        }
    }

    private fun delete() {
        if (isNewOperator) return
        if (current.isEmpty() || current == "-") {
            current = ""
            display.text = "0"
            return
        }
        current = current.dropLast(1)
        display.text = current
    }
}