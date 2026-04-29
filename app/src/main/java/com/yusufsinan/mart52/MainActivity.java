package com.yusufsinan.mart52;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button showAlertDialogButton = findViewById(R.id.button);

        showAlertDialogButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCitySelectionDialog();
            }
        });
    }

    private void showCitySelectionDialog() {
        final CharSequence[] cities = {"İstanbul", "İzmir", "Ankara"};

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Şehir Seçiniz");
        builder.setItems(cities, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String selectedCity = cities[which].toString();

                if (selectedCity.equals("İstanbul")) {
                    Intent istanbulIntent = new Intent(MainActivity.this,IstanbulActivity.class);
                    startActivity(istanbulIntent);
                } else if (selectedCity.equals("İzmir")) {
                    Intent izmirIntent = new Intent(MainActivity.this,IzmırActivity.class);
                    startActivity(izmirIntent);
                } else if (selectedCity.equals("Ankara")) {
                    Intent ankaraIntent = new Intent(MainActivity.this, AnkaraActivity.class);
                    startActivity(ankaraIntent);
                }
            }
        });
        builder.show();
    }
}