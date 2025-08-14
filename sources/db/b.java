package db;

import java.util.HashMap;
import r7.a;
import s9.x0;
import u7.c;

public class b implements g {

    /* renamed from: a  reason: collision with root package name */
    private final String f24847a;

    /* renamed from: b  reason: collision with root package name */
    private String f24848b;

    /* renamed from: c  reason: collision with root package name */
    private String f24849c;

    /* renamed from: d  reason: collision with root package name */
    private String f24850d;

    /* renamed from: e  reason: collision with root package name */
    private String f24851e;

    /* renamed from: f  reason: collision with root package name */
    private String f24852f;

    /* renamed from: g  reason: collision with root package name */
    private String f24853g;

    /* renamed from: h  reason: collision with root package name */
    private String f24854h;

    /* renamed from: i  reason: collision with root package name */
    private String f24855i;

    /* renamed from: j  reason: collision with root package name */
    private String f24856j;

    /* renamed from: k  reason: collision with root package name */
    private String f24857k;

    /* renamed from: l  reason: collision with root package name */
    private String f24858l;

    /* renamed from: m  reason: collision with root package name */
    private String f24859m;

    /* renamed from: n  reason: collision with root package name */
    private String f24860n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f24861o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f24862p;

    public b(String str) {
        this.f24847a = str;
        this.f24848b = w7.b.e().i("asyncMessagingEnt", str, (String) null);
        this.f24849c = w7.b.e().i("tokenizer", str, (String) null);
        this.f24850d = w7.b.e().i("idp", str, (String) null);
        this.f24851e = w7.b.e().i("pusher", str, (String) null);
        this.f24852f = w7.b.e().i("acCdnDomain", str, (String) null);
        this.f24853g = w7.b.e().i("leCdnDomain", str, (String) null);
        this.f24854h = w7.b.e().i("loggos", str, (String) null);
        this.f24855i = w7.b.e().i("swift", str, (String) null);
        this.f24856j = w7.b.e().i("msgHist", str, (String) null);
        this.f24857k = w7.b.e().i("eventManager", str, (String) null);
        this.f24858l = w7.b.e().i("otelDomainConsumerSdk", str, (String) null);
        this.f24859m = w7.b.e().i("ac_cdn_version_key", str, (String) null);
        this.f24860n = w7.b.e().i("le_cdn_version_key", str, (String) null);
        this.f24861o = w7.b.e().d("full_connection_flow_required_key", str, true);
        this.f24862p = w7.b.e().d("auto_messages_enabled_key", str, false);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a5, code lost:
        if (r6.equals("loggos") == false) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean k(java.util.HashMap<java.lang.String, java.lang.String> r5, java.lang.String r6, java.lang.String r7) {
        /*
            r4 = this;
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            r0 = 0
            if (r5 == 0) goto L_0x00cd
            w7.b r1 = w7.b.e()
            java.lang.String r2 = r4.f24847a
            r1.n(r6, r2, r5)
            r1 = 1
            if (r7 == 0) goto L_0x001d
            boolean r7 = r5.equals(r7)
            if (r7 != 0) goto L_0x001d
            r7 = 1
            goto L_0x001e
        L_0x001d:
            r7 = 0
        L_0x001e:
            r6.hashCode()
            r2 = -1
            int r3 = r6.hashCode()
            switch(r3) {
                case -1097337145: goto L_0x009f;
                case -976921273: goto L_0x0094;
                case -929442344: goto L_0x0089;
                case -493784812: goto L_0x007e;
                case 104117: goto L_0x0073;
                case 109854227: goto L_0x0068;
                case 142124823: goto L_0x005d;
                case 1343377987: goto L_0x0052;
                case 1743516595: goto L_0x0046;
                case 1817495523: goto L_0x0039;
                case 2050180431: goto L_0x002c;
                default: goto L_0x0029;
            }
        L_0x0029:
            r0 = -1
            goto L_0x00a8
        L_0x002c:
            java.lang.String r0 = "acCdnDomain"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0035
            goto L_0x0029
        L_0x0035:
            r0 = 10
            goto L_0x00a8
        L_0x0039:
            java.lang.String r0 = "asyncMessagingEnt"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0042
            goto L_0x0029
        L_0x0042:
            r0 = 9
            goto L_0x00a8
        L_0x0046:
            java.lang.String r0 = "eventManager"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x004f
            goto L_0x0029
        L_0x004f:
            r0 = 8
            goto L_0x00a8
        L_0x0052:
            java.lang.String r0 = "msgHist"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x005b
            goto L_0x0029
        L_0x005b:
            r0 = 7
            goto L_0x00a8
        L_0x005d:
            java.lang.String r0 = "tokenizer"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0066
            goto L_0x0029
        L_0x0066:
            r0 = 6
            goto L_0x00a8
        L_0x0068:
            java.lang.String r0 = "swift"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0071
            goto L_0x0029
        L_0x0071:
            r0 = 5
            goto L_0x00a8
        L_0x0073:
            java.lang.String r0 = "idp"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x007c
            goto L_0x0029
        L_0x007c:
            r0 = 4
            goto L_0x00a8
        L_0x007e:
            java.lang.String r0 = "otelDomainConsumerSdk"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0087
            goto L_0x0029
        L_0x0087:
            r0 = 3
            goto L_0x00a8
        L_0x0089:
            java.lang.String r0 = "leCdnDomain"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0092
            goto L_0x0029
        L_0x0092:
            r0 = 2
            goto L_0x00a8
        L_0x0094:
            java.lang.String r0 = "pusher"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x009d
            goto L_0x0029
        L_0x009d:
            r0 = 1
            goto L_0x00a8
        L_0x009f:
            java.lang.String r1 = "loggos"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x00a8
            goto L_0x0029
        L_0x00a8:
            switch(r0) {
                case 0: goto L_0x00ca;
                case 1: goto L_0x00c7;
                case 2: goto L_0x00c4;
                case 3: goto L_0x00c1;
                case 4: goto L_0x00be;
                case 5: goto L_0x00bb;
                case 6: goto L_0x00b8;
                case 7: goto L_0x00b5;
                case 8: goto L_0x00b2;
                case 9: goto L_0x00af;
                case 10: goto L_0x00ac;
                default: goto L_0x00ab;
            }
        L_0x00ab:
            goto L_0x00cc
        L_0x00ac:
            r4.f24852f = r5
            goto L_0x00cc
        L_0x00af:
            r4.f24848b = r5
            goto L_0x00cc
        L_0x00b2:
            r4.f24857k = r5
            goto L_0x00cc
        L_0x00b5:
            r4.f24856j = r5
            goto L_0x00cc
        L_0x00b8:
            r4.f24849c = r5
            goto L_0x00cc
        L_0x00bb:
            r4.f24855i = r5
            goto L_0x00cc
        L_0x00be:
            r4.f24850d = r5
            goto L_0x00cc
        L_0x00c1:
            r4.f24858l = r5
            goto L_0x00cc
        L_0x00c4:
            r4.f24853g = r5
            goto L_0x00cc
        L_0x00c7:
            r4.f24851e = r5
            goto L_0x00cc
        L_0x00ca:
            r4.f24854h = r5
        L_0x00cc:
            r0 = r7
        L_0x00cd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: db.b.k(java.util.HashMap, java.lang.String, java.lang.String):boolean");
    }

    public boolean a() {
        return this.f24862p;
    }

    public boolean b() {
        return (this.f24848b == null || this.f24849c == null || this.f24850d == null || this.f24851e == null || this.f24852f == null || this.f24853g == null || this.f24854h == null || this.f24856j == null) ? false : true;
    }

    public boolean c() {
        String str;
        if (this.f24860n == null || (str = this.f24859m) == null || (x0.b(str) && x0.b(this.f24860n))) {
            return true;
        }
        return false;
    }

    public void d(boolean z10) {
        this.f24861o = z10;
        w7.b.e().k("full_connection_flow_required_key", this.f24847a, z10);
    }

    public void e(String str) {
        if (str != null) {
            w7.b.e().n("ac_cdn_version_key", this.f24847a, str);
            this.f24859m = str;
        }
    }

    public void f(String str) {
        if (str != null) {
            w7.b.e().n("le_cdn_version_key", this.f24847a, str);
            this.f24860n = str;
        }
    }

    public boolean g() {
        return this.f24861o;
    }

    public void h(boolean z10) {
        this.f24862p = z10;
        w7.b.e().k("auto_messages_enabled_key", this.f24847a, z10);
    }

    public String i(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1097337145:
                if (str.equals("loggos")) {
                    c10 = 0;
                    break;
                }
                break;
            case -976921273:
                if (str.equals("pusher")) {
                    c10 = 1;
                    break;
                }
                break;
            case -929442344:
                if (str.equals("leCdnDomain")) {
                    c10 = 2;
                    break;
                }
                break;
            case -493784812:
                if (str.equals("otelDomainConsumerSdk")) {
                    c10 = 3;
                    break;
                }
                break;
            case 104117:
                if (str.equals("idp")) {
                    c10 = 4;
                    break;
                }
                break;
            case 109854227:
                if (str.equals("swift")) {
                    c10 = 5;
                    break;
                }
                break;
            case 142124823:
                if (str.equals("tokenizer")) {
                    c10 = 6;
                    break;
                }
                break;
            case 1343377987:
                if (str.equals("msgHist")) {
                    c10 = 7;
                    break;
                }
                break;
            case 1743516595:
                if (str.equals("eventManager")) {
                    c10 = 8;
                    break;
                }
                break;
            case 1817495523:
                if (str.equals("asyncMessagingEnt")) {
                    c10 = 9;
                    break;
                }
                break;
            case 2050180431:
                if (str.equals("acCdnDomain")) {
                    c10 = 10;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return this.f24854h;
            case 1:
                return this.f24851e;
            case 2:
                return this.f24853g;
            case 3:
                return this.f24858l;
            case 4:
                return this.f24850d;
            case 5:
                return this.f24855i;
            case 6:
                return this.f24849c;
            case 7:
                return this.f24856j;
            case 8:
                return this.f24857k;
            case 9:
                return this.f24848b;
            case 10:
                return this.f24852f;
            default:
                return null;
        }
    }

    public boolean j(HashMap<String, String> hashMap) {
        if (hashMap == null) {
            c.f17176a.d("ConnectionParamsCache", a.ERR_0000000F, "updateCsdsDomains: domains received are null");
            return false;
        }
        boolean k10 = k(hashMap, "asyncMessagingEnt", this.f24848b);
        boolean z10 = true;
        if (k(hashMap, "tokenizer", this.f24849c)) {
            k10 = true;
        }
        if (k(hashMap, "idp", this.f24850d)) {
            k10 = true;
        }
        if (k(hashMap, "pusher", this.f24851e)) {
            k10 = true;
        }
        if (k(hashMap, "acCdnDomain", this.f24852f)) {
            k10 = true;
        }
        if (k(hashMap, "leCdnDomain", this.f24853g)) {
            k10 = true;
        }
        if (k(hashMap, "loggos", this.f24854h)) {
            k10 = true;
        }
        if (k(hashMap, "swift", this.f24855i)) {
            k10 = true;
        }
        if (k(hashMap, "msgHist", this.f24856j)) {
            k10 = true;
        }
        if (k(hashMap, "eventManager", this.f24857k)) {
            k10 = true;
        }
        if (!k(hashMap, "otelDomainConsumerSdk", this.f24858l)) {
            z10 = k10;
        }
        wb.b bVar = wb.b.f28574a;
        if (bVar.d()) {
            bVar.b().c().t(hashMap);
        }
        return z10;
    }
}
