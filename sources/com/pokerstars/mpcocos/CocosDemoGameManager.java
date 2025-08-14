package com.pokerstars.mpcocos;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Set;
import org.cocos2dx.lib.ResizeLayout;

public class CocosDemoGameManager {
    static Handler handler = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */
    public static Set<Listener> listeners = new HashSet();

    public interface Listener {
        void onCloseGame(long j10);
    }

    private static void _onCloseGame(final long j10) {
        handler.post(new Runnable() {
            public void run() {
                for (Listener onCloseGame : CocosDemoGameManager.listeners) {
                    onCloseGame.onCloseGame(j10);
                }
            }
        });
    }

    public static void addListener(Listener listener) {
        listeners.add(listener);
    }

    public static void attachGame(long j10, ResizeLayout resizeLayout) {
        CocosDirector.attachGame(j10, resizeLayout);
    }

    public static void closeGame(long j10) {
        CocosDirector.closeGame(j10, new a(j10));
    }

    /* access modifiers changed from: private */
    public static native void closeGameNative(long j10);

    public static native long createGame();

    public static void detachGame(long j10, ResizeLayout resizeLayout) {
        CocosDirector.detachGame(j10, resizeLayout);
    }

    public static void removeListener(Listener listener) {
        listeners.remove(listener);
    }
}
