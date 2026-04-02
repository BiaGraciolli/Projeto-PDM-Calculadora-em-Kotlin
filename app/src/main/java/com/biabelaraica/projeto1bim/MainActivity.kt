package com.biabelaraica.projeto1bim

import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lblExpressao = findViewById<TextView>(R.id.lblExpressao)
        val lblResultado = findViewById<TextView>(R.id.lblResultado)
        val btn0 = findViewById<Button>(R.id.btn0)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)
        val btnSoma = findViewById<Button>(R.id.btnSoma)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMult = findViewById<Button>(R.id.btnMult)
        val btnDiv = findViewById<Button>(R.id.btnDiv)
        val btnIgual = findViewById<Button>(R.id.btnIgual)
        val btnLimpar = findViewById<Button>(R.id.btnLimpar)
        var num1 = ""
        var num2 = ""
        var operacao = ""

        btn0.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "0"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "0"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn1.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "1"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "1"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn2.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "2"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "2"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn3.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "3"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "3"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn4.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "4"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "4"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn5.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "5"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "5"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn6.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "6"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "6"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn7.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "7"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "7"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn8.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "8"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "8"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btn9.setOnClickListener {
            if (operacao == "") {
                num1 = num1 + "9"
                lblExpressao.text = num1
            } else {
                num2 = num2 + "9"
                lblExpressao.text = num1 + operacao + num2
            }
        }

        btnSoma.setOnClickListener {
            if (num1 != "" && num2 == "") {
                operacao = "+"
                lblExpressao.text = num1 + operacao
            }
        }

        btnSub.setOnClickListener {
            if (num1 != "" && num2 == "") {
                operacao = "-"
                lblExpressao.text = num1 + operacao
            }
        }

        btnMult.setOnClickListener {
            if (num1 != "" && num2 == "") {
                operacao = "*"
                lblExpressao.text = num1 + operacao
            }
        }

        btnDiv.setOnClickListener {
            if (num1 != "" && num2 == "") {
                operacao = "/"
                lblExpressao.text = num1 + operacao
            }
        }

        btnIgual.setOnClickListener {
            if (num1 != "" && num2 != "" && operacao != "") {
                val n1 = num1.toInt()
                val n2 = num2.toInt()
                var resultado = 0
                var erro = false
                if (operacao == "+") {
                    resultado = n1 + n2
                } else if (operacao == "-") {
                    resultado = n1 - n2
                } else if (operacao == "*") {
                    resultado = n1 * n2
                } else if (operacao == "/") {
                    if (n2 == 0) {
                        lblResultado.text = "Erro: Divisão por zero"
                        erro = true
                    } else {
                        resultado = n1 / n2
                    }
                }
                if (!erro) {
                    lblResultado.text = resultado.toString()
                }
            }
        }

        btnLimpar.setOnClickListener {
            num1 = ""
            num2 = ""
            operacao = ""
            lblExpressao.text = ""
            lblResultado.text = ""
        }
    }
}