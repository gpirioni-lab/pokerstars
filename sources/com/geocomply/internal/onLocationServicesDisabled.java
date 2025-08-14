package com.geocomply.internal;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.Nullable;
import com.geocomply.client.getCode;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public abstract class onLocationServicesDisabled<Params, Progress, Result> {
    private static final int BuildConfig;
    private static final int CancelReason;
    private static int DependenciesNotFoundException = 0;
    private static int Error = 1;
    public static final Executor clear;
    public static char[] get;
    public static final String getCustomFields;
    public static char keySet;
    private static final int valueOf;
    private final AtomicBoolean ClientDeviceConfigListenerNotFoundException;
    private final AtomicBoolean CustomFields;
    private final Callable DisabledBluetoothException$56650c90;
    private boolean fromCode;
    private Handler getCode;
    private Enum getMessage$7c9bb72;
    private HandlerThread put;
    private final FutureTask<Result> remove;
    private final Executor values;

    static {
        put();
        boolean z10 = false;
        Object[] objArr = new Object[1];
        values(Color.rgb(0, 0, 0) + 16777227, "\u0004\u0010\u0000\u001c\t\u001b\u0017\u0006\f\u001b㙐", (byte) (Color.rgb(0, 0, 0) + 16777311), objArr);
        getCustomFields = ((String) objArr[0]).intern();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        BuildConfig = availableProcessors;
        int max = Math.max(2, Math.min(availableProcessors - 1, 4));
        valueOf = max;
        int i10 = (availableProcessors << 1) + 1;
        CancelReason = i10;
        clear = new ThreadPoolExecutor(max, i10, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(128), Executors.defaultThreadFactory());
        int i11 = Error + 109;
        DependenciesNotFoundException = i11 % 128;
        if (i11 % 2 != 0) {
            z10 = true;
        }
        if (z10) {
            throw null;
        }
    }

    public onLocationServicesDisabled() {
        Throwable cause;
        Class<onLocationServicesDisabled> cls = onLocationServicesDisabled.class;
        try {
            this.values = (Executor) ((Class) getCode.CancelReason(Color.blue(0) + 63, 9237 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (47355 - (Process.myPid() >> 22)))).getDeclaredConstructor(new Class[]{(Class) getCode.CancelReason(View.MeasureSpec.makeMeasureSpec(0, 0) + 57, 8886 - View.MeasureSpec.getMode(0), (char) TextUtils.getOffsetBefore("", 0))}).newInstance(new Object[]{null});
            this.fromCode = false;
            this.getMessage$7c9bb72 = (Enum) ((Class) getCode.CancelReason(66 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 9371, (char) View.resolveSizeAndState(0, 0, 0))).getField("getCode").get((Object) null);
            this.CustomFields = new AtomicBoolean();
            this.ClientDeviceConfigListenerNotFoundException = new AtomicBoolean();
            if (getCode()) {
                this.getCode = new Handler(Looper.getMainLooper());
            } else if (Looper.myLooper() != null) {
                this.getCode = new Handler(Looper.myLooper());
            } else {
                Object[] objArr = new Object[1];
                values((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 25, "\u0004\u0010\u0000\u001c\t\u001b\u0017\u0006\f\u001b\u0011\u0018\u0015\u0010\u0014\u000f\u001f\u0018\u0005\u0006\u0012\u0002\u001b\r㘗", (byte) (25 - View.resolveSize(0, 0)), objArr);
                HandlerThread handlerThread = new HandlerThread(((String) objArr[0]).intern());
                this.put = handlerThread;
                handlerThread.start();
                this.getCode = new Handler(this.put.getLooper());
                this.fromCode = true;
            }
            try {
                Callable callable = (Callable) ((Class) getCode.CancelReason(Color.rgb(0, 0, 0) + 16777273, 8885 - TextUtils.indexOf("", '0', 0), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1))).getDeclaredConstructor(new Class[]{cls}).newInstance(new Object[]{this});
                this.DisabledBluetoothException$56650c90 = callable;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = callable;
                    objArr2[0] = this;
                    this.remove = (FutureTask) ((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0', 0) + 58, 8943 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))))).getDeclaredConstructor(new Class[]{cls, Callable.class}).newInstance(objArr2);
                } catch (Throwable th2) {
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            } finally {
                cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
            }
        } finally {
            Throwable cause2 = th.getCause();
            if (cause2 != null) {
                throw cause2;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r7.getCode != null) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0034, code lost:
        if (r7.getCode != null) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void CancelReason(Result r8) {
        /*
            r7 = this;
            int r0 = Error
            int r0 = r0 + 65
            int r1 = r0 % 128
            DependenciesNotFoundException = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            java.lang.String r4 = ""
            if (r0 == 0) goto L_0x0026
            android.text.TextUtils.getTrimmedLength(r4)
            android.view.KeyEvent.getDeadChar(r2, r2)
            android.view.ViewConfiguration.getDoubleTapTimeout()
            android.view.ViewConfiguration.getEdgeSlop()
            android.os.Handler r0 = r7.getCode
            if (r0 == 0) goto L_0x0081
            goto L_0x0036
        L_0x0026:
            android.text.TextUtils.getTrimmedLength(r4)
            android.view.KeyEvent.getDeadChar(r3, r3)
            android.view.ViewConfiguration.getDoubleTapTimeout()
            android.view.ViewConfiguration.getEdgeSlop()
            android.os.Handler r0 = r7.getCode
            if (r0 == 0) goto L_0x0081
        L_0x0036:
            android.os.Handler r0 = r7.getCode
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch:{ all -> 0x0078 }
            r5[r2] = r8     // Catch:{ all -> 0x0078 }
            r5[r3] = r7     // Catch:{ all -> 0x0078 }
            int r8 = android.text.TextUtils.getOffsetBefore(r4, r3)     // Catch:{ all -> 0x0078 }
            int r8 = 57 - r8
            r6 = 48
            int r6 = android.text.TextUtils.lastIndexOf(r4, r6)     // Catch:{ all -> 0x0078 }
            int r6 = 8999 - r6
            int r4 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x0078 }
            char r4 = (char) r4     // Catch:{ all -> 0x0078 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r6, r4)     // Catch:{ all -> 0x0078 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0078 }
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch:{ all -> 0x0078 }
            java.lang.Class<com.geocomply.internal.onLocationServicesDisabled> r6 = com.geocomply.internal.onLocationServicesDisabled.class
            r4[r3] = r6     // Catch:{ all -> 0x0078 }
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            r4[r2] = r3     // Catch:{ all -> 0x0078 }
            java.lang.reflect.Constructor r8 = r8.getDeclaredConstructor(r4)     // Catch:{ all -> 0x0078 }
            java.lang.Object r8 = r8.newInstance(r5)     // Catch:{ all -> 0x0078 }
            java.lang.Runnable r8 = (java.lang.Runnable) r8     // Catch:{ all -> 0x0078 }
            r0.post(r8)
            int r8 = Error
            int r8 = r8 + 65
            int r0 = r8 % 128
            DependenciesNotFoundException = r0
            int r8 = r8 % r1
            goto L_0x0081
        L_0x0078:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()
            if (r0 == 0) goto L_0x0080
            throw r0
        L_0x0080:
            throw r8
        L_0x0081:
            r8 = 0
            float r0 = android.graphics.PointF.length(r8, r8)
            java.lang.String r1 = "valueOf"
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            int r8 = 66 - r8
            r2 = 0
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r2)
            int r0 = 9371 - r0
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> 16
            char r2 = (char) r2
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r0, r2)
            java.lang.Class r8 = (java.lang.Class) r8
            java.lang.reflect.Field r8 = r8.getField(r1)
            r0 = 0
            java.lang.Object r8 = r8.get(r0)
            java.lang.Enum r8 = (java.lang.Enum) r8
            r7.getMessage$7c9bb72 = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onLocationServicesDisabled.CancelReason(java.lang.Object):void");
    }

    public static /* synthetic */ AtomicBoolean getCode(onLocationServicesDisabled onlocationservicesdisabled) {
        int i10 = Error;
        int i11 = i10 + 67;
        DependenciesNotFoundException = i11 % 128;
        int i12 = i11 % 2;
        AtomicBoolean atomicBoolean = onlocationservicesdisabled.CustomFields;
        int i13 = i10 + 31;
        DependenciesNotFoundException = i13 % 128;
        int i14 = i13 % 2;
        return atomicBoolean;
    }

    static void put() {
        keySet = 6;
        get = new char[]{13800, 13813, 13806, 13795, 13787, 13811, 13816, 13803, 13728, 13802, 13785, 13774, 13809, 13818, 13822, 13819, 13805, 13794, 13817, 13747, 13810, 13812, 13778, 13815, 13801, 13823, 13821, 13754, 13808, 13748, 13814, 13746, 13807, 13769, 13789, 13804};
    }

    public static /* synthetic */ AtomicBoolean values(onLocationServicesDisabled onlocationservicesdisabled) {
        int i10 = DependenciesNotFoundException + 107;
        int i11 = i10 % 128;
        Error = i11;
        int i12 = i10 % 2;
        AtomicBoolean atomicBoolean = onlocationservicesdisabled.ClientDeviceConfigListenerNotFoundException;
        int i13 = i11 + 79;
        DependenciesNotFoundException = i13 % 128;
        if (i13 % 2 == 0) {
            return atomicBoolean;
        }
        int i14 = 89 / 0;
        return atomicBoolean;
    }

    public void BuildConfig() {
        int i10 = Error + 13;
        DependenciesNotFoundException = i10 % 128;
        if (!(i10 % 2 == 0)) {
            throw null;
        }
    }

    public void BuildConfig(Result result) {
        int i10 = DependenciesNotFoundException + 49;
        Error = i10 % 128;
        if ((i10 % 2 == 0 ? 11 : '=') != '=') {
            TypedValue.complexToFraction(1, 2.0f, 0.0f);
            Process.myTid();
            KeyEvent.keyCodeFromString("");
            TypedValue.complexToFraction(1, 1.0f, 2.0f);
        } else {
            TypedValue.complexToFraction(0, 0.0f, 0.0f);
            Process.myTid();
            KeyEvent.keyCodeFromString("");
            TypedValue.complexToFraction(0, 0.0f, 0.0f);
        }
        int i11 = Error + 27;
        DependenciesNotFoundException = i11 % 128;
        if ((i11 % 2 != 0 ? '-' : '$') != '$') {
            int i12 = 6 / 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        char c10;
        boolean z10;
        int i10 = DependenciesNotFoundException + 113;
        Error = i10 % 128;
        int i11 = i10 % 2;
        super.finalize();
        if (this.fromCode) {
            c10 = 4;
        } else {
            c10 = '`';
        }
        if (c10 == 4) {
            try {
                if (((Boolean) ((Class) getCode.CancelReason((ViewConfiguration.getScrollBarSize() >> 8) + 64, 10065 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 14513))).getMethod(WebComponentsConstants.CLEAR, (Class[]) null).invoke((Object) null, (Object[]) null)).booleanValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    this.put.quit();
                } else {
                    this.put.quitSafely();
                    int i12 = DependenciesNotFoundException + 93;
                    Error = i12 % 128;
                    int i13 = i12 % 2;
                }
                this.fromCode = false;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
    }

    public abstract Result valueOf(Params... paramsArr);

    public void valueOf() {
        int i10 = DependenciesNotFoundException + 59;
        Error = i10 % 128;
        int i11 = i10 % 2;
    }

    public Enum values$6f17300d() {
        int i10 = DependenciesNotFoundException + 1;
        Error = i10 % 128;
        if ((i10 % 2 == 0 ? '5' : '/') == '/') {
            return this.getMessage$7c9bb72;
        }
        throw null;
    }

    public static /* synthetic */ void getCode(onLocationServicesDisabled onlocationservicesdisabled, Object obj) {
        int i10 = DependenciesNotFoundException + 59;
        Error = i10 % 128;
        int i11 = i10 % 2;
        onlocationservicesdisabled.values(obj);
        int i12 = Error + 3;
        DependenciesNotFoundException = i12 % 128;
        if ((i12 % 2 != 0 ? '&' : 11) == '&') {
            throw null;
        }
    }

    public static /* synthetic */ void values(onLocationServicesDisabled onlocationservicesdisabled, Object obj) {
        int i10 = DependenciesNotFoundException + 73;
        Error = i10 % 128;
        int i11 = i10 % 2;
        onlocationservicesdisabled.CancelReason(obj);
        int i12 = Error + 27;
        DependenciesNotFoundException = i12 % 128;
        if ((i12 % 2 != 0 ? (char) 19 : 6) == 19) {
            throw null;
        }
    }

    public boolean BuildConfig(boolean z10) {
        int i10 = Error + 101;
        DependenciesNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        TextUtils.getOffsetBefore("", 0);
        ViewConfiguration.getPressedStateDuration();
        MotionEvent.axisFromString("");
        ExpandableListView.getPackedPositionForGroup(0);
        this.ClientDeviceConfigListenerNotFoundException.set(true);
        boolean cancel = this.remove.cancel(z10);
        int i12 = Error + 75;
        DependenciesNotFoundException = i12 % 128;
        int i13 = i12 % 2;
        return cancel;
    }

    private static boolean getCode() {
        int i10 = Error + 75;
        DependenciesNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        try {
            char c10 = 0;
            if (((Boolean) ((Class) getCode.CancelReason(63 - Process.getGidForName(""), (ViewConfiguration.getFadingEdgeLength() >> 16) + 10065, (char) (MotionEvent.axisFromString("") + 14515))).getMethod("getCode", (Class[]) null).invoke((Object) null, (Object[]) null)).booleanValue()) {
                int i12 = Error + 65;
                DependenciesNotFoundException = i12 % 128;
                if (i12 % 2 != 0) {
                    c10 = 7;
                }
                Looper mainLooper = Looper.getMainLooper();
                if (c10 != 7) {
                    return mainLooper.isCurrentThread();
                }
                boolean unused = mainLooper.isCurrentThread();
                throw null;
            }
            if ((Looper.getMainLooper().getThread() == Thread.currentThread() ? 'J' : 'Q') != 'Q') {
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private void values(Result result) {
        int i10 = Error + 97;
        DependenciesNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        if (!this.CustomFields.get()) {
            TextUtils.indexOf("", '0');
            View.MeasureSpec.makeMeasureSpec(0, 0);
            TextUtils.indexOf("", "", 0);
            TextUtils.indexOf("", "", 0, 0);
            CancelReason(result);
            int i12 = DependenciesNotFoundException + 69;
            Error = i12 % 128;
            int i13 = i12 % 2;
        }
    }

    public final synchronized void values(Params... paramsArr) {
        int i10 = Error + 63;
        DependenciesNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        values(this.values, paramsArr);
        int i12 = DependenciesNotFoundException + 107;
        Error = i12 % 128;
        if ((i12 % 2 == 0 ? ')' : Matrix.MATRIX_TYPE_RANDOM_REGULAR) != 'R') {
            int i13 = 64 / 0;
        }
    }

    public final synchronized void values(Executor executor, Params... paramsArr) {
        int i10 = Error + 7;
        DependenciesNotFoundException = i10 % 128;
        if ((i10 % 2 != 0 ? '>' : '4') != '>') {
            if ((this.getMessage$7c9bb72 != ((Class) getCode.CancelReason(66 - (Process.myPid() >> 22), 9371 - Color.alpha(0), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16))).getField("getCode").get((Object) null) ? '2' : 'D') != 'D') {
                int i11 = DependenciesNotFoundException + 25;
                Error = i11 % 128;
                if ((i11 % 2 == 0 ? 18 : '%') == '%') {
                    int i12 = ((int[]) ((Class) getCode.CancelReason(57 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 9111 - MotionEvent.axisFromString(""), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))).getDeclaredField("CancelReason").get((Object) null))[this.getMessage$7c9bb72.ordinal()];
                    if (i12 == 1) {
                        Object[] objArr = new Object[1];
                        values(49 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), "\t\u0010㘖㘖\u0002\u0003\u001c\u001a\r\u001d\u0014\u001e\u0001\u001a\u001a\u0003\f\u001b\u000e\u0006\u001a\u0003\u0013\u001a\u001a\u0003\f\u001b\u000f\u0018\u0000\u001d!\u0015\u0000\u0006\u001b\r\u000f\u0002\u0018\u0003!\u0014\u0017\u0003\u0014\u001b㗖", (byte) (35 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), objArr);
                        throw new IllegalStateException(((String) objArr[0]).intern());
                    } else if (i12 == 2) {
                        Object[] objArr2 = new Object[1];
                        values(Gravity.getAbsoluteGravity(0, 0) + 90, "\t\u0010㙨㙨\u0002\u0003\u001c\u001a\r\u001d\u0014\u001e\u0001\u001a\u001a\u0003\f\u001b\u000e\u0006\u001a\u0003\u0013\u001a\u001a\u0003\f\u001b\u000f\u0018\u0015\u000e\u0019\u001c\f!\u0001\u0018\u0010\u000f\t!\u0007\u0018\u001b\u0013\u001c\u001a\r\u001d\u0014\u001e\u0001\u001a\u000f\u001a!\r\u001a\u0003\f\u001b\u000f\u0018\u0015\f\u001b!\u0007\u0018\u001c\u001a\r\u001d\u0014\u001e\u0001\u001a\u000f\u001a\u0003\u0013!\u0000\u0019\u0003\u0016\u0013\u001f\u0019", (byte) (ExpandableListView.getPackedPositionType(0) + 116), objArr2);
                        throw new IllegalStateException(((String) objArr2[0]).intern());
                    }
                } else {
                    int i13 = ((int[]) ((Class) getCode.CancelReason((ViewConfiguration.getPressedStateDuration() >> 16) + 57, 9112 - ExpandableListView.getPackedPositionType(0), (char) (Process.myPid() >> 22))).getField("CancelReason").get((Object) null))[this.getMessage$7c9bb72.ordinal()];
                    throw null;
                }
            }
            this.getMessage$7c9bb72 = (Enum) ((Class) getCode.CancelReason(((Process.getThreadPriority(0) + 20) >> 6) + 66, 9371 - (ViewConfiguration.getScrollBarSize() >> 8), (char) View.MeasureSpec.getMode(0))).getField("values").get((Object) null);
            try {
                this.getCode.post((Runnable) ((Class) getCode.CancelReason(56 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 9057 - TextUtils.getOffsetBefore("", 0), (char) (ViewConfiguration.getTapTimeout() >> 16))).getDeclaredConstructor(new Class[]{onLocationServicesDisabled.class}).newInstance(new Object[]{this}));
                ((Class) getCode.CancelReason((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 68, 9169 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) Drawable.resolveOpacity(0, 0))).getDeclaredField("getCode").set(this.DisabledBluetoothException$56650c90, paramsArr);
                executor.execute(this.remove);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            ((Class) getCode.CancelReason(66 - View.MeasureSpec.getSize(0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 9370, (char) (ViewConfiguration.getWindowTouchSlop() >> 8))).getField("getCode").get((Object) null);
            throw null;
        }
    }

    public void getCode(@Nullable Result result) {
        int i10 = DependenciesNotFoundException + 39;
        Error = i10 % 128;
        int i11 = i10 % 2;
        ViewConfiguration.getScrollBarSize();
        View.getDefaultSize(0, 0);
        View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewConfiguration.getScrollFriction();
        valueOf();
        int i12 = Error + 83;
        DependenciesNotFoundException = i12 % 128;
        int i13 = i12 % 2;
    }

    public final boolean CancelReason() {
        int i10 = DependenciesNotFoundException + 97;
        Error = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = this.ClientDeviceConfigListenerNotFoundException.get();
        int i12 = DependenciesNotFoundException + 37;
        Error = i12 % 128;
        if ((i12 % 2 == 0 ? '3' : 17) == 17) {
            return z10;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(int r10, java.lang.String r11, byte r12, java.lang.Object[] r13) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            java.lang.Object r0 = com.geocomply.internal.combine.CustomFields
            monitor-enter(r0)
            char[] r1 = get     // Catch:{ all -> 0x00f7 }
            char r2 = keySet     // Catch:{ all -> 0x00f7 }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x00f7 }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x001e
            int r4 = r10 + -1
            char r5 = r11[r4]     // Catch:{ all -> 0x00f7 }
            int r5 = r5 - r12
            char r5 = (char) r5     // Catch:{ all -> 0x00f7 }
            r3[r4] = r5     // Catch:{ all -> 0x00f7 }
            goto L_0x001f
        L_0x001e:
            r4 = r10
        L_0x001f:
            r5 = 0
            r6 = 1
            if (r4 <= r6) goto L_0x00e1
            com.geocomply.internal.combine.valueOf = r5     // Catch:{ all -> 0x00f7 }
        L_0x0025:
            int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            if (r7 >= r4) goto L_0x00e1
            char r7 = r11[r7]     // Catch:{ all -> 0x00f7 }
            com.geocomply.internal.combine.getCode = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r6
            char r7 = r11[r7]     // Catch:{ all -> 0x00f7 }
            com.geocomply.internal.combine.BuildConfig = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
            char r8 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
            if (r7 != r8) goto L_0x004d
            int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            char r8 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
            int r8 = r8 - r12
            char r8 = (char) r8     // Catch:{ all -> 0x00f7 }
            r3[r7] = r8     // Catch:{ all -> 0x00f7 }
            int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r6
            char r8 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
            int r8 = r8 - r12
            char r8 = (char) r8     // Catch:{ all -> 0x00f7 }
            r3[r7] = r8     // Catch:{ all -> 0x00f7 }
            goto L_0x00d9
        L_0x004d:
            char r7 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
            int r7 = r7 / r2
            com.geocomply.internal.combine.CancelReason = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.geocomply.internal.combine.getCode     // Catch:{ all -> 0x00f7 }
            int r7 = r7 % r2
            com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
            int r7 = r7 / r2
            com.geocomply.internal.combine.values = r7     // Catch:{ all -> 0x00f7 }
            char r7 = com.geocomply.internal.combine.BuildConfig     // Catch:{ all -> 0x00f7 }
            int r7 = r7 % r2
            com.geocomply.internal.combine.put = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
            int r8 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
            if (r7 != r8) goto L_0x0090
            int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.geocomply.internal.combine.CancelReason = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.geocomply.internal.combine.values = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
            int r7 = r7 * r2
            int r8 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r8
            int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
            int r8 = r8 * r2
            int r9 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
            int r8 = r8 + r9
            int r9 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            int r9 = r9 + 1
            char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            goto L_0x00d9
        L_0x0090:
            int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
            int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
            if (r7 != r8) goto L_0x00bf
            int r7 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r2
            int r7 = r7 - r6
            int r7 = r7 % r2
            com.geocomply.internal.combine.put = r7     // Catch:{ all -> 0x00f7 }
            int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
            int r7 = r7 * r2
            int r8 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r8
            int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
            int r8 = r8 * r2
            int r9 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
            int r8 = r8 + r9
            int r9 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            int r9 = r9 + 1
            char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            goto L_0x00d9
        L_0x00bf:
            int r7 = com.geocomply.internal.combine.CancelReason     // Catch:{ all -> 0x00f7 }
            int r7 = r7 * r2
            int r8 = com.geocomply.internal.combine.put     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + r8
            int r8 = com.geocomply.internal.combine.values     // Catch:{ all -> 0x00f7 }
            int r8 = r8 * r2
            int r9 = com.geocomply.internal.combine.ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x00f7 }
            int r8 = r8 + r9
            int r9 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            char r7 = r1[r7]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
            int r9 = r9 + 1
            char r7 = r1[r8]     // Catch:{ all -> 0x00f7 }
            r3[r9] = r7     // Catch:{ all -> 0x00f7 }
        L_0x00d9:
            int r7 = com.geocomply.internal.combine.valueOf     // Catch:{ all -> 0x00f7 }
            int r7 = r7 + 2
            com.geocomply.internal.combine.valueOf = r7     // Catch:{ all -> 0x00f7 }
            goto L_0x0025
        L_0x00e1:
            r11 = 0
        L_0x00e2:
            if (r11 >= r10) goto L_0x00ee
            char r12 = r3[r11]     // Catch:{ all -> 0x00f7 }
            r12 = r12 ^ 13722(0x359a, float:1.9229E-41)
            char r12 = (char) r12     // Catch:{ all -> 0x00f7 }
            r3[r11] = r12     // Catch:{ all -> 0x00f7 }
            int r11 = r11 + 1
            goto L_0x00e2
        L_0x00ee:
            java.lang.String r10 = new java.lang.String     // Catch:{ all -> 0x00f7 }
            r10.<init>(r3)     // Catch:{ all -> 0x00f7 }
            monitor-exit(r0)     // Catch:{ all -> 0x00f7 }
            r13[r5] = r10
            return
        L_0x00f7:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onLocationServicesDisabled.values(int, java.lang.String, byte, java.lang.Object[]):void");
    }
}
