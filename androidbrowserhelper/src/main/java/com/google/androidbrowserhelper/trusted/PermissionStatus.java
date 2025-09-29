

package com.google.androidbrowserhelper.trusted;

import androidx.annotation.IntDef;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Represents the permission state in TWA service calls.
 */
@IntDef({
    PermissionStatus.ALLOW, PermissionStatus.BLOCK, PermissionStatus.ASK
})
@Retention(RetentionPolicy.SOURCE)
public @interface PermissionStatus {
    int ALLOW = 0;
    int BLOCK = 1;
    int ASK = 2;
}
