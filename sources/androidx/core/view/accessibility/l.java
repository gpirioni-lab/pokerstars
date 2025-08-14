package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

public class l {

    /* renamed from: d  reason: collision with root package name */
    private static int f4690d;

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityNodeInfo f4691a;

    /* renamed from: b  reason: collision with root package name */
    public int f4692b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f4693c = -1;

    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        @NonNull
        public static final a G;
        @NonNull
        public static final a H;
        @NonNull
        public static final a I;
        @NonNull
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        @NonNull
        public static final a P;
        @NonNull
        public static final a Q;
        @NonNull
        public static final a R;
        @NonNull
        public static final a S;
        @NonNull
        public static final a T;
        @NonNull
        public static final a U;

        /* renamed from: e  reason: collision with root package name */
        public static final a f4694e = new a(1, (CharSequence) null);

        /* renamed from: f  reason: collision with root package name */
        public static final a f4695f = new a(2, (CharSequence) null);

        /* renamed from: g  reason: collision with root package name */
        public static final a f4696g = new a(4, (CharSequence) null);

        /* renamed from: h  reason: collision with root package name */
        public static final a f4697h = new a(8, (CharSequence) null);

        /* renamed from: i  reason: collision with root package name */
        public static final a f4698i = new a(16, (CharSequence) null);

        /* renamed from: j  reason: collision with root package name */
        public static final a f4699j = new a(32, (CharSequence) null);

        /* renamed from: k  reason: collision with root package name */
        public static final a f4700k = new a(64, (CharSequence) null);

        /* renamed from: l  reason: collision with root package name */
        public static final a f4701l = new a(128, (CharSequence) null);

        /* renamed from: m  reason: collision with root package name */
        public static final a f4702m;

        /* renamed from: n  reason: collision with root package name */
        public static final a f4703n;

        /* renamed from: o  reason: collision with root package name */
        public static final a f4704o;

        /* renamed from: p  reason: collision with root package name */
        public static final a f4705p;

        /* renamed from: q  reason: collision with root package name */
        public static final a f4706q = new a(4096, (CharSequence) null);

        /* renamed from: r  reason: collision with root package name */
        public static final a f4707r = new a(8192, (CharSequence) null);

        /* renamed from: s  reason: collision with root package name */
        public static final a f4708s = new a(16384, (CharSequence) null);

        /* renamed from: t  reason: collision with root package name */
        public static final a f4709t = new a(32768, (CharSequence) null);

        /* renamed from: u  reason: collision with root package name */
        public static final a f4710u = new a(65536, (CharSequence) null);

        /* renamed from: v  reason: collision with root package name */
        public static final a f4711v = new a(131072, (CharSequence) null, (Class<? extends o.a>) o.g.class);

        /* renamed from: w  reason: collision with root package name */
        public static final a f4712w = new a(262144, (CharSequence) null);

        /* renamed from: x  reason: collision with root package name */
        public static final a f4713x = new a(524288, (CharSequence) null);

        /* renamed from: y  reason: collision with root package name */
        public static final a f4714y = new a(1048576, (CharSequence) null);

        /* renamed from: z  reason: collision with root package name */
        public static final a f4715z = new a((int) PKIFailureInfo.badSenderNonce, (CharSequence) null, (Class<? extends o.a>) o.h.class);

        /* renamed from: a  reason: collision with root package name */
        final Object f4716a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4717b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<? extends o.a> f4718c;

        /* renamed from: d  reason: collision with root package name */
        protected final o f4719d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
            Class<o.c> cls = o.c.class;
            Class<o.b> cls2 = o.b.class;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction21 = null;
            f4702m = new a(256, (CharSequence) null, (Class<? extends o.a>) cls2);
            f4703n = new a(512, (CharSequence) null, (Class<? extends o.a>) cls2);
            f4704o = new a(1024, (CharSequence) null, (Class<? extends o.a>) cls);
            f4705p = new a(2048, (CharSequence) null, (Class<? extends o.a>) cls);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
            } else {
                accessibilityAction = null;
            }
            A = new a(accessibilityAction, 16908342, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 23) {
                accessibilityAction2 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
            } else {
                accessibilityAction2 = null;
            }
            B = new a(accessibilityAction2, 16908343, (CharSequence) null, (o) null, o.e.class);
            if (i10 >= 23) {
                accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
            } else {
                accessibilityAction3 = null;
            }
            C = new a(accessibilityAction3, 16908344, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 23) {
                accessibilityAction4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
            } else {
                accessibilityAction4 = null;
            }
            D = new a(accessibilityAction4, 16908345, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 23) {
                accessibilityAction5 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
            } else {
                accessibilityAction5 = null;
            }
            E = new a(accessibilityAction5, 16908346, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 23) {
                accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
            } else {
                accessibilityAction6 = null;
            }
            F = new a(accessibilityAction6, 16908347, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 29) {
                accessibilityAction7 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
            } else {
                accessibilityAction7 = null;
            }
            G = new a(accessibilityAction7, 16908358, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 29) {
                accessibilityAction8 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            } else {
                accessibilityAction8 = null;
            }
            H = new a(accessibilityAction8, 16908359, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 29) {
                accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
            } else {
                accessibilityAction9 = null;
            }
            I = new a(accessibilityAction9, 16908360, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 29) {
                accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            } else {
                accessibilityAction10 = null;
            }
            J = new a(accessibilityAction10, 16908361, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 23) {
                accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
            } else {
                accessibilityAction11 = null;
            }
            K = new a(accessibilityAction11, 16908348, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 24) {
                accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
            } else {
                accessibilityAction12 = null;
            }
            L = new a(accessibilityAction12, 16908349, (CharSequence) null, (o) null, o.f.class);
            if (i10 >= 26) {
                accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
            } else {
                accessibilityAction13 = null;
            }
            M = new a(accessibilityAction13, 16908354, (CharSequence) null, (o) null, o.d.class);
            if (i10 >= 28) {
                accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            } else {
                accessibilityAction14 = null;
            }
            N = new a(accessibilityAction14, 16908356, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 28) {
                accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            } else {
                accessibilityAction15 = null;
            }
            O = new a(accessibilityAction15, 16908357, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 30) {
                accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
            } else {
                accessibilityAction16 = null;
            }
            P = new a(accessibilityAction16, 16908362, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 30) {
                accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            } else {
                accessibilityAction17 = null;
            }
            Q = new a(accessibilityAction17, 16908372, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 32) {
                accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
            } else {
                accessibilityAction18 = null;
            }
            R = new a(accessibilityAction18, 16908373, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 32) {
                accessibilityAction19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            } else {
                accessibilityAction19 = null;
            }
            S = new a(accessibilityAction19, 16908374, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 32) {
                accessibilityAction20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            } else {
                accessibilityAction20 = null;
            }
            T = new a(accessibilityAction20, 16908375, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
            if (i10 >= 33) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            }
            U = new a(accessibilityAction21, 16908376, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
        }

        public a(int i10, CharSequence charSequence) {
            this((Object) null, i10, charSequence, (o) null, (Class<? extends o.a>) null);
        }

        public a a(CharSequence charSequence, o oVar) {
            return new a((Object) null, this.f4717b, charSequence, oVar, this.f4718c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f4716a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f4716a).getLabel();
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0025  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0028  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean d(android.view.View r5, android.os.Bundle r6) {
            /*
                r4 = this;
                androidx.core.view.accessibility.o r0 = r4.f4719d
                r1 = 0
                if (r0 == 0) goto L_0x0049
                r0 = 0
                java.lang.Class<? extends androidx.core.view.accessibility.o$a> r2 = r4.f4718c
                if (r2 == 0) goto L_0x0042
                java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x0020 }
                java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch:{ Exception -> 0x0020 }
                java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0020 }
                java.lang.Object r1 = r2.newInstance(r1)     // Catch:{ Exception -> 0x0020 }
                androidx.core.view.accessibility.o$a r1 = (androidx.core.view.accessibility.o.a) r1     // Catch:{ Exception -> 0x0020 }
                r1.a(r6)     // Catch:{ Exception -> 0x001d }
                r0 = r1
                goto L_0x0042
            L_0x001d:
                r6 = move-exception
                r0 = r1
                goto L_0x0021
            L_0x0020:
                r6 = move-exception
            L_0x0021:
                java.lang.Class<? extends androidx.core.view.accessibility.o$a> r1 = r4.f4718c
                if (r1 != 0) goto L_0x0028
                java.lang.String r1 = "null"
                goto L_0x002c
            L_0x0028:
                java.lang.String r1 = r1.getName()
            L_0x002c:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Failed to execute command with argument class ViewCommandArgument: "
                r2.append(r3)
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                java.lang.String r2 = "A11yActionCompat"
                android.util.Log.e(r2, r1, r6)
            L_0x0042:
                androidx.core.view.accessibility.o r6 = r4.f4719d
                boolean r5 = r6.perform(r5, r0)
                return r5
            L_0x0049:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.accessibility.l.a.d(android.view.View, android.os.Bundle):boolean");
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f4716a;
            if (obj2 == null) {
                if (aVar.f4716a != null) {
                    return false;
                }
                return true;
            } else if (!obj2.equals(aVar.f4716a)) {
                return false;
            } else {
                return true;
            }
        }

        public int hashCode() {
            Object obj = this.f4716a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public a(int i10, CharSequence charSequence, o oVar) {
            this((Object) null, i10, charSequence, oVar, (Class<? extends o.a>) null);
        }

        a(Object obj) {
            this(obj, 0, (CharSequence) null, (o) null, (Class<? extends o.a>) null);
        }

        private a(int i10, CharSequence charSequence, Class<? extends o.a> cls) {
            this((Object) null, i10, charSequence, (o) null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, o oVar, Class<? extends o.a> cls) {
            this.f4717b = i10;
            this.f4719d = oVar;
            if (obj == null) {
                this.f4716a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f4716a = obj;
            }
            this.f4718c = cls;
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final Object f4720a;

        b(Object obj) {
            this.f4720a = obj;
        }

        public static b a(int i10, int i11, boolean z10) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static b b(int i10, int i11, boolean z10, int i12) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final Object f4721a;

        c(Object obj) {
            this.f4721a = obj;
        }

        public static c a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final Object f4722a;

        d(Object obj) {
            this.f4722a = obj;
        }

        public static d a(int i10, float f10, float f11, float f12) {
            return new d(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }
    }

    private l(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f4691a = accessibilityNodeInfo;
    }

    private int A(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals((ClickableSpan) sparseArray.valueAt(i10).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f4690d;
        f4690d = i11 + 1;
        return i11;
    }

    public static l G0(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new l(accessibilityNodeInfo);
    }

    public static l O() {
        return G0(AccessibilityNodeInfo.obtain());
    }

    public static l P(View view) {
        return G0(AccessibilityNodeInfo.obtain(view));
    }

    public static l Q(l lVar) {
        return G0(AccessibilityNodeInfo.obtain(lVar.f4691a));
    }

    private void U(View view) {
        SparseArray<WeakReference<ClickableSpan>> v10 = v(view);
        if (v10 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < v10.size(); i10++) {
                if (v10.valueAt(i10).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                v10.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private void W(int i10, boolean z10) {
        Bundle s10 = s();
        if (s10 != null) {
            int i11 = s10.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            s10.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    private void g() {
        this.f4691a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f4691a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f4691a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f4691a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List<Integer> h(String str) {
        ArrayList<Integer> integerArrayList = this.f4691a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList arrayList = new ArrayList();
        this.f4691a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private static String j(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case PKIFailureInfo.badSenderNonce /*2097152*/:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            default:
                switch (i10) {
                    case 16908342:
                        return "ACTION_SHOW_ON_SCREEN";
                    case 16908343:
                        return "ACTION_SCROLL_TO_POSITION";
                    case 16908344:
                        return "ACTION_SCROLL_UP";
                    case 16908345:
                        return "ACTION_SCROLL_LEFT";
                    case 16908346:
                        return "ACTION_SCROLL_DOWN";
                    case 16908347:
                        return "ACTION_SCROLL_RIGHT";
                    case 16908348:
                        return "ACTION_CONTEXT_CLICK";
                    case 16908349:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case 16908356:
                                return "ACTION_SHOW_TOOLTIP";
                            case 16908357:
                                return "ACTION_HIDE_TOOLTIP";
                            case 16908358:
                                return "ACTION_PAGE_UP";
                            case 16908359:
                                return "ACTION_PAGE_DOWN";
                            case 16908360:
                                return "ACTION_PAGE_LEFT";
                            case 16908361:
                                return "ACTION_PAGE_RIGHT";
                            case 16908362:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case 16908372:
                                        return "ACTION_IME_ENTER";
                                    case 16908373:
                                        return "ACTION_DRAG_START";
                                    case 16908374:
                                        return "ACTION_DRAG_DROP";
                                    case 16908375:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean l(int i10) {
        Bundle s10 = s();
        if (s10 != null && (s10.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10) {
            return true;
        }
        return false;
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray<WeakReference<ClickableSpan>> t(View view) {
        SparseArray<WeakReference<ClickableSpan>> v10 = v(view);
        if (v10 != null) {
            return v10;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(t1.c.I, sparseArray);
        return sparseArray;
    }

    private SparseArray<WeakReference<ClickableSpan>> v(View view) {
        return (SparseArray) view.getTag(t1.c.I);
    }

    private boolean z() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public void A0(View view, int i10) {
        this.f4693c = i10;
        this.f4691a.setSource(view, i10);
    }

    public boolean B() {
        return this.f4691a.isAccessibilityFocused();
    }

    public void B0(@Nullable CharSequence charSequence) {
        if (androidx.core.os.a.b()) {
            this.f4691a.setStateDescription(charSequence);
        } else {
            this.f4691a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean C() {
        return this.f4691a.isCheckable();
    }

    public void C0(CharSequence charSequence) {
        this.f4691a.setText(charSequence);
    }

    public boolean D() {
        return this.f4691a.isChecked();
    }

    public void D0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f4691a.setTraversalAfter(view);
        }
    }

    public boolean E() {
        return this.f4691a.isClickable();
    }

    public void E0(boolean z10) {
        this.f4691a.setVisibleToUser(z10);
    }

    public boolean F() {
        return this.f4691a.isEnabled();
    }

    public AccessibilityNodeInfo F0() {
        return this.f4691a;
    }

    public boolean G() {
        return this.f4691a.isFocusable();
    }

    public boolean H() {
        return this.f4691a.isFocused();
    }

    public boolean I() {
        return this.f4691a.isLongClickable();
    }

    public boolean J() {
        return this.f4691a.isPassword();
    }

    public boolean K() {
        return this.f4691a.isScrollable();
    }

    public boolean L() {
        return this.f4691a.isSelected();
    }

    public boolean M() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4691a.isShowingHintText();
        }
        return l(4);
    }

    public boolean N() {
        return this.f4691a.isVisibleToUser();
    }

    public boolean R(int i10, Bundle bundle) {
        return this.f4691a.performAction(i10, bundle);
    }

    public void S() {
        this.f4691a.recycle();
    }

    public boolean T(a aVar) {
        return this.f4691a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4716a);
    }

    public void V(boolean z10) {
        this.f4691a.setAccessibilityFocused(z10);
    }

    @Deprecated
    public void X(Rect rect) {
        this.f4691a.setBoundsInParent(rect);
    }

    public void Y(Rect rect) {
        this.f4691a.setBoundsInScreen(rect);
    }

    public void Z(boolean z10) {
        this.f4691a.setCheckable(z10);
    }

    public void a(int i10) {
        this.f4691a.addAction(i10);
    }

    public void a0(boolean z10) {
        this.f4691a.setChecked(z10);
    }

    public void b(a aVar) {
        this.f4691a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4716a);
    }

    public void b0(CharSequence charSequence) {
        this.f4691a.setClassName(charSequence);
    }

    public void c(View view) {
        this.f4691a.addChild(view);
    }

    public void c0(boolean z10) {
        this.f4691a.setClickable(z10);
    }

    public void d(View view, int i10) {
        this.f4691a.addChild(view, i10);
    }

    public void d0(Object obj) {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4691a;
        if (obj == null) {
            collectionInfo = null;
        } else {
            collectionInfo = (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f4720a;
        }
        accessibilityNodeInfo.setCollectionInfo(collectionInfo);
    }

    public void e0(Object obj) {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4691a;
        if (obj == null) {
            collectionItemInfo = null;
        } else {
            collectionItemInfo = (AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f4721a;
        }
        accessibilityNodeInfo.setCollectionItemInfo(collectionItemInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4691a;
        if (accessibilityNodeInfo == null) {
            if (lVar.f4691a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(lVar.f4691a)) {
            return false;
        }
        if (this.f4693c == lVar.f4693c && this.f4692b == lVar.f4692b) {
            return true;
        }
        return false;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            U(view);
            ClickableSpan[] q10 = q(charSequence);
            if (q10 != null && q10.length > 0) {
                s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", t1.c.f14962a);
                SparseArray<WeakReference<ClickableSpan>> t10 = t(view);
                for (int i10 = 0; i10 < q10.length; i10++) {
                    int A = A(q10[i10], t10);
                    t10.put(A, new WeakReference(q10[i10]));
                    e(q10[i10], (Spanned) charSequence, A);
                }
            }
        }
    }

    public void f0(CharSequence charSequence) {
        this.f4691a.setContentDescription(charSequence);
    }

    public void g0(boolean z10) {
        this.f4691a.setDismissable(z10);
    }

    public void h0(boolean z10) {
        this.f4691a.setEnabled(z10);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4691a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List<a> i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f4691a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public void i0(CharSequence charSequence) {
        this.f4691a.setError(charSequence);
    }

    public void j0(boolean z10) {
        this.f4691a.setFocusable(z10);
    }

    @Deprecated
    public int k() {
        return this.f4691a.getActions();
    }

    public void k0(boolean z10) {
        this.f4691a.setFocused(z10);
    }

    public void l0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4691a.setHeading(z10);
        } else {
            W(2, z10);
        }
    }

    @Deprecated
    public void m(Rect rect) {
        this.f4691a.getBoundsInParent(rect);
    }

    public void m0(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4691a.setHintText(charSequence);
        } else {
            this.f4691a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public void n(Rect rect) {
        this.f4691a.getBoundsInScreen(rect);
    }

    public void n0(View view) {
        this.f4691a.setLabelFor(view);
    }

    public int o() {
        return this.f4691a.getChildCount();
    }

    public void o0(int i10) {
        this.f4691a.setMaxTextLength(i10);
    }

    public CharSequence p() {
        return this.f4691a.getClassName();
    }

    public void p0(CharSequence charSequence) {
        this.f4691a.setPackageName(charSequence);
    }

    public void q0(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4691a.setPaneTitle(charSequence);
        } else {
            this.f4691a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public CharSequence r() {
        return this.f4691a.getContentDescription();
    }

    public void r0(View view) {
        this.f4692b = -1;
        this.f4691a.setParent(view);
    }

    public Bundle s() {
        return this.f4691a.getExtras();
    }

    public void s0(View view, int i10) {
        this.f4692b = i10;
        this.f4691a.setParent(view, i10);
    }

    public void t0(d dVar) {
        this.f4691a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) dVar.f4722a);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb2.append("; boundsInParent: " + rect);
        n(rect);
        sb2.append("; boundsInScreen: " + rect);
        sb2.append("; packageName: ");
        sb2.append(u());
        sb2.append("; className: ");
        sb2.append(p());
        sb2.append("; text: ");
        sb2.append(w());
        sb2.append("; contentDescription: ");
        sb2.append(r());
        sb2.append("; viewId: ");
        sb2.append(y());
        sb2.append("; uniqueId: ");
        sb2.append(x());
        sb2.append("; checkable: ");
        sb2.append(C());
        sb2.append("; checked: ");
        sb2.append(D());
        sb2.append("; focusable: ");
        sb2.append(G());
        sb2.append("; focused: ");
        sb2.append(H());
        sb2.append("; selected: ");
        sb2.append(L());
        sb2.append("; clickable: ");
        sb2.append(E());
        sb2.append("; longClickable: ");
        sb2.append(I());
        sb2.append("; enabled: ");
        sb2.append(F());
        sb2.append("; password: ");
        sb2.append(J());
        sb2.append("; scrollable: " + K());
        sb2.append("; [");
        List<a> i10 = i();
        for (int i11 = 0; i11 < i10.size(); i11++) {
            a aVar = i10.get(i11);
            String j10 = j(aVar.b());
            if (j10.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                j10 = aVar.c().toString();
            }
            sb2.append(j10);
            if (i11 != i10.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public CharSequence u() {
        return this.f4691a.getPackageName();
    }

    public void u0(@Nullable CharSequence charSequence) {
        this.f4691a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public void v0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4691a.setScreenReaderFocusable(z10);
        } else {
            W(1, z10);
        }
    }

    public CharSequence w() {
        if (!z()) {
            return this.f4691a.getText();
        }
        List<Integer> h10 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> h11 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> h12 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> h13 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f4691a.getText(), 0, this.f4691a.getText().length()));
        for (int i10 = 0; i10 < h10.size(); i10++) {
            spannableString.setSpan(new a(h13.get(i10).intValue(), this, s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), h10.get(i10).intValue(), h11.get(i10).intValue(), h12.get(i10).intValue());
        }
        return spannableString;
    }

    public void w0(boolean z10) {
        this.f4691a.setScrollable(z10);
    }

    @Nullable
    public String x() {
        if (androidx.core.os.a.c()) {
            return this.f4691a.getUniqueId();
        }
        return this.f4691a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void x0(boolean z10) {
        this.f4691a.setSelected(z10);
    }

    public String y() {
        return this.f4691a.getViewIdResourceName();
    }

    public void y0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4691a.setShowingHintText(z10);
        } else {
            W(4, z10);
        }
    }

    public void z0(View view) {
        this.f4693c = -1;
        this.f4691a.setSource(view);
    }
}
