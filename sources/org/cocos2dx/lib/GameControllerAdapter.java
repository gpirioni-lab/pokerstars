package org.cocos2dx.lib;

import java.util.ArrayList;

public class GameControllerAdapter {
    private static ArrayList<Runnable> sRunnableFrameStartList;

    public static void addRunnableToFrameStartList(Runnable runnable) {
        if (sRunnableFrameStartList == null) {
            sRunnableFrameStartList = new ArrayList<>();
        }
        sRunnableFrameStartList.add(runnable);
    }

    /* access modifiers changed from: private */
    public static native void nativeControllerAxisEvent(String str, int i10, int i11, float f10, boolean z10);

    /* access modifiers changed from: private */
    public static native void nativeControllerButtonEvent(String str, int i10, int i11, boolean z10, float f10, boolean z11);

    /* access modifiers changed from: private */
    public static native void nativeControllerConnected(String str, int i10);

    /* access modifiers changed from: private */
    public static native void nativeControllerDisconnected(String str, int i10);

    public static void onAxisEvent(String str, int i10, int i11, float f10, boolean z10) {
        final String str2 = str;
        final int i12 = i10;
        final int i13 = i11;
        final float f11 = f10;
        final boolean z11 = z10;
        Cocos2dxHelper.runOnGLThread(new Runnable() {
            public void run() {
                GameControllerAdapter.nativeControllerAxisEvent(str2, i12, i13, f11, z11);
            }
        });
    }

    public static void onButtonEvent(String str, int i10, int i11, boolean z10, float f10, boolean z11) {
        final String str2 = str;
        final int i12 = i10;
        final int i13 = i11;
        final boolean z12 = z10;
        final float f11 = f10;
        final boolean z13 = z11;
        Cocos2dxHelper.runOnGLThread(new Runnable() {
            public void run() {
                GameControllerAdapter.nativeControllerButtonEvent(str2, i12, i13, z12, f11, z13);
            }
        });
    }

    public static void onConnected(final String str, final int i10) {
        Cocos2dxHelper.runOnGLThread(new Runnable() {
            public void run() {
                GameControllerAdapter.nativeControllerConnected(str, i10);
            }
        });
    }

    public static void onDisconnected(final String str, final int i10) {
        Cocos2dxHelper.runOnGLThread(new Runnable() {
            public void run() {
                GameControllerAdapter.nativeControllerDisconnected(str, i10);
            }
        });
    }

    public static void onDrawFrameStart() {
        ArrayList<Runnable> arrayList = sRunnableFrameStartList;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                sRunnableFrameStartList.get(i10).run();
            }
        }
    }

    public static void removeRunnableFromFrameStartList(Runnable runnable) {
        ArrayList<Runnable> arrayList = sRunnableFrameStartList;
        if (arrayList != null) {
            arrayList.remove(runnable);
        }
    }
}
