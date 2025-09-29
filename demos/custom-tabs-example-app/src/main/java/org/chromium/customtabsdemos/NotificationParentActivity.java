package org.chromium.customtabsdemos;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.app.NotificationCompat;

/**
 * This is the Activity that the Notification takes the user to.
 *
 * The Notification sends the user to this activity with an EXTRA_URL.
 * Use it to call Chrome Custom Tabs.
 * The user will return to it when coming back from the web content.
 */
public class NotificationParentActivity extends AppCompatActivity implements View.OnClickListener {
    private static final int NOTIFICATION_ID  = 1;
    public static final String EXTRA_URL = "extra.url";
    private static final String CT_NOTIFICATION_CHANNEL_ID = "999";

    private View mMessageTextView;
    private View mCreateNotificationButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification_parent);
        mMessageTextView = findViewById(R.id.back_to_app_message);
        mCreateNotificationButton = findViewById(R.id.create_notification);
        mCreateNotificationButton.setOnClickListener(this);
        startChromeCustomTab(getIntent());
    }

    private void startChromeCustomTab(Intent intent) {
        String url = intent.getStringExtra(EXTRA_URL);
        if (url != null) {
            Uri uri = Uri.parse(url);

            int tabcolor = getResources().getColor(R.color.primaryColor);
            CustomTabsIntent customTabsIntent = new CustomTabsIntent.Builder()
                    .setToolbarColor(tabcolor)
                    .build();
            CustomTabActivityHelper.openCustomTab(
                    this, customTabsIntent, uri, new WebviewFallback());

            mMessageTextView.setVisibility(View.VISIBLE);
            mCreateNotificationButton.setVisibility(View.GONE);
        } else {
            mMessageTextView.setVisibility(View.GONE);
            mCreateNotificationButton.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        startChromeCustomTab(intent);
    }

    @Override
    public void onClick(View v) {
        int viewId = v.getId();
        if (viewId == R.id.create_notification) {
            createAndShowNotification();
            finish();
        }
    }

    private void createAndShowNotification() {
        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        NotificationChannel mChannel = notificationManager.getNotificationChannel(CT_NOTIFICATION_CHANNEL_ID);
        if (mChannel == null) {
            mChannel = new NotificationChannel(
                    CT_NOTIFICATION_CHANNEL_ID,
                    "Custom Tab Demo app",
                    NotificationManager.IMPORTANCE_DEFAULT);
            mChannel.enableVibration(true);
            notificationManager.createNotificationChannel(mChannel);
        }
        NotificationCompat.Builder mBuilder =
                new NotificationCompat.Builder(this, CT_NOTIFICATION_CHANNEL_ID)
                        .setSmallIcon(androidx.appcompat.R.drawable.abc_popup_background_mtrl_mult)
                        .setContentTitle(getString(R.string.notification_title))
                        .setContentText(getString(R.string.notification_text));

        Intent resultIntent = new Intent(
                this.getApplicationContext(), NotificationParentActivity.class);

        resultIntent.putExtra(
                NotificationParentActivity.EXTRA_URL, getString(R.string.notification_sample_url));

        resultIntent.setAction(Intent.ACTION_VIEW);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this.getApplicationContext(), 0, resultIntent, PendingIntent.FLAG_IMMUTABLE);

        mBuilder.setContentIntent(pendingIntent);
        mBuilder.setAutoCancel(true);
        // mId allows you to update the notification later on.
        notificationManager.notify(NOTIFICATION_ID, mBuilder.build());
    }
}
