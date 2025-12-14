package org.meicode.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AlreadyReadActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    BookAdapter adapter;
    ArrayList<Book> alreadyReadBooks;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_already_read);

        recyclerView = findViewById(R.id.alreadyReadRec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        alreadyReadBooks = BooksManager.getInstance().getAlreadyReadBooks();
        adapter = new BookAdapter(this, alreadyReadBooks);
        recyclerView.setAdapter(adapter);
    }
}
