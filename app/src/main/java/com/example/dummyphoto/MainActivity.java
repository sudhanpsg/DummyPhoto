package com.example.dummyphoto;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends Activity {
    
    private GridLayout gridLayout;
    private int[] photoResources = {
        R.drawable.photo1,
        R.drawable.photo2,
        R.drawable.photo3,
        R.drawable.photo4,
        R.drawable.photo5
    };
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        gridLayout = findViewById(R.id.gridLayout);
        setupPhotos();
        
        // Handle intent from other apps
        handleIntent(getIntent());
    }
    
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent);
    }
    
    private void handleIntent(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (Intent.ACTION_VIEW.equals(action) || 
                "com.example.dummyphoto.VIEW_PHOTOS".equals(action)) {
                Toast.makeText(this, "Photos opened by external app!", Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    private void setupPhotos() {
        // Create a 2x3 grid layout
        gridLayout.setColumnCount(2);
        gridLayout.setRowCount(3);
        
        for (int i = 0; i < photoResources.length; i++) {
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(photoResources[i]);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
            
            // Set layout parameters for grid
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = 0;
            params.columnSpec = GridLayout.spec(i % 2, 1f);
            params.rowSpec = GridLayout.spec(i / 2, 1f);
            params.setMargins(4, 4, 4, 4);
            
            imageView.setLayoutParams(params);
            gridLayout.addView(imageView);
        }
    }
}
