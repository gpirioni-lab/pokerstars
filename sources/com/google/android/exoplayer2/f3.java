package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import com.google.android.exoplayer2.RendererCapabilities;

public final /* synthetic */ class f3 {
    public static void a(RendererCapabilities rendererCapabilities) {
    }

    public static void b(RendererCapabilities rendererCapabilities, RendererCapabilities.Listener listener) {
    }

    public static int c(int i10) {
        return d(i10, 0, 0);
    }

    public static int d(int i10, int i11, int i12) {
        return e(i10, i11, i12, 0, 128);
    }

    @SuppressLint({"WrongConstant"})
    public static int e(int i10, int i11, int i12, int i13, int i14) {
        return i10 | i11 | i12 | i13 | i14;
    }

    @SuppressLint({"WrongConstant"})
    public static int f(int i10) {
        return i10 & 24;
    }

    @SuppressLint({"WrongConstant"})
    public static int g(int i10) {
        return i10 & RendererCapabilities.MODE_SUPPORT_MASK;
    }

    @SuppressLint({"WrongConstant"})
    public static int h(int i10) {
        return i10 & 7;
    }

    @SuppressLint({"WrongConstant"})
    public static int i(int i10) {
        return i10 & 64;
    }

    @SuppressLint({"WrongConstant"})
    public static int j(int i10) {
        return i10 & 32;
    }
}
