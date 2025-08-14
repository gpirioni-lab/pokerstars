package com.google.firebase.perf.v1;

import com.google.protobuf.Internal;

public enum SessionVerbosity implements Internal.EnumLite {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);
    
    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final Internal.EnumLiteMap<SessionVerbosity> internalValueMap = null;
    private final int value;

    private static final class SessionVerbosityVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = null;

        static {
            INSTANCE = new SessionVerbosityVerifier();
        }

        private SessionVerbosityVerifier() {
        }

        public boolean isInRange(int i10) {
            return SessionVerbosity.forNumber(i10) != null;
        }
    }

    static {
        internalValueMap = new Internal.EnumLiteMap<SessionVerbosity>() {
            public SessionVerbosity findValueByNumber(int i10) {
                return SessionVerbosity.forNumber(i10);
            }
        };
    }

    private SessionVerbosity(int i10) {
        this.value = i10;
    }

    public static SessionVerbosity forNumber(int i10) {
        if (i10 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i10 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static Internal.EnumLiteMap<SessionVerbosity> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return SessionVerbosityVerifier.INSTANCE;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static SessionVerbosity valueOf(int i10) {
        return forNumber(i10);
    }
}
