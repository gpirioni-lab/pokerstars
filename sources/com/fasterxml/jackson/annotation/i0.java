package com.fasterxml.jackson.annotation;

public enum i0 {
    TRUE,
    FALSE,
    DEFAULT;

    public static boolean equals(Boolean bool, Boolean bool2) {
        return bool == null ? bool2 == null : bool.equals(bool2);
    }

    public static i0 fromBoolean(Boolean bool) {
        if (bool == null) {
            return DEFAULT;
        }
        if (bool.booleanValue()) {
            return TRUE;
        }
        return FALSE;
    }

    public Boolean asBoolean() {
        if (this == DEFAULT) {
            return null;
        }
        if (this == TRUE) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public boolean asPrimitive() {
        return this == TRUE;
    }
}
