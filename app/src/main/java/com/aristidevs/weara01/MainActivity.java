package com.aristidevs.weara01;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imKotlin, imPHP, imPython;
    TextView txtTitulo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        
        funcionIDS();


        funcionClic();

    }

    private void funcionIDS() {
        //Acceder a la parte visual con la parte lógica
        imKotlin = findViewById(R.id.imageKotlin);
        imPHP = findViewById(R.id.imagePHP);
        imPython = findViewById(R.id.imagePython);
        txtTitulo = findViewById(R.id.texTitulo);
    }

    private void funcionClic() {
        // imKotlin
        imKotlin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtTitulo.setText("El gran libro de Kotlin");
            }
        });
        imKotlin.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                Toast.makeText(MainActivity.this, "Para programadores de perfil \n backend", Toast.LENGTH_LONG).show();
                return false;
            }
        });

        // imPHP
        imPHP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtTitulo.setText("El gran libro de PHP");
            }
        });
        imPHP.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                Toast.makeText(MainActivity.this, "Construir aplicaciones web \n dinamicas", Toast.LENGTH_LONG).show();
                return false;
            }
        });


        // imPython
        imPython.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtTitulo.setText("Programación con Python");
            }
        });
        imPython.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                Toast.makeText(MainActivity.this, "Programación backend, frontend \n y análisis de datos", Toast.LENGTH_LONG).show();
                return false;
            }
        });
    }
}