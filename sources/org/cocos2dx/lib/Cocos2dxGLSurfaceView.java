package org.cocos2dx.lib;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

public class Cocos2dxGLSurfaceView extends GLSurfaceView {
    private static final int HANDLER_CLOSE_IME_KEYBOARD = 3;
    private static final int HANDLER_OPEN_IME_KEYBOARD = 2;
    /* access modifiers changed from: private */
    public static final String TAG = Cocos2dxGLSurfaceView.class.getSimpleName();
    /* access modifiers changed from: private */
    public static final Vector<EGLContext> contextCache = new Vector<>();
    private static Set<Cocos2dxGLSurfaceView> sActiveCocos2dxGLSurfaceViews = new HashSet();
    /* access modifiers changed from: private */
    public static EGLContext sharedContext;
    /* access modifiers changed from: private */
    public Cocos2dxEditBox mCocos2dxEditText;
    /* access modifiers changed from: private */
    public Cocos2dxRenderer mCocos2dxRenderer;
    /* access modifiers changed from: private */
    public Cocos2dxTextInputWraper mCocos2dxTextInputWraper;
    private Handler mHandler;
    private boolean mHideKeyboardOnActionUp = false;
    private boolean mSoftKeyboardShown = false;

    private static class ContextFactory implements GLSurfaceView.EGLContextFactory {
        private static final int EGL_CONTEXT_CLIENT_VERSION = 12440;

        private ContextFactory() {
        }

        static boolean isValidEGLContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                return false;
            }
            egl10.eglQueryContext(eGLDisplay, eGLContext, EGL_CONTEXT_CLIENT_VERSION, new int[1]);
            int eglGetError = egl10.eglGetError();
            Log.d(Cocos2dxGLSurfaceView.TAG, String.format("Is valid EGL context: 0x%x", new Object[]{Integer.valueOf(eglGetError)}));
            if (eglGetError == 12288) {
                return true;
            }
            return false;
        }

        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {EGL_CONTEXT_CLIENT_VERSION, 2, 12344};
            int i10 = 0;
            while (!isValidEGLContext(egl10, eGLDisplay, Cocos2dxGLSurfaceView.sharedContext)) {
                EGLContext f10 = Cocos2dxGLSurfaceView.sharedContext;
                String d10 = Cocos2dxGLSurfaceView.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Creating Shared GL context. Attempt: ");
                i10++;
                sb2.append(i10);
                Log.d(d10, sb2.toString());
                if (i10 > 3) {
                    Log.d(Cocos2dxGLSurfaceView.TAG, "Unable to create GL context. Nothing to do but crash.");
                    return null;
                }
                Cocos2dxGLSurfaceView.checkEglError("Before eglCreateContext", egl10);
                Cocos2dxGLSurfaceView.sharedContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
                Cocos2dxGLSurfaceView.checkEglError("After eglCreateContext", egl10);
                if (!(f10 == null || f10 == EGL10.EGL_NO_CONTEXT)) {
                    Iterator it = Cocos2dxGLSurfaceView.contextCache.iterator();
                    while (it.hasNext()) {
                        egl10.eglDestroyContext(eGLDisplay, (EGLContext) it.next());
                    }
                    Cocos2dxGLSurfaceView.contextCache.clear();
                    egl10.eglDestroyContext(eGLDisplay, f10);
                }
            }
            for (int i11 = 0; i11 < Cocos2dxGLSurfaceView.contextCache.size(); i11++) {
                if (isValidEGLContext(egl10, eGLDisplay, (EGLContext) Cocos2dxGLSurfaceView.contextCache.elementAt(i11))) {
                    return (EGLContext) Cocos2dxGLSurfaceView.contextCache.remove(i11);
                }
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, Cocos2dxGLSurfaceView.sharedContext, iArr);
        }

        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            Cocos2dxGLSurfaceView.contextCache.add(eGLContext);
        }
    }

    public Cocos2dxGLSurfaceView(Context context) {
        super(context);
        initView();
    }

    /* access modifiers changed from: private */
    public static void checkEglError(String str, EGL10 egl10) {
        while (true) {
            int eglGetError = egl10.eglGetError();
            if (eglGetError != 12288) {
                Log.e(TAG, String.format("%s: EGL error: 0x%x", new Object[]{str, Integer.valueOf(eglGetError)}));
            } else {
                return;
            }
        }
    }

    public static void closeIMEKeyboard() {
        for (Cocos2dxGLSurfaceView cocos2dxGLSurfaceView : sActiveCocos2dxGLSurfaceViews) {
            Message message = new Message();
            message.what = 3;
            cocos2dxGLSurfaceView.mHandler.sendMessage(message);
        }
    }

    private static void dumpMotionEvent(MotionEvent motionEvent) {
        StringBuilder sb2 = new StringBuilder();
        int action = motionEvent.getAction();
        int i10 = action & 255;
        sb2.append("event ACTION_");
        sb2.append(new String[]{"DOWN", "UP", "MOVE", "CANCEL", "OUTSIDE", "POINTER_DOWN", "POINTER_UP", "7?", "8?", "9?"}[i10]);
        if (i10 == 5 || i10 == 6) {
            sb2.append("(pid ");
            sb2.append(action >> 8);
            sb2.append(")");
        }
        sb2.append("[");
        int i11 = 0;
        while (i11 < motionEvent.getPointerCount()) {
            sb2.append(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
            sb2.append(i11);
            sb2.append("(pid ");
            sb2.append(motionEvent.getPointerId(i11));
            sb2.append(")=");
            sb2.append((int) motionEvent.getX(i11));
            sb2.append(",");
            sb2.append((int) motionEvent.getY(i11));
            i11++;
            if (i11 < motionEvent.getPointerCount()) {
                sb2.append(";");
            }
        }
        sb2.append("]");
        Log.d(TAG, sb2.toString());
    }

    private String getContentText() {
        return this.mCocos2dxRenderer.getContentText();
    }

    public static void openIMEKeyboard() {
        for (Cocos2dxGLSurfaceView next : sActiveCocos2dxGLSurfaceViews) {
            Message message = new Message();
            message.what = 2;
            message.obj = next.getContentText();
            next.mHandler.sendMessage(message);
        }
    }

    public static void queueAccelerometer(float f10, float f11, float f12, long j10) {
        for (Cocos2dxGLSurfaceView next : sActiveCocos2dxGLSurfaceViews) {
            final float f13 = f10;
            final float f14 = f11;
            final float f15 = f12;
            final long j11 = j10;
            next.queueEvent(new Runnable() {
                public void run() {
                    Cocos2dxAccelerometer.onSensorChanged(Cocos2dxGLSurfaceView.this.mCocos2dxRenderer.viewId, f13, f14, f15, j11);
                }
            });
        }
    }

    private void setActive(boolean z10) {
        if (z10) {
            sActiveCocos2dxGLSurfaceViews.add(this);
            this.mCocos2dxTextInputWraper = new Cocos2dxTextInputWraper(this);
            return;
        }
        sActiveCocos2dxGLSurfaceViews.remove(this);
        this.mCocos2dxTextInputWraper = null;
    }

    public void deleteBackward() {
        queueEvent(new Runnable() {
            public void run() {
                Cocos2dxGLSurfaceView.this.mCocos2dxRenderer.handleDeleteBackward();
            }
        });
    }

    public Cocos2dxEditBox getCocos2dxEditText() {
        return this.mCocos2dxEditText;
    }

    public String getCocosTree() {
        Cocos2dxRenderer cocos2dxRenderer = this.mCocos2dxRenderer;
        if (cocos2dxRenderer != null) {
            return cocos2dxRenderer.getCocosTree();
        }
        return null;
    }

    public String getRftContent() {
        Cocos2dxRenderer cocos2dxRenderer = this.mCocos2dxRenderer;
        if (cocos2dxRenderer != null) {
            return cocos2dxRenderer.getRftContent();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void initView() {
        setEGLContextClientVersion(2);
        setFocusableInTouchMode(true);
        setEGLContextFactory(new ContextFactory());
        this.mCocos2dxTextInputWraper = new Cocos2dxTextInputWraper(this);
        this.mHandler = new Handler() {
            public void handleMessage(Message message) {
                int i10 = message.what;
                if (i10 != 2) {
                    if (i10 == 3 && Cocos2dxGLSurfaceView.this.mCocos2dxEditText != null) {
                        Cocos2dxGLSurfaceView.this.mCocos2dxEditText.removeTextChangedListener(Cocos2dxGLSurfaceView.this.mCocos2dxTextInputWraper);
                        ((InputMethodManager) Cocos2dxGLSurfaceView.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(Cocos2dxGLSurfaceView.this.mCocos2dxEditText.getWindowToken(), 0);
                        Cocos2dxGLSurfaceView.this.requestFocus();
                        Log.d("GLSurfaceView", "HideSoftInput");
                    }
                } else if (Cocos2dxGLSurfaceView.this.mCocos2dxEditText != null && Cocos2dxGLSurfaceView.this.mCocos2dxEditText.requestFocus()) {
                    Cocos2dxGLSurfaceView.this.mCocos2dxEditText.removeTextChangedListener(Cocos2dxGLSurfaceView.this.mCocos2dxTextInputWraper);
                    Cocos2dxGLSurfaceView.this.mCocos2dxEditText.setText("");
                    String str = (String) message.obj;
                    Cocos2dxGLSurfaceView.this.mCocos2dxEditText.append(str);
                    Cocos2dxGLSurfaceView.this.mCocos2dxTextInputWraper.setOriginText(str);
                    Cocos2dxGLSurfaceView.this.mCocos2dxEditText.addTextChangedListener(Cocos2dxGLSurfaceView.this.mCocos2dxTextInputWraper);
                    ((InputMethodManager) Cocos2dxGLSurfaceView.this.getContext().getSystemService("input_method")).showSoftInput(Cocos2dxGLSurfaceView.this.mCocos2dxEditText, 0);
                    Log.d("GLSurfaceView", "showSoftInput");
                }
            }
        };
    }

    public void insertText(final String str) {
        queueEvent(new Runnable() {
            public void run() {
                Cocos2dxGLSurfaceView.this.mCocos2dxRenderer.handleInsertText(str);
            }
        });
    }

    public boolean isSoftKeyboardShown() {
        return this.mSoftKeyboardShown;
    }

    public boolean onKeyDown(final int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            return false;
        }
        if (!(i10 == 66 || i10 == 82 || i10 == 85)) {
            switch (i10) {
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    break;
                default:
                    return super.onKeyDown(i10, keyEvent);
            }
        }
        queueEvent(new Runnable() {
            public void run() {
                Cocos2dxGLSurfaceView.this.mCocos2dxRenderer.handleKeyDown(i10);
            }
        });
        return true;
    }

    public boolean onKeyUp(final int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            return false;
        }
        if (!(i10 == 66 || i10 == 82 || i10 == 85)) {
            switch (i10) {
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    break;
                default:
                    return super.onKeyUp(i10, keyEvent);
            }
        }
        queueEvent(new Runnable() {
            public void run() {
                Cocos2dxGLSurfaceView.this.mCocos2dxRenderer.handleKeyUp(i10);
            }
        });
        return true;
    }

    public void onPause() {
        setActive(false);
        this.mCocos2dxRenderer.handleOnPause();
        setRenderMode(0);
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        setRenderMode(1);
        this.mCocos2dxRenderer.handleOnResume();
        setActive(true);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (!isInEditMode()) {
            this.mCocos2dxRenderer.setScreenWidthAndHeight(i10, i11);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005c, code lost:
        if (r7.mHideKeyboardOnActionUp != false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008e, code lost:
        if (r7.mHideKeyboardOnActionUp != false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b0, code lost:
        if (r7.mHideKeyboardOnActionUp != false) goto L_0x00b2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r8.getPointerCount()
            int[] r1 = new int[r0]
            float[] r2 = new float[r0]
            float[] r3 = new float[r0]
            r4 = 0
            r5 = 0
        L_0x000c:
            if (r5 >= r0) goto L_0x0023
            int r6 = r8.getPointerId(r5)
            r1[r5] = r6
            float r6 = r8.getX(r5)
            r2[r5] = r6
            float r6 = r8.getY(r5)
            r3[r5] = r6
            int r5 = r5 + 1
            goto L_0x000c
        L_0x0023:
            int r0 = r8.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r5 = 1
            if (r0 == 0) goto L_0x00b4
            if (r0 == r5) goto L_0x009a
            r6 = 2
            if (r0 == r6) goto L_0x0091
            r6 = 3
            if (r0 == r6) goto L_0x0080
            r1 = 5
            if (r0 == r1) goto L_0x005f
            r1 = 6
            if (r0 == r1) goto L_0x003c
            goto L_0x00ca
        L_0x003c:
            int r0 = r8.getAction()
            int r0 = r0 >> 8
            int r1 = r8.getPointerId(r0)
            float r2 = r8.getX(r0)
            float r8 = r8.getY(r0)
            org.cocos2dx.lib.Cocos2dxGLSurfaceView$6 r0 = new org.cocos2dx.lib.Cocos2dxGLSurfaceView$6
            r0.<init>(r1, r2, r8)
            r7.queueEvent(r0)
            boolean r8 = r7.mSoftKeyboardShown
            if (r8 == 0) goto L_0x00ca
            boolean r8 = r7.mHideKeyboardOnActionUp
            if (r8 == 0) goto L_0x00ca
            goto L_0x00b2
        L_0x005f:
            int r0 = r8.getAction()
            int r0 = r0 >> 8
            int r1 = r8.getPointerId(r0)
            float r2 = r8.getX(r0)
            float r8 = r8.getY(r0)
            org.cocos2dx.lib.Cocos2dxGLSurfaceView$3 r0 = new org.cocos2dx.lib.Cocos2dxGLSurfaceView$3
            r0.<init>(r1, r2, r8)
            r7.queueEvent(r0)
            boolean r8 = r7.mSoftKeyboardShown
            if (r8 == 0) goto L_0x00ca
            r7.mHideKeyboardOnActionUp = r5
            goto L_0x00ca
        L_0x0080:
            org.cocos2dx.lib.Cocos2dxGLSurfaceView$8 r8 = new org.cocos2dx.lib.Cocos2dxGLSurfaceView$8
            r8.<init>(r1, r2, r3)
            r7.queueEvent(r8)
            boolean r8 = r7.mSoftKeyboardShown
            if (r8 == 0) goto L_0x00ca
            boolean r8 = r7.mHideKeyboardOnActionUp
            if (r8 == 0) goto L_0x00ca
            goto L_0x00b2
        L_0x0091:
            org.cocos2dx.lib.Cocos2dxGLSurfaceView$5 r8 = new org.cocos2dx.lib.Cocos2dxGLSurfaceView$5
            r8.<init>(r1, r2, r3)
            r7.queueEvent(r8)
            goto L_0x00ca
        L_0x009a:
            int r8 = r8.getPointerId(r4)
            r0 = r2[r4]
            r1 = r3[r4]
            org.cocos2dx.lib.Cocos2dxGLSurfaceView$7 r2 = new org.cocos2dx.lib.Cocos2dxGLSurfaceView$7
            r2.<init>(r8, r0, r1)
            r7.queueEvent(r2)
            boolean r8 = r7.mSoftKeyboardShown
            if (r8 == 0) goto L_0x00ca
            boolean r8 = r7.mHideKeyboardOnActionUp
            if (r8 == 0) goto L_0x00ca
        L_0x00b2:
            r8 = 1
            goto L_0x00cb
        L_0x00b4:
            int r8 = r8.getPointerId(r4)
            r0 = r2[r4]
            r1 = r3[r4]
            org.cocos2dx.lib.Cocos2dxGLSurfaceView$4 r2 = new org.cocos2dx.lib.Cocos2dxGLSurfaceView$4
            r2.<init>(r8, r0, r1)
            r7.queueEvent(r2)
            boolean r8 = r7.mSoftKeyboardShown
            if (r8 == 0) goto L_0x00ca
            r7.mHideKeyboardOnActionUp = r5
        L_0x00ca:
            r8 = 0
        L_0x00cb:
            if (r8 == 0) goto L_0x00f5
            android.content.Context r8 = r7.getContext()
            java.lang.String r0 = "input_method"
            java.lang.Object r8 = r8.getSystemService(r0)
            android.view.inputmethod.InputMethodManager r8 = (android.view.inputmethod.InputMethodManager) r8
            android.app.Activity r0 = org.cocos2dx.lib.Cocos2dxHelper.getActivityForView(r7)
            android.os.IBinder r1 = r7.getWindowToken()
            if (r0 == 0) goto L_0x00ed
            android.view.View r0 = r0.getCurrentFocus()
            if (r0 == 0) goto L_0x00ed
            android.os.IBinder r1 = r0.getWindowToken()
        L_0x00ed:
            r8.hideSoftInputFromWindow(r1, r4)
            r7.requestFocus()
            r7.mSoftKeyboardShown = r4
        L_0x00f5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.cocos2dx.lib.Cocos2dxGLSurfaceView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCocos2dxEditText(Cocos2dxEditBox cocos2dxEditBox) {
        Cocos2dxTextInputWraper cocos2dxTextInputWraper;
        this.mCocos2dxEditText = cocos2dxEditBox;
        if (cocos2dxEditBox != null && (cocos2dxTextInputWraper = this.mCocos2dxTextInputWraper) != null) {
            cocos2dxEditBox.setOnEditorActionListener(cocos2dxTextInputWraper);
            requestFocus();
        }
    }

    public void setCocos2dxRenderer(Cocos2dxRenderer cocos2dxRenderer) {
        this.mCocos2dxRenderer = cocos2dxRenderer;
        setRenderer(cocos2dxRenderer);
    }

    public void setSoftKeyboardShown(boolean z10) {
        this.mSoftKeyboardShown = z10;
        if (z10) {
            this.mHideKeyboardOnActionUp = false;
        }
    }

    public Cocos2dxGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }
}
