package b7;

import f7.c;
import f7.d;
import f7.f;
import f7.h;
import gb.g3;
import gb.z0;
import java.util.ArrayList;
import java.util.List;

public class r extends a {

    /* renamed from: b  reason: collision with root package name */
    public String f17289b;

    /* renamed from: c  reason: collision with root package name */
    public String f17290c;

    /* renamed from: d  reason: collision with root package name */
    public String f17291d;

    /* renamed from: e  reason: collision with root package name */
    public c f17292e;

    /* renamed from: f  reason: collision with root package name */
    public f f17293f;

    /* renamed from: g  reason: collision with root package name */
    public h f17294g;

    /* renamed from: h  reason: collision with root package name */
    public int f17295h;

    /* renamed from: i  reason: collision with root package name */
    public int f17296i;

    /* renamed from: j  reason: collision with root package name */
    public int f17297j;

    /* renamed from: k  reason: collision with root package name */
    public d f17298k;

    /* renamed from: l  reason: collision with root package name */
    public String f17299l;

    /* renamed from: m  reason: collision with root package name */
    private String f17300m;

    /* renamed from: n  reason: collision with root package name */
    private List<g3> f17301n;

    public r(String str, String str2, String str3, String str4, f fVar) {
        this.f17299l = "UPDATE";
        this.f17300m = str4;
        this.f17289b = str2;
        this.f17290c = str;
        this.f17291d = str3;
        this.f17293f = fVar;
    }

    public static String d() {
        return z0.M0() ? "Stage" : "ConversationStateField";
    }

    public String a() {
        return "cm.UpdateConversationField";
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(org.json.JSONObject r11) throws org.json.JSONException {
        /*
            r10 = this;
            org.json.JSONObject r0 = r10.f17224a
            java.lang.String r1 = r10.f17289b
            java.lang.String r2 = "conversationId"
            r0.put(r2, r1)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            java.lang.String r3 = r10.f17291d
            r3.hashCode()
            int r4 = r3.hashCode()
            r5 = 0
            java.lang.String r6 = "ParticipantsChange"
            r7 = 1
            r8 = -1
            switch(r4) {
                case -1113130004: goto L_0x005b;
                case -901419997: goto L_0x0050;
                case -405832816: goto L_0x0047;
                case 23543368: goto L_0x003c;
                case 80204510: goto L_0x0031;
                case 87046968: goto L_0x0026;
                default: goto L_0x0024;
            }
        L_0x0024:
            r3 = -1
            goto L_0x0065
        L_0x0026:
            java.lang.String r4 = "DialogChange"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x002f
            goto L_0x0024
        L_0x002f:
            r3 = 5
            goto L_0x0065
        L_0x0031:
            java.lang.String r4 = "Stage"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x003a
            goto L_0x0024
        L_0x003a:
            r3 = 4
            goto L_0x0065
        L_0x003c:
            java.lang.String r4 = "TTRField"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0045
            goto L_0x0024
        L_0x0045:
            r3 = 3
            goto L_0x0065
        L_0x0047:
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x004e
            goto L_0x0024
        L_0x004e:
            r3 = 2
            goto L_0x0065
        L_0x0050:
            java.lang.String r4 = "CSATRate"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0059
            goto L_0x0024
        L_0x0059:
            r3 = 1
            goto L_0x0065
        L_0x005b:
            java.lang.String r4 = "ConversationStateField"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0064
            goto L_0x0024
        L_0x0064:
            r3 = 0
        L_0x0065:
            java.lang.String r4 = "type"
            java.lang.String r9 = "field"
            switch(r3) {
                case 0: goto L_0x013a;
                case 1: goto L_0x010e;
                case 2: goto L_0x00d7;
                case 3: goto L_0x00be;
                case 4: goto L_0x00ac;
                case 5: goto L_0x006e;
                default: goto L_0x006c;
            }
        L_0x006c:
            goto L_0x014a
        L_0x006e:
            java.lang.String r3 = r10.f17291d
            r0.put(r9, r3)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r5 = r10.f17290c
            java.lang.String r7 = "dialogId"
            r3.put(r7, r5)
            f7.f r5 = r10.f17293f
            java.lang.String r5 = r5.name()
            java.lang.String r7 = "state"
            r3.put(r7, r5)
            f7.f r5 = r10.f17293f
            f7.f r7 = f7.f.CLOSE
            if (r5 != r7) goto L_0x009b
            f7.b r5 = f7.b.CONSUMER
            java.lang.String r5 = r5.name()
            java.lang.String r7 = "closedBy"
            r3.put(r7, r5)
        L_0x009b:
            java.lang.String r5 = r10.f17289b
            r0.put(r2, r5)
            java.lang.String r2 = r10.f17299l
            r0.put(r4, r2)
            java.lang.String r2 = "dialog"
            r0.put(r2, r3)
            goto L_0x014a
        L_0x00ac:
            java.lang.String r2 = r10.f17291d
            r0.put(r9, r2)
            f7.c r2 = r10.f17292e
            java.lang.String r2 = r2.name()
            java.lang.String r3 = "stage"
            r0.put(r3, r2)
            goto L_0x014a
        L_0x00be:
            java.lang.String r2 = r10.f17291d
            r0.put(r9, r2)
            f7.h r2 = r10.f17294g
            java.lang.String r2 = r2.name()
            java.lang.String r3 = "ttrType"
            r0.put(r3, r2)
            int r2 = r10.f17295h
            java.lang.String r3 = "value"
            r0.put(r3, r2)
            goto L_0x014a
        L_0x00d7:
            java.util.List<gb.g3> r2 = r10.f17301n
            java.util.Iterator r2 = r2.iterator()
        L_0x00dd:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x014a
            java.lang.Object r3 = r2.next()
            gb.g3 r3 = (gb.g3) r3
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            r5.put(r9, r6)
            java.lang.String r7 = r3.b()
            r5.put(r4, r7)
            java.lang.String r7 = r3.c()
            java.lang.String r8 = "userId"
            r5.put(r8, r7)
            java.lang.String r3 = r3.a()
            java.lang.String r7 = "role"
            r5.put(r7, r3)
            r1.put(r5)
            goto L_0x00dd
        L_0x010e:
            java.lang.String r2 = r10.f17291d
            r0.put(r9, r2)
            int r2 = r10.f17297j
            if (r2 <= r8) goto L_0x011f
            if (r2 != r7) goto L_0x011a
            r5 = 1
        L_0x011a:
            java.lang.String r2 = "csatResolutionConfirmation"
            r0.put(r2, r5)
        L_0x011f:
            int r2 = r10.f17296i
            java.lang.String r3 = "csatRate"
            if (r2 != r8) goto L_0x012b
            java.lang.Object r2 = org.json.JSONObject.NULL
            r0.put(r3, r2)
            goto L_0x012e
        L_0x012b:
            r0.put(r3, r2)
        L_0x012e:
            f7.d r2 = r10.f17298k
            java.lang.String r2 = r2.name()
            java.lang.String r3 = "status"
            r0.put(r3, r2)
            goto L_0x014a
        L_0x013a:
            java.lang.String r2 = r10.f17291d
            r0.put(r9, r2)
            f7.c r2 = r10.f17292e
            java.lang.String r2 = r2.name()
            java.lang.String r3 = "conversationState"
            r0.put(r3, r2)
        L_0x014a:
            java.lang.String r2 = r10.f17291d
            boolean r2 = r2.equals(r6)
            java.lang.String r3 = "conversationField"
            if (r2 == 0) goto L_0x015a
            org.json.JSONObject r0 = r10.f17224a
            r0.put(r3, r1)
            goto L_0x015f
        L_0x015a:
            org.json.JSONObject r1 = r10.f17224a
            r1.put(r3, r0)
        L_0x015f:
            org.json.JSONObject r0 = r10.f17224a
            java.lang.String r1 = "body"
            r11.put(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.r.b(org.json.JSONObject):void");
    }

    public r(String str, String str2, c cVar) {
        this.f17289b = str;
        this.f17291d = str2;
        this.f17292e = cVar;
    }

    public r(String str, String str2, int i10, int i11, d dVar) {
        this.f17289b = str;
        this.f17291d = str2;
        this.f17296i = i10;
        this.f17297j = i11;
        this.f17298k = dVar;
    }

    public r(String str, String str2, h hVar, int i10) {
        this.f17289b = str;
        this.f17291d = str2;
        this.f17294g = hVar;
        this.f17295h = i10;
    }

    public r(String str, String str2, ArrayList<g3> arrayList) {
        this.f17289b = str;
        this.f17291d = str2;
        this.f17301n = arrayList;
    }
}
