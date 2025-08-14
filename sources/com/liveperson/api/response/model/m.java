package com.liveperson.api.response.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import u7.c;

public class m {

    /* renamed from: a  reason: collision with root package name */
    public String[] f18043a = new String[0];

    /* renamed from: b  reason: collision with root package name */
    public String[] f18044b = new String[0];

    /* renamed from: c  reason: collision with root package name */
    public String[] f18045c = new String[0];

    /* renamed from: d  reason: collision with root package name */
    public String[] f18046d = new String[0];

    /* renamed from: e  reason: collision with root package name */
    public String[] f18047e = new String[0];

    /* renamed from: f  reason: collision with root package name */
    public String[] f18048f = new String[0];

    /* renamed from: g  reason: collision with root package name */
    public String[] f18049g = new String[0];

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18050a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.liveperson.api.response.model.m$b[] r0 = com.liveperson.api.response.model.m.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18050a = r0
                com.liveperson.api.response.model.m$b r1 = com.liveperson.api.response.model.m.b.READER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18050a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.liveperson.api.response.model.m$b r1 = com.liveperson.api.response.model.m.b.MANAGER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18050a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.liveperson.api.response.model.m$b r1 = com.liveperson.api.response.model.m.b.CONSUMER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18050a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.liveperson.api.response.model.m$b r1 = com.liveperson.api.response.model.m.b.CONTROLLER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f18050a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.liveperson.api.response.model.m$b r1 = com.liveperson.api.response.model.m.b.ASSIGNED_AGENT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f18050a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.liveperson.api.response.model.m$b r1 = com.liveperson.api.response.model.m.b.AGENT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.api.response.model.m.a.<clinit>():void");
        }
    }

    public enum b {
        CONSUMER("CONSUMER"),
        ASSIGNED_AGENT("ASSIGNED_AGENT"),
        AGENT("AGENT"),
        MANAGER("MANAGER"),
        READER("READER"),
        CONTROLLER("CONTROLLER");
        
        private static final String TAG = "ParticipantRole";
        String participantType;

        private b(String str) {
            this.participantType = str;
        }

        public static b getParticipantRole(String str) {
            for (b bVar : values()) {
                if (bVar.participantType.equalsIgnoreCase(str)) {
                    return bVar;
                }
            }
            c.f17176a.d(TAG, r7.a.ERR_0000005A, "Unknown 'ParticipantRole' named: " + str);
            return null;
        }

        public static b parse(String str) {
            try {
                return valueOf(str);
            } catch (IllegalArgumentException unused) {
                for (b bVar : values()) {
                    if (bVar.name().equalsIgnoreCase(str)) {
                        return bVar;
                    }
                }
                return null;
            }
        }
    }

    private void d(b bVar) {
        String[] strArr = new String[0];
        if (bVar == b.MANAGER) {
            strArr = this.f18045c;
        } else if (bVar == b.ASSIGNED_AGENT) {
            strArr = this.f18044b;
        } else if (bVar == b.AGENT) {
            strArr = this.f18048f;
        } else if (bVar == b.READER) {
            strArr = this.f18046d;
        }
        String[] strArr2 = this.f18049g;
        String[] strArr3 = new String[(strArr.length + strArr2.length)];
        this.f18049g = strArr3;
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, this.f18049g, strArr.length, strArr2.length);
    }

    private void e(String[] strArr) {
        String[] strArr2 = this.f18043a;
        String[] strArr3 = new String[(strArr.length + strArr2.length)];
        this.f18043a = strArr3;
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, this.f18043a, strArr.length, strArr2.length);
    }

    private void f(String[] strArr) {
        String[] strArr2 = this.f18047e;
        String[] strArr3 = new String[(strArr.length + strArr2.length)];
        this.f18047e = strArr3;
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, this.f18047e, strArr.length, strArr2.length);
    }

    public void a(ArrayList<String> arrayList, b bVar) {
        b((String[]) arrayList.toArray(new String[0]), bVar);
    }

    public void b(String[] strArr, b bVar) {
        switch (a.f18050a[bVar.ordinal()]) {
            case 1:
                this.f18046d = strArr;
                d(bVar);
                return;
            case 2:
                this.f18045c = strArr;
                d(bVar);
                return;
            case 3:
                e(strArr);
                return;
            case 4:
                f(strArr);
                return;
            case 5:
                this.f18044b = strArr;
                d(bVar);
                return;
            case 6:
                this.f18048f = strArr;
                d(bVar);
                return;
            default:
                c cVar = c.f17176a;
                r7.a aVar = r7.a.ERR_0000005B;
                cVar.d("Participants", aVar, "Found new participant role: " + bVar + ". Ignore it!");
                return;
        }
    }

    public String[] c() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f18043a);
        arrayList.add(this.f18044b);
        arrayList.add(this.f18048f);
        arrayList.add(this.f18045c);
        arrayList.add(this.f18046d);
        arrayList.add(this.f18047e);
        arrayList.add(this.f18049g);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                return (String[]) hashSet.toArray(new String[0]);
            }
            for (String str : (String[]) it.next()) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
        }
    }
}
