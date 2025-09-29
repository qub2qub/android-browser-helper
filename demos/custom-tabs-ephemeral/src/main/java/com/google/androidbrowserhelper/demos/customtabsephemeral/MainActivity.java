

package com.google.androidbrowserhelper.demos.customtabsephemeral;

import androidx.annotation.OptIn;
import androidx.browser.customtabs.CustomTabsIntent;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends Activity {
    private static final Uri URL = Uri.parse("https://xchrdw.github.io/browsing-data/siteDataTester.html");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button mLaunchButton = findViewById(R.id.launch);
        mLaunchButton.setOnClickListener(view -> {
            launchTab();
        });
    }

    private void launchTab() {
        Intent customTabsIntent = new CustomTabsIntent.Builder()
                .setEphemeralBrowsingEnabled(true)
                .build()
                .intent;
        customTabsIntent.setData(URL);
        startActivity(customTabsIntent);
    }
}

