package com.example.assignment1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.MenuItem;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(getString(R.string.about_title));
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Up button
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            // Up button should go back to the existing MainActivity (no new instance)
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

