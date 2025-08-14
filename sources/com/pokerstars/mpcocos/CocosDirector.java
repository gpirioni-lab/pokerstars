package com.pokerstars.mpcocos;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.opengl.GLException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.cocos2dx.lib.Cocos2dxEditBoxHelper;
import org.cocos2dx.lib.Cocos2dxGLSurfaceView;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.lib.Cocos2dxRenderer;
import org.cocos2dx.lib.GLViewInterface;
import org.cocos2dx.lib.ResizeLayout;

public class CocosDirector {
    private static Cocos2dxHelper.Cocos2dxHelperListener cocos2dxHelperListener;
    private static final Map<Long, CocosViewOnDrawListener> cocosViewOnDrawListeners = new HashMap();
    private static final Map<Long, CocosView> cocosViews = new HashMap();
    private static Handler handler = null;

    public interface CocosScreenShotListener {
        void onGameScreenShotError();

        void onGameScreenShotReady(@NonNull Bitmap bitmap);
    }

    private static class CocosView extends Cocos2dxGLSurfaceView {
        Cocos2dxEditBoxHelper editBoxHelper;

        public CocosView(Context context) {
            super(new MutableContextWrapper(context));
        }

        public void setContext(Context context) {
            ((MutableContextWrapper) getContext()).setBaseContext(context);
        }
    }

    private static class CocosViewOnDrawListener implements ViewTreeObserver.OnDrawListener {
        boolean attached = false;
        long gameId;
        private final Point globalOffset = new Point();
        private final Rect rect = new Rect();
        ResizeLayout viewGroup;

        public CocosViewOnDrawListener(long j10, ResizeLayout resizeLayout) {
            this.gameId = j10;
            this.viewGroup = resizeLayout;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$attachOnScreen$0() {
            if (this.gameId != 0 && !this.attached && isOnScreen()) {
                Log.d("CocosDirector", "attachOnScreen: " + this.gameId + " (" + this.globalOffset.x + "," + this.globalOffset.y + ")");
                this.attached = true;
                CocosDirector.attachCocosView(this.gameId, this.viewGroup);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$detachOffScreen$1() {
            if (this.gameId != 0 && this.attached && !isOnScreen()) {
                Log.d("CocosDirector", "detachOffScreen: " + this.gameId + " (" + this.globalOffset.x + "," + this.globalOffset.y + ")");
                this.attached = false;
                CocosDirector.detachCocosView(this.gameId);
            }
        }

        /* access modifiers changed from: package-private */
        public void attachOnScreen() {
            ResizeLayout resizeLayout = this.viewGroup;
            if (resizeLayout != null) {
                resizeLayout.post(new i(this));
            }
        }

        public void clear() {
            this.viewGroup = null;
            this.gameId = 0;
        }

        /* access modifiers changed from: package-private */
        public void detachOffScreen() {
            ResizeLayout resizeLayout = this.viewGroup;
            if (resizeLayout != null) {
                resizeLayout.post(new j(this));
            }
        }

        /* access modifiers changed from: package-private */
        public boolean isOnScreen() {
            ResizeLayout resizeLayout = this.viewGroup;
            if (resizeLayout == null || !resizeLayout.getGlobalVisibleRect(this.rect, this.globalOffset) || this.rect.width() <= 0 || this.rect.height() <= 0) {
                return false;
            }
            return true;
        }

        public void onDraw() {
            if (this.gameId != 0) {
                boolean isOnScreen = isOnScreen();
                if (isOnScreen && !this.attached) {
                    attachOnScreen();
                } else if (!isOnScreen && this.attached) {
                    detachOffScreen();
                }
            }
        }
    }

    public static void attachCocosView(final long j10, ResizeLayout resizeLayout) {
        Log.d("CocosDirector", "attach game: " + j10);
        Map<Long, CocosView> map = cocosViews;
        final CocosView cocosView = map.get(Long.valueOf(j10));
        if (cocosView == null) {
            cocosView = new CocosView(resizeLayout.getContext());
            cocosView.setPreserveEGLContextOnPause(true);
            cocosView.setCocos2dxRenderer(new Cocos2dxRenderer(j10) {
                public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
                    Thread.currentThread().setPriority(1);
                    super.onSurfaceCreated(gl10, eGLConfig);
                    Log.d("CocosDirector", "CocosDirector resumeGame game: " + j10);
                    CocosDirector.resumeGame(j10);
                }
            });
            cocosView.post(new e(cocosView));
            map.put(Long.valueOf(j10), cocosView);
        } else {
            cocosView.setContext(resizeLayout.getContext());
            cocosView.queueEvent(new f(j10));
        }
        cocosView.editBoxHelper = new Cocos2dxEditBoxHelper(j10, resizeLayout, new GLViewInterface() {
            public Cocos2dxGLSurfaceView getGLSurfaceView() {
                return CocosView.this;
            }

            public void runOnGLThread(Runnable runnable) {
                CocosView.this.queueEvent(runnable);
            }
        });
        resizeLayout.addView(cocosView, new ViewGroup.LayoutParams(-1, -1));
        cocosView.onResume();
    }

    public static void attachGame(long j10, ResizeLayout resizeLayout) {
        if (Build.VERSION.SDK_INT >= 33) {
            Map<Long, CocosViewOnDrawListener> map = cocosViewOnDrawListeners;
            if (map.get(Long.valueOf(j10)) != null) {
                detachGame(j10, resizeLayout);
            }
            ViewTreeObserver viewTreeObserver = resizeLayout.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                Log.d("CocosDirector", "add observer: " + j10);
                CocosViewOnDrawListener cocosViewOnDrawListener = new CocosViewOnDrawListener(j10, resizeLayout);
                map.put(Long.valueOf(j10), cocosViewOnDrawListener);
                viewTreeObserver.addOnDrawListener(cocosViewOnDrawListener);
                resizeLayout.postInvalidate();
                return;
            }
            return;
        }
        attachCocosView(j10, resizeLayout);
    }

    public static void closeGame(long j10, Runnable runnable) {
        b bVar = new b(j10, runnable);
        CocosView cocosView = cocosViews.get(Long.valueOf(j10));
        if (cocosView == null || !cocosView.isAttachedToWindow()) {
            bVar.run();
        } else {
            cocosView.queueEvent(bVar);
        }
    }

    public static boolean cocosProcessingTouches(long j10) {
        boolean nativeCocosProcessingTouches;
        synchronized (Cocos2dxRenderer.class) {
            nativeCocosProcessingTouches = nativeCocosProcessingTouches(j10);
        }
        return nativeCocosProcessingTouches;
    }

    @Nullable
    private static Bitmap createBitmapFromGLSurface(int i10, int i11, GL10 gl10) {
        if (i10 > 0 && i11 > 0) {
            int i12 = i10 * i11;
            try {
                int[] iArr = new int[i12];
                int[] iArr2 = new int[i12];
                IntBuffer wrap = IntBuffer.wrap(iArr2);
                wrap.position(0);
                gl10.glReadPixels(0, 0, i10, i11, 6408, 5121, wrap);
                for (int i13 = 0; i13 < i11; i13++) {
                    int i14 = i13 * i10;
                    int i15 = ((i11 - i13) - 1) * i10;
                    for (int i16 = 0; i16 < i10; i16++) {
                        int i17 = iArr2[i14 + i16];
                        iArr[i15 + i16] = (i17 & -16711936) | ((i17 << 16) & 16711680) | ((i17 >> 16) & 255);
                    }
                }
                return Bitmap.createBitmap(iArr, i10, i11, Bitmap.Config.ARGB_8888);
            } catch (GLException unused) {
                Log.e("CocosDirector", "createBitmapFromGLSurface: GLException");
            } catch (OutOfMemoryError unused2) {
                Log.e("CocosDirector", "createBitmapFromGLSurface: OutOfMemoryError");
                return null;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static void detachCocosView(long j10) {
        Map<Long, CocosView> map = cocosViews;
        CocosView cocosView = map.get(Long.valueOf(j10));
        if (cocosView != null) {
            if (cocosView.getParent() != null) {
                ((ViewGroup) cocosView.getParent()).removeView(cocosView);
            }
            Cocos2dxEditBoxHelper cocos2dxEditBoxHelper = cocosView.editBoxHelper;
            if (cocos2dxEditBoxHelper != null) {
                cocos2dxEditBoxHelper.destroy();
                cocosView.editBoxHelper = null;
            }
            if (isGameClosed(j10)) {
                map.remove(Long.valueOf(j10));
            } else {
                pauseGame(j10);
            }
            cocosView.onPause();
            cocosView.setContext(cocosView.getContext().getApplicationContext());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x001c, code lost:
        r0 = cocosViewOnDrawListeners;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void detachGame(long r5, org.cocos2dx.lib.ResizeLayout r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "detach game: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "CocosDirector"
            android.util.Log.d(r1, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r0 < r2) goto L_0x0055
            java.util.Map<java.lang.Long, com.pokerstars.mpcocos.CocosDirector$CocosViewOnDrawListener> r0 = cocosViewOnDrawListeners
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            java.lang.Object r2 = r0.get(r2)
            com.pokerstars.mpcocos.CocosDirector$CocosViewOnDrawListener r2 = (com.pokerstars.mpcocos.CocosDirector.CocosViewOnDrawListener) r2
            if (r2 == 0) goto L_0x0055
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "remove observer: "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r1, r3)
            r2.clear()
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            r0.remove(r1)
            android.view.ViewTreeObserver r7 = r7.getViewTreeObserver()
            boolean r0 = r7.isAlive()
            if (r0 == 0) goto L_0x0055
            r7.removeOnDrawListener(r2)
        L_0x0055:
            detachCocosView(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpcocos.CocosDirector.detachGame(long, org.cocos2dx.lib.ResizeLayout):void");
    }

    public static void getGameScreenShot(long j10, @NonNull CocosScreenShotListener cocosScreenShotListener) {
        CocosView cocosView = cocosViews.get(Long.valueOf(j10));
        if (cocosView == null) {
            Handler handler2 = getHandler();
            Objects.requireNonNull(cocosScreenShotListener);
            handler2.post(new c(cocosScreenShotListener));
            return;
        }
        cocosView.queueEvent(new d(cocosView, cocosScreenShotListener));
    }

    private static Handler getHandler() {
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        return handler;
    }

    public static void init(Context context) {
        if (cocos2dxHelperListener == null) {
            cocos2dxHelperListener = new Cocos2dxHelper.Cocos2dxHelperListener() {
                public void runOnGLThread(Runnable runnable) {
                }

                public void showDialog(String str, String str2) {
                }
            };
            nativeInit();
            Cocos2dxHelper.init(context.getApplicationContext(), cocos2dxHelperListener);
        }
    }

    private static native boolean isGameClosed(long j10);

    private static native boolean isGameStarted(long j10);

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$attachCocosView$0(long j10) {
        if (isGameStarted(j10) && !isGameClosed(j10)) {
            Log.d("CocosDirector", "CocosDirector found game resumeGame game: " + j10);
            resumeGame(j10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$closeGame$1(long j10, Runnable runnable) {
        synchronized (Cocos2dxRenderer.class) {
            Log.d("CocosDirector", "CocosDirector run closeRunable game: " + j10);
            runnable.run();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$getGameScreenShot$2(Bitmap bitmap, CocosScreenShotListener cocosScreenShotListener) {
        if (bitmap == null) {
            cocosScreenShotListener.onGameScreenShotError();
        } else {
            cocosScreenShotListener.onGameScreenShotReady(bitmap);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$setOrientation$4(long j10, boolean z10, CocosView cocosView, Runnable runnable) {
        if (isGameStarted(j10) && !isGameClosed(j10)) {
            synchronized (Cocos2dxRenderer.class) {
                Log.d("CocosDirector", "CocosDirector set orientation game: " + j10);
                nativeSetOrientation(j10, z10);
            }
            Log.d("CocosDirector", "CocosDirector set orientation PostAction game: " + j10);
            cocosView.post(runnable);
        }
    }

    private static native boolean nativeCocosProcessingTouches(long j10);

    private static native void nativeInit();

    private static native void nativePauseGame(long j10);

    private static native void nativeResumeGame(long j10);

    private static native void nativeSetOrientation(long j10, boolean z10);

    private static void pauseGame(long j10) {
        synchronized (Cocos2dxRenderer.class) {
            nativePauseGame(j10);
        }
    }

    /* access modifiers changed from: private */
    public static void resumeGame(long j10) {
        synchronized (Cocos2dxRenderer.class) {
            nativeResumeGame(j10);
        }
    }

    public static void setOrientation(long j10, boolean z10, Runnable runnable) {
        CocosView cocosView = cocosViews.get(Long.valueOf(j10));
        if (cocosView != null) {
            cocosView.queueEvent(new h(j10, z10, cocosView, runnable));
        }
    }
}
