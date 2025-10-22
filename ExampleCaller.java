package com.example.photocaller;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/**
 * Example app that demonstrates how to call the DummyPhoto app
 * This is just for demonstration purposes - you can use this code
 * in any other Android app to call the photo app
 */
public class ExampleCaller extends Activity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        Button button = new Button(this);
        button.setText("Open Photo App");
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openPhotoApp();
            }
        });
        
        setContentView(button);
    }
    
    private void openPhotoApp() {
        // Method 1: Using custom action
        Intent intent = new Intent("com.example.dummyphoto.VIEW_PHOTOS");
        intent.setPackage("com.example.dummyphoto");
        
        // Method 2: Using generic VIEW action with image mime type
        // Intent intent = new Intent(Intent.ACTION_VIEW);
        // intent.setType("image/*");
        // intent.setPackage("com.example.dummyphoto");
        
        try {
            startActivity(intent);
        } catch (Exception e) {
            // Handle case where the photo app is not installed
            e.printStackTrace();
        }
    }
}
