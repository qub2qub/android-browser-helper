

package com.google.androidbrowserhelper.demos.playbilling;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.TextView;

import com.google.androidbrowserhelper.trusted.LauncherActivity;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textView = findViewById(R.id.textView);
        textView.setMovementMethod(new ScrollingMovementMethod());
    }

    public void launch(View view) {
        Intent intent = new Intent(this, LauncherActivity.class);

        intent.setData(
                Uri.parse("https://beer.conn.dev")
        );

        startActivity(intent);
    }
}
