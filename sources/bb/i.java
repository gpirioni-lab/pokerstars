package bb;

import gb.f;
import java.util.HashMap;
import java.util.Map;
import u7.c;
import w7.b;
import x7.e;

public class i extends c {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20467a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                m7.a[] r0 = m7.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20467a = r0
                m7.a r1 = m7.a.Integer     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20467a     // Catch:{ NoSuchFieldError -> 0x001d }
                m7.a r1 = m7.a.Dimension     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f20467a     // Catch:{ NoSuchFieldError -> 0x0028 }
                m7.a r1 = m7.a.Boolean     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: bb.i.a.<clinit>():void");
        }
    }

    private boolean j() {
        long currentTimeMillis = System.currentTimeMillis();
        long g10 = b.e().g("configuration_data_publish_date_preference_key", "appLevelPreferences", -1);
        c cVar = c.f17176a;
        cVar.a("CollectConfigurationDataTask", "Android configuration currentTimeInMillis: " + currentTimeMillis);
        cVar.a("CollectConfigurationDataTask", "Android configuration mLastDatePublish: " + g10);
        if (g10 == -1 || g10 - currentTimeMillis >= 2592000000L) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() {
        HashMap<Integer, String> i10 = m7.b.i(x7.a.class);
        m7.b.i(x7.b.class);
        HashMap<Integer, String> i11 = m7.b.i(e.class);
        HashMap<Integer, String> i12 = m7.b.i(x7.c.class);
        String str = "SDKConfiguration: " + l(i10, m7.a.Boolean) + l(i11, m7.a.Integer) + l(i12, m7.a.Dimension);
        c cVar = c.f17176a;
        cVar.a("CollectConfigurationDataTask", "Android configuration is: " + str);
        f.c();
        b.e().m("configuration_data_publish_date_preference_key", "appLevelPreferences", System.currentTimeMillis());
        cVar.a("CollectConfigurationDataTask", "Android configuration setLongValue: " + System.currentTimeMillis());
        this.f20439b.a();
    }

    private StringBuilder l(HashMap<Integer, String> hashMap, m7.a aVar) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry next : hashMap.entrySet()) {
            String str2 = (String) next.getValue();
            int i10 = a.f20467a[aVar.ordinal()];
            if (i10 == 1) {
                str = String.valueOf(m7.b.g(((Integer) next.getKey()).intValue()));
            } else if (i10 == 2) {
                str = String.valueOf(m7.b.e(((Integer) next.getKey()).intValue()));
            } else if (i10 != 3) {
                str = "unknown value";
            } else {
                str = String.valueOf(m7.b.b(((Integer) next.getKey()).intValue()));
            }
            sb2.append(" configurationId= ");
            sb2.append(str2);
            sb2.append(" value= ");
            sb2.append(str);
            sb2.append("\n");
        }
        return sb2;
    }

    public String d() {
        return "CollectConfigurationDataTask";
    }

    public void execute() {
        if (!j()) {
            c.f17176a.a("CollectConfigurationDataTask", "Android configuration should not execute");
            this.f20439b.a();
            return;
        }
        f.d();
        new Thread(new h(this)).start();
    }
}
