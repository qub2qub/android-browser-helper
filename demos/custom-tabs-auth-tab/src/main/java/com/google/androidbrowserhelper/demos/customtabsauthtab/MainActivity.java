

package com.google.androidbrowserhelper.demos.customtabsauthtab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.auth.AuthTabIntent;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    private static final String AUTHORIZATION_ENDPOINT = "https://github.com/login/oauth/authorize";
    private static final String CLIENT_ID = "<github-client-id>";
    private static final String CLIENT_SECRET = "<github-client-secret>";
    private static final String REDIRECT_SCHEME = "auth";

    private static final AuthManager O_AUTH_MANAGER =
            new AuthManager(CLIENT_ID, CLIENT_SECRET, AUTHORIZATION_ENDPOINT, REDIRECT_SCHEME);

    private final ActivityResultLauncher<Intent> mLauncher =
            AuthTabIntent.registerActivityResultLauncher(this, this::handleAuthResult);

    private Button mLoginButton;
    private TextView mUserText;
    private ProgressBar mProgressBar;
    private boolean mLoggedIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mLoginButton = findViewById(R.id.login_button);
        mUserText = findViewById(R.id.user_text);
        mProgressBar = findViewById(R.id.progress_bar);

        Intent intent = getIntent();
        if (intent != null) {
            Uri data = intent.getData();
            if (data != null && data.getHost() != null
                    && data.getHost().startsWith("callback")) {
                mProgressBar.setVisibility(View.VISIBLE);
                mLoginButton.setEnabled(false);
                completeAuth(data);
            }
        }
    }

    public void login(View v) {
        if (mLoggedIn) {
            mLoginButton.setText(R.string.login);
            mUserText.setText(R.string.logged_out);
            mLoggedIn = false;
        } else {
            O_AUTH_MANAGER.authorize(this, mLauncher, "user");
        }
    }

    private void handleAuthResult(AuthTabIntent.AuthResult result) {
        if (result.resultCode == AuthTabIntent.RESULT_OK) {
            completeAuth(result.resultUri);
        }
    }

    private void completeAuth(Uri uri) {
        O_AUTH_MANAGER.continueAuthFlow(this, uri, (accessToken, scope, tokenType) -> {
            GithubApi.requestGithubUsername(accessToken, (username -> {
                mLoginButton.setText(R.string.logout);
                mLoginButton.setEnabled(true);
                mProgressBar.setVisibility(View.INVISIBLE);
                mUserText.setText(getString(R.string.logged_in, username));
                mLoggedIn = true;
            }));
        });
    }
}