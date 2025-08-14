package com.scottyab.rootbeer;

import cg.a;

public class RootBeerNative {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f32189a = true;

    static {
        try {
            System.loadLibrary("toolChecker");
        } catch (UnsatisfiedLinkError e10) {
            a.b(e10);
        }
    }

    public boolean a() {
        return f32189a;
    }

    public native int checkForRoot(Object[] objArr);

    public native int setLogDebugMessages(boolean z10);
}
