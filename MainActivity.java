package com.example.pr4;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    // Поля ввода
    EditText fio, phone, adress;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Привязка
        fio = findViewById(R.id.fio);
        phone = findViewById(R.id.phone);
        adress = findViewById(R.id.adress);
    }

    // Метод подсказки
    public void showAlert(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(title)
                .setMessage(message)
                .setCancelable(false)
                .setNegativeButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel(); // Закрыть окно
                    }
                });
        AlertDialog alert = builder.create();
        alert.show(); // Показать
    }

    // Обработчик кнопки
    public void OnArrange(View view) {
        // Проверка ФИО
        if (fio.getText().length() == 0) {
            showAlert("Уведомление", "Пожалуйста, укажите Фамилию, Имя и Отчество.");
        }
        // Проверка телефона
        else if (phone.getText().length() == 0) {
            showAlert("Уведомление", "Пожалуйста, укажите номер телефона.");
        }
        // Проверка адреса
        else if (adress.getText().length() == 0) {
            showAlert("Уведомление", "Пожалуйста, укажите адрес доставки.");
        }
        // Успех
        else {
            showAlert("Уведомление", "Заказ оформлен.");
        }
    }
}
