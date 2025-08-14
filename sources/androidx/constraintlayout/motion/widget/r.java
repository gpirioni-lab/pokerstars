package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.d;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.i;
import androidx.constraintlayout.widget.k;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n1.c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class r {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final p f3518a;

    /* renamed from: b  reason: collision with root package name */
    k f3519b = null;

    /* renamed from: c  reason: collision with root package name */
    b f3520c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3521d = false;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<b> f3522e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private b f3523f = null;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<b> f3524g = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public SparseArray<d> f3525h = new SparseArray<>();

    /* renamed from: i  reason: collision with root package name */
    private HashMap<String, Integer> f3526i = new HashMap<>();

    /* renamed from: j  reason: collision with root package name */
    private SparseIntArray f3527j = new SparseIntArray();

    /* renamed from: k  reason: collision with root package name */
    private boolean f3528k = false;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f3529l = 400;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public int f3530m = 0;

    /* renamed from: n  reason: collision with root package name */
    private MotionEvent f3531n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f3532o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f3533p = false;

    /* renamed from: q  reason: collision with root package name */
    private p.f f3534q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f3535r;

    /* renamed from: s  reason: collision with root package name */
    final v f3536s;

    /* renamed from: t  reason: collision with root package name */
    float f3537t;

    /* renamed from: u  reason: collision with root package name */
    float f3538u;

    class a implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f3539a;

        a(r rVar, c cVar) {
            this.f3539a = cVar;
        }

        public float getInterpolation(float f10) {
            return (float) this.f3539a.a((double) f10);
        }
    }

    r(Context context, p pVar, int i10) {
        this.f3518a = pVar;
        this.f3536s = new v(pVar);
        G(context, i10);
        SparseArray<d> sparseArray = this.f3525h;
        int i11 = h.f3852a;
        sparseArray.put(i11, new d());
        this.f3526i.put("motion_base", Integer.valueOf(i11));
    }

    private boolean E(int i10) {
        int i11 = this.f3527j.get(i10);
        int size = this.f3527j.size();
        while (i11 > 0) {
            if (i11 == i10) {
                return true;
            }
            int i12 = size - 1;
            if (size < 0) {
                return true;
            }
            i11 = this.f3527j.get(i11);
            size = i12;
        }
        return false;
    }

    private boolean F() {
        return this.f3534q != null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void G(android.content.Context r9, int r10) {
        /*
            r8 = this;
            android.content.res.Resources r0 = r9.getResources()
            android.content.res.XmlResourceParser r0 = r0.getXml(r10)
            r1 = 0
            int r2 = r0.getEventType()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x000d:
            r3 = 1
            if (r2 == r3) goto L_0x0174
            if (r2 == 0) goto L_0x0162
            r4 = 2
            if (r2 == r4) goto L_0x0017
            goto L_0x0165
        L_0x0017:
            java.lang.String r2 = r0.getName()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            boolean r5 = r8.f3528k     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r5 == 0) goto L_0x0035
            java.io.PrintStream r5 = java.lang.System.out     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r6.<init>()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r7 = "parsing = "
            r6.append(r7)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r6.append(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r6 = r6.toString()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r5.println(r6)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x0035:
            int r5 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r6 = "MotionScene"
            r7 = -1
            switch(r5) {
                case -1349929691: goto L_0x009a;
                case -1239391468: goto L_0x008f;
                case -687739768: goto L_0x0085;
                case 61998586: goto L_0x007a;
                case 269306229: goto L_0x0071;
                case 312750793: goto L_0x0067;
                case 327855227: goto L_0x005d;
                case 793277014: goto L_0x0055;
                case 1382829617: goto L_0x004b;
                case 1942574248: goto L_0x0041;
                default: goto L_0x003f;
            }
        L_0x003f:
            goto L_0x00a4
        L_0x0041:
            java.lang.String r3 = "include"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 6
            goto L_0x00a5
        L_0x004b:
            java.lang.String r3 = "StateSet"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 4
            goto L_0x00a5
        L_0x0055:
            boolean r2 = r2.equals(r6)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 0
            goto L_0x00a5
        L_0x005d:
            java.lang.String r3 = "OnSwipe"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 2
            goto L_0x00a5
        L_0x0067:
            java.lang.String r3 = "OnClick"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 3
            goto L_0x00a5
        L_0x0071:
            java.lang.String r4 = "Transition"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            goto L_0x00a5
        L_0x007a:
            java.lang.String r3 = "ViewTransition"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 9
            goto L_0x00a5
        L_0x0085:
            java.lang.String r3 = "Include"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 7
            goto L_0x00a5
        L_0x008f:
            java.lang.String r3 = "KeyFrameSet"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 8
            goto L_0x00a5
        L_0x009a:
            java.lang.String r3 = "ConstraintSet"
            boolean r2 = r2.equals(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r2 == 0) goto L_0x00a4
            r3 = 5
            goto L_0x00a5
        L_0x00a4:
            r3 = -1
        L_0x00a5:
            switch(r3) {
                case 0: goto L_0x015e;
                case 1: goto L_0x011c;
                case 2: goto L_0x00e0;
                case 3: goto L_0x00d9;
                case 4: goto L_0x00d0;
                case 5: goto L_0x00cb;
                case 6: goto L_0x00c6;
                case 7: goto L_0x00c6;
                case 8: goto L_0x00b6;
                case 9: goto L_0x00aa;
                default: goto L_0x00a8;
            }     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x00a8:
            goto L_0x0165
        L_0x00aa:
            androidx.constraintlayout.motion.widget.u r2 = new androidx.constraintlayout.motion.widget.u     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r2.<init>(r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            androidx.constraintlayout.motion.widget.v r3 = r8.f3536s     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r3.a(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x00b6:
            androidx.constraintlayout.motion.widget.g r2 = new androidx.constraintlayout.motion.widget.g     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r2.<init>(r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r1 == 0) goto L_0x0165
            java.util.ArrayList r3 = r1.f3550k     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r3.add(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x00c6:
            r8.J(r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x00cb:
            r8.H(r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x00d0:
            androidx.constraintlayout.widget.k r2 = new androidx.constraintlayout.widget.k     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r2.<init>(r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r8.f3519b = r2     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x00d9:
            if (r1 == 0) goto L_0x0165
            r1.s(r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x00e0:
            if (r1 != 0) goto L_0x010f
            android.content.res.Resources r2 = r9.getResources()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r2 = r2.getResourceEntryName(r10)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            int r3 = r0.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r5 = " OnSwipe ("
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r4.append(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r2 = ".xml:"
            r4.append(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r4.append(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r2 = ")"
            r4.append(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            java.lang.String r2 = r4.toString()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            android.util.Log.v(r6, r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x010f:
            if (r1 == 0) goto L_0x0165
            androidx.constraintlayout.motion.widget.s r2 = new androidx.constraintlayout.motion.widget.s     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            androidx.constraintlayout.motion.widget.p r3 = r8.f3518a     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r2.<init>(r9, r3, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            androidx.constraintlayout.motion.widget.s unused = r1.f3551l = r2     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x011c:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r1 = r8.f3522e     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            androidx.constraintlayout.motion.widget.r$b r2 = new androidx.constraintlayout.motion.widget.r$b     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r2.<init>(r8, r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r1.add(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            androidx.constraintlayout.motion.widget.r$b r1 = r8.f3520c     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r1 != 0) goto L_0x0143
            boolean r1 = r2.f3541b     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r1 != 0) goto L_0x0143
            r8.f3520c = r2     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            androidx.constraintlayout.motion.widget.s r1 = r2.f3551l     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r1 == 0) goto L_0x0143
            androidx.constraintlayout.motion.widget.r$b r1 = r8.f3520c     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            androidx.constraintlayout.motion.widget.s r1 = r1.f3551l     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            boolean r3 = r8.f3535r     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r1.x(r3)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x0143:
            boolean r1 = r2.f3541b     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r1 == 0) goto L_0x015c
            int r1 = r2.f3542c     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            if (r1 != r7) goto L_0x0152
            r8.f3523f = r2     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0157
        L_0x0152:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r1 = r8.f3524g     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r1.add(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x0157:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r1 = r8.f3522e     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            r1.remove(r2)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x015c:
            r1 = r2
            goto L_0x0165
        L_0x015e:
            r8.K(r9, r0)     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x0165
        L_0x0162:
            r0.getName()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
        L_0x0165:
            int r2 = r0.next()     // Catch:{ XmlPullParserException -> 0x0170, IOException -> 0x016b }
            goto L_0x000d
        L_0x016b:
            r9 = move-exception
            r9.printStackTrace()
            goto L_0x0174
        L_0x0170:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0174:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.r.G(android.content.Context, int):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int H(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15) {
        /*
            r13 = this;
            androidx.constraintlayout.widget.d r0 = new androidx.constraintlayout.widget.d
            r0.<init>()
            r1 = 0
            r0.L(r1)
            int r2 = r15.getAttributeCount()
            r3 = -1
            r4 = 0
            r5 = -1
            r6 = -1
        L_0x0011:
            r7 = 1
            if (r4 >= r2) goto L_0x00e9
            java.lang.String r8 = r15.getAttributeName(r4)
            java.lang.String r9 = r15.getAttributeValue(r4)
            boolean r10 = r13.f3528k
            if (r10 == 0) goto L_0x0036
            java.io.PrintStream r10 = java.lang.System.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "id string = "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            r10.println(r11)
        L_0x0036:
            r8.hashCode()
            int r10 = r8.hashCode()
            r11 = 2
            switch(r10) {
                case -1496482599: goto L_0x0059;
                case -1153153640: goto L_0x004e;
                case 3355: goto L_0x0043;
                default: goto L_0x0041;
            }
        L_0x0041:
            r8 = -1
            goto L_0x0063
        L_0x0043:
            java.lang.String r10 = "id"
            boolean r8 = r8.equals(r10)
            if (r8 != 0) goto L_0x004c
            goto L_0x0041
        L_0x004c:
            r8 = 2
            goto L_0x0063
        L_0x004e:
            java.lang.String r10 = "constraintRotate"
            boolean r8 = r8.equals(r10)
            if (r8 != 0) goto L_0x0057
            goto L_0x0041
        L_0x0057:
            r8 = 1
            goto L_0x0063
        L_0x0059:
            java.lang.String r10 = "deriveConstraintsFrom"
            boolean r8 = r8.equals(r10)
            if (r8 != 0) goto L_0x0062
            goto L_0x0041
        L_0x0062:
            r8 = 0
        L_0x0063:
            switch(r8) {
                case 0: goto L_0x00e1;
                case 1: goto L_0x0081;
                case 2: goto L_0x0068;
                default: goto L_0x0066;
            }
        L_0x0066:
            goto L_0x00e5
        L_0x0068:
            int r5 = r13.p(r14, r9)
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r13.f3526i
            java.lang.String r8 = W(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r7.put(r8, r9)
            java.lang.String r7 = androidx.constraintlayout.motion.widget.a.b(r14, r5)
            r0.f3740b = r7
            goto L_0x00e5
        L_0x0081:
            int r8 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x0089 }
            r0.f3742d = r8     // Catch:{ NumberFormatException -> 0x0089 }
            goto L_0x00e5
        L_0x0089:
            r9.hashCode()
            int r8 = r9.hashCode()
            r10 = 4
            r12 = 3
            switch(r8) {
                case -768416914: goto L_0x00c4;
                case 3317767: goto L_0x00b9;
                case 3387192: goto L_0x00ae;
                case 108511772: goto L_0x00a3;
                case 1954540437: goto L_0x0098;
                default: goto L_0x0096;
            }
        L_0x0096:
            r8 = -1
            goto L_0x00ce
        L_0x0098:
            java.lang.String r8 = "x_right"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00a1
            goto L_0x0096
        L_0x00a1:
            r8 = 4
            goto L_0x00ce
        L_0x00a3:
            java.lang.String r8 = "right"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00ac
            goto L_0x0096
        L_0x00ac:
            r8 = 3
            goto L_0x00ce
        L_0x00ae:
            java.lang.String r8 = "none"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00b7
            goto L_0x0096
        L_0x00b7:
            r8 = 2
            goto L_0x00ce
        L_0x00b9:
            java.lang.String r8 = "left"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00c2
            goto L_0x0096
        L_0x00c2:
            r8 = 1
            goto L_0x00ce
        L_0x00c4:
            java.lang.String r8 = "x_left"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00cd
            goto L_0x0096
        L_0x00cd:
            r8 = 0
        L_0x00ce:
            switch(r8) {
                case 0: goto L_0x00de;
                case 1: goto L_0x00db;
                case 2: goto L_0x00d8;
                case 3: goto L_0x00d5;
                case 4: goto L_0x00d2;
                default: goto L_0x00d1;
            }
        L_0x00d1:
            goto L_0x00e5
        L_0x00d2:
            r0.f3742d = r12
            goto L_0x00e5
        L_0x00d5:
            r0.f3742d = r7
            goto L_0x00e5
        L_0x00d8:
            r0.f3742d = r1
            goto L_0x00e5
        L_0x00db:
            r0.f3742d = r11
            goto L_0x00e5
        L_0x00de:
            r0.f3742d = r10
            goto L_0x00e5
        L_0x00e1:
            int r6 = r13.p(r14, r9)
        L_0x00e5:
            int r4 = r4 + 1
            goto L_0x0011
        L_0x00e9:
            if (r5 == r3) goto L_0x0103
            androidx.constraintlayout.motion.widget.p r1 = r13.f3518a
            int r1 = r1.H
            if (r1 == 0) goto L_0x00f4
            r0.N(r7)
        L_0x00f4:
            r0.y(r14, r15)
            if (r6 == r3) goto L_0x00fe
            android.util.SparseIntArray r14 = r13.f3527j
            r14.put(r5, r6)
        L_0x00fe:
            android.util.SparseArray<androidx.constraintlayout.widget.d> r14 = r13.f3525h
            r14.put(r5, r0)
        L_0x0103:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.r.H(android.content.Context, org.xmlpull.v1.XmlPullParser):int");
    }

    /* access modifiers changed from: private */
    public int I(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return H(context, xml);
                }
            }
            return -1;
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
            return -1;
        } catch (IOException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    private void J(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.Ea);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == i.Fa) {
                I(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void K(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.K8);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == i.L8) {
                int i11 = obtainStyledAttributes.getInt(index, this.f3529l);
                this.f3529l = i11;
                if (i11 < 8) {
                    this.f3529l = 8;
                }
            } else if (index == i.M8) {
                this.f3530m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void O(int i10, p pVar) {
        d dVar = this.f3525h.get(i10);
        dVar.f3741c = dVar.f3740b;
        int i11 = this.f3527j.get(i10);
        if (i11 > 0) {
            O(i11, pVar);
            d dVar2 = this.f3525h.get(i11);
            if (dVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + a.b(this.f3518a.getContext(), i11));
                return;
            }
            dVar.f3741c += "/" + dVar2.f3741c;
            dVar.G(dVar2);
        } else {
            dVar.f3741c += "  layout";
            dVar.F(pVar);
        }
        dVar.h(dVar);
    }

    public static String W(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(indexOf + 1);
    }

    private int p(Context context, String str) {
        int i10;
        if (str.contains("/")) {
            i10 = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), TtmlNode.ATTR_ID, context.getPackageName());
            if (this.f3528k) {
                PrintStream printStream = System.out;
                printStream.println("id getMap res = " + i10);
            }
        } else {
            i10 = -1;
        }
        if (i10 != -1) {
            return i10;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return i10;
    }

    private int v(int i10) {
        int c10;
        k kVar = this.f3519b;
        if (kVar == null || (c10 = kVar.c(i10, -1, -1)) == -1) {
            return i10;
        }
        return c10;
    }

    /* access modifiers changed from: package-private */
    public float A() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0.0f;
        }
        return this.f3520c.f3551l.o();
    }

    /* access modifiers changed from: package-private */
    public int B() {
        b bVar = this.f3520c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f3543d;
    }

    public b C(int i10) {
        Iterator<b> it = this.f3522e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f3540a == i10) {
                return next;
            }
        }
        return null;
    }

    public List<b> D(int i10) {
        int v10 = v(i10);
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = this.f3522e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f3543d == v10 || next.f3542c == v10) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public void L(float f10, float f11) {
        b bVar = this.f3520c;
        if (bVar != null && bVar.f3551l != null) {
            this.f3520c.f3551l.u(f10, f11);
        }
    }

    /* access modifiers changed from: package-private */
    public void M(float f10, float f11) {
        b bVar = this.f3520c;
        if (bVar != null && bVar.f3551l != null) {
            this.f3520c.f3551l.v(f10, f11);
        }
    }

    /* access modifiers changed from: package-private */
    public void N(MotionEvent motionEvent, int i10, p pVar) {
        p.f fVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f3534q == null) {
            this.f3534q = this.f3518a.u();
        }
        this.f3534q.b(motionEvent);
        if (i10 != -1) {
            int action = motionEvent.getAction();
            boolean z10 = false;
            if (action == 0) {
                this.f3537t = motionEvent.getRawX();
                this.f3538u = motionEvent.getRawY();
                this.f3531n = motionEvent;
                this.f3532o = false;
                if (this.f3520c.f3551l != null) {
                    RectF f10 = this.f3520c.f3551l.f(this.f3518a, rectF);
                    if (f10 == null || f10.contains(this.f3531n.getX(), this.f3531n.getY())) {
                        RectF p10 = this.f3520c.f3551l.p(this.f3518a, rectF);
                        if (p10 == null || p10.contains(this.f3531n.getX(), this.f3531n.getY())) {
                            this.f3533p = false;
                        } else {
                            this.f3533p = true;
                        }
                        this.f3520c.f3551l.w(this.f3537t, this.f3538u);
                        return;
                    }
                    this.f3531n = null;
                    this.f3532o = true;
                    return;
                }
                return;
            } else if (action == 2 && !this.f3532o) {
                float rawY = motionEvent.getRawY() - this.f3538u;
                float rawX = motionEvent.getRawX() - this.f3537t;
                if ((((double) rawX) != 0.0d || ((double) rawY) != 0.0d) && (motionEvent2 = this.f3531n) != null) {
                    b h10 = h(i10, rawX, rawY, motionEvent2);
                    if (h10 != null) {
                        pVar.setTransition(h10);
                        RectF p11 = this.f3520c.f3551l.p(this.f3518a, rectF);
                        if (p11 != null && !p11.contains(this.f3531n.getX(), this.f3531n.getY())) {
                            z10 = true;
                        }
                        this.f3533p = z10;
                        this.f3520c.f3551l.y(this.f3537t, this.f3538u);
                    }
                } else {
                    return;
                }
            }
        }
        if (!this.f3532o) {
            b bVar = this.f3520c;
            if (!(bVar == null || bVar.f3551l == null || this.f3533p)) {
                this.f3520c.f3551l.s(motionEvent, this.f3534q, i10, this);
            }
            this.f3537t = motionEvent.getRawX();
            this.f3538u = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (fVar = this.f3534q) != null) {
                fVar.a();
                this.f3534q = null;
                int i11 = pVar.f3443q;
                if (i11 != -1) {
                    g(pVar, i11);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void P(p pVar) {
        int i10 = 0;
        while (i10 < this.f3525h.size()) {
            int keyAt = this.f3525h.keyAt(i10);
            if (E(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            } else {
                O(keyAt, pVar);
                i10++;
            }
        }
    }

    public void Q(int i10, d dVar) {
        this.f3525h.put(i10, dVar);
    }

    public void R(int i10) {
        b bVar = this.f3520c;
        if (bVar != null) {
            bVar.C(i10);
        } else {
            this.f3529l = i10;
        }
    }

    public void S(boolean z10) {
        this.f3535r = z10;
        b bVar = this.f3520c;
        if (bVar != null && bVar.f3551l != null) {
            this.f3520c.f3551l.x(this.f3535r);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if (r2 != -1) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void T(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.k r0 = r6.f3519b
            r1 = -1
            if (r0 == 0) goto L_0x0016
            int r0 = r0.c(r7, r1, r1)
            if (r0 == r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r0 = r7
        L_0x000d:
            androidx.constraintlayout.widget.k r2 = r6.f3519b
            int r2 = r2.c(r8, r1, r1)
            if (r2 == r1) goto L_0x0017
            goto L_0x0018
        L_0x0016:
            r0 = r7
        L_0x0017:
            r2 = r8
        L_0x0018:
            androidx.constraintlayout.motion.widget.r$b r3 = r6.f3520c
            if (r3 == 0) goto L_0x002b
            int r3 = r3.f3542c
            if (r3 != r8) goto L_0x002b
            androidx.constraintlayout.motion.widget.r$b r3 = r6.f3520c
            int r3 = r3.f3543d
            if (r3 != r7) goto L_0x002b
            return
        L_0x002b:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r3 = r6.f3522e
            java.util.Iterator r3 = r3.iterator()
        L_0x0031:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x006b
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.r$b r4 = (androidx.constraintlayout.motion.widget.r.b) r4
            int r5 = r4.f3542c
            if (r5 != r2) goto L_0x0049
            int r5 = r4.f3543d
            if (r5 == r0) goto L_0x0055
        L_0x0049:
            int r5 = r4.f3542c
            if (r5 != r8) goto L_0x0031
            int r5 = r4.f3543d
            if (r5 != r7) goto L_0x0031
        L_0x0055:
            r6.f3520c = r4
            if (r4 == 0) goto L_0x006a
            androidx.constraintlayout.motion.widget.s r7 = r4.f3551l
            if (r7 == 0) goto L_0x006a
            androidx.constraintlayout.motion.widget.r$b r7 = r6.f3520c
            androidx.constraintlayout.motion.widget.s r7 = r7.f3551l
            boolean r8 = r6.f3535r
            r7.x(r8)
        L_0x006a:
            return
        L_0x006b:
            androidx.constraintlayout.motion.widget.r$b r7 = r6.f3523f
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r3 = r6.f3524g
            java.util.Iterator r3 = r3.iterator()
        L_0x0073:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0087
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.r$b r4 = (androidx.constraintlayout.motion.widget.r.b) r4
            int r5 = r4.f3542c
            if (r5 != r8) goto L_0x0073
            r7 = r4
            goto L_0x0073
        L_0x0087:
            androidx.constraintlayout.motion.widget.r$b r8 = new androidx.constraintlayout.motion.widget.r$b
            r8.<init>(r6, r7)
            int unused = r8.f3543d = r0
            int unused = r8.f3542c = r2
            if (r0 == r1) goto L_0x0099
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r7 = r6.f3522e
            r7.add(r8)
        L_0x0099:
            r6.f3520c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.r.T(int, int):void");
    }

    public void U(b bVar) {
        this.f3520c = bVar;
        if (bVar != null && bVar.f3551l != null) {
            this.f3520c.f3551l.x(this.f3535r);
        }
    }

    /* access modifiers changed from: package-private */
    public void V() {
        b bVar = this.f3520c;
        if (bVar != null && bVar.f3551l != null) {
            this.f3520c.f3551l.z();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean X() {
        Iterator<b> it = this.f3522e.iterator();
        while (it.hasNext()) {
            if (it.next().f3551l != null) {
                return true;
            }
        }
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return false;
        }
        return true;
    }

    public void Y(int i10, View... viewArr) {
        this.f3536s.h(i10, viewArr);
    }

    public void f(p pVar, int i10) {
        Iterator<b> it = this.f3522e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f3552m.size() > 0) {
                Iterator it2 = next.f3552m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).c(pVar);
                }
            }
        }
        Iterator<b> it3 = this.f3524g.iterator();
        while (it3.hasNext()) {
            b next2 = it3.next();
            if (next2.f3552m.size() > 0) {
                Iterator it4 = next2.f3552m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).c(pVar);
                }
            }
        }
        Iterator<b> it5 = this.f3522e.iterator();
        while (it5.hasNext()) {
            b next3 = it5.next();
            if (next3.f3552m.size() > 0) {
                Iterator it6 = next3.f3552m.iterator();
                while (it6.hasNext()) {
                    ((b.a) it6.next()).a(pVar, i10, next3);
                }
            }
        }
        Iterator<b> it7 = this.f3524g.iterator();
        while (it7.hasNext()) {
            b next4 = it7.next();
            if (next4.f3552m.size() > 0) {
                Iterator it8 = next4.f3552m.iterator();
                while (it8.hasNext()) {
                    ((b.a) it8.next()).a(pVar, i10, next4);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean g(p pVar, int i10) {
        b bVar;
        if (F() || this.f3521d) {
            return false;
        }
        Iterator<b> it = this.f3522e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f3553n != 0 && ((bVar = this.f3520c) != next || !bVar.B(2))) {
                if (i10 == next.f3543d && (next.f3553n == 4 || next.f3553n == 2)) {
                    p.j jVar = p.j.FINISHED;
                    pVar.setState(jVar);
                    pVar.setTransition(next);
                    if (next.f3553n == 4) {
                        pVar.B();
                        pVar.setState(p.j.SETUP);
                        pVar.setState(p.j.MOVING);
                    } else {
                        pVar.setProgress(1.0f);
                        pVar.j(true);
                        pVar.setState(p.j.SETUP);
                        pVar.setState(p.j.MOVING);
                        pVar.setState(jVar);
                        pVar.v();
                    }
                    return true;
                } else if (i10 == next.f3542c && (next.f3553n == 3 || next.f3553n == 1)) {
                    p.j jVar2 = p.j.FINISHED;
                    pVar.setState(jVar2);
                    pVar.setTransition(next);
                    if (next.f3553n == 3) {
                        pVar.D();
                        pVar.setState(p.j.SETUP);
                        pVar.setState(p.j.MOVING);
                    } else {
                        pVar.setProgress(0.0f);
                        pVar.j(true);
                        pVar.setState(p.j.SETUP);
                        pVar.setState(p.j.MOVING);
                        pVar.setState(jVar2);
                        pVar.v();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b h(int i10, float f10, float f11, MotionEvent motionEvent) {
        RectF f12;
        float f13;
        int i11 = i10;
        float f14 = f10;
        float f15 = f11;
        if (i11 == -1) {
            return this.f3520c;
        }
        List<b> D = D(i10);
        float f16 = 0.0f;
        b bVar = null;
        RectF rectF = new RectF();
        for (b next : D) {
            if (!next.f3554o && next.f3551l != null) {
                next.f3551l.x(this.f3535r);
                RectF p10 = next.f3551l.p(this.f3518a, rectF);
                if ((p10 == null || motionEvent == null || p10.contains(motionEvent.getX(), motionEvent.getY())) && ((f12 = next.f3551l.f(this.f3518a, rectF)) == null || motionEvent == null || f12.contains(motionEvent.getX(), motionEvent.getY()))) {
                    float a10 = next.f3551l.a(f14, f15);
                    if (next.f3551l.f3572l && motionEvent != null) {
                        float x10 = motionEvent.getX() - next.f3551l.f3569i;
                        float y10 = motionEvent.getY() - next.f3551l.f3570j;
                        a10 = ((float) (Math.atan2((double) (f15 + y10), (double) (f14 + x10)) - Math.atan2((double) x10, (double) y10))) * 10.0f;
                    }
                    if (next.f3542c == i11) {
                        f13 = -1.0f;
                    } else {
                        f13 = 1.1f;
                    }
                    float f17 = a10 * f13;
                    if (f17 > f16) {
                        bVar = next;
                        f16 = f17;
                    }
                }
            }
        }
        return bVar;
    }

    /* access modifiers changed from: package-private */
    public int i() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0;
        }
        return this.f3520c.f3551l.d();
    }

    /* access modifiers changed from: package-private */
    public d j(int i10) {
        return k(i10, -1, -1);
    }

    /* access modifiers changed from: package-private */
    public d k(int i10, int i11, int i12) {
        int c10;
        if (this.f3528k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i10);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f3525h.size());
        }
        k kVar = this.f3519b;
        if (!(kVar == null || (c10 = kVar.c(i10, i11, i12)) == -1)) {
            i10 = c10;
        }
        if (this.f3525h.get(i10) != null) {
            return this.f3525h.get(i10);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + a.b(this.f3518a.getContext(), i10) + " In MotionScene");
        SparseArray<d> sparseArray = this.f3525h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] l() {
        int size = this.f3525h.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = this.f3525h.keyAt(i10);
        }
        return iArr;
    }

    public ArrayList<b> m() {
        return this.f3522e;
    }

    public int n() {
        b bVar = this.f3520c;
        if (bVar != null) {
            return bVar.f3547h;
        }
        return this.f3529l;
    }

    /* access modifiers changed from: package-private */
    public int o() {
        b bVar = this.f3520c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f3542c;
    }

    public Interpolator q() {
        int g10 = this.f3520c.f3544e;
        if (g10 == -2) {
            return AnimationUtils.loadInterpolator(this.f3518a.getContext(), this.f3520c.f3546g);
        }
        if (g10 == -1) {
            return new a(this, c.c(this.f3520c.f3545f));
        }
        if (g10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (g10 == 1) {
            return new AccelerateInterpolator();
        }
        if (g10 == 2) {
            return new DecelerateInterpolator();
        }
        if (g10 == 4) {
            return new BounceInterpolator();
        }
        if (g10 == 5) {
            return new OvershootInterpolator();
        }
        if (g10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* access modifiers changed from: package-private */
    public float r() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0.0f;
        }
        return this.f3520c.f3551l.g();
    }

    /* access modifiers changed from: package-private */
    public float s() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0.0f;
        }
        return this.f3520c.f3551l.h();
    }

    /* access modifiers changed from: package-private */
    public boolean t() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return false;
        }
        return this.f3520c.f3551l.i();
    }

    /* access modifiers changed from: package-private */
    public float u(float f10, float f11) {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0.0f;
        }
        return this.f3520c.f3551l.j(f10, f11);
    }

    /* access modifiers changed from: package-private */
    public int w() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0;
        }
        return this.f3520c.f3551l.k();
    }

    /* access modifiers changed from: package-private */
    public float x() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0.0f;
        }
        return this.f3520c.f3551l.l();
    }

    /* access modifiers changed from: package-private */
    public float y() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0.0f;
        }
        return this.f3520c.f3551l.m();
    }

    /* access modifiers changed from: package-private */
    public float z() {
        b bVar = this.f3520c;
        if (bVar == null || bVar.f3551l == null) {
            return 0.0f;
        }
        return this.f3520c.f3551l.n();
    }

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f3540a = -1;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f3541b = false;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f3542c = -1;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f3543d = -1;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f3544e = 0;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public String f3545f = null;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f3546g = -1;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public int f3547h = 400;

        /* renamed from: i  reason: collision with root package name */
        private float f3548i = 0.0f;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public final r f3549j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public ArrayList<g> f3550k = new ArrayList<>();
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public s f3551l = null;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public ArrayList<a> f3552m = new ArrayList<>();
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public int f3553n = 0;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public boolean f3554o = false;

        /* renamed from: p  reason: collision with root package name */
        private int f3555p = -1;

        /* renamed from: q  reason: collision with root package name */
        private int f3556q = 0;

        /* renamed from: r  reason: collision with root package name */
        private int f3557r = 0;

        public static class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            private final b f3558a;

            /* renamed from: b  reason: collision with root package name */
            int f3559b = -1;

            /* renamed from: c  reason: collision with root package name */
            int f3560c = 17;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f3558a = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.O8);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = obtainStyledAttributes.getIndex(i10);
                    if (index == i.Q8) {
                        this.f3559b = obtainStyledAttributes.getResourceId(index, this.f3559b);
                    } else if (index == i.P8) {
                        this.f3560c = obtainStyledAttributes.getInt(index, this.f3560c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            public void a(p pVar, int i10, b bVar) {
                boolean z10;
                boolean z11;
                boolean z12;
                boolean z13;
                int i11 = this.f3559b;
                View view = pVar;
                if (i11 != -1) {
                    view = pVar.findViewById(i11);
                }
                if (view == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f3559b);
                    return;
                }
                int c10 = bVar.f3543d;
                int a10 = bVar.f3542c;
                if (c10 == -1) {
                    view.setOnClickListener(this);
                    return;
                }
                int i12 = this.f3560c;
                boolean z14 = false;
                if ((i12 & 1) == 0 || i10 != c10) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if ((i12 & 256) == 0 || i10 != c10) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                boolean z15 = z10 | z11;
                if ((i12 & 1) == 0 || i10 != c10) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                boolean z16 = z12 | z15;
                if ((i12 & 16) == 0 || i10 != a10) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                boolean z17 = z16 | z13;
                if ((i12 & 4096) != 0 && i10 == a10) {
                    z14 = true;
                }
                if (z17 || z14) {
                    view.setOnClickListener(this);
                }
            }

            /* access modifiers changed from: package-private */
            public boolean b(b bVar, p pVar) {
                b bVar2 = this.f3558a;
                if (bVar2 == bVar) {
                    return true;
                }
                int a10 = bVar2.f3542c;
                int c10 = this.f3558a.f3543d;
                if (c10 != -1) {
                    int i10 = pVar.f3443q;
                    if (i10 == c10 || i10 == a10) {
                        return true;
                    }
                    return false;
                } else if (pVar.f3443q != a10) {
                    return true;
                } else {
                    return false;
                }
            }

            public void c(p pVar) {
                int i10 = this.f3559b;
                if (i10 != -1) {
                    View findViewById = pVar.findViewById(i10);
                    if (findViewById == null) {
                        Log.e("MotionScene", " (*)  could not find id " + this.f3559b);
                        return;
                    }
                    findViewById.setOnClickListener((View.OnClickListener) null);
                }
            }

            public void onClick(View view) {
                boolean z10;
                boolean z11;
                boolean z12;
                p d10 = this.f3558a.f3549j.f3518a;
                if (d10.t()) {
                    if (this.f3558a.f3543d == -1) {
                        int currentState = d10.getCurrentState();
                        if (currentState == -1) {
                            d10.E(this.f3558a.f3542c);
                            return;
                        }
                        b bVar = new b(this.f3558a.f3549j, this.f3558a);
                        int unused = bVar.f3543d = currentState;
                        int unused2 = bVar.f3542c = this.f3558a.f3542c;
                        d10.setTransition(bVar);
                        d10.B();
                        return;
                    }
                    b bVar2 = this.f3558a.f3549j.f3520c;
                    int i10 = this.f3560c;
                    boolean z13 = false;
                    if ((i10 & 1) == 0 && (i10 & 256) == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if ((i10 & 16) == 0 && (i10 & 4096) == 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (!z10 || !z11) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        b bVar3 = this.f3558a.f3549j.f3520c;
                        b bVar4 = this.f3558a;
                        if (bVar3 != bVar4) {
                            d10.setTransition(bVar4);
                        }
                        if (d10.getCurrentState() != d10.getEndState() && d10.getProgress() <= 0.5f) {
                            z13 = z10;
                            z11 = false;
                        }
                    } else {
                        z13 = z10;
                    }
                    if (!b(bVar2, d10)) {
                        return;
                    }
                    if (z13 && (this.f3560c & 1) != 0) {
                        d10.setTransition(this.f3558a);
                        d10.B();
                    } else if (z11 && (this.f3560c & 16) != 0) {
                        d10.setTransition(this.f3558a);
                        d10.D();
                    } else if (z13 && (this.f3560c & 256) != 0) {
                        d10.setTransition(this.f3558a);
                        d10.setProgress(1.0f);
                    } else if (z11 && (this.f3560c & 4096) != 0) {
                        d10.setTransition(this.f3558a);
                        d10.setProgress(0.0f);
                    }
                }
            }
        }

        b(r rVar, b bVar) {
            this.f3549j = rVar;
            this.f3547h = rVar.f3529l;
            if (bVar != null) {
                this.f3555p = bVar.f3555p;
                this.f3544e = bVar.f3544e;
                this.f3545f = bVar.f3545f;
                this.f3546g = bVar.f3546g;
                this.f3547h = bVar.f3547h;
                this.f3550k = bVar.f3550k;
                this.f3548i = bVar.f3548i;
                this.f3556q = bVar.f3556q;
            }
        }

        private void t(r rVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                if (index == i.W9) {
                    this.f3542c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3542c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        d dVar = new d();
                        dVar.x(context, this.f3542c);
                        rVar.f3525h.append(this.f3542c, dVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f3542c = rVar.I(context, this.f3542c);
                    }
                } else if (index == i.X9) {
                    this.f3543d = typedArray.getResourceId(index, this.f3543d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f3543d);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName2)) {
                        d dVar2 = new d();
                        dVar2.x(context, this.f3543d);
                        rVar.f3525h.append(this.f3543d, dVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f3543d = rVar.I(context, this.f3543d);
                    }
                } else if (index == i.f3865aa) {
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f3546g = resourceId;
                        if (resourceId != -1) {
                            this.f3544e = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArray.getString(index);
                        this.f3545f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f3546g = typedArray.getResourceId(index, -1);
                                this.f3544e = -2;
                            } else {
                                this.f3544e = -1;
                            }
                        }
                    } else {
                        this.f3544e = typedArray.getInteger(index, this.f3544e);
                    }
                } else if (index == i.Y9) {
                    int i12 = typedArray.getInt(index, this.f3547h);
                    this.f3547h = i12;
                    if (i12 < 8) {
                        this.f3547h = 8;
                    }
                } else if (index == i.f3889ca) {
                    this.f3548i = typedArray.getFloat(index, this.f3548i);
                } else if (index == i.V9) {
                    this.f3553n = typedArray.getInteger(index, this.f3553n);
                } else if (index == i.U9) {
                    this.f3540a = typedArray.getResourceId(index, this.f3540a);
                } else if (index == i.f3901da) {
                    this.f3554o = typedArray.getBoolean(index, this.f3554o);
                } else if (index == i.f3877ba) {
                    this.f3555p = typedArray.getInteger(index, -1);
                } else if (index == i.Z9) {
                    this.f3556q = typedArray.getInteger(index, 0);
                } else if (index == i.f3913ea) {
                    this.f3557r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f3543d == -1) {
                this.f3541b = true;
            }
        }

        private void u(r rVar, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.T9);
            t(rVar, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        public boolean A() {
            return !this.f3554o;
        }

        public boolean B(int i10) {
            return (i10 & this.f3557r) != 0;
        }

        public void C(int i10) {
            this.f3547h = Math.max(i10, 8);
        }

        public void D(int i10, String str, int i11) {
            this.f3544e = i10;
            this.f3545f = str;
            this.f3546g = i11;
        }

        public void E(int i10) {
            this.f3555p = i10;
        }

        public void r(g gVar) {
            this.f3550k.add(gVar);
        }

        public void s(Context context, XmlPullParser xmlPullParser) {
            this.f3552m.add(new a(context, this, xmlPullParser));
        }

        public int v() {
            return this.f3553n;
        }

        public int w() {
            return this.f3542c;
        }

        public int x() {
            return this.f3556q;
        }

        public int y() {
            return this.f3543d;
        }

        public s z() {
            return this.f3551l;
        }

        public b(int i10, r rVar, int i11, int i12) {
            this.f3540a = i10;
            this.f3549j = rVar;
            this.f3543d = i11;
            this.f3542c = i12;
            this.f3547h = rVar.f3529l;
            this.f3556q = rVar.f3530m;
        }

        b(r rVar, Context context, XmlPullParser xmlPullParser) {
            this.f3547h = rVar.f3529l;
            this.f3556q = rVar.f3530m;
            this.f3549j = rVar;
            u(rVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
