package org.meicode.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class WishListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    BookAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wish_list);

        recyclerView = findViewById(R.id.wishListRec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new BookAdapter(this, BooksManager.getInstance().getWishListBooks());
        recyclerView.setAdapter(adapter);
    }
}
