package we;

import android.widget.TextView;
import com.pokerstars.mf.MfLobbyService;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

public final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o f28740a = new o();

    private o() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0132, code lost:
        r5 = null;
        r4 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0146, code lost:
        r5 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0148, code lost:
        r14 = null;
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x014a, code lost:
        if (r4 != null) goto L_0x015a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x014c, code lost:
        if (r5 == null) goto L_0x015a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x014e, code lost:
        r4 = com.pokerstars.mf.z2.r(r5, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 62, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x015a, code lost:
        r7 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x015b, code lost:
        if (r14 == null) goto L_0x01d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x015d, code lost:
        if (r7 == null) goto L_0x01d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x015f, code lost:
        r15.setVisibility(0);
        r9 = (int) com.pokerstars.mf.w1.J(r14.get("fontSize"), 10.0f);
        r0 = com.pokerstars.casinog.views.d.f30691a;
        r5 = new xe.a(r15.getContext(), r7, com.pokerstars.mf.k1.CASINO_TAGS_ALL_CAPS.on(), r9, r0.i0(com.pokerstars.mf.w1.O(r14.get(com.pokerstars.mpbba.impl.styler.StyleConstants.PropertyNames.FONT), "casino"), r15.getContext()), true);
        r2 = com.pokerstars.mf.w1.s(r14, "bgnd");
        r3 = com.pokerstars.mf.w1.s(r14, "color");
        r14 = com.pokerstars.mf.w1.s(r14, "stroke");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01a9, code lost:
        if (r2 == null) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x01ab, code lost:
        if (r3 == null) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01ad, code lost:
        r5.b(r0.c0(r2));
        r5.d(r0.c0(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01bb, code lost:
        if (r14 == null) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01bd, code lost:
        r5.c(r0.c0(r14));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01c4, code lost:
        r14 = new xe.b(r15.getContext());
        r14.b(r5);
        r15.setText(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01d4, code lost:
        r15.setVisibility(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(java.lang.String r14, android.widget.TextView r15) {
        /*
            r13 = this;
            java.lang.String r0 = "casino-tags-style"
            com.google.gson.JsonObject r0 = com.pokerstars.mf.y7.f(r0)
            int r1 = r14.hashCode()
            java.lang.String r2 = "displayValue"
            java.lang.String r3 = "multiplier"
            r4 = 0
            switch(r1) {
                case -604381570: goto L_0x0135;
                case -530326384: goto L_0x011b;
                case -530324462: goto L_0x0103;
                case -530322540: goto L_0x00eb;
                case 72749: goto L_0x00d8;
                case 78208: goto L_0x00c4;
                case 477644328: goto L_0x00b0;
                case 739785924: goto L_0x0096;
                case 739870492: goto L_0x007c;
                case 739934879: goto L_0x0062;
                case 1457454736: goto L_0x0048;
                case 1457603691: goto L_0x002e;
                case 1458378257: goto L_0x0014;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0148
        L_0x0014:
            java.lang.String r1 = "multiplier20000"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x001e
            goto L_0x0148
        L_0x001e:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "20000"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x002e:
            java.lang.String r1 = "multiplier15000"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x0038
            goto L_0x0148
        L_0x0038:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "15000"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x0048:
            java.lang.String r1 = "multiplier10000"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x0052
            goto L_0x0148
        L_0x0052:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "10000"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x0062:
            java.lang.String r1 = "multiplier7500"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x006c
            goto L_0x0148
        L_0x006c:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "7500"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x007c:
            java.lang.String r1 = "multiplier5000"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x0086
            goto L_0x0148
        L_0x0086:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "5000"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x0096:
            java.lang.String r1 = "multiplier2500"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x00a0
            goto L_0x0148
        L_0x00a0:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "2500"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x00b0:
            java.lang.String r1 = "High Roller"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x00ba
            goto L_0x0148
        L_0x00ba:
            java.lang.String r14 = "highroller"
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r14)
            java.lang.String r0 = "TXTCLI_High_Roller"
            goto L_0x0146
        L_0x00c4:
            java.lang.String r1 = "New"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x00ce
            goto L_0x0148
        L_0x00ce:
            java.lang.String r14 = "new"
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r14)
            java.lang.String r0 = "TXTCLI_New"
            goto L_0x0146
        L_0x00d8:
            java.lang.String r1 = "Hot"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x00e2
            goto L_0x0148
        L_0x00e2:
            java.lang.String r14 = "hot"
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r14)
            java.lang.String r0 = "TXTACL_Hot"
            goto L_0x0146
        L_0x00eb:
            java.lang.String r1 = "multiplier500"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x00f4
            goto L_0x0148
        L_0x00f4:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "500"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x0103:
            java.lang.String r1 = "multiplier300"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x010c
            goto L_0x0148
        L_0x010c:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "300"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
            goto L_0x0132
        L_0x011b:
            java.lang.String r1 = "multiplier100"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x0124
            goto L_0x0148
        L_0x0124:
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r3)
            java.lang.String r0 = "100"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            java.lang.String r0 = com.pokerstars.mf.w1.A(r14, r0)
        L_0x0132:
            r5 = r4
            r4 = r0
            goto L_0x014a
        L_0x0135:
            java.lang.String r1 = "Exclusive"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x013e
            goto L_0x0148
        L_0x013e:
            java.lang.String r14 = "exclusive"
            com.google.gson.JsonObject r14 = com.pokerstars.mf.w1.u(r0, r14)
            java.lang.String r0 = "TXTMOB_Exclusive"
        L_0x0146:
            r5 = r0
            goto L_0x014a
        L_0x0148:
            r14 = r4
            r5 = r14
        L_0x014a:
            if (r4 != 0) goto L_0x015a
            if (r5 == 0) goto L_0x015a
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 62
            r12 = 0
            java.lang.String r4 = com.pokerstars.mf.z2.r(r5, r6, r7, r8, r9, r10, r11, r12)
        L_0x015a:
            r7 = r4
            if (r14 == 0) goto L_0x01d4
            if (r7 == 0) goto L_0x01d4
            r0 = 0
            r15.setVisibility(r0)
            java.lang.String r0 = "fontSize"
            com.google.gson.JsonElement r0 = r14.get(r0)
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = com.pokerstars.mf.w1.J(r0, r1)
            int r9 = (int) r0
            com.pokerstars.casinog.views.d r0 = com.pokerstars.casinog.views.d.f30691a
            java.lang.String r1 = "font"
            com.google.gson.JsonElement r1 = r14.get(r1)
            java.lang.String r2 = "casino"
            java.lang.String r1 = com.pokerstars.mf.w1.O(r1, r2)
            android.content.Context r2 = r15.getContext()
            android.graphics.Typeface r10 = r0.i0(r1, r2)
            com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.CASINO_TAGS_ALL_CAPS
            boolean r8 = r1.on()
            xe.a r1 = new xe.a
            android.content.Context r6 = r15.getContext()
            r11 = 1
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.lang.String r2 = "bgnd"
            com.google.gson.JsonElement r2 = com.pokerstars.mf.w1.s(r14, r2)
            java.lang.String r3 = "color"
            com.google.gson.JsonElement r3 = com.pokerstars.mf.w1.s(r14, r3)
            java.lang.String r4 = "stroke"
            com.google.gson.JsonElement r14 = com.pokerstars.mf.w1.s(r14, r4)
            if (r2 == 0) goto L_0x01c4
            if (r3 == 0) goto L_0x01c4
            int r2 = r0.c0(r2)
            r1.b(r2)
            int r2 = r0.c0(r3)
            r1.d(r2)
            if (r14 == 0) goto L_0x01c4
            int r14 = r0.c0(r14)
            r1.c(r14)
        L_0x01c4:
            xe.b r14 = new xe.b
            android.content.Context r0 = r15.getContext()
            r14.<init>(r0)
            r14.b(r1)
            r15.setText(r14)
            goto L_0x01d8
        L_0x01d4:
            r14 = 4
            r15.setVisibility(r14)
        L_0x01d8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: we.o.a(java.lang.String, android.widget.TextView):void");
    }

    public static final void b(@NotNull TextView[] textViewArr, boolean z10, boolean z11, boolean z12, boolean z13, int i10) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (z11) {
            arrayList.add("Exclusive");
        }
        if (z10) {
            arrayList.add("New");
        }
        if (i10 == 100) {
            arrayList.add("multiplier100");
        } else if (i10 == 300) {
            arrayList.add("multiplier300");
        } else if (i10 == 500) {
            arrayList.add("multiplier500");
        } else if (i10 == 2500) {
            arrayList.add("multiplier2500");
        } else if (i10 == 5000) {
            arrayList.add("multiplier5000");
        } else if (i10 == 7500) {
            arrayList.add("multiplier7500");
        } else if (i10 == 10000) {
            arrayList.add("multiplier10000");
        } else if (i10 == 15000) {
            arrayList.add("multiplier15000");
        } else if (i10 == 20000) {
            arrayList.add("multiplier20000");
        }
        if (z12) {
            arrayList.add("Hot");
        }
        if (z13) {
            arrayList.add("High Roller");
        }
        int T0 = MfLobbyService.n1().T0();
        int length = textViewArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 >= arrayList.size() || i11 >= T0) {
                str = null;
            } else {
                str = (String) arrayList.get(i11);
            }
            if (str != null) {
                f28740a.a(str, textViewArr[i11]);
            } else {
                textViewArr[i11].setVisibility(4);
            }
        }
    }
}
