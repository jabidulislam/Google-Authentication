package com.alifsoft.googleauthentication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.GetCredentialException;

import com.google.android.gms.common.SignInButton;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;

public class Login extends AppCompatActivity {
    private SignInButton btn_google_sign_in;
    private CredentialManager credentialManager;
    private String clientId = "94081074913-sqn0j9imqdk4mq8f697sqssncra3ne0c.apps.googleusercontent.com";
    private GetCredentialRequest credentialRequest;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_google_sign_in = findViewById(R.id.btn_google_sign_in);

        credentialManager = CredentialManager.create(this);

        GetSignInWithGoogleOption googleOption = new GetSignInWithGoogleOption.Builder(clientId)
                .setNonce(java.util.UUID.randomUUID().toString())
                .build();

        credentialRequest = new GetCredentialRequest.Builder()
                .addCredentialOption(googleOption)
                .build();

        mAuth = FirebaseAuth.getInstance();

        btn_google_sign_in.setOnClickListener(v -> {
            // Handle Google Sign-In button click
            signInWithGoogle();
        });


    }
    //==================================================================================
    //==================================================================================

    private void signInWithGoogle() {
        credentialManager.getCredentialAsync(this, credentialRequest, null, ContextCompat.getMainExecutor(this),
                new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                    @Override
                    public void onResult(GetCredentialResponse credentialResponse) {
                        Toast.makeText(Login.this, "Please wait...", Toast.LENGTH_SHORT).show();
                        Credential credential = credentialResponse.getCredential();
                        GoogleIdTokenCredential googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.getData());
                        String idToken = googleIdTokenCredential.getIdToken();

                        AuthCredential authCredential = GoogleAuthProvider.getCredential(idToken, null);

                        mAuth.signInWithCredential(authCredential).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                Toast.makeText(Login.this, "Sign-in successful", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(Login.this, MainActivity.class));
                                finish();
                            }
                        });
                    }

                    @Override
                    public void onError(@NonNull GetCredentialException e) {
                        //Toast.makeText(Login.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    //=================================================================================
    // ==================================================================================

}