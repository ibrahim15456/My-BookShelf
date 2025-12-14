package org.meicode.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        // =====================
        // Views
        // =====================
        ImageView img = findViewById(R.id.detailsImg);
        TextView title = findViewById(R.id.detailsTitle);
        TextView author = findViewById(R.id.detailsAuthor);
        TextView pages = findViewById(R.id.detailsPages);
        TextView desc = findViewById(R.id.detailsDescription);
        Button favBtn = findViewById(R.id.btnFavDetails);
        Button backBtn = findViewById(R.id.btnBackDetails);

        // =====================
        // Intent Data
        // =====================
        int image = getIntent().getIntExtra("image", 0);
        String bookTitle = getIntent().getStringExtra("title");
        String bookAuthor = getIntent().getStringExtra("author");
        int bookPages = getIntent().getIntExtra("pages", 0);
        String description = getIntent().getStringExtra("description");

        // =====================
        // Set Data to Views
        // =====================
        if (image != 0) img.setImageResource(image);
        title.setText(bookTitle != null ? bookTitle : "Unknown Title");
        author.setText(bookAuthor != null ? "By " + bookAuthor : "By Unknown Author");
        pages.setText(bookPages > 0 ? bookPages + " pages" : "Unknown Pages");

        // تحقق من null أو "null"
        if (description != null && !description.equalsIgnoreCase("null") && !description.equalsIgnoreCase("nul")) {
            desc.setText(description);
        } else {
            desc.setText("No description available.");
        }

        // =====================
        // Button Click Listeners
        // =====================
        favBtn.setOnClickListener(v ->
                Toast.makeText(this,
                        (bookTitle != null ? bookTitle : "Book") + " added to Favourite",
                        Toast.LENGTH_SHORT).show()
        );

        backBtn.setOnClickListener(v -> finish());
    }
}
