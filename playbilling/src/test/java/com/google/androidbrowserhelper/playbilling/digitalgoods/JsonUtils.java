

package com.google.androidbrowserhelper.playbilling.digitalgoods;

import androidx.annotation.Nullable;

/**
 * A collection of some utility functions for creating JSON strings. We need this because some Play
 * Billing types take JSON representations of their objects in the constructor.
 */
public class JsonUtils {
    private JsonUtils() {}

    /**
     * Adds a JSON field of the given name and value. Does not add any separating commas, so use
     * this for the initial field.
     */
    public static void addFieldWithoutLeadingComma(StringBuilder b, String name, Object value) {
        // "name" = "value"
        b.append('"');
        b.append(name);
        b.append("\" = \"");
        b.append(value.toString());
        b.append('"');
    }

    /**
     * Adds a JSON field of the given name and value. Adds a comma before the field.
     */
    public static void addField(StringBuilder b, String name, Object value) {
        b.append(',');
        addFieldWithoutLeadingComma(b, name, value);
    }

    /**
     * Adds the provided field if the value is not {@code null}.
     */
    public static void addOptionalField(StringBuilder b, String name, @Nullable Object value) {
        if (value == null) return;
        addField(b, name, value);
    }
}

