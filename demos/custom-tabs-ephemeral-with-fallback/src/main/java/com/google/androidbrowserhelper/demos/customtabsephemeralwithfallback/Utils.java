

package com.google.androidbrowserhelper.demos.customtabsephemeralwithfallback;

import android.content.Context;
import android.util.Log;

import java.io.File;

public class Utils {
    private static final String TAG = "Utils";
    private static final String APP_WEB_VIEW_DIRECTORY = "app_webview";

    public static void clearAppDirectory(Context context) {
        File appDirectory = new File(context.getCacheDir().getParent(), APP_WEB_VIEW_DIRECTORY);
        if (appDirectory.exists() && appDirectory.isDirectory()) {
            delete(appDirectory);
        }
    }

    private static void delete(File file) {
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) {
                for (File innerFile : files) {
                    delete(innerFile);
                }
            }
        }

        if (!file.delete()) {
            Log.d(TAG, "Could not remove file: " + file.getName());
        }
    }
}
