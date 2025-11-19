package com.example.project4;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText text1;

    private EditText text2;

    private EditText text3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        text1 = findViewById(R.id.text1);
        text2 = findViewById(R.id.text2);
        text3 = findViewById(R.id.text3);
    }

    public void openWebsite(View view) {
        String url = text1.getText().toString();

        // Tambahkan protocol agar URL valid
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "http://" + url;
        }

        Uri webpage = Uri.parse(url);
        Intent intent = new Intent(Intent.ACTION_VIEW, webpage);
        startActivity(intent);
    }


    public void openLocation(View view) {
        String location = text2.getText().toString();
        Uri address = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent intent = new Intent(Intent.ACTION_VIEW, address);
        startActivity(intent);
    }

    public void ShareText(View view) {
        String share = text3.getText().toString();
        ShareCompat.IntentBuilder
                .from( this)
                .setChooserTitle("Share this text with:")
                .setText(share)
                .setType("text/plain")
                .startChooser();
    }
}