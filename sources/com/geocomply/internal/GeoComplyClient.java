package com.geocomply.internal;

import android.graphics.PointF;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class GeoComplyClient<Params> implements Runnable {
    private static char BuildConfig = '\u0000';
    private static char ClientDeviceConfigListenerNotFoundException = '\u0000';
    private static char fromCode = '\u0000';
    private static int getMessage = 0;
    private static int keySet = 1;
    private static char put;
    private ExecutorService CancelReason;
    public Params[] CustomFields;
    private Callable<valueOf> getCode;
    private int valueOf = 30000;
    private String values;

    public static class valueOf {
        private boolean CancelReason = false;
    }

    static {
        values();
        Object[] objArr = new Object[1];
        valueOf("䮀ꩍ㢤괢⠖⡛聐꽣췿毻", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 10, objArr);
        String str = (String) objArr[0];
        int i10 = getMessage + 21;
        keySet = i10 % 128;
        int i11 = i10 % 2;
    }

    @SafeVarargs
    public GeoComplyClient(Params... paramsArr) {
        Object[] objArr = new Object[1];
        valueOf("渺墄餄쬍宕", AndroidCharacter.getMirror('0') - '*', objArr);
        this.values = ((String) objArr[0]).intern();
        valueOf(paramsArr);
    }

    private GeoComplyClient valueOf(Params... paramsArr) {
        int i10 = keySet + 7;
        int i11 = i10 % 128;
        getMessage = i11;
        int i12 = i10 % 2;
        this.CustomFields = paramsArr;
        int i13 = i11 + 59;
        keySet = i13 % 128;
        if ((i13 % 2 == 0 ? (char) 21 : 3) != 21) {
            return this;
        }
        throw null;
    }

    static void values() {
        BuildConfig = 28539;
        fromCode = 15123;
        ClientDeviceConfigListenerNotFoundException = 50991;
        put = 36245;
    }

    public final GeoComplyClient<Params> BuildConfig(String str) {
        int i10 = getMessage + 95;
        keySet = i10 % 128;
        int i11 = i10 % 2;
        if (!TextUtils.isEmpty(str)) {
            this.values = str;
            int i12 = getMessage + 17;
            keySet = i12 % 128;
            int i13 = i12 % 2;
            return this;
        }
        Object[] objArr = new Object[1];
        valueOf("⠖⡛聐꽣췿毻酖켠쇱뿆⪠蠐ᨉ曎崂뿔坦˒臏爡브훸順䦃㴁졢眦⪇徴͑띉囥?", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, objArr);
        throw new IllegalArgumentException(((String) objArr[0]).intern());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        if (r5 > 0) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
        r1 = new java.lang.Object[1];
        valueOf("⠖⡛聐꽣췿毻뻼㙽뚅⻉櫯ᣖ䲐໭窈㿞臏爡ዂᆫ惷ᑲ▨㞫捔㳘뻼㙽獆遾崂뿔ꨞǾ", (android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 37, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0046, code lost:
        throw new java.lang.IllegalArgumentException(((java.lang.String) r1[0]).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        if (r5 > 0) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.geocomply.internal.GeoComplyClient<Params> CancelReason(int r5) {
        /*
            r4 = this;
            int r0 = getMessage
            int r1 = r0 + 45
            int r2 = r1 % 128
            keySet = r2
            int r1 = r1 % 2
            r2 = 27
            if (r1 != 0) goto L_0x0011
            r1 = 27
            goto L_0x0013
        L_0x0011:
            r1 = 49
        L_0x0013:
            r3 = 0
            if (r1 == r2) goto L_0x0019
            if (r5 <= 0) goto L_0x0029
            goto L_0x001e
        L_0x0019:
            r1 = 62
            int r1 = r1 / r3
            if (r5 <= 0) goto L_0x0029
        L_0x001e:
            r4.valueOf = r5
            int r0 = r0 + 51
            int r5 = r0 % 128
            keySet = r5
            int r0 = r0 % 2
            return r4
        L_0x0029:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            int r0 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r0 = r0 >> 16
            int r0 = r0 + 37
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "⠖⡛聐꽣췿毻뻼㙽뚅⻉櫯ᣖ䲐໭窈㿞臏爡ዂᆫ惷ᑲ▨㞫捔㳘뻼㙽獆遾崂뿔ꨞǾ"
            valueOf(r2, r0, r1)
            r0 = r1[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r5.<init>(r0)
            throw r5
        L_0x0047:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClient.CancelReason(int):com.geocomply.internal.GeoComplyClient");
    }

    /* access modifiers changed from: package-private */
    public final void getCode(ExecutorService executorService) {
        int i10 = getMessage;
        int i11 = i10 + 125;
        keySet = i11 % 128;
        char c10 = i11 % 2 == 0 ? '0' : '=';
        this.CancelReason = executorService;
        if (c10 != '0') {
            int i12 = i10 + 59;
            keySet = i12 % 128;
            int i13 = i12 % 2;
            return;
        }
        throw null;
    }

    public final synchronized void run() {
        boolean z10;
        int i10 = getMessage + 37;
        keySet = i10 % 128;
        if (i10 % 2 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            try {
                try {
                    this.CancelReason.submit(getCode()).get((long) CancelReason(), TimeUnit.MILLISECONDS);
                    View.MeasureSpec.makeMeasureSpec(0, 0);
                } catch (TimeoutException unused) {
                    PointF.length(0.0f, 0.0f);
                } catch (Exception e10) {
                    KeyEvent.getMaxKeyCode();
                    e10.getMessage();
                }
            } catch (Exception unused2) {
            }
        } else {
            this.CancelReason.submit(getCode()).get((long) CancelReason(), TimeUnit.MILLISECONDS);
            View.MeasureSpec.makeMeasureSpec(1, 0);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr = new Object[1];
        valueOf("⠖⡛聐꽣췿毻뫢龯", Gravity.getAbsoluteGravity(0, 0) + 7, objArr);
        sb2.append(((String) objArr[0]).intern());
        sb2.append(BuildConfig());
        String obj = sb2.toString();
        int i10 = getMessage + 123;
        keySet = i10 % 128;
        int i11 = i10 % 2;
        return obj;
    }

    public abstract valueOf valueOf();

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        if (r3.getCode == null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0014, code lost:
        if (r3.getCode == null) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.concurrent.Callable<com.geocomply.internal.GeoComplyClient.valueOf> getCode() {
        /*
            r3 = this;
            int r0 = getMessage
            int r0 = r0 + 117
            int r1 = r0 % 128
            keySet = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L_0x000f
            r0 = 0
            goto L_0x0010
        L_0x000f:
            r0 = 1
        L_0x0010:
            if (r0 == 0) goto L_0x0017
            java.util.concurrent.Callable<com.geocomply.internal.GeoComplyClient$valueOf> r0 = r3.getCode
            if (r0 != 0) goto L_0x0025
            goto L_0x001e
        L_0x0017:
            java.util.concurrent.Callable<com.geocomply.internal.GeoComplyClient$valueOf> r0 = r3.getCode
            r2 = 59
            int r2 = r2 / r1
            if (r0 != 0) goto L_0x0025
        L_0x001e:
            com.geocomply.internal.GeoComplyClient$1 r0 = new com.geocomply.internal.GeoComplyClient$1
            r0.<init>()
            r3.getCode = r0
        L_0x0025:
            java.util.concurrent.Callable<com.geocomply.internal.GeoComplyClient$valueOf> r0 = r3.getCode
            int r1 = keySet
            int r1 = r1 + 31
            int r2 = r1 % 128
            getMessage = r2
            int r1 = r1 % 2
            return r0
        L_0x0032:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClient.getCode():java.util.concurrent.Callable");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(java.lang.String r12, int r13, java.lang.Object[] r14) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.geocomply.internal.enqueue.values
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x0075 }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x0075 }
            r2 = 0
            com.geocomply.internal.enqueue.BuildConfig = r2     // Catch:{ all -> 0x0075 }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x0075 }
        L_0x0014:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            int r5 = r12.length     // Catch:{ all -> 0x0075 }
            if (r4 >= r5) goto L_0x006c
            char r5 = r12[r4]     // Catch:{ all -> 0x0075 }
            r3[r2] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x0075 }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x0075 }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = 0
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005b
            char r7 = r3[r5]     // Catch:{ all -> 0x0075 }
            char r8 = r3[r2]     // Catch:{ all -> 0x0075 }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = put     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = fromCode     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x0075 }
            r3[r5] = r7     // Catch:{ all -> 0x0075 }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = BuildConfig     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x0075 }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x0075 }
            r3[r2] = r7     // Catch:{ all -> 0x0075 }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            int r4 = com.geocomply.internal.enqueue.BuildConfig     // Catch:{ all -> 0x0075 }
            char r6 = r3[r2]     // Catch:{ all -> 0x0075 }
            r1[r4] = r6     // Catch:{ all -> 0x0075 }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x0075 }
            r1[r6] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 2
            com.geocomply.internal.enqueue.BuildConfig = r4     // Catch:{ all -> 0x0075 }
            goto L_0x0014
        L_0x006c:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0075 }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x0075 }
            monitor-exit(r0)     // Catch:{ all -> 0x0075 }
            r14[r2] = r12
            return
        L_0x0075:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClient.valueOf(java.lang.String, int, java.lang.Object[]):void");
    }

    private String BuildConfig() {
        int i10 = getMessage + 95;
        keySet = i10 % 128;
        int i11 = i10 % 2;
        String str = this.values;
        Object[] objArr = new Object[1];
        valueOf("渺墄餄쬍宕", 6 - View.resolveSizeAndState(0, 0, 0), objArr);
        if (!str.equalsIgnoreCase(((String) objArr[0]).intern())) {
            return this.values;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.values);
        Object[] objArr2 = new Object[1];
        valueOf("鐄퉊", -TextUtils.lastIndexOf("", '0', 0, 0), objArr2);
        sb2.append(((String) objArr2[0]).intern());
        sb2.append(hashCode());
        String obj = sb2.toString();
        int i12 = getMessage + 21;
        keySet = i12 % 128;
        int i13 = i12 % 2;
        return obj;
    }

    private int CancelReason() {
        int i10 = getMessage;
        int i11 = i10 + 59;
        keySet = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = this.valueOf;
            int i13 = i10 + 25;
            keySet = i13 % 128;
            int i14 = i13 % 2;
            return i12;
        }
        throw null;
    }
}
