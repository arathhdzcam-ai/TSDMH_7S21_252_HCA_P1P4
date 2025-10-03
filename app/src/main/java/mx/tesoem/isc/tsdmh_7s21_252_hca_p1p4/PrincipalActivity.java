package mx.tesoem.isc.tsdmh_7s21_252_hca_p1p4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrincipalActivity extends AppCompatActivity {

    EditText txtnombre, txtnombre1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        txtnombre = findViewById(R.id.txtnombre);
        txtnombre1 = findViewById(R.id.txtnombre1);

    }

    public void onClicksuma(View v) {
        {
            int num1 = Integer.parseInt(txtnombre.getText().toString());
            int num2 = Integer.parseInt(txtnombre1.getText().toString());
            int resultado = num1 + num2;

            String mensaje = "La suma de " + num1 + " y " + num2 + " es " + resultado;

            Intent intent = new Intent(this, OperacionActivity.class);
            intent.putExtra("mensaje", mensaje);
            startActivity(intent);
        }
    }
    public void onClickresta(View v) {
        {
            int num1 = Integer.parseInt(txtnombre.getText().toString());
            int num2 = Integer.parseInt(txtnombre1.getText().toString());
            int resultado = num1 - num2;

            String mensaje = "La resta de " + num1 + " y " + num2 + " es " + resultado;

            Intent intent = new Intent(this, OperacionActivity.class);
            intent.putExtra("mensaje", mensaje);
            startActivity(intent);
        }
    }

    public void onClickmul(View v) {
        {
            int num1 = Integer.parseInt(txtnombre.getText().toString());
            int num2 = Integer.parseInt(txtnombre1.getText().toString());
            int resultado = num1 * num2;

            String mensaje = "La multiplicación de " + num1 + " y " + num2 + " es " + resultado;

            Intent intent = new Intent(this, OperacionActivity.class);
            intent.putExtra("mensaje", mensaje);
            startActivity(intent);
        }

        }


    public void onClickdiv(View v) {
        {
            int num1 = Integer.parseInt(txtnombre.getText().toString());
            int num2 = Integer.parseInt(txtnombre1.getText().toString());
            int resultado = num1 / num2;

            String mensaje;
            if (num2 != 0) {
                mensaje = "La división de " + num1 + " entre " + num2 + " es " + resultado;
            } else {
                mensaje = "Error: no se puede dividir entre cero";
            }

            Intent intent = new Intent(this, OperacionActivity.class);
            intent.putExtra("mensaje", mensaje);
            startActivity(intent);
        }

    }
    public void OnClickelevar(View v) {
        try {
            double num = Double.parseDouble(txtnombre.getText().toString());
            String mensaje;

            if (num >= 0) {
                double raiz = Math.sqrt(num);
                mensaje = "La raíz cuadrada de " + num + " es " + raiz;
            } else {
                mensaje = "No se puede calcular la raíz de un número negativo";
            }

            Intent intent = new Intent(this, OperacionActivity.class);
            intent.putExtra("mensaje", mensaje);
            startActivity(intent);

        } catch (NumberFormatException e) {
            Intent intent = new Intent(this, OperacionActivity.class);
            intent.putExtra("mensaje", "Entrada inválida");
            startActivity(intent);
        }
    }
        public void OnClickcubo(View v) {
            try {
                String nStr = txtnombre.getText().toString().trim();

                String mensaje;
                if (!nStr.isEmpty()) {
                    double n = Double.parseDouble(nStr);
                    double cuadrado = n * n;
                    mensaje = n + " al cuadrado es " + cuadrado;
                } else {
                    mensaje = "Ingresa un número para n";
                }

                Intent intent = new Intent(this, OperacionActivity.class);
                intent.putExtra("mensaje", mensaje);
                startActivity(intent);

            } catch (NumberFormatException e) {
                Intent intent = new Intent(this, OperacionActivity.class);
                intent.putExtra("mensaje", "Entrada inválida. Usa solo números.");
                startActivity(intent);
            }
            }

            public void OnClickpotencia(View v) {
                try {
                    String baseStr = txtnombre.getText().toString();
                    String expStr = txtnombre1.getText().toString();

                    String mensaje;
                    if (!baseStr.isEmpty() && !expStr.isEmpty()) {
                        double base = Double.parseDouble(baseStr);
                        double exponente = Double.parseDouble(expStr);
                        double resultadoPotencia = Math.pow(base, exponente);
                        mensaje = base + " elevado a " + exponente + " es " + resultadoPotencia;
                    } else {
                        mensaje = "Por favor ingresa ambos números";
                    }

                    Intent intent = new Intent(this, OperacionActivity.class);
                    intent.putExtra("mensaje", mensaje);
                    startActivity(intent);

                } catch (NumberFormatException e) {
                    Intent intent = new Intent(this, OperacionActivity.class);
                    intent.putExtra("mensaje", "Entrada inválida. Usa solo números.");
                    startActivity(intent);
                }
            }
        }




