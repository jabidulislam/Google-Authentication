package com.alifsoft.googleauthentication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.squareup.picasso.Picasso;

public class MainActivity extends AppCompatActivity {

    private TextView tv_email,tv_name;
    private ImageView prfile_pic;
    private Button logout_btn;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_email = findViewById(R.id.tv_email);
        tv_name = findViewById(R.id.tv_name);
        prfile_pic = findViewById(R.id.prfile_pic);
        logout_btn = findViewById(R.id.logout_btn);

        mAuth = FirebaseAuth.getInstance();

    }
    //=============================================================================================
    //=============================================================================================


    public void onStart() {
        super.onStart();
        // Check if user is signed in (non-null) and update UI accordingly.
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if(currentUser != null){
           // user is already logged in
            String email = currentUser.getEmail();
            String name = currentUser.getDisplayName();
            String photoUrl = String.valueOf(currentUser.getPhotoUrl());

            tv_email.setText(email);
            tv_name.setText(name);
            Picasso.get().load(photoUrl).into(prfile_pic);

            logout_btn.setOnClickListener(v -> {
                mAuth.signOut();
                Toast.makeText(MainActivity.this, "Sign out", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(MainActivity.this, Login.class));
                finish();
            });

        } else {
            // user is not logged in
            startActivity(new Intent(MainActivity.this, Login.class));
            finish();
        }
    }






    //=============================================================================================
    // =============================================================================================
}