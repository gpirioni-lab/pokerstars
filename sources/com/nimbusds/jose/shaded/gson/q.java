package com.nimbusds.jose.shaded.gson;

public enum q {
    DEFAULT {
        public i serialize(Long l10) {
            if (l10 == null) {
                return k.f21339a;
            }
            return new n((Number) l10);
        }
    },
    STRING {
        public i serialize(Long l10) {
            if (l10 == null) {
                return k.f21339a;
            }
            return new n(l10.toString());
        }
    };

    public abstract i serialize(Long l10);
}
