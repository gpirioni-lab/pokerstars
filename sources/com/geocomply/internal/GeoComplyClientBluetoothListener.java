package com.geocomply.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.geocomply.client.getCode;
import com.geocomply.client.worker.PreScanWifiAPsWorker;
import com.geocomply.internal.stopMyIpService;
import com.geocomply.provider.base.BaseFinalStageWorker;
import com.geocomply.provider.predict.worker.IntervalWarmUpLocationProvidersWorker;
import com.geocomply.provider.predict.worker.WarmUpLocationProvidersWorker;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.WorkContinuation;
import com.geocomply.workmanager.WorkManager;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.ExistingWorkPolicy;
import com.plaid.internal.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class GeoComplyClientBluetoothListener implements stopMyIpService {
    private static char[] CustomFields = {348, 346, 356, 353, 344, 342, 361, 340, 350, 355, 360, 359, 354, 362, 345};
    private static int clear = 0;
    private static boolean fromCode = true;
    private static boolean getMessage = true;
    private static int put = f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BALANCE_BEAM_02_VALUE;
    private static int remove = 1;
    private static volatile GeoComplyClientBluetoothListener valueOf;
    private final WeakReference<Context> BuildConfig;
    private final HashMap<String, WorkContinuation> CancelReason = new HashMap<>();
    private final Handler ClientDeviceConfigListenerNotFoundException = new Handler(Looper.myLooper()) {
        public final void handleMessage(Message message) {
            Class<String> cls = String.class;
            if (GeoComplyClientBluetoothListener.BuildConfig(GeoComplyClientBluetoothListener.this) != null) {
                GeoComplyClientBluetoothListener.valueOf(GeoComplyClientBluetoothListener.this, message);
                try {
                    ((Class) getCode.CancelReason(41 - (KeyEvent.getMaxKeyCode() >> 16), 10023 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (12278 - TextUtils.getOffsetBefore("", 0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"forward message to outside : ".concat(String.valueOf(message))});
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            } else {
                GeoComplyClientBluetoothListener.values(GeoComplyClientBluetoothListener.this).add(Message.obtain(message));
                try {
                    ((Class) getCode.CancelReason((KeyEvent.getMaxKeyCode() >> 16) + 41, TextUtils.indexOf("", "", 0, 0) + 10024, (char) (12278 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"no forward message to outside"});
                } catch (Throwable th3) {
                    Throwable cause2 = th3.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                    throw th3;
                }
            }
        }
    };
    private Handler getCode;
    private final List<Message> values = new ArrayList();

    /* renamed from: com.geocomply.internal.GeoComplyClientBluetoothListener$5  reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] values;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.geocomply.internal.stopMyIpService$BuildConfig[] r0 = com.geocomply.internal.stopMyIpService.BuildConfig.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                values = r0
                com.geocomply.internal.stopMyIpService$BuildConfig r1 = com.geocomply.internal.stopMyIpService.BuildConfig.RESTART_JOB     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = values     // Catch:{ NoSuchFieldError -> 0x001d }
                com.geocomply.internal.stopMyIpService$BuildConfig r1 = com.geocomply.internal.stopMyIpService.BuildConfig.PAUSE_JOB     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = values     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.geocomply.internal.stopMyIpService$BuildConfig r1 = com.geocomply.internal.stopMyIpService.BuildConfig.DESTROY_JOB     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientBluetoothListener.AnonymousClass5.<clinit>():void");
        }
    }

    private GeoComplyClientBluetoothListener(@NonNull Context context) {
        this.BuildConfig = new WeakReference<>(context);
    }

    static /* synthetic */ Handler BuildConfig(GeoComplyClientBluetoothListener geoComplyClientBluetoothListener) {
        int i10 = clear + 27;
        int i11 = i10 % 128;
        remove = i11;
        int i12 = i10 % 2;
        Handler handler = geoComplyClientBluetoothListener.getCode;
        int i13 = i11 + 5;
        clear = i13 % 128;
        if ((i13 % 2 != 0 ? '$' : 21) == 21) {
            return handler;
        }
        int i14 = 93 / 0;
        return handler;
    }

    private void CancelReason() {
        boolean z10 = false;
        if (!(this.getCode != null)) {
            try {
                ((Class) getCode.CancelReason((ViewConfiguration.getFadingEdgeLength() >> 16) + 41, 10024 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0') + 12279))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{"can not send missed messages because eventHandler is null"});
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            int i10 = remove + 45;
            clear = i10 % 128;
            if (i10 % 2 != 0) {
                z10 = true;
            }
            List<Message> list = this.values;
            if (!z10) {
                for (Message code : list) {
                    getCode(code);
                }
                this.values.clear();
                int i11 = clear + 89;
                remove = i11 % 128;
                int i12 = i11 % 2;
                return;
            }
            list.iterator();
            throw null;
        }
    }

    private void getCode(Message message) {
        Class<String> cls = String.class;
        try {
            Handler handler = this.getCode;
            if (handler == null) {
                ((Class) getCode.CancelReason((ViewConfiguration.getScrollDefaultDelay() >> 16) + 41, 10023 - TextUtils.indexOf("", '0', 0), (char) (12278 - KeyEvent.normalizeMetaState(0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"can not send message because eventHandler is null"});
                int i10 = remove + 125;
                clear = i10 % 128;
                int i11 = i10 % 2;
            } else if (message != null) {
                int i12 = clear + 9;
                remove = i12 % 128;
                if (i12 % 2 != 0) {
                    Message obtainMessage = handler.obtainMessage(message.what, message.arg1, message.arg2, message.obj);
                    if ((message.getData() != null ? 8 : 'T') == 8) {
                        obtainMessage.setData(message.getData());
                    }
                    obtainMessage.sendToTarget();
                    return;
                }
                handler.obtainMessage(message.what, message.arg1, message.arg2, message.obj);
                message.getData();
                throw null;
            } else {
                ((Class) getCode.CancelReason(41 - (ViewConfiguration.getTouchSlop() >> 8), Process.getGidForName("") + 10025, (char) (12278 - (ViewConfiguration.getKeyRepeatDelay() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"can not send message because message is null"});
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0046, code lost:
        if (r7 != false) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0069, code lost:
        if (r4 != null) goto L_0x006b;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean getMessage(com.geocomply.workmanager.datatypes.Data r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            int r4 = remove
            int r4 = r4 + 97
            int r5 = r4 % 128
            clear = r5
            r5 = 2
            int r4 = r4 % r5
            java.lang.String r6 = "values"
            java.lang.String r7 = ""
            r8 = 48
            java.lang.String r9 = ""
            r10 = 0
            r11 = 1
            r12 = 0
            if (r4 == 0) goto L_0x004a
            r4 = 29123(0x71c3, float:4.081E-41)
            r13 = 116(0x74, float:1.63E-43)
            int r13 = android.text.TextUtils.lastIndexOf(r9, r13)
            int r4 = r4 % r13
            java.lang.Object[] r13 = new java.lang.Object[r11]
            BuildConfig(r10, r4, r10, r7, r13)
            r4 = r13[r12]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.String r0 = r0.getString(r4)
            java.util.HashMap<java.lang.String, com.geocomply.workmanager.WorkContinuation> r4 = r1.CancelReason
            java.lang.Object r4 = r4.get(r0)
            com.geocomply.workmanager.WorkContinuation r4 = (com.geocomply.workmanager.WorkContinuation) r4
            if (r4 == 0) goto L_0x0045
            r7 = 0
            goto L_0x0046
        L_0x0045:
            r7 = 1
        L_0x0046:
            if (r7 == 0) goto L_0x006b
            goto L_0x00c6
        L_0x004a:
            int r4 = android.text.TextUtils.lastIndexOf(r9, r8)
            int r4 = r4 + 128
            java.lang.Object[] r13 = new java.lang.Object[r11]
            BuildConfig(r10, r4, r10, r7, r13)
            r4 = r13[r12]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.String r0 = r0.getString(r4)
            java.util.HashMap<java.lang.String, com.geocomply.workmanager.WorkContinuation> r4 = r1.CancelReason
            java.lang.Object r4 = r4.get(r0)
            com.geocomply.workmanager.WorkContinuation r4 = (com.geocomply.workmanager.WorkContinuation) r4
            if (r4 == 0) goto L_0x00c6
        L_0x006b:
            boolean r4 = r4.cancelWorkContinuation()
            r7 = 14
            if (r4 == 0) goto L_0x0076
            r4 = 62
            goto L_0x0078
        L_0x0076:
            r4 = 14
        L_0x0078:
            if (r4 == r7) goto L_0x00c6
            java.lang.String r4 = "PredictorProvider cancel job {0} with screen info success"
            java.lang.Object[] r7 = new java.lang.Object[r11]
            r7[r12] = r0
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x00bd }
            r0[r11] = r7     // Catch:{ all -> 0x00bd }
            r0[r12] = r4     // Catch:{ all -> 0x00bd }
            float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00bd }
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            int r4 = r4 + 40
            int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x00bd }
            int r7 = r7 >> 16
            int r7 = r7 + 10024
            int r8 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00bd }
            int r8 = r8 >> 16
            int r8 = r8 + 12278
            char r8 = (char) r8     // Catch:{ all -> 0x00bd }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r8)     // Catch:{ all -> 0x00bd }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00bd }
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x00bd }
            r7[r12] = r3     // Catch:{ all -> 0x00bd }
            r7[r11] = r2     // Catch:{ all -> 0x00bd }
            java.lang.reflect.Method r2 = r4.getMethod(r6, r7)     // Catch:{ all -> 0x00bd }
            r2.invoke(r10, r0)     // Catch:{ all -> 0x00bd }
            int r0 = remove
            int r0 = r0 + 45
            int r2 = r0 % 128
            clear = r2
            int r0 = r0 % r5
            return r11
        L_0x00bd:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00c5
            throw r2
        L_0x00c5:
            throw r0
        L_0x00c6:
            java.lang.String r4 = "PredictorProvider cancel job {0} with screen info failed"
            java.lang.Object[] r7 = new java.lang.Object[r11]
            r7[r12] = r0
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x00ff }
            r0[r11] = r7     // Catch:{ all -> 0x00ff }
            r0[r12] = r4     // Catch:{ all -> 0x00ff }
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00ff }
            int r4 = r4 >> 16
            int r4 = r4 + 41
            long r13 = android.widget.ExpandableListView.getPackedPositionForGroup(r12)     // Catch:{ all -> 0x00ff }
            r15 = 0
            int r7 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r7 = r7 + 10024
            int r8 = android.text.TextUtils.lastIndexOf(r9, r8)     // Catch:{ all -> 0x00ff }
            int r8 = r8 + 12279
            char r8 = (char) r8     // Catch:{ all -> 0x00ff }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r8)     // Catch:{ all -> 0x00ff }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00ff }
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x00ff }
            r5[r12] = r3     // Catch:{ all -> 0x00ff }
            r5[r11] = r2     // Catch:{ all -> 0x00ff }
            java.lang.reflect.Method r2 = r4.getMethod(r6, r5)     // Catch:{ all -> 0x00ff }
            r2.invoke(r10, r0)     // Catch:{ all -> 0x00ff }
            return r12
        L_0x00ff:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x0107
            throw r2
        L_0x0107:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientBluetoothListener.getMessage(com.geocomply.workmanager.datatypes.Data):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean put(com.geocomply.workmanager.datatypes.Data r12) {
        /*
            r11 = this;
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            int r2 = remove
            int r2 = r2 + 7
            int r3 = r2 % 128
            clear = r3
            r3 = 2
            int r2 = r2 % r3
            r2 = 0
            int r4 = android.view.View.MeasureSpec.getSize(r2)
            int r4 = r4 + 127
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r7 = 0
            java.lang.String r8 = ""
            BuildConfig(r7, r4, r7, r8, r6)
            r4 = r6[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.String r12 = r12.getString(r4)
            java.util.HashMap<java.lang.String, com.geocomply.workmanager.WorkContinuation> r4 = r11.CancelReason
            java.lang.Object r4 = r4.get(r12)
            com.geocomply.workmanager.WorkContinuation r4 = (com.geocomply.workmanager.WorkContinuation) r4
            if (r4 == 0) goto L_0x0036
            r6 = 0
            goto L_0x0037
        L_0x0036:
            r6 = 1
        L_0x0037:
            java.lang.String r8 = "values"
            if (r6 == r5) goto L_0x00a7
            int r6 = remove
            int r6 = r6 + 37
            int r9 = r6 % 128
            clear = r9
            int r6 = r6 % r3
            boolean r4 = r4.stopWorkContinuation()
            java.lang.String r6 = java.lang.String.valueOf(r4)
            java.lang.String r9 = "PredictorProvider restart job {0} with screen info : "
            java.lang.String r6 = r9.concat(r6)
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r9[r2] = r12
            java.lang.Object[] r12 = new java.lang.Object[r3]     // Catch:{ all -> 0x009e }
            r12[r5] = r9     // Catch:{ all -> 0x009e }
            r12[r2] = r6     // Catch:{ all -> 0x009e }
            int r6 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ all -> 0x009e }
            int r6 = 41 - r6
            int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x009e }
            int r9 = r9 >> 16
            int r9 = r9 + 10024
            java.lang.String r10 = ""
            int r10 = android.text.TextUtils.getOffsetBefore(r10, r2)     // Catch:{ all -> 0x009e }
            int r10 = 12278 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x009e }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r10)     // Catch:{ all -> 0x009e }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x009e }
            java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x009e }
            r9[r2] = r1     // Catch:{ all -> 0x009e }
            r9[r5] = r0     // Catch:{ all -> 0x009e }
            java.lang.reflect.Method r0 = r6.getMethod(r8, r9)     // Catch:{ all -> 0x009e }
            r0.invoke(r7, r12)     // Catch:{ all -> 0x009e }
            int r12 = remove
            int r12 = r12 + 15
            int r0 = r12 % 128
            clear = r0
            int r12 = r12 % r3
            r0 = 90
            if (r12 == 0) goto L_0x0096
            r12 = 60
            goto L_0x0098
        L_0x0096:
            r12 = 90
        L_0x0098:
            if (r12 != r0) goto L_0x009b
            return r4
        L_0x009b:
            throw r7     // Catch:{ all -> 0x009c }
        L_0x009c:
            r12 = move-exception
            throw r12
        L_0x009e:
            r12 = move-exception
            java.lang.Throwable r0 = r12.getCause()
            if (r0 == 0) goto L_0x00a6
            throw r0
        L_0x00a6:
            throw r12
        L_0x00a7:
            java.lang.String r4 = "PredictorProvider restart job {0} with screen info failed"
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r6[r2] = r12
            java.lang.Object[] r12 = new java.lang.Object[r3]     // Catch:{ all -> 0x00e0 }
            r12[r5] = r6     // Catch:{ all -> 0x00e0 }
            r12[r2] = r4     // Catch:{ all -> 0x00e0 }
            r9 = 0
            int r4 = android.widget.ExpandableListView.getPackedPositionChild(r9)     // Catch:{ all -> 0x00e0 }
            int r4 = 40 - r4
            r6 = 16787240(0x1002728, float:2.353798E-38)
            int r9 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ all -> 0x00e0 }
            int r9 = r9 + r6
            int r6 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00e0 }
            int r6 = r6 >> 16
            int r6 = r6 + 12278
            char r6 = (char) r6     // Catch:{ all -> 0x00e0 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r9, r6)     // Catch:{ all -> 0x00e0 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00e0 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x00e0 }
            r3[r2] = r1     // Catch:{ all -> 0x00e0 }
            r3[r5] = r0     // Catch:{ all -> 0x00e0 }
            java.lang.reflect.Method r0 = r4.getMethod(r8, r3)     // Catch:{ all -> 0x00e0 }
            r0.invoke(r7, r12)     // Catch:{ all -> 0x00e0 }
            return r2
        L_0x00e0:
            r12 = move-exception
            java.lang.Throwable r0 = r12.getCause()
            if (r0 == 0) goto L_0x00e8
            throw r0
        L_0x00e8:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientBluetoothListener.put(com.geocomply.workmanager.datatypes.Data):boolean");
    }

    static /* synthetic */ void valueOf(GeoComplyClientBluetoothListener geoComplyClientBluetoothListener, Message message) {
        int i10 = clear + 35;
        remove = i10 % 128;
        char c10 = i10 % 2 == 0 ? 'c' : 27;
        geoComplyClientBluetoothListener.getCode(message);
        if (c10 != 27) {
            throw null;
        }
    }

    static /* synthetic */ List values(GeoComplyClientBluetoothListener geoComplyClientBluetoothListener) {
        int i10 = clear + 45;
        int i11 = i10 % 128;
        remove = i11;
        int i12 = i10 % 2;
        List<Message> list = geoComplyClientBluetoothListener.values;
        int i13 = i11 + 119;
        clear = i13 % 128;
        if (!(i13 % 2 != 0)) {
            return list;
        }
        int i14 = 11 / 0;
        return list;
    }

    public static GeoComplyClientBluetoothListener BuildConfig(@NonNull Context context) {
        if (valueOf == null) {
            synchronized (GeoComplyClientBluetoothListener.class) {
                if (valueOf == null) {
                    valueOf = new GeoComplyClientBluetoothListener(context.getApplicationContext());
                }
            }
        }
        return valueOf;
    }

    public final UUID valueOf(Data data) {
        Throwable cause;
        Data data2 = data;
        Class<String> cls = String.class;
        StringBuilder sb2 = new StringBuilder("PredictorProvider:");
        sb2.append("get_config");
        sb2.append(": preparing data for workers");
        boolean z10 = true;
        try {
            ((Class) getCode.CancelReason(41 - View.combineMeasuredStates(0, 0), 10024 - View.getDefaultSize(0, 0), (char) (View.getDefaultSize(0, 0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            ArrayList arrayList = new ArrayList();
            boolean z11 = data2.getBoolean("android_location_providers_warming_up_get_configs", false);
            int i10 = data2.getInt("android_location_providers_warming_up_duration_ms_211", 0);
            StringBuilder sb3 = new StringBuilder("PredictorProvider:");
            sb3.append("get_config");
            sb3.append(": warm up enabled = ");
            sb3.append(z11);
            sb3.append(" warm up duration time = ");
            sb3.append(i10);
            try {
                ((Class) getCode.CancelReason(ExpandableListView.getPackedPositionGroup(0) + 41, 10023 - ExpandableListView.getPackedPositionChild(0), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb3.toString()});
                if (z11) {
                    int i11 = clear + 39;
                    remove = i11 % 128;
                    if ((i11 % 2 == 0 ? 28 : '^') == 28) {
                        try {
                            throw null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } else if (i10 > 0) {
                        StringBuilder sb4 = new StringBuilder("PredictorProvider:");
                        sb4.append("get_config");
                        sb4.append(": warm up location input data VALID");
                        try {
                            ((Class) getCode.CancelReason((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 42, 10024 - (KeyEvent.getMaxKeyCode() >> 16), (char) (12277 - TextUtils.indexOf("", '0', 0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb4.toString()});
                            arrayList.add(WarmUpLocationProvidersWorker.BuildConfig(this.ClientDeviceConfigListenerNotFoundException, 0, "get_config"));
                            int i12 = clear + 59;
                            remove = i12 % 128;
                            int i13 = i12 % 2;
                        } catch (Throwable th3) {
                            if (cause != null) {
                                throw cause;
                            }
                            throw th3;
                        }
                    }
                }
                if (valueOf(data2, "get_config")) {
                    int i14 = remove + 113;
                    clear = i14 % 128;
                    int i15 = i14 % 2;
                    arrayList.add(PreScanWifiAPsWorker.valueOf(this.ClientDeviceConfigListenerNotFoundException, "get_config"));
                    int i16 = clear + 119;
                    remove = i16 % 128;
                    int i17 = i16 % 2;
                }
                UUID values2 = values(this.BuildConfig.get(), arrayList, "get_config", "job_config_changed", ExistingWorkPolicy.KEEP);
                int i18 = remove + 91;
                clear = i18 % 128;
                if (i18 % 2 == 0) {
                    z10 = false;
                }
                if (!z10) {
                    return values2;
                }
                try {
                    throw null;
                } catch (Throwable th4) {
                    throw th4;
                }
            } finally {
                cause = th3.getCause();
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

    public final GeoComplyClientBluetoothListener values(@NonNull Handler handler) {
        int i10 = clear + 37;
        remove = i10 % 128;
        if (i10 % 2 != 0) {
            this.getCode = handler;
            CancelReason();
            return this;
        }
        this.getCode = handler;
        CancelReason();
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0207  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.UUID BuildConfig(com.geocomply.workmanager.datatypes.Data r18) {
        /*
            r17 = this;
            r7 = r17
            r0 = r18
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "values"
            long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
            java.lang.String r5 = ""
            r8 = 0
            java.lang.String r6 = "PredictorProvider:"
            r10 = 0
            r11 = 1
            r12 = 0
            java.lang.String r13 = ": preparing data for workers"
            int r14 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            int r3 = 128 - r14
            java.lang.Object[] r4 = new java.lang.Object[r11]
            BuildConfig(r10, r3, r10, r5, r4)
            r3 = r4[r12]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = r3.intern()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r4)
            r3.append(r13)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x023d }
            r13[r12] = r3     // Catch:{ all -> 0x023d }
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x023d }
            int r3 = r3 >> 16
            int r3 = 41 - r3
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r12)     // Catch:{ all -> 0x023d }
            int r10 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            int r8 = 10024 - r10
            int r9 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x023d }
            int r9 = r9 >> 16
            int r9 = r9 + 12278
            char r9 = (char) r9     // Catch:{ all -> 0x023d }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r8, r9)     // Catch:{ all -> 0x023d }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x023d }
            java.lang.Class[] r8 = new java.lang.Class[r11]     // Catch:{ all -> 0x023d }
            r8[r12] = r1     // Catch:{ all -> 0x023d }
            java.lang.reflect.Method r3 = r3.getMethod(r2, r8)     // Catch:{ all -> 0x023d }
            r8 = 0
            r3.invoke(r8, r13)     // Catch:{ all -> 0x023d }
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r3 = r3 >> 16
            int r3 = 127 - r3
            java.lang.Object[] r9 = new java.lang.Object[r11]
            BuildConfig(r8, r3, r8, r5, r9)
            r3 = r9[r12]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            int r3 = r0.getInt(r3, r12)
            int r3 = r3 * 1000
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r8 = ": geolocate_in = "
            r5.append(r8)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ all -> 0x0234 }
            r8[r12] = r5     // Catch:{ all -> 0x0234 }
            int r5 = android.graphics.Color.blue(r12)     // Catch:{ all -> 0x0234 }
            int r5 = 41 - r5
            int r9 = android.graphics.Color.argb(r12, r12, r12, r12)     // Catch:{ all -> 0x0234 }
            int r9 = r9 + 10024
            int r10 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0234 }
            int r10 = r10 >> 8
            int r10 = 12278 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x0234 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r10)     // Catch:{ all -> 0x0234 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0234 }
            java.lang.Class[] r9 = new java.lang.Class[r11]     // Catch:{ all -> 0x0234 }
            r9[r12] = r1     // Catch:{ all -> 0x0234 }
            java.lang.reflect.Method r5 = r5.getMethod(r2, r9)     // Catch:{ all -> 0x0234 }
            r9 = 0
            r5.invoke(r9, r8)     // Catch:{ all -> 0x0234 }
            java.lang.String r5 = ""
            if (r3 > 0) goto L_0x010c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r4)
            java.lang.String r3 = ": Geo-locate in value is INVALID"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ all -> 0x0103 }
            r3[r12] = r0     // Catch:{ all -> 0x0103 }
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0103 }
            byte r0 = (byte) r0     // Catch:{ all -> 0x0103 }
            int r0 = 40 - r0
            float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0103 }
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r4 = 10025 - r4
            int r5 = android.text.TextUtils.indexOf(r5, r5, r12)     // Catch:{ all -> 0x0103 }
            int r5 = r5 + 12278
            char r5 = (char) r5     // Catch:{ all -> 0x0103 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x0103 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0103 }
            java.lang.Class[] r4 = new java.lang.Class[r11]     // Catch:{ all -> 0x0103 }
            r4[r12] = r1     // Catch:{ all -> 0x0103 }
            java.lang.reflect.Method r0 = r0.getMethod(r2, r4)     // Catch:{ all -> 0x0103 }
            r1 = 0
            r0.invoke(r1, r3)     // Catch:{ all -> 0x0103 }
            return r1
        L_0x0103:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x010b
            throw r1
        L_0x010b:
            throw r0
        L_0x010c:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.String r9 = "android_location_providers_warming_up_gelocate_in"
            boolean r9 = r0.getBoolean(r9, r12)
            java.lang.String r10 = "android_location_providers_warming_up_duration_ms_211"
            int r10 = r0.getInt(r10, r12)
            java.lang.String r13 = "android_location_providers_warming_up_geolocate_in_adjustment_ms"
            int r13 = r0.getInt(r13, r12)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r6)
            r14.append(r4)
            java.lang.String r15 = ": warm up enabled = "
            r14.append(r15)
            r14.append(r9)
            java.lang.String r15 = ", warm up duration time = "
            r14.append(r15)
            r14.append(r10)
            java.lang.String r15 = ", warm up adjustment time = "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r14 = r14.toString()
            java.lang.Object[] r15 = new java.lang.Object[r11]     // Catch:{ all -> 0x022b }
            r15[r12] = r14     // Catch:{ all -> 0x022b }
            int r5 = android.text.TextUtils.getOffsetAfter(r5, r12)     // Catch:{ all -> 0x022b }
            int r5 = 41 - r5
            int r14 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x022b }
            int r14 = r14 >> 16
            int r14 = 10024 - r14
            int r16 = android.os.Process.myTid()     // Catch:{ all -> 0x022b }
            int r12 = r16 >> 22
            int r12 = 12278 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x022b }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r14, r12)     // Catch:{ all -> 0x022b }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x022b }
            java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x022b }
            r14 = 0
            r12[r14] = r1     // Catch:{ all -> 0x022b }
            java.lang.reflect.Method r5 = r5.getMethod(r2, r12)     // Catch:{ all -> 0x022b }
            r12 = 0
            r5.invoke(r12, r15)     // Catch:{ all -> 0x022b }
            if (r9 == 0) goto L_0x0179
            r5 = 0
            goto L_0x017a
        L_0x0179:
            r5 = 1
        L_0x017a:
            if (r5 == 0) goto L_0x017f
        L_0x017c:
            r12 = 0
            goto L_0x01fd
        L_0x017f:
            int r5 = remove
            int r5 = r5 + 111
            int r9 = r5 % 128
            clear = r9
            int r5 = r5 % 2
            r9 = 56
            if (r5 == 0) goto L_0x0190
            r5 = 56
            goto L_0x0192
        L_0x0190:
            r5 = 55
        L_0x0192:
            if (r5 == r9) goto L_0x0226
            if (r10 <= 0) goto L_0x017c
            int r5 = r10 + r13
            if (r3 <= r5) goto L_0x017c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r6 = ": warm up location input data VALID"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ all -> 0x01f4 }
            r9 = 0
            r6[r9] = r5     // Catch:{ all -> 0x01f4 }
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x01f4 }
            int r5 = r5 >> 16
            int r5 = r5 + 41
            int r9 = android.os.Process.myTid()     // Catch:{ all -> 0x01f4 }
            int r9 = r9 >> 22
            int r9 = r9 + 10024
            int r12 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x01f4 }
            int r12 = r12 >> 16
            int r12 = r12 + 12278
            char r12 = (char) r12     // Catch:{ all -> 0x01f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r12)     // Catch:{ all -> 0x01f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x01f4 }
            java.lang.Class[] r9 = new java.lang.Class[r11]     // Catch:{ all -> 0x01f4 }
            r12 = 0
            r9[r12] = r1     // Catch:{ all -> 0x01f4 }
            java.lang.reflect.Method r1 = r5.getMethod(r2, r9)     // Catch:{ all -> 0x01f4 }
            r2 = 0
            r1.invoke(r2, r6)     // Catch:{ all -> 0x01f4 }
            int r1 = r3 - r10
            int r1 = r1 - r13
            long r1 = (long) r1
            android.os.Handler r5 = r7.ClientDeviceConfigListenerNotFoundException
            com.geocomply.workmanager.OneTimeWorkRequest r1 = com.geocomply.provider.predict.worker.WarmUpLocationProvidersWorker.BuildConfig(r5, r1, r4)
            r8.add(r1)
            int r1 = clear
            int r1 = r1 + 119
            int r2 = r1 % 128
            remove = r2
            int r1 = r1 % 2
            goto L_0x01fd
        L_0x01f4:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01fc
            throw r1
        L_0x01fc:
            throw r0
        L_0x01fd:
            boolean r0 = valueOf((com.geocomply.workmanager.datatypes.Data) r0, (java.lang.String) r4)
            if (r0 == 0) goto L_0x0204
            r12 = 1
        L_0x0204:
            if (r12 == r11) goto L_0x0207
            goto L_0x0211
        L_0x0207:
            long r0 = (long) r3
            android.os.Handler r2 = r7.ClientDeviceConfigListenerNotFoundException
            com.geocomply.workmanager.OneTimeWorkRequest r0 = com.geocomply.client.worker.PreScanWifiAPsWorker.valueOf(r2, r4, r0)
            r8.add(r0)
        L_0x0211:
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.BuildConfig
            java.lang.Object r0 = r0.get()
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            com.geocomply.workmanager.datatypes.ExistingWorkPolicy r6 = com.geocomply.workmanager.datatypes.ExistingWorkPolicy.REPLACE
            java.lang.String r5 = "job_geolocate_in"
            r1 = r17
            r3 = r8
            java.util.UUID r0 = r1.values(r2, r3, r4, r5, r6)
            return r0
        L_0x0226:
            r0 = 0
            throw r0     // Catch:{ all -> 0x0228 }
        L_0x0228:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x022b:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0233
            throw r1
        L_0x0233:
            throw r0
        L_0x0234:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x023c
            throw r1
        L_0x023c:
            throw r0
        L_0x023d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0245
            throw r1
        L_0x0245:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientBluetoothListener.BuildConfig(com.geocomply.workmanager.datatypes.Data):java.util.UUID");
    }

    public final UUID CancelReason(Data data) {
        Throwable cause;
        Data data2 = data;
        Class<String> cls = String.class;
        StringBuilder sb2 = new StringBuilder("PredictorProvider:");
        sb2.append("init");
        sb2.append(": preparing data for workers");
        boolean z10 = true;
        try {
            ((Class) getCode.CancelReason(View.resolveSize(0, 0) + 41, 10024 - KeyEvent.getDeadChar(0, 0), (char) (12278 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            ArrayList arrayList = new ArrayList();
            boolean z11 = data2.getBoolean("android_location_providers_warming_up_init", false);
            int i10 = data2.getInt("android_location_providers_warming_up_duration_ms_211", 0);
            StringBuilder sb3 = new StringBuilder("PredictorProvider:");
            sb3.append("init");
            sb3.append(": warm up enabled = ");
            sb3.append(z11);
            sb3.append(" warm up duration time = ");
            sb3.append(i10);
            try {
                ((Class) getCode.CancelReason(41 - (ViewConfiguration.getEdgeSlop() >> 16), (KeyEvent.getMaxKeyCode() >> 16) + 10024, (char) (12278 - TextUtils.getOffsetBefore("", 0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb3.toString()});
                if ((z11 ? (char) 23 : 26) != 26 && i10 > 0) {
                    StringBuilder sb4 = new StringBuilder("PredictorProvider:");
                    sb4.append("init");
                    sb4.append(": warm up location input data VALID");
                    try {
                        ((Class) getCode.CancelReason(40 - MotionEvent.axisFromString(""), 10024 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb4.toString()});
                        arrayList.add(WarmUpLocationProvidersWorker.BuildConfig(this.ClientDeviceConfigListenerNotFoundException, 0, "init"));
                        int i11 = clear + 105;
                        remove = i11 % 128;
                        int i12 = i11 % 2;
                    } catch (Throwable th2) {
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                }
                if (valueOf(data2, "init")) {
                    int i13 = remove + 61;
                    clear = i13 % 128;
                    if (i13 % 2 != 0) {
                        z10 = false;
                    }
                    arrayList.add(PreScanWifiAPsWorker.valueOf(this.ClientDeviceConfigListenerNotFoundException, "init"));
                    if (!z10) {
                        try {
                            throw null;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                return values(this.BuildConfig.get(), arrayList, "init", "job_init", ExistingWorkPolicy.KEEP);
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

    @Nullable
    public final UUID values(Data data) {
        Throwable cause;
        Throwable cause2;
        GeoComplyClientBluetoothListener geoComplyClientBluetoothListener;
        long j10;
        Data data2 = data;
        Class<String> cls = String.class;
        Object[] objArr = new Object[1];
        BuildConfig((int[]) null, 127 - TextUtils.getOffsetAfter("", 0), (String) null, "", objArr);
        String intern = ((String) objArr[0]).intern();
        StringBuilder sb2 = new StringBuilder("PredictorProvider:");
        sb2.append(intern);
        sb2.append(": preparing data for workers");
        try {
            ((Class) getCode.CancelReason(TextUtils.indexOf("", "", 0, 0) + 41, ExpandableListView.getPackedPositionType(0) + 10024, (char) (ExpandableListView.getPackedPositionGroup(0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            Object[] objArr2 = new Object[1];
            BuildConfig((int[]) null, 127 - (Process.myTid() >> 22), (String) null, "", objArr2);
            String string = data2.getString(((String) objArr2[0]).intern());
            if (TextUtils.isEmpty(string)) {
                StringBuilder sb3 = new StringBuilder("PredictorProvider:");
                sb3.append(intern);
                sb3.append(": job name value is empty!");
                try {
                    ((Class) getCode.CancelReason(41 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 10024 - Color.alpha(0), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb3.toString()});
                    int i10 = remove + 97;
                    clear = i10 % 128;
                    int i11 = i10 % 2;
                    return null;
                } catch (Throwable th2) {
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            } else {
                ArrayList arrayList = new ArrayList();
                boolean z10 = data2.getBoolean("android_location_providers_warming_up_gelocate_in", false);
                long j11 = data2.getLong("initial_warm_up_delay_time_ms", 0);
                long j12 = data2.getLong("warm_up_interval_ms", 0);
                StringBuilder sb4 = new StringBuilder("PredictorProvider:");
                String str = intern;
                sb4.append(str);
                sb4.append(": warm up enabled = ");
                sb4.append(z10);
                sb4.append(", initial delay = ");
                sb4.append(j11);
                sb4.append(", interval time = ");
                sb4.append(j12);
                try {
                    long j13 = j11;
                    ((Class) getCode.CancelReason(40 - TextUtils.indexOf("", '0'), 10024 - Color.red(0), (char) (Drawable.resolveOpacity(0, 0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb4.toString()});
                    if (z10) {
                        StringBuilder sb5 = new StringBuilder("PredictorProvider:");
                        sb5.append(str);
                        sb5.append(": warm up location input data VALID");
                        try {
                            ((Class) getCode.CancelReason(42 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0) + 10024, (char) (12278 - Color.green(0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb5.toString()});
                            geoComplyClientBluetoothListener = this;
                            j10 = j13;
                            arrayList.add(WarmUpLocationProvidersWorker.BuildConfig(geoComplyClientBluetoothListener.ClientDeviceConfigListenerNotFoundException, j10, str));
                            arrayList.add(IntervalWarmUpLocationProvidersWorker.valueOf(geoComplyClientBluetoothListener.ClientDeviceConfigListenerNotFoundException, j12, j12));
                            int i12 = remove + 91;
                            clear = i12 % 128;
                            int i13 = i12 % 2;
                        } catch (Throwable th3) {
                            if (cause2 != null) {
                                throw cause2;
                            }
                            throw th3;
                        }
                    } else {
                        geoComplyClientBluetoothListener = this;
                        j10 = j13;
                    }
                    if (!(!valueOf(data2, str))) {
                        int i14 = clear + 23;
                        remove = i14 % 128;
                        if ((i14 % 2 == 0 ? '\\' : 'S') != '\\') {
                            arrayList.add(PreScanWifiAPsWorker.valueOf(geoComplyClientBluetoothListener.ClientDeviceConfigListenerNotFoundException, str, j10));
                        } else {
                            arrayList.add(PreScanWifiAPsWorker.valueOf(geoComplyClientBluetoothListener.ClientDeviceConfigListenerNotFoundException, str, j10));
                            try {
                                throw null;
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                    return values(geoComplyClientBluetoothListener.BuildConfig.get(), arrayList, str, string, ExistingWorkPolicy.KEEP);
                } finally {
                    cause2 = th3.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                }
            }
        } finally {
            cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }

    public final boolean getCode(stopMyIpService.BuildConfig buildConfig, Data data) {
        int i10 = clear + 79;
        remove = i10 % 128;
        int i11 = i10 % 2;
        int i12 = AnonymousClass5.values[buildConfig.ordinal()];
        if (i12 == 1) {
            return getCode(data);
        }
        if (i12 == 2) {
            boolean put2 = put(data);
            int i13 = clear + 89;
            remove = i13 % 128;
            int i14 = i13 % 2;
            return put2;
        } else if (i12 != 3) {
            return false;
        } else {
            return getMessage(data);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x010b, code lost:
        r4 = new java.lang.Object[]{r14};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r14 = new java.lang.Object[2];
        r14[1] = r4;
        r14[0] = "PredictorProvider restart job {0} with screen info failed";
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16) + 41, android.view.MotionEvent.axisFromString("") + 10025, (char) (12278 - (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))))).getMethod("values", new java.lang.Class[]{r1, r0}).invoke((java.lang.Object) null, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0142, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0143, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0144, code lost:
        r0 = r14.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0148, code lost:
        if (r0 != null) goto L_0x014a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x014a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x014b, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0043, code lost:
        if (r2 != null) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0067, code lost:
        if (r2 != null) goto L_0x0069;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean getCode(com.geocomply.workmanager.datatypes.Data r14) {
        /*
            r13 = this;
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            int r2 = remove
            int r2 = r2 + 77
            int r3 = r2 % 128
            clear = r3
            r3 = 2
            int r2 = r2 % r3
            r4 = 73
            if (r2 == 0) goto L_0x0015
            r2 = 11
            goto L_0x0017
        L_0x0015:
            r2 = 73
        L_0x0017:
            java.lang.String r5 = ""
            java.lang.String r6 = ""
            java.lang.String r7 = "values"
            r8 = 0
            r9 = 1
            r10 = 0
            if (r2 == r4) goto L_0x0046
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 << 90
            int r2 = r2 + 82
            java.lang.Object[] r4 = new java.lang.Object[r9]
            BuildConfig(r8, r2, r8, r6, r4)
            r2 = r4[r10]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.String r14 = r14.getString(r2)
            java.util.HashMap<java.lang.String, com.geocomply.workmanager.WorkContinuation> r2 = r13.CancelReason
            java.lang.Object r2 = r2.get(r14)
            com.geocomply.workmanager.WorkContinuation r2 = (com.geocomply.workmanager.WorkContinuation) r2
            if (r2 == 0) goto L_0x010b
            goto L_0x0069
        L_0x0046:
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> 16
            int r2 = 127 - r2
            java.lang.Object[] r4 = new java.lang.Object[r9]
            BuildConfig(r8, r2, r8, r6, r4)
            r2 = r4[r10]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.String r14 = r14.getString(r2)
            java.util.HashMap<java.lang.String, com.geocomply.workmanager.WorkContinuation> r2 = r13.CancelReason
            java.lang.Object r2 = r2.get(r14)
            com.geocomply.workmanager.WorkContinuation r2 = (com.geocomply.workmanager.WorkContinuation) r2
            if (r2 == 0) goto L_0x010b
        L_0x0069:
            int r4 = clear
            int r4 = r4 + 21
            int r6 = r4 % 128
            remove = r6
            int r4 = r4 % r3
            if (r4 != 0) goto L_0x0076
            r4 = 0
            goto L_0x0077
        L_0x0076:
            r4 = 1
        L_0x0077:
            java.lang.String r6 = "PredictorProvider restart job {0} with screen info : "
            if (r4 == r9) goto L_0x00c3
            boolean r2 = r2.startWorkContinuation()
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r4 = r6.concat(r4)
            java.lang.Object[] r6 = new java.lang.Object[r10]
            r6[r9] = r14
            java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x00ba }
            r14[r9] = r6     // Catch:{ all -> 0x00ba }
            r14[r10] = r4     // Catch:{ all -> 0x00ba }
            r11 = 0
            int r4 = android.widget.ExpandableListView.getPackedPositionChild(r11)     // Catch:{ all -> 0x00ba }
            int r4 = 40 - r4
            int r6 = android.view.KeyEvent.normalizeMetaState(r10)     // Catch:{ all -> 0x00ba }
            int r6 = 10024 - r6
            int r5 = android.text.TextUtils.getOffsetBefore(r5, r10)     // Catch:{ all -> 0x00ba }
            int r5 = 12278 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x00ba }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r5)     // Catch:{ all -> 0x00ba }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00ba }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x00ba }
            r3[r10] = r1     // Catch:{ all -> 0x00ba }
            r3[r9] = r0     // Catch:{ all -> 0x00ba }
            java.lang.reflect.Method r0 = r4.getMethod(r7, r3)     // Catch:{ all -> 0x00ba }
            r0.invoke(r8, r14)     // Catch:{ all -> 0x00ba }
            goto L_0x0101
        L_0x00ba:
            r14 = move-exception
            java.lang.Throwable r0 = r14.getCause()
            if (r0 == 0) goto L_0x00c2
            throw r0
        L_0x00c2:
            throw r14
        L_0x00c3:
            boolean r2 = r2.startWorkContinuation()
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r4 = r6.concat(r4)
            java.lang.Object[] r5 = new java.lang.Object[r9]
            r5[r10] = r14
            java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0102 }
            r14[r9] = r5     // Catch:{ all -> 0x0102 }
            r14[r10] = r4     // Catch:{ all -> 0x0102 }
            int r4 = android.view.View.MeasureSpec.getMode(r10)     // Catch:{ all -> 0x0102 }
            int r4 = r4 + 41
            int r5 = android.view.View.resolveSizeAndState(r10, r10, r10)     // Catch:{ all -> 0x0102 }
            int r5 = r5 + 10024
            int r6 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0102 }
            int r6 = r6 >> 16
            int r6 = 12278 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x0102 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r6)     // Catch:{ all -> 0x0102 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0102 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x0102 }
            r3[r10] = r1     // Catch:{ all -> 0x0102 }
            r3[r9] = r0     // Catch:{ all -> 0x0102 }
            java.lang.reflect.Method r0 = r4.getMethod(r7, r3)     // Catch:{ all -> 0x0102 }
            r0.invoke(r8, r14)     // Catch:{ all -> 0x0102 }
        L_0x0101:
            return r2
        L_0x0102:
            r14 = move-exception
            java.lang.Throwable r0 = r14.getCause()
            if (r0 == 0) goto L_0x010a
            throw r0
        L_0x010a:
            throw r14
        L_0x010b:
            java.lang.String r2 = "PredictorProvider restart job {0} with screen info failed"
            java.lang.Object[] r4 = new java.lang.Object[r9]
            r4[r10] = r14
            java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
            r14[r9] = r4     // Catch:{ all -> 0x0143 }
            r14[r10] = r2     // Catch:{ all -> 0x0143 }
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0143 }
            int r2 = r2 >> 16
            int r2 = r2 + 41
            int r4 = android.view.MotionEvent.axisFromString(r5)     // Catch:{ all -> 0x0143 }
            int r4 = r4 + 10025
            float r5 = android.util.TypedValue.complexToFloat(r10)     // Catch:{ all -> 0x0143 }
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = 12278 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x0143 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x0143 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0143 }
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x0143 }
            r3[r10] = r1     // Catch:{ all -> 0x0143 }
            r3[r9] = r0     // Catch:{ all -> 0x0143 }
            java.lang.reflect.Method r0 = r2.getMethod(r7, r3)     // Catch:{ all -> 0x0143 }
            r0.invoke(r8, r14)     // Catch:{ all -> 0x0143 }
            return r10
        L_0x0143:
            r14 = move-exception
            java.lang.Throwable r0 = r14.getCause()
            if (r0 == 0) goto L_0x014b
            throw r0
        L_0x014b:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientBluetoothListener.getCode(com.geocomply.workmanager.datatypes.Data):boolean");
    }

    private static boolean valueOf(Data data, String str) {
        Throwable cause;
        Class<String> cls = String.class;
        boolean z10 = data.getBoolean("android_scan_wifi_enabled", false);
        boolean z11 = data.getBoolean("android_pre_scan_wifi_enabled", false);
        long j10 = (long) data.getInt("android_pre_scan_wifi_timeout", 0);
        StringBuilder sb2 = new StringBuilder("PredictorProvider:");
        sb2.append(str);
        sb2.append(": scan wifi enabled = ");
        sb2.append(z10);
        sb2.append(", pre-scan wifi enabled = ");
        sb2.append(z11);
        sb2.append(", pre-scan timeout = ");
        sb2.append(j10);
        try {
            ((Class) getCode.CancelReason(41 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 10024, (char) (12278 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            if (!(!z10)) {
                int i10 = remove + 73;
                int i11 = i10 % 128;
                clear = i11;
                int i12 = i10 % 2;
                if (z11) {
                    int i13 = i11 + 13;
                    remove = i13 % 128;
                    int i14 = i13 % 2;
                    if (j10 > 0) {
                        StringBuilder sb3 = new StringBuilder("PredictorProvider:");
                        sb3.append(str);
                        sb3.append(": pre-scan wifi input data VALID");
                        try {
                            ((Class) getCode.CancelReason(41 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.lastIndexOf("", '0', 0, 0) + 10025, (char) (12278 - View.MeasureSpec.makeMeasureSpec(0, 0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb3.toString()});
                            int i15 = remove + 87;
                            clear = i15 % 128;
                            if ((i15 % 2 != 0 ? ':' : '>') == '>') {
                                return true;
                            }
                            int i16 = 99 / 0;
                            return true;
                        } catch (Throwable th2) {
                            if (cause != null) {
                                throw cause;
                            }
                            throw th2;
                        }
                    }
                }
            }
            return false;
        } finally {
            cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig(int[] r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.Object[] r10) {
        /*
            if (r9 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r9 = r9.getBytes(r0)
        L_0x0008:
            byte[] r9 = (byte[]) r9
            if (r8 == 0) goto L_0x0010
            char[] r8 = r8.toCharArray()
        L_0x0010:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.getWorkInfosLiveData.CancelReason
            monitor-enter(r0)
            char[] r1 = CustomFields     // Catch:{ all -> 0x00a9 }
            int r2 = put     // Catch:{ all -> 0x00a9 }
            boolean r3 = getMessage     // Catch:{ all -> 0x00a9 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r6 = r9.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0025:
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r8 >= r3) goto L_0x0042
            int r8 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            byte r3 = r9[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r8] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0025
        L_0x0042:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x004b:
            boolean r9 = fromCode     // Catch:{ all -> 0x00a9 }
            if (r9 == 0) goto L_0x007c
            int r6 = r8.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r6     // Catch:{ all -> 0x00a9 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0056:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x0073
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            char r3 = r8[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r6[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r7.<init>(r6)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r7
            return
        L_0x007c:
            int r8 = r6.length     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.BuildConfig = r8     // Catch:{ all -> 0x00a9 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x00a9 }
            com.geocomply.internal.getWorkInfosLiveData.values = r4     // Catch:{ all -> 0x00a9 }
        L_0x0083:
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            if (r9 >= r3) goto L_0x00a0
            int r9 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = com.geocomply.internal.getWorkInfosLiveData.BuildConfig     // Catch:{ all -> 0x00a9 }
            int r3 = r3 + -1
            int r5 = com.geocomply.internal.getWorkInfosLiveData.values     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r5
            r3 = r6[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x00a9 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x00a9 }
            r8[r9] = r3     // Catch:{ all -> 0x00a9 }
            int r5 = r5 + 1
            com.geocomply.internal.getWorkInfosLiveData.values = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x0083
        L_0x00a0:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x00a9 }
            r6.<init>(r8)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a9 }
            r10[r4] = r6
            return
        L_0x00a9:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientBluetoothListener.BuildConfig(int[], int, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }

    @Nullable
    private UUID values(Context context, List<OneTimeWorkRequest> list, String str, String str2, ExistingWorkPolicy existingWorkPolicy) {
        Class<String> cls = String.class;
        int i10 = clear + 115;
        remove = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = true;
        if (context == null) {
            StringBuilder sb2 = new StringBuilder("PredictorProvider:");
            sb2.append(str);
            sb2.append(": No workers is scheduled because context is null");
            try {
                ((Class) getCode.CancelReason(KeyEvent.getDeadChar(0, 0) + 41, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 10024, (char) (-16764938 - Color.rgb(0, 0, 0)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
                return null;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else if (list.isEmpty()) {
            StringBuilder sb3 = new StringBuilder("PredictorProvider:");
            sb3.append(str);
            sb3.append(": No workers is scheduled because work requests are empty");
            try {
                ((Class) getCode.CancelReason(((Process.getThreadPriority(0) + 20) >> 6) + 41, 10025 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (char) (12278 - (ViewConfiguration.getDoubleTapTimeout() >> 16)))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb3.toString()});
                int i12 = remove + 67;
                clear = i12 % 128;
                if (i12 % 2 != 0) {
                    z10 = false;
                }
                if (z10) {
                    return null;
                }
                throw null;
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        } else {
            WorkManager instance = WorkManager.getInstance(context);
            OneTimeWorkRequest code = BaseFinalStageWorker.getCode();
            WorkContinuation then = instance.beginUniqueWork(str2, existingWorkPolicy, list).then(code);
            then.enqueue();
            UUID id2 = code.getId();
            StringBuilder sb4 = new StringBuilder("PredictorProvider:");
            sb4.append(str);
            sb4.append(": schedule a worker with ID = ");
            sb4.append(id2.toString());
            try {
                ((Class) getCode.CancelReason(41 - Gravity.getAbsoluteGravity(0, 0), View.resolveSize(0, 0) + 10024, (char) (Drawable.resolveOpacity(0, 0) + 12278))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb4.toString()});
                this.CancelReason.put(id2.toString(), then);
                return id2;
            } catch (Throwable th4) {
                Throwable cause3 = th4.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th4;
            }
        }
    }
}
