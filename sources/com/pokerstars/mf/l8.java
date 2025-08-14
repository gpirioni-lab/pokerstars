package com.pokerstars.mf;

import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import sd.d;
import we.p1;

public final class l8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l8 f31330a = new l8();

    /* renamed from: b  reason: collision with root package name */
    private static final int f31331b = m1.tracker_service_key;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<Integer, String> f31332c = new HashMap<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<Integer, String> f31333d = new HashMap<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static String f31334e = "";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static a f31335f = new a((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private static boolean f31336g;

    /* renamed from: h  reason: collision with root package name */
    private static long f31337h = 1000;

    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f31338a;

        /* renamed from: b  reason: collision with root package name */
        private String f31339b;

        /* renamed from: c  reason: collision with root package name */
        private String f31340c;

        /* renamed from: d  reason: collision with root package name */
        private String f31341d;

        public a() {
            this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        public a(@NotNull String str, String str2, String str3, String str4) {
            this.f31338a = str;
            this.f31339b = str2;
            this.f31340c = str3;
            this.f31341d = str4;
        }

        public final void a() {
            this.f31338a = "";
            this.f31339b = null;
            this.f31340c = null;
            this.f31341d = null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f31338a, aVar.f31338a) && Intrinsics.a(this.f31339b, aVar.f31339b) && Intrinsics.a(this.f31340c, aVar.f31340c) && Intrinsics.a(this.f31341d, aVar.f31341d);
        }

        public int hashCode() {
            int hashCode = this.f31338a.hashCode() * 31;
            String str = this.f31339b;
            int i10 = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f31340c;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f31341d;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return hashCode3 + i10;
        }

        @NotNull
        public String toString() {
            String str = this.f31338a;
            String str2 = this.f31339b;
            String str3 = this.f31340c;
            String str4 = this.f31341d;
            return "Error(errCode=" + str + ", errReason=" + str2 + ", errContext=" + str3 + ", fieldName=" + str4 + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31342l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(0);
            this.f31342l = str;
        }

        public final void invoke() {
            sd.c.f28159a.A(this.f31342l, d.a.kBEInputType_text);
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31343l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f31344m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f31345n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ String f31346o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, String str2, String str3, String str4) {
            super(0);
            this.f31343l = str;
            this.f31344m = str2;
            this.f31345n = str3;
            this.f31346o = str4;
        }

        public final void invoke() {
            sd.c.f28159a.w(this.f31343l, this.f31344m, this.f31345n, this.f31346o);
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31347l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f31348m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, String str2) {
            super(0);
            this.f31347l = str;
            this.f31348m = str2;
        }

        public final void invoke() {
            sd.c cVar = sd.c.f28159a;
            String str = this.f31347l;
            cVar.x(str, d.a.kBEInputType_text, l8.f31330a.o(str) ? StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX : this.f31348m);
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31349l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.f31349l = str;
        }

        public final void invoke() {
            sd.c.f28159a.A(this.f31349l, d.a.kBEInputType_text);
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31350l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ SwitchCompat f31351m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str, SwitchCompat switchCompat) {
            super(0);
            this.f31350l = str;
            this.f31351m = switchCompat;
        }

        public final void invoke() {
            sd.c.f28159a.x(this.f31350l, d.a.kBEInputType_switch, String.valueOf(this.f31351m.isChecked()));
        }
    }

    private l8() {
    }

    /* access modifiers changed from: private */
    public static final void A(View.OnFocusChangeListener onFocusChangeListener, View.OnFocusChangeListener onFocusChangeListener2, View view, boolean z10) {
        onFocusChangeListener.onFocusChange(view, z10);
        if (onFocusChangeListener2 != null) {
            onFocusChangeListener2.onFocusChange(view, z10);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean B(View view, View view2, MotionEvent motionEvent) {
        String str;
        boolean z10 = false;
        if (motionEvent != null && motionEvent.getAction() == 1) {
            z10 = true;
        }
        if (z10) {
            Object tag = view.getTag(f31331b);
            if (tag == null || (str = tag.toString()) == null) {
                str = "";
            }
            sd.c.f28159a.q(str);
            view2.performClick();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void C() {
        f31336g = true;
    }

    private final void i() {
        f31335f.a();
    }

    private final void j() {
        f31332c.clear();
    }

    private final boolean l(String str, String str2, String str3, String str4) {
        a aVar = new a(str, str2, str3, str4);
        if (Intrinsics.a(f31335f, aVar)) {
            return true;
        }
        f31335f = aVar;
        return false;
    }

    private final boolean n(String str) {
        int hashCode = str.hashCode();
        return hashCode == -1310823955 ? str.equals("24Hours") : hashCode == 1706981 ? str.equals("7Day") : !(hashCode != 48598015 || !str.equals("30Day"));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a0 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -1459599807: goto L_0x0095;
                case -1215853068: goto L_0x008c;
                case -934795532: goto L_0x0083;
                case -836030906: goto L_0x007a;
                case -753213667: goto L_0x0071;
                case -738160914: goto L_0x0068;
                case -493313640: goto L_0x005f;
                case -386871910: goto L_0x0056;
                case 132835675: goto L_0x004d;
                case 246422313: goto L_0x0044;
                case 717825900: goto L_0x003b;
                case 756509357: goto L_0x0031;
                case 957831062: goto L_0x0027;
                case 1086437001: goto L_0x001d;
                case 1216985755: goto L_0x0013;
                case 1351399863: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x00a0
        L_0x0009:
            java.lang.String r0 = "personalIdentificationNumber"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0013:
            java.lang.String r0 = "password"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x001d:
            java.lang.String r0 = "houseNumber"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0027:
            java.lang.String r0 = "country"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0031:
            java.lang.String r0 = "postCode"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x003b:
            java.lang.String r0 = "romanianCNP"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0044:
            java.lang.String r0 = "addressLine1"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x004d:
            java.lang.String r0 = "firstName"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0056:
            java.lang.String r0 = "dateOfBirth"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x005f:
            java.lang.String r0 = "pin code"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0068:
            java.lang.String r0 = "RSA Token Serial Number"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0071:
            java.lang.String r0 = "townCity"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x007a:
            java.lang.String r0 = "userId"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0083:
            java.lang.String r0 = "region"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00a0
            goto L_0x009e
        L_0x008c:
            java.lang.String r0 = "RSA Token Code"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x0095:
            java.lang.String r0 = "lastName"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x009e:
            r2 = 1
            goto L_0x00a1
        L_0x00a0:
            r2 = 0
        L_0x00a1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.l8.o(java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    public static final void r(View view, View view2, boolean z10) {
        String str;
        Object tag = view.getTag(f31331b);
        if (tag == null || (str = tag.toString()) == null) {
            str = "";
        }
        if (z10) {
            f31330a.v(new b(str));
        } else {
            f31330a.x((EditText) view);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean s(View view, View view2, MotionEvent motionEvent) {
        String str;
        boolean z10 = false;
        if (motionEvent != null && motionEvent.getAction() == 1) {
            z10 = true;
        }
        if (z10) {
            Object tag = view.getTag(f31331b);
            if (tag == null || (str = tag.toString()) == null) {
                str = "";
            }
            sd.c.f28159a.q(str);
            view2.performClick();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void t() {
        f31336g = true;
    }

    private final void v(Function0<Unit> function0) {
        if (f31336g) {
            function0.invoke();
        }
    }

    private final void y(List<? extends View> list) {
        String str;
        j();
        i();
        f31336g = false;
        for (View view : list) {
            if (view instanceof EditText) {
                EditText editText = (EditText) view;
                f31332c.put(Integer.valueOf(editText.getId()), editText.getText().toString());
                HashMap<Integer, String> hashMap = f31333d;
                Integer valueOf = Integer.valueOf(view.hashCode());
                Object tag = view.getTag(f31331b);
                if (tag == null || (str = tag.toString()) == null) {
                    str = "";
                }
                hashMap.put(valueOf, str);
                view.setOnFocusChangeListener(new f8(new e8(view), ((EditText) view).getOnFocusChangeListener()));
            }
            if ((view instanceof Button) || view.hasOnClickListeners()) {
                view.setOnTouchListener(new g8(view));
            }
        }
        f0.M.postDelayed(new h8(), f31337h);
    }

    /* access modifiers changed from: private */
    public static final void z(View view, View view2, boolean z10) {
        String str = f31333d.get(Integer.valueOf(view.hashCode()));
        if (str == null) {
            str = "";
        }
        if (z10) {
            f31330a.v(new e(str));
        } else {
            f31330a.x((EditText) view);
        }
    }

    public final void D(@NotNull SwitchCompat switchCompat) {
        String str;
        Object tag = switchCompat.getTag(f31331b);
        if (tag == null || (str = tag.toString()) == null) {
            str = "";
        }
        v(new f(str, switchCompat));
    }

    public final void k() {
        f31333d.clear();
        f31334e = "";
    }

    public final int m() {
        return f31331b;
    }

    public final void p(@NotNull View... viewArr) {
        String str;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        for (View view : viewArr) {
            Object tag = view.getTag(f31331b);
            if (tag == null || (str = tag.toString()) == null) {
                str = "";
            }
            if (!f31333d.containsKey(Integer.valueOf(view.hashCode()))) {
                if (str.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    arrayList.add(view);
                }
            }
        }
        y(arrayList);
    }

    public final void q(@NotNull View... viewArr) {
        j();
        for (EditText editText : viewArr) {
            if (editText.getTag(f31331b) != null) {
                if (editText instanceof EditText) {
                    EditText editText2 = editText;
                    if (editText2.getOnFocusChangeListener() == null) {
                        f31332c.put(Integer.valueOf(editText2.getId()), editText2.getText().toString());
                        editText.setOnFocusChangeListener(new i8(editText));
                    }
                } else if ((editText instanceof Button) || editText.hasOnClickListeners()) {
                    editText.setOnTouchListener(new j8(editText));
                }
            }
        }
        f0.M.postDelayed(new k8(), f31337h);
    }

    public final void u(@NotNull String str) {
        f31334e = str;
    }

    public final void w(@NotNull String str, String str2, String str3, String str4) {
        if (!l(str, str2, str3, str4)) {
            v(new c(str, str2, str3, str4));
        }
    }

    public final void x(@NotNull EditText editText) {
        String str;
        String obj;
        if (f31333d.containsKey(Integer.valueOf(editText.hashCode()))) {
            Object tag = editText.getTag(f31331b);
            String str2 = "";
            if (tag == null || (str = tag.toString()) == null) {
                str = str2;
            }
            Editable text = editText.getText();
            if (!(text == null || (obj = text.toString()) == null)) {
                str2 = obj;
            }
            if ((!n(str) || !r.E(s.C0(str2, f31334e))) && p1.u(str2)) {
                HashMap<Integer, String> hashMap = f31332c;
                if (!Intrinsics.a(hashMap.get(Integer.valueOf(editText.getId())), str2)) {
                    hashMap.put(Integer.valueOf(editText.getId()), str2);
                    v(new d(str, str2));
                }
            }
        }
    }
}
