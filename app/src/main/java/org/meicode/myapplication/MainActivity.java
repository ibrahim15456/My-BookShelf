package org.meicode.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // تعريف الأزرار
    private Button btnAll, btnCurrent, btnRead, btnWish, btnFav, btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // ربط الأزرار بالـ XML
        btnAll = findViewById(R.id.button);         // See All Books
        btnCurrent = findViewById(R.id.button2);    // Currently Reading
        btnRead = findViewById(R.id.button3);       // Already Read
        btnWish = findViewById(R.id.button4);       // Wish List
        btnFav = findViewById(R.id.button5);        // Favourite Books
        btnAbout = findViewById(R.id.button6);      // About

        // تعيين أحداث الضغط لكل زر
        btnAll.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AllBooksActivity.class))
        );

        btnCurrent.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CurrentlyReadingActivity.class))
        );

        btnRead.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AlreadyReadActivity.class))
        );

        btnWish.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, WishListActivity.class))
        );

        btnFav.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FavouriteBooksActivity.class))
        );

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AboutActivity.class))
        );
    }
}
