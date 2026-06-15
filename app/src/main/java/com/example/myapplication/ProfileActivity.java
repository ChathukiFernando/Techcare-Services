package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileActivity extends AppCompatActivity {

    CircleImageView profileImage;
    EditText edtName, edtEmail, edtPhoneNumber, edtAddress;
    Button btnUpdate;
    DatabaseHelper dbHelper;

    private Uri imageUri;

    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null && result.getData().getData() != null) {
                    Uri selectedImageUri = result.getData().getData();
                    try {
                        final int takeFlags = result.getData().getFlags() & (Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        getContentResolver().takePersistableUriPermission(selectedImageUri, takeFlags);
                    } catch (SecurityException e) {
                        e.printStackTrace();
                    }
                    imageUri = selectedImageUri;
                    profileImage.setImageURI(imageUri);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile_page);

        dbHelper = new DatabaseHelper(this);
        profileImage = findViewById(R.id.profile_image);
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPhoneNumber = findViewById(R.id.edtPhoneNumber);
        edtAddress = findViewById(R.id.edtAddress);
        btnUpdate = findViewById(R.id.btnUpdate);

        loadProfileData();

        profileImage.setOnClickListener(v -> openFileChooser());

        btnUpdate.setOnClickListener(v -> {
            if (validateInput()) {
                saveProfileData();
            }
        });
    }

    private void openFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        pickImageLauncher.launch(intent);
    }

    private boolean validateInput() { /* ... unchanged ... */ return true;}

    private void saveProfileData() {
        SharedPreferences sharedPrefs = getSharedPreferences(LoginActivity.SHARED_PREFS_LOGIN, Context.MODE_PRIVATE);
        long userId = sharedPrefs.getLong(LoginActivity.USER_ID_KEY, -1);

        if (userId == -1) return; // Should not happen

        // Save image URI
        if (imageUri != null) {
            SharedPreferences.Editor editor = sharedPrefs.edit();
            editor.putString("imageUri_" + userId, imageUri.toString());
            editor.apply();
        }
        
        // Add notification
        Notification notification = new Notification(Notification.NotificationType.CONFIRMATION, "Profile Updated", "Your profile details have been updated successfully.");
        dbHelper.addNotification(notification, userId);

        Toast.makeText(this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show();
    }

    private void loadProfileData() {
        SharedPreferences sharedPrefs = getSharedPreferences(LoginActivity.SHARED_PREFS_LOGIN, Context.MODE_PRIVATE);
        long userId = sharedPrefs.getLong(LoginActivity.USER_ID_KEY, -1);
        if (userId == -1) return;

        String savedImageUri = sharedPrefs.getString("imageUri_" + userId, null);
        if (savedImageUri != null) {
            imageUri = Uri.parse(savedImageUri);
            profileImage.setImageURI(imageUri);
        }
    }
}
