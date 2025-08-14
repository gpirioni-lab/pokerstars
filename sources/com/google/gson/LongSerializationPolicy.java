package com.google.gson;

public enum LongSerializationPolicy {
    DEFAULT {
        public JsonElement serialize(Long l10) {
            return new JsonPrimitive((Number) l10);
        }
    },
    STRING {
        public JsonElement serialize(Long l10) {
            return new JsonPrimitive(String.valueOf(l10));
        }
    };

    public abstract JsonElement serialize(Long l10);
}
