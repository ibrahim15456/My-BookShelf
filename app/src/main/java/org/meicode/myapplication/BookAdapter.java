package org.meicode.myapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private final Context context;
    private final ArrayList<Book> books;
    private final LayoutInflater inflater;

    public BookAdapter(Context context, ArrayList<Book> books) {
        this.context = context;
        this.books = books;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.book_item, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {

        Book b = books.get(position);

        holder.title.setText(b.getTitle());
        holder.author.setText("By " + b.getAuthor());
        holder.pages.setText(b.getPages() + " pages");
        holder.image.setImageResource(b.getImage());
        holder.progressBar.setProgress(b.getProgress());

        // ⭐ Favourite checkbox (fix recycle bug)
        holder.favCheck.setOnCheckedChangeListener(null);
        holder.favCheck.setChecked(b.isFavorite());

        holder.favCheck.setOnCheckedChangeListener((buttonView, isChecked) -> {
            b.setFavorite(isChecked);

            if (isChecked) {
                BooksManager.getInstance().addBookToFavourite(b);
                Toast.makeText(context,
                        b.getTitle() + " added to Favourite",
                        Toast.LENGTH_SHORT).show();
            } else {
                BooksManager.getInstance().removeBookFromFavourite(b);
                Toast.makeText(context,
                        b.getTitle() + " removed from Favourite",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 📘 Click on card (OLD SYSTEM)
        holder.itemView.setOnClickListener(v -> {
            b.incrementClickCount();

            if (b.getClickCount() == 1) {
                BooksManager.getInstance().addBookToCurrentlyReading(b);
                Toast.makeText(context,
                        b.getTitle() + " added to Currently Reading",
                        Toast.LENGTH_SHORT).show();
            } else if (b.getClickCount() == 3) {
                BooksManager.getInstance().addBookToAlreadyRead(b);
                Toast.makeText(context,
                        b.getTitle() + " added to Already Read",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 📌 Long click → Wish List
        holder.itemView.setOnLongClickListener(v -> {
            BooksManager.getInstance().addBookToWishList(b);
            Toast.makeText(context,
                    b.getTitle() + " added to Wish List",
                    Toast.LENGTH_SHORT).show();
            return true;
        });

        // ℹ️ INFO ICON → Book Details ONLY
        holder.infoIcon.setOnClickListener(v -> {
            Intent intent = new Intent(context, BookDetailsActivity.class);
            intent.putExtra("id", b.getId());
            intent.putExtra("title", b.getTitle());
            intent.putExtra("author", b.getAuthor());
            intent.putExtra("pages", b.getPages());
            intent.putExtra("image", b.getImage());
            intent.putExtra("favorite", b.isFavorite());
            intent.putExtra("description", b.getDescription()); // ⭐ IMPORTANT
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    // ================== ViewHolder ==================
    public static class BookViewHolder extends RecyclerView.ViewHolder {

        ImageView image, infoIcon;
        TextView title, author, pages;
        ProgressBar progressBar;
        CheckBox favCheck;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.bookImg);
            title = itemView.findViewById(R.id.bookTitle);
            author = itemView.findViewById(R.id.bookAuthor);
            pages = itemView.findViewById(R.id.bookPages);
            progressBar = itemView.findViewById(R.id.bookProgress);
            favCheck = itemView.findViewById(R.id.favCheck);
            infoIcon = itemView.findViewById(R.id.infoIcon); // ⭐
        }
    }
}
