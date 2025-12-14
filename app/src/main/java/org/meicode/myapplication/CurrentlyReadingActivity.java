package org.meicode.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;

public class CurrentlyReadingActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    BookAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_currently_reading);

        recyclerView = findViewById(R.id.currentlyReadingRec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new BookAdapter(this, BooksManager.getInstance().getCurrentlyReadingBooks());
        recyclerView.setAdapter(adapter);
    }
}
