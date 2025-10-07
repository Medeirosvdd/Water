package br.ullbra.example.waters;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtPeso, txtIdade, txtAguaHoje;
    TextView txtResultado, txtMetaDiaria, txtRestante;
    Button btnSedentario, btnModerado, btnItenso, btnCalcularMeta;

    int extra = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //Campo de Texto
        txtPeso = findViewById(R.id.txtPeso);
        txtIdade = findViewById(R.id.txtIdade);
        txtAguaHoje = findViewById(R.id.txtAguaHoje);

        //Texto normal
        txtResultado = findViewById(R.id.txtResultado);
        txtMetaDiaria = findViewById(R.id.txtMetaDiaria);
        txtRestante = findViewById(R.id.txtRestante);

        //Botão
        btnSedentario = findViewById(R.id.btnSedentario);
        btnModerado = findViewById(R.id.btnModerado);
        btnItenso = findViewById(R.id.btnItenso);
        btnCalcularMeta = findViewById(R.id.btnCalcularMeta);


        btnSedentario.setOnClickListener(v -> {
            extra = 0;
            txtResultado.setText("Nível: Sedentário");
        });

        btnModerado.setOnClickListener(v -> {
            extra = 300;
            txtResultado.setText("Nível: Moderado");
        });

        btnItenso.setOnClickListener(v -> {
            extra = 600;
            txtResultado.setText("Nível: Intenso");
        });

        btnCalcularMeta.setOnClickListener(v -> {
            if (txtPeso.getText().toString().isEmpty() || txtAguaHoje.getText().toString().isEmpty()) {
                txtResultado.setText("Preencha todos os campos!");
                return;
            }

            double peso = Double.parseDouble(txtPeso.getText().toString());
            double aguaHoje = Double.parseDouble(txtAguaHoje.getText().toString());

            double consumoBase = peso * 35;
            double consumoTotal = consumoBase + extra;
            double restante = consumoTotal - aguaHoje;

            if (restante < 0) restante = 0;

            txtMetaDiaria.setText("Meta diária: " + consumoTotal + " ml");
            txtRestante.setText("Restante: " + restante + " ml");
            txtResultado.setText("Cálculo concluído!");
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}