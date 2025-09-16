package com.example.funcioncuadratica;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etCoeficienteA, etCoeficienteB, etCoeficienteC;
    private Button btnCalcular, btnLimpiar, btnCerrar;
    private TextView tvDiscriminante, tvX1, tvX2;
    private LinearLayout layoutResultados;
    private DecimalFormat df;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar componentes
        inicializarComponentes();

        // Configurar formato decimal
        df = new DecimalFormat("#.####");

        // Configurar eventos de botones
        configurarEventos();
    }

    private void inicializarComponentes() {
        etCoeficienteA = findViewById(R.id.etCoeficienteA);
        etCoeficienteB = findViewById(R.id.etCoeficienteB);
        etCoeficienteC = findViewById(R.id.etCoeficienteC);

        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnCerrar = findViewById(R.id.btnCerrar);

        tvDiscriminante = findViewById(R.id.tvDiscriminante);
        tvX1 = findViewById(R.id.tvX1);
        tvX2 = findViewById(R.id.tvX2);

        layoutResultados = findViewById(R.id.layoutResultados);
    }

    private void configurarEventos() {
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularFuncionCuadratica();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarCampos();
            }
        });

        btnCerrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cerrarAplicacion();
            }
        });
    }

    private void calcularFuncionCuadratica() {
        try {
            // Obtener valores de los campos
            String strA = etCoeficienteA.getText().toString().trim();
            String strB = etCoeficienteB.getText().toString().trim();
            String strC = etCoeficienteC.getText().toString().trim();

            // Validar que los campos no estén vacíos
            if (strA.isEmpty() || strB.isEmpty() || strC.isEmpty()) {
                Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Convertir a números
            double a = Double.parseDouble(strA);
            double b = Double.parseDouble(strB);
            double c = Double.parseDouble(strC);

            // Validar que A no sea cero (no sería ecuación cuadrática)
            if (a == 0) {
                Toast.makeText(this, "El coeficiente A no puede ser cero en una ecuación cuadrática", Toast.LENGTH_LONG).show();
                return;
            }

            // Calcular el discriminante (b² - 4ac)
            double discriminante = (b * b) - (4 * a * c);

            // Mostrar discriminante con más información
            tvDiscriminante.setText("Discriminante (Δ) = " + df.format(discriminante));

            if (discriminante > 0) {
                // Dos soluciones reales distintas
                double x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
                double x2 = (-b - Math.sqrt(discriminante)) / (2 * a);

                tvX1.setText("X₁ = " + df.format(x1));
                tvX2.setText("X₂ = " + df.format(x2));

                Toast.makeText(this, "La ecuación tiene dos soluciones reales distintas", Toast.LENGTH_SHORT).show();

            } else if (discriminante == 0) {
                // Una solución real (raíz doble)
                double x = -b / (2 * a);

                tvX1.setText("X₁ = X₂ = " + df.format(x));
                tvX2.setText("(Raíz doble - una solución)");

                Toast.makeText(this, "La ecuación tiene una solución real (raíz doble)", Toast.LENGTH_SHORT).show();

            } else {
                // Soluciones complejas (números imaginarios)
                double parteReal = -b / (2 * a);
                double parteImaginaria = Math.sqrt(Math.abs(discriminante)) / (2 * a);

                tvX1.setText("X₁ = " + df.format(parteReal) + " + " + df.format(parteImaginaria) + "i");
                tvX2.setText("X₂ = " + df.format(parteReal) + " - " + df.format(parteImaginaria) + "i");

                Toast.makeText(this, "La ecuación tiene soluciones complejas (números imaginarios)", Toast.LENGTH_LONG).show();
            }

            // Mostrar el layout de resultados con animación suave
            layoutResultados.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Error: Ingrese valores numéricos válidos (ej: 2, -3.5, 0)", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error en el cálculo: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        // Limpiar campos de entrada
        etCoeficienteA.setText("");
        etCoeficienteB.setText("");
        etCoeficienteC.setText("");

        // Limpiar resultados
        tvDiscriminante.setText("");
        tvX1.setText("");
        tvX2.setText("");

        // Ocultar layout de resultados
        layoutResultados.setVisibility(View.GONE);

        // Enfocar en el primer campo
        etCoeficienteA.requestFocus();

        Toast.makeText(this, "Campos limpiados", Toast.LENGTH_SHORT).show();
    }

    private void cerrarAplicacion() {
        Toast.makeText(this, "¡Hasta pronto! Desarrollado por José Ángel Calero López", Toast.LENGTH_SHORT).show();
        finish(); // Cierra la aplicación
    }

    private boolean esNumeroValido(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(texto.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}