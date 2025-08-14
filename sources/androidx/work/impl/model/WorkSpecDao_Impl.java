package androidx.work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.m0;
import androidx.room.p0;
import androidx.room.s0;
import androidx.work.impl.model.a;
import androidx.work.q;
import androidx.work.y;
import c3.n;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import r3.t;
import r3.y;

public final class WorkSpecDao_Impl implements t {

    /* renamed from: a  reason: collision with root package name */
    private final m0 f7579a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.room.k<a> f7580b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.room.j<a> f7581c;

    /* renamed from: d  reason: collision with root package name */
    private final s0 f7582d;

    /* renamed from: e  reason: collision with root package name */
    private final s0 f7583e;

    /* renamed from: f  reason: collision with root package name */
    private final s0 f7584f;

    /* renamed from: g  reason: collision with root package name */
    private final s0 f7585g;

    /* renamed from: h  reason: collision with root package name */
    private final s0 f7586h;

    /* renamed from: i  reason: collision with root package name */
    private final s0 f7587i;

    /* renamed from: j  reason: collision with root package name */
    private final s0 f7588j;

    /* renamed from: k  reason: collision with root package name */
    private final s0 f7589k;

    /* renamed from: l  reason: collision with root package name */
    private final s0 f7590l;

    /* renamed from: m  reason: collision with root package name */
    private final s0 f7591m;

    /* renamed from: n  reason: collision with root package name */
    private final s0 f7592n;

    class a extends s0 {
        a(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    class b extends s0 {
        b(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    class c extends s0 {
        c(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    class d extends s0 {
        d(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    class e extends androidx.room.k<a> {
        e(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: b */
        public void bind(n nVar, a aVar) {
            String str = aVar.f7609a;
            if (str == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, str);
            }
            y yVar = y.f14247a;
            nVar.w0(2, (long) y.j(aVar.f7610b));
            String str2 = aVar.f7611c;
            if (str2 == null) {
                nVar.H0(3);
            } else {
                nVar.o0(3, str2);
            }
            String str3 = aVar.f7612d;
            if (str3 == null) {
                nVar.H0(4);
            } else {
                nVar.o0(4, str3);
            }
            byte[] n10 = androidx.work.e.n(aVar.f7613e);
            if (n10 == null) {
                nVar.H0(5);
            } else {
                nVar.y0(5, n10);
            }
            byte[] n11 = androidx.work.e.n(aVar.f7614f);
            if (n11 == null) {
                nVar.H0(6);
            } else {
                nVar.y0(6, n11);
            }
            nVar.w0(7, aVar.f7615g);
            nVar.w0(8, aVar.f7616h);
            nVar.w0(9, aVar.f7617i);
            nVar.w0(10, (long) aVar.f7619k);
            nVar.w0(11, (long) y.a(aVar.f7620l));
            nVar.w0(12, aVar.f7621m);
            nVar.w0(13, aVar.f7622n);
            nVar.w0(14, aVar.f7623o);
            nVar.w0(15, aVar.f7624p);
            nVar.w0(16, aVar.f7625q ? 1 : 0);
            nVar.w0(17, (long) y.h(aVar.f7626r));
            nVar.w0(18, (long) aVar.g());
            nVar.w0(19, (long) aVar.f());
            androidx.work.c cVar = aVar.f7618j;
            if (cVar != null) {
                nVar.w0(20, (long) y.g(cVar.d()));
                nVar.w0(21, cVar.g() ? 1 : 0);
                nVar.w0(22, cVar.h() ? 1 : 0);
                nVar.w0(23, cVar.f() ? 1 : 0);
                nVar.w0(24, cVar.i() ? 1 : 0);
                nVar.w0(25, cVar.b());
                nVar.w0(26, cVar.a());
                byte[] i10 = y.i(cVar.c());
                if (i10 == null) {
                    nVar.H0(27);
                } else {
                    nVar.y0(27, i10);
                }
            } else {
                nVar.H0(20);
                nVar.H0(21);
                nVar.H0(22);
                nVar.H0(23);
                nVar.H0(24);
                nVar.H0(25);
                nVar.H0(26);
                nVar.H0(27);
            }
        }

        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    class f extends androidx.room.j<a> {
        f(m0 m0Var) {
            super(m0Var);
        }

        /* renamed from: a */
        public void bind(n nVar, a aVar) {
            String str = aVar.f7609a;
            if (str == null) {
                nVar.H0(1);
            } else {
                nVar.o0(1, str);
            }
            y yVar = y.f14247a;
            nVar.w0(2, (long) y.j(aVar.f7610b));
            String str2 = aVar.f7611c;
            if (str2 == null) {
                nVar.H0(3);
            } else {
                nVar.o0(3, str2);
            }
            String str3 = aVar.f7612d;
            if (str3 == null) {
                nVar.H0(4);
            } else {
                nVar.o0(4, str3);
            }
            byte[] n10 = androidx.work.e.n(aVar.f7613e);
            if (n10 == null) {
                nVar.H0(5);
            } else {
                nVar.y0(5, n10);
            }
            byte[] n11 = androidx.work.e.n(aVar.f7614f);
            if (n11 == null) {
                nVar.H0(6);
            } else {
                nVar.y0(6, n11);
            }
            nVar.w0(7, aVar.f7615g);
            nVar.w0(8, aVar.f7616h);
            nVar.w0(9, aVar.f7617i);
            nVar.w0(10, (long) aVar.f7619k);
            nVar.w0(11, (long) y.a(aVar.f7620l));
            nVar.w0(12, aVar.f7621m);
            nVar.w0(13, aVar.f7622n);
            nVar.w0(14, aVar.f7623o);
            nVar.w0(15, aVar.f7624p);
            nVar.w0(16, aVar.f7625q ? 1 : 0);
            nVar.w0(17, (long) y.h(aVar.f7626r));
            nVar.w0(18, (long) aVar.g());
            nVar.w0(19, (long) aVar.f());
            androidx.work.c cVar = aVar.f7618j;
            if (cVar != null) {
                nVar.w0(20, (long) y.g(cVar.d()));
                nVar.w0(21, cVar.g() ? 1 : 0);
                nVar.w0(22, cVar.h() ? 1 : 0);
                nVar.w0(23, cVar.f() ? 1 : 0);
                nVar.w0(24, cVar.i() ? 1 : 0);
                nVar.w0(25, cVar.b());
                nVar.w0(26, cVar.a());
                byte[] i10 = y.i(cVar.c());
                if (i10 == null) {
                    nVar.H0(27);
                } else {
                    nVar.y0(27, i10);
                }
            } else {
                nVar.H0(20);
                nVar.H0(21);
                nVar.H0(22);
                nVar.H0(23);
                nVar.H0(24);
                nVar.H0(25);
                nVar.H0(26);
                nVar.H0(27);
            }
            String str4 = aVar.f7609a;
            if (str4 == null) {
                nVar.H0(28);
            } else {
                nVar.o0(28, str4);
            }
        }

        public String createQuery() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    class g extends s0 {
        g(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    class h extends s0 {
        h(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    class i extends s0 {
        i(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    class j extends s0 {
        j(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    class k extends s0 {
        k(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    class l extends s0 {
        l(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    class m extends s0 {
        m(m0 m0Var) {
            super(m0Var);
        }

        public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public WorkSpecDao_Impl(m0 m0Var) {
        this.f7579a = m0Var;
        this.f7580b = new e(m0Var);
        this.f7581c = new f(m0Var);
        this.f7582d = new g(m0Var);
        this.f7583e = new h(m0Var);
        this.f7584f = new i(m0Var);
        this.f7585g = new j(m0Var);
        this.f7586h = new k(m0Var);
        this.f7587i = new l(m0Var);
        this.f7588j = new m(m0Var);
        this.f7589k = new a(m0Var);
        this.f7590l = new b(m0Var);
        this.f7591m = new c(m0Var);
        this.f7592n = new d(m0Var);
    }

    private void __fetchRelationshipWorkProgressAsandroidxWorkData(androidx.collection.a<String, ArrayList<androidx.work.e>> aVar) {
        byte[] bArr;
        int i10;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                androidx.collection.a aVar2 = new androidx.collection.a(999);
                int size = aVar.size();
                int i11 = 0;
                loop0:
                while (true) {
                    i10 = 0;
                    while (i11 < size) {
                        aVar2.put(aVar.i(i11), aVar.m(i11));
                        i11++;
                        i10++;
                        if (i10 == 999) {
                            __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                            aVar2 = new androidx.collection.a(999);
                        }
                    }
                    break loop0;
                }
                if (i10 > 0) {
                    __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                    return;
                }
                return;
            }
            StringBuilder b10 = a3.d.b();
            b10.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            a3.d.a(b10, size2);
            b10.append(")");
            p0 d10 = p0.d(b10.toString(), size2 + 0);
            int i12 = 1;
            for (String next : keySet) {
                if (next == null) {
                    d10.H0(i12);
                } else {
                    d10.o0(i12, next);
                }
                i12++;
            }
            Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
            try {
                int d11 = a3.a.d(c10, "work_spec_id");
                if (d11 != -1) {
                    while (c10.moveToNext()) {
                        ArrayList arrayList = aVar.get(c10.getString(d11));
                        if (arrayList != null) {
                            if (c10.isNull(0)) {
                                bArr = null;
                            } else {
                                bArr = c10.getBlob(0);
                            }
                            arrayList.add(androidx.work.e.g(bArr));
                        }
                    }
                    c10.close();
                }
            } finally {
                c10.close();
            }
        }
    }

    private void __fetchRelationshipWorkTagAsjavaLangString(androidx.collection.a<String, ArrayList<String>> aVar) {
        String str;
        int i10;
        Set<String> keySet = aVar.keySet();
        if (!keySet.isEmpty()) {
            if (aVar.size() > 999) {
                androidx.collection.a aVar2 = new androidx.collection.a(999);
                int size = aVar.size();
                int i11 = 0;
                loop0:
                while (true) {
                    i10 = 0;
                    while (i11 < size) {
                        aVar2.put(aVar.i(i11), aVar.m(i11));
                        i11++;
                        i10++;
                        if (i10 == 999) {
                            __fetchRelationshipWorkTagAsjavaLangString(aVar2);
                            aVar2 = new androidx.collection.a(999);
                        }
                    }
                    break loop0;
                }
                if (i10 > 0) {
                    __fetchRelationshipWorkTagAsjavaLangString(aVar2);
                    return;
                }
                return;
            }
            StringBuilder b10 = a3.d.b();
            b10.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size2 = keySet.size();
            a3.d.a(b10, size2);
            b10.append(")");
            p0 d10 = p0.d(b10.toString(), size2 + 0);
            int i12 = 1;
            for (String next : keySet) {
                if (next == null) {
                    d10.H0(i12);
                } else {
                    d10.o0(i12, next);
                }
                i12++;
            }
            Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
            try {
                int d11 = a3.a.d(c10, "work_spec_id");
                if (d11 != -1) {
                    while (c10.moveToNext()) {
                        ArrayList arrayList = aVar.get(c10.getString(d11));
                        if (arrayList != null) {
                            if (c10.isNull(0)) {
                                str = null;
                            } else {
                                str = c10.getString(0);
                            }
                            arrayList.add(str);
                        }
                    }
                    c10.close();
                }
            } finally {
                c10.close();
            }
        }
    }

    public static List<Class<?>> w() {
        return Collections.emptyList();
    }

    public y.a a(String str) {
        Integer num;
        p0 d10 = p0.d("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f7579a.assertNotSuspendingTransaction();
        y.a aVar = null;
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst()) {
                if (c10.isNull(0)) {
                    num = null;
                } else {
                    num = Integer.valueOf(c10.getInt(0));
                }
                if (num != null) {
                    r3.y yVar = r3.y.f14247a;
                    aVar = r3.y.f(num.intValue());
                }
            }
            return aVar;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public void b(String str) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7582d.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f7579a.beginTransaction();
        try {
            acquire.v();
            this.f7579a.setTransactionSuccessful();
        } finally {
            this.f7579a.endTransaction();
            this.f7582d.release(acquire);
        }
    }

    public void c(String str) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7584f.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f7579a.beginTransaction();
        try {
            acquire.v();
            this.f7579a.setTransactionSuccessful();
        } finally {
            this.f7579a.endTransaction();
            this.f7584f.release(acquire);
        }
    }

    public List<a> d(long j10) {
        p0 p0Var;
        String str;
        String str2;
        String str3;
        byte[] bArr;
        byte[] bArr2;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        int i14;
        byte[] bArr3;
        p0 d10 = p0.d("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        d10.w0(1, j10);
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            int e10 = a3.a.e(c10, TtmlNode.ATTR_ID);
            int e11 = a3.a.e(c10, RemoteConfigConstants.ResponseFieldKey.STATE);
            int e12 = a3.a.e(c10, "worker_class_name");
            int e13 = a3.a.e(c10, "input_merger_class_name");
            int e14 = a3.a.e(c10, "input");
            int e15 = a3.a.e(c10, "output");
            int e16 = a3.a.e(c10, "initial_delay");
            int e17 = a3.a.e(c10, "interval_duration");
            int e18 = a3.a.e(c10, "flex_duration");
            int e19 = a3.a.e(c10, "run_attempt_count");
            int e20 = a3.a.e(c10, "backoff_policy");
            int e21 = a3.a.e(c10, "backoff_delay_duration");
            int e22 = a3.a.e(c10, "last_enqueue_time");
            int e23 = a3.a.e(c10, "minimum_retention_duration");
            p0Var = d10;
            try {
                int e24 = a3.a.e(c10, "schedule_requested_at");
                int e25 = a3.a.e(c10, "run_in_foreground");
                int e26 = a3.a.e(c10, "out_of_quota_policy");
                int e27 = a3.a.e(c10, "period_count");
                int e28 = a3.a.e(c10, "generation");
                int e29 = a3.a.e(c10, "required_network_type");
                int e30 = a3.a.e(c10, "requires_charging");
                int e31 = a3.a.e(c10, "requires_device_idle");
                int e32 = a3.a.e(c10, "requires_battery_not_low");
                int e33 = a3.a.e(c10, "requires_storage_not_low");
                int e34 = a3.a.e(c10, "trigger_content_update_delay");
                int e35 = a3.a.e(c10, "trigger_max_content_delay");
                int e36 = a3.a.e(c10, "content_uri_triggers");
                int i15 = e23;
                ArrayList arrayList = new ArrayList(c10.getCount());
                while (c10.moveToNext()) {
                    if (c10.isNull(e10)) {
                        str = null;
                    } else {
                        str = c10.getString(e10);
                    }
                    y.a f10 = r3.y.f(c10.getInt(e11));
                    if (c10.isNull(e12)) {
                        str2 = null;
                    } else {
                        str2 = c10.getString(e12);
                    }
                    if (c10.isNull(e13)) {
                        str3 = null;
                    } else {
                        str3 = c10.getString(e13);
                    }
                    if (c10.isNull(e14)) {
                        bArr = null;
                    } else {
                        bArr = c10.getBlob(e14);
                    }
                    androidx.work.e g10 = androidx.work.e.g(bArr);
                    if (c10.isNull(e15)) {
                        bArr2 = null;
                    } else {
                        bArr2 = c10.getBlob(e15);
                    }
                    androidx.work.e g11 = androidx.work.e.g(bArr2);
                    long j11 = c10.getLong(e16);
                    long j12 = c10.getLong(e17);
                    long j13 = c10.getLong(e18);
                    int i16 = c10.getInt(e19);
                    androidx.work.a c11 = r3.y.c(c10.getInt(e20));
                    long j14 = c10.getLong(e21);
                    long j15 = c10.getLong(e22);
                    int i17 = i15;
                    long j16 = c10.getLong(i17);
                    int i18 = e10;
                    int i19 = e24;
                    long j17 = c10.getLong(i19);
                    e24 = i19;
                    int i20 = e25;
                    if (c10.getInt(i20) != 0) {
                        e25 = i20;
                        i10 = e26;
                        z10 = true;
                    } else {
                        e25 = i20;
                        i10 = e26;
                        z10 = false;
                    }
                    androidx.work.t e37 = r3.y.e(c10.getInt(i10));
                    e26 = i10;
                    int i21 = e27;
                    int i22 = c10.getInt(i21);
                    e27 = i21;
                    int i23 = e28;
                    int i24 = c10.getInt(i23);
                    e28 = i23;
                    int i25 = e29;
                    q d11 = r3.y.d(c10.getInt(i25));
                    e29 = i25;
                    int i26 = e30;
                    if (c10.getInt(i26) != 0) {
                        e30 = i26;
                        i11 = e31;
                        z11 = true;
                    } else {
                        e30 = i26;
                        i11 = e31;
                        z11 = false;
                    }
                    if (c10.getInt(i11) != 0) {
                        e31 = i11;
                        i12 = e32;
                        z12 = true;
                    } else {
                        e31 = i11;
                        i12 = e32;
                        z12 = false;
                    }
                    if (c10.getInt(i12) != 0) {
                        e32 = i12;
                        i13 = e33;
                        z13 = true;
                    } else {
                        e32 = i12;
                        i13 = e33;
                        z13 = false;
                    }
                    if (c10.getInt(i13) != 0) {
                        e33 = i13;
                        i14 = e34;
                        z14 = true;
                    } else {
                        e33 = i13;
                        i14 = e34;
                        z14 = false;
                    }
                    long j18 = c10.getLong(i14);
                    e34 = i14;
                    int i27 = e35;
                    long j19 = c10.getLong(i27);
                    e35 = i27;
                    int i28 = e36;
                    if (c10.isNull(i28)) {
                        bArr3 = null;
                    } else {
                        bArr3 = c10.getBlob(i28);
                    }
                    e36 = i28;
                    arrayList.add(new a(str, f10, str2, str3, g10, g11, j11, j12, j13, new androidx.work.c(d11, z11, z12, z13, z14, j18, j19, r3.y.b(bArr3)), i16, c11, j14, j15, j16, j17, z10, e37, i22, i24));
                    e10 = i18;
                    i15 = i17;
                }
                c10.close();
                p0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                c10.close();
                p0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            p0Var = d10;
            c10.close();
            p0Var.release();
            throw th;
        }
    }

    public void e(a aVar) {
        this.f7579a.assertNotSuspendingTransaction();
        this.f7579a.beginTransaction();
        try {
            this.f7580b.a(aVar);
            this.f7579a.setTransactionSuccessful();
        } finally {
            this.f7579a.endTransaction();
        }
    }

    public List<a> f() {
        p0 p0Var;
        String str;
        String str2;
        String str3;
        byte[] bArr;
        byte[] bArr2;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        int i14;
        byte[] bArr3;
        p0 d10 = p0.d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            int e10 = a3.a.e(c10, TtmlNode.ATTR_ID);
            int e11 = a3.a.e(c10, RemoteConfigConstants.ResponseFieldKey.STATE);
            int e12 = a3.a.e(c10, "worker_class_name");
            int e13 = a3.a.e(c10, "input_merger_class_name");
            int e14 = a3.a.e(c10, "input");
            int e15 = a3.a.e(c10, "output");
            int e16 = a3.a.e(c10, "initial_delay");
            int e17 = a3.a.e(c10, "interval_duration");
            int e18 = a3.a.e(c10, "flex_duration");
            int e19 = a3.a.e(c10, "run_attempt_count");
            int e20 = a3.a.e(c10, "backoff_policy");
            int e21 = a3.a.e(c10, "backoff_delay_duration");
            int e22 = a3.a.e(c10, "last_enqueue_time");
            int e23 = a3.a.e(c10, "minimum_retention_duration");
            p0Var = d10;
            try {
                int e24 = a3.a.e(c10, "schedule_requested_at");
                int e25 = a3.a.e(c10, "run_in_foreground");
                int e26 = a3.a.e(c10, "out_of_quota_policy");
                int e27 = a3.a.e(c10, "period_count");
                int e28 = a3.a.e(c10, "generation");
                int e29 = a3.a.e(c10, "required_network_type");
                int e30 = a3.a.e(c10, "requires_charging");
                int e31 = a3.a.e(c10, "requires_device_idle");
                int e32 = a3.a.e(c10, "requires_battery_not_low");
                int e33 = a3.a.e(c10, "requires_storage_not_low");
                int e34 = a3.a.e(c10, "trigger_content_update_delay");
                int e35 = a3.a.e(c10, "trigger_max_content_delay");
                int e36 = a3.a.e(c10, "content_uri_triggers");
                int i15 = e23;
                ArrayList arrayList = new ArrayList(c10.getCount());
                while (c10.moveToNext()) {
                    if (c10.isNull(e10)) {
                        str = null;
                    } else {
                        str = c10.getString(e10);
                    }
                    y.a f10 = r3.y.f(c10.getInt(e11));
                    if (c10.isNull(e12)) {
                        str2 = null;
                    } else {
                        str2 = c10.getString(e12);
                    }
                    if (c10.isNull(e13)) {
                        str3 = null;
                    } else {
                        str3 = c10.getString(e13);
                    }
                    if (c10.isNull(e14)) {
                        bArr = null;
                    } else {
                        bArr = c10.getBlob(e14);
                    }
                    androidx.work.e g10 = androidx.work.e.g(bArr);
                    if (c10.isNull(e15)) {
                        bArr2 = null;
                    } else {
                        bArr2 = c10.getBlob(e15);
                    }
                    androidx.work.e g11 = androidx.work.e.g(bArr2);
                    long j10 = c10.getLong(e16);
                    long j11 = c10.getLong(e17);
                    long j12 = c10.getLong(e18);
                    int i16 = c10.getInt(e19);
                    androidx.work.a c11 = r3.y.c(c10.getInt(e20));
                    long j13 = c10.getLong(e21);
                    long j14 = c10.getLong(e22);
                    int i17 = i15;
                    long j15 = c10.getLong(i17);
                    int i18 = e10;
                    int i19 = e24;
                    long j16 = c10.getLong(i19);
                    e24 = i19;
                    int i20 = e25;
                    if (c10.getInt(i20) != 0) {
                        e25 = i20;
                        i10 = e26;
                        z10 = true;
                    } else {
                        e25 = i20;
                        i10 = e26;
                        z10 = false;
                    }
                    androidx.work.t e37 = r3.y.e(c10.getInt(i10));
                    e26 = i10;
                    int i21 = e27;
                    int i22 = c10.getInt(i21);
                    e27 = i21;
                    int i23 = e28;
                    int i24 = c10.getInt(i23);
                    e28 = i23;
                    int i25 = e29;
                    q d11 = r3.y.d(c10.getInt(i25));
                    e29 = i25;
                    int i26 = e30;
                    if (c10.getInt(i26) != 0) {
                        e30 = i26;
                        i11 = e31;
                        z11 = true;
                    } else {
                        e30 = i26;
                        i11 = e31;
                        z11 = false;
                    }
                    if (c10.getInt(i11) != 0) {
                        e31 = i11;
                        i12 = e32;
                        z12 = true;
                    } else {
                        e31 = i11;
                        i12 = e32;
                        z12 = false;
                    }
                    if (c10.getInt(i12) != 0) {
                        e32 = i12;
                        i13 = e33;
                        z13 = true;
                    } else {
                        e32 = i12;
                        i13 = e33;
                        z13 = false;
                    }
                    if (c10.getInt(i13) != 0) {
                        e33 = i13;
                        i14 = e34;
                        z14 = true;
                    } else {
                        e33 = i13;
                        i14 = e34;
                        z14 = false;
                    }
                    long j17 = c10.getLong(i14);
                    e34 = i14;
                    int i27 = e35;
                    long j18 = c10.getLong(i27);
                    e35 = i27;
                    int i28 = e36;
                    if (c10.isNull(i28)) {
                        bArr3 = null;
                    } else {
                        bArr3 = c10.getBlob(i28);
                    }
                    e36 = i28;
                    arrayList.add(new a(str, f10, str2, str3, g10, g11, j10, j11, j12, new androidx.work.c(d11, z11, z12, z13, z14, j17, j18, r3.y.b(bArr3)), i16, c11, j13, j14, j15, j16, z10, e37, i22, i24));
                    e10 = i18;
                    i15 = i17;
                }
                c10.close();
                p0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                c10.close();
                p0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            p0Var = d10;
            c10.close();
            p0Var.release();
            throw th;
        }
    }

    public List<String> g(String str) {
        String str2;
        p0 d10 = p0.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(0)) {
                    str2 = null;
                } else {
                    str2 = c10.getString(0);
                }
                arrayList.add(str2);
            }
            return arrayList;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public a h(String str) {
        p0 p0Var;
        a aVar;
        String str2;
        String str3;
        String str4;
        byte[] bArr;
        byte[] bArr2;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        int i14;
        byte[] bArr3;
        String str5 = str;
        p0 d10 = p0.d("SELECT * FROM workspec WHERE id=?", 1);
        if (str5 == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str5);
        }
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            int e10 = a3.a.e(c10, TtmlNode.ATTR_ID);
            int e11 = a3.a.e(c10, RemoteConfigConstants.ResponseFieldKey.STATE);
            int e12 = a3.a.e(c10, "worker_class_name");
            int e13 = a3.a.e(c10, "input_merger_class_name");
            int e14 = a3.a.e(c10, "input");
            int e15 = a3.a.e(c10, "output");
            int e16 = a3.a.e(c10, "initial_delay");
            int e17 = a3.a.e(c10, "interval_duration");
            int e18 = a3.a.e(c10, "flex_duration");
            int e19 = a3.a.e(c10, "run_attempt_count");
            int e20 = a3.a.e(c10, "backoff_policy");
            int e21 = a3.a.e(c10, "backoff_delay_duration");
            int e22 = a3.a.e(c10, "last_enqueue_time");
            int e23 = a3.a.e(c10, "minimum_retention_duration");
            p0Var = d10;
            try {
                int e24 = a3.a.e(c10, "schedule_requested_at");
                int e25 = a3.a.e(c10, "run_in_foreground");
                int e26 = a3.a.e(c10, "out_of_quota_policy");
                int e27 = a3.a.e(c10, "period_count");
                int e28 = a3.a.e(c10, "generation");
                int e29 = a3.a.e(c10, "required_network_type");
                int e30 = a3.a.e(c10, "requires_charging");
                int e31 = a3.a.e(c10, "requires_device_idle");
                int e32 = a3.a.e(c10, "requires_battery_not_low");
                int e33 = a3.a.e(c10, "requires_storage_not_low");
                int e34 = a3.a.e(c10, "trigger_content_update_delay");
                int e35 = a3.a.e(c10, "trigger_max_content_delay");
                int e36 = a3.a.e(c10, "content_uri_triggers");
                if (c10.moveToFirst()) {
                    if (c10.isNull(e10)) {
                        str2 = null;
                    } else {
                        str2 = c10.getString(e10);
                    }
                    y.a f10 = r3.y.f(c10.getInt(e11));
                    if (c10.isNull(e12)) {
                        str3 = null;
                    } else {
                        str3 = c10.getString(e12);
                    }
                    if (c10.isNull(e13)) {
                        str4 = null;
                    } else {
                        str4 = c10.getString(e13);
                    }
                    if (c10.isNull(e14)) {
                        bArr = null;
                    } else {
                        bArr = c10.getBlob(e14);
                    }
                    androidx.work.e g10 = androidx.work.e.g(bArr);
                    if (c10.isNull(e15)) {
                        bArr2 = null;
                    } else {
                        bArr2 = c10.getBlob(e15);
                    }
                    androidx.work.e g11 = androidx.work.e.g(bArr2);
                    long j10 = c10.getLong(e16);
                    long j11 = c10.getLong(e17);
                    long j12 = c10.getLong(e18);
                    int i15 = c10.getInt(e19);
                    androidx.work.a c11 = r3.y.c(c10.getInt(e20));
                    long j13 = c10.getLong(e21);
                    long j14 = c10.getLong(e22);
                    long j15 = c10.getLong(e23);
                    long j16 = c10.getLong(e24);
                    if (c10.getInt(e25) != 0) {
                        i10 = e26;
                        z10 = true;
                    } else {
                        i10 = e26;
                        z10 = false;
                    }
                    androidx.work.t e37 = r3.y.e(c10.getInt(i10));
                    int i16 = c10.getInt(e27);
                    int i17 = c10.getInt(e28);
                    q d11 = r3.y.d(c10.getInt(e29));
                    if (c10.getInt(e30) != 0) {
                        i11 = e31;
                        z11 = true;
                    } else {
                        i11 = e31;
                        z11 = false;
                    }
                    if (c10.getInt(i11) != 0) {
                        i12 = e32;
                        z12 = true;
                    } else {
                        i12 = e32;
                        z12 = false;
                    }
                    if (c10.getInt(i12) != 0) {
                        i13 = e33;
                        z13 = true;
                    } else {
                        i13 = e33;
                        z13 = false;
                    }
                    if (c10.getInt(i13) != 0) {
                        i14 = e34;
                        z14 = true;
                    } else {
                        i14 = e34;
                        z14 = false;
                    }
                    long j17 = c10.getLong(i14);
                    long j18 = c10.getLong(e35);
                    if (c10.isNull(e36)) {
                        bArr3 = null;
                    } else {
                        bArr3 = c10.getBlob(e36);
                    }
                    aVar = new a(str2, f10, str3, str4, g10, g11, j10, j11, j12, new androidx.work.c(d11, z11, z12, z13, z14, j17, j18, r3.y.b(bArr3)), i15, c11, j13, j14, j15, j16, z10, e37, i16, i17);
                } else {
                    aVar = null;
                }
                c10.close();
                p0Var.release();
                return aVar;
            } catch (Throwable th2) {
                th = th2;
                c10.close();
                p0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            p0Var = d10;
            c10.close();
            p0Var.release();
            throw th;
        }
    }

    public void i(String str, long j10) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7586h.acquire();
        acquire.w0(1, j10);
        if (str == null) {
            acquire.H0(2);
        } else {
            acquire.o0(2, str);
        }
        this.f7579a.beginTransaction();
        try {
            acquire.v();
            this.f7579a.setTransactionSuccessful();
        } finally {
            this.f7579a.endTransaction();
            this.f7586h.release(acquire);
        }
    }

    public List<String> j(String str) {
        String str2;
        p0 d10 = p0.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(0)) {
                    str2 = null;
                } else {
                    str2 = c10.getString(0);
                }
                arrayList.add(str2);
            }
            return arrayList;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public List<androidx.work.e> k(String str) {
        byte[] bArr;
        p0 d10 = p0.d("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(0)) {
                    bArr = null;
                } else {
                    bArr = c10.getBlob(0);
                }
                arrayList.add(androidx.work.e.g(bArr));
            }
            return arrayList;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public List<a> l(int i10) {
        p0 p0Var;
        String str;
        String str2;
        String str3;
        byte[] bArr;
        byte[] bArr2;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        byte[] bArr3;
        p0 d10 = p0.d("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        d10.w0(1, (long) i10);
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            int e10 = a3.a.e(c10, TtmlNode.ATTR_ID);
            int e11 = a3.a.e(c10, RemoteConfigConstants.ResponseFieldKey.STATE);
            int e12 = a3.a.e(c10, "worker_class_name");
            int e13 = a3.a.e(c10, "input_merger_class_name");
            int e14 = a3.a.e(c10, "input");
            int e15 = a3.a.e(c10, "output");
            int e16 = a3.a.e(c10, "initial_delay");
            int e17 = a3.a.e(c10, "interval_duration");
            int e18 = a3.a.e(c10, "flex_duration");
            int e19 = a3.a.e(c10, "run_attempt_count");
            int e20 = a3.a.e(c10, "backoff_policy");
            int e21 = a3.a.e(c10, "backoff_delay_duration");
            int e22 = a3.a.e(c10, "last_enqueue_time");
            int e23 = a3.a.e(c10, "minimum_retention_duration");
            p0Var = d10;
            try {
                int e24 = a3.a.e(c10, "schedule_requested_at");
                int e25 = a3.a.e(c10, "run_in_foreground");
                int e26 = a3.a.e(c10, "out_of_quota_policy");
                int e27 = a3.a.e(c10, "period_count");
                int e28 = a3.a.e(c10, "generation");
                int e29 = a3.a.e(c10, "required_network_type");
                int e30 = a3.a.e(c10, "requires_charging");
                int e31 = a3.a.e(c10, "requires_device_idle");
                int e32 = a3.a.e(c10, "requires_battery_not_low");
                int e33 = a3.a.e(c10, "requires_storage_not_low");
                int e34 = a3.a.e(c10, "trigger_content_update_delay");
                int e35 = a3.a.e(c10, "trigger_max_content_delay");
                int e36 = a3.a.e(c10, "content_uri_triggers");
                int i16 = e23;
                ArrayList arrayList = new ArrayList(c10.getCount());
                while (c10.moveToNext()) {
                    if (c10.isNull(e10)) {
                        str = null;
                    } else {
                        str = c10.getString(e10);
                    }
                    y.a f10 = r3.y.f(c10.getInt(e11));
                    if (c10.isNull(e12)) {
                        str2 = null;
                    } else {
                        str2 = c10.getString(e12);
                    }
                    if (c10.isNull(e13)) {
                        str3 = null;
                    } else {
                        str3 = c10.getString(e13);
                    }
                    if (c10.isNull(e14)) {
                        bArr = null;
                    } else {
                        bArr = c10.getBlob(e14);
                    }
                    androidx.work.e g10 = androidx.work.e.g(bArr);
                    if (c10.isNull(e15)) {
                        bArr2 = null;
                    } else {
                        bArr2 = c10.getBlob(e15);
                    }
                    androidx.work.e g11 = androidx.work.e.g(bArr2);
                    long j10 = c10.getLong(e16);
                    long j11 = c10.getLong(e17);
                    long j12 = c10.getLong(e18);
                    int i17 = c10.getInt(e19);
                    androidx.work.a c11 = r3.y.c(c10.getInt(e20));
                    long j13 = c10.getLong(e21);
                    long j14 = c10.getLong(e22);
                    int i18 = i16;
                    long j15 = c10.getLong(i18);
                    int i19 = e10;
                    int i20 = e24;
                    long j16 = c10.getLong(i20);
                    e24 = i20;
                    int i21 = e25;
                    if (c10.getInt(i21) != 0) {
                        e25 = i21;
                        i11 = e26;
                        z10 = true;
                    } else {
                        e25 = i21;
                        i11 = e26;
                        z10 = false;
                    }
                    androidx.work.t e37 = r3.y.e(c10.getInt(i11));
                    e26 = i11;
                    int i22 = e27;
                    int i23 = c10.getInt(i22);
                    e27 = i22;
                    int i24 = e28;
                    int i25 = c10.getInt(i24);
                    e28 = i24;
                    int i26 = e29;
                    q d11 = r3.y.d(c10.getInt(i26));
                    e29 = i26;
                    int i27 = e30;
                    if (c10.getInt(i27) != 0) {
                        e30 = i27;
                        i12 = e31;
                        z11 = true;
                    } else {
                        e30 = i27;
                        i12 = e31;
                        z11 = false;
                    }
                    if (c10.getInt(i12) != 0) {
                        e31 = i12;
                        i13 = e32;
                        z12 = true;
                    } else {
                        e31 = i12;
                        i13 = e32;
                        z12 = false;
                    }
                    if (c10.getInt(i13) != 0) {
                        e32 = i13;
                        i14 = e33;
                        z13 = true;
                    } else {
                        e32 = i13;
                        i14 = e33;
                        z13 = false;
                    }
                    if (c10.getInt(i14) != 0) {
                        e33 = i14;
                        i15 = e34;
                        z14 = true;
                    } else {
                        e33 = i14;
                        i15 = e34;
                        z14 = false;
                    }
                    long j17 = c10.getLong(i15);
                    e34 = i15;
                    int i28 = e35;
                    long j18 = c10.getLong(i28);
                    e35 = i28;
                    int i29 = e36;
                    if (c10.isNull(i29)) {
                        bArr3 = null;
                    } else {
                        bArr3 = c10.getBlob(i29);
                    }
                    e36 = i29;
                    arrayList.add(new a(str, f10, str2, str3, g10, g11, j10, j11, j12, new androidx.work.c(d11, z11, z12, z13, z14, j17, j18, r3.y.b(bArr3)), i17, c11, j13, j14, j15, j16, z10, e37, i23, i25));
                    e10 = i19;
                    i16 = i18;
                }
                c10.close();
                p0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                c10.close();
                p0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            p0Var = d10;
            c10.close();
            p0Var.release();
            throw th;
        }
    }

    public int m() {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7590l.acquire();
        this.f7579a.beginTransaction();
        try {
            int v10 = acquire.v();
            this.f7579a.setTransactionSuccessful();
            return v10;
        } finally {
            this.f7579a.endTransaction();
            this.f7590l.release(acquire);
        }
    }

    public int n(String str, long j10) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7589k.acquire();
        acquire.w0(1, j10);
        if (str == null) {
            acquire.H0(2);
        } else {
            acquire.o0(2, str);
        }
        this.f7579a.beginTransaction();
        try {
            int v10 = acquire.v();
            this.f7579a.setTransactionSuccessful();
            return v10;
        } finally {
            this.f7579a.endTransaction();
            this.f7589k.release(acquire);
        }
    }

    public List<a.b> o(String str) {
        String str2;
        p0 d10 = p0.d("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            d10.H0(1);
        } else {
            d10.o0(1, str);
        }
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(c10.getCount());
            while (c10.moveToNext()) {
                if (c10.isNull(0)) {
                    str2 = null;
                } else {
                    str2 = c10.getString(0);
                }
                arrayList.add(new a.b(str2, r3.y.f(c10.getInt(1))));
            }
            return arrayList;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public List<a> p(int i10) {
        p0 p0Var;
        String str;
        String str2;
        String str3;
        byte[] bArr;
        byte[] bArr2;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        byte[] bArr3;
        p0 d10 = p0.d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        d10.w0(1, (long) i10);
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            int e10 = a3.a.e(c10, TtmlNode.ATTR_ID);
            int e11 = a3.a.e(c10, RemoteConfigConstants.ResponseFieldKey.STATE);
            int e12 = a3.a.e(c10, "worker_class_name");
            int e13 = a3.a.e(c10, "input_merger_class_name");
            int e14 = a3.a.e(c10, "input");
            int e15 = a3.a.e(c10, "output");
            int e16 = a3.a.e(c10, "initial_delay");
            int e17 = a3.a.e(c10, "interval_duration");
            int e18 = a3.a.e(c10, "flex_duration");
            int e19 = a3.a.e(c10, "run_attempt_count");
            int e20 = a3.a.e(c10, "backoff_policy");
            int e21 = a3.a.e(c10, "backoff_delay_duration");
            int e22 = a3.a.e(c10, "last_enqueue_time");
            int e23 = a3.a.e(c10, "minimum_retention_duration");
            p0Var = d10;
            try {
                int e24 = a3.a.e(c10, "schedule_requested_at");
                int e25 = a3.a.e(c10, "run_in_foreground");
                int e26 = a3.a.e(c10, "out_of_quota_policy");
                int e27 = a3.a.e(c10, "period_count");
                int e28 = a3.a.e(c10, "generation");
                int e29 = a3.a.e(c10, "required_network_type");
                int e30 = a3.a.e(c10, "requires_charging");
                int e31 = a3.a.e(c10, "requires_device_idle");
                int e32 = a3.a.e(c10, "requires_battery_not_low");
                int e33 = a3.a.e(c10, "requires_storage_not_low");
                int e34 = a3.a.e(c10, "trigger_content_update_delay");
                int e35 = a3.a.e(c10, "trigger_max_content_delay");
                int e36 = a3.a.e(c10, "content_uri_triggers");
                int i16 = e23;
                ArrayList arrayList = new ArrayList(c10.getCount());
                while (c10.moveToNext()) {
                    if (c10.isNull(e10)) {
                        str = null;
                    } else {
                        str = c10.getString(e10);
                    }
                    y.a f10 = r3.y.f(c10.getInt(e11));
                    if (c10.isNull(e12)) {
                        str2 = null;
                    } else {
                        str2 = c10.getString(e12);
                    }
                    if (c10.isNull(e13)) {
                        str3 = null;
                    } else {
                        str3 = c10.getString(e13);
                    }
                    if (c10.isNull(e14)) {
                        bArr = null;
                    } else {
                        bArr = c10.getBlob(e14);
                    }
                    androidx.work.e g10 = androidx.work.e.g(bArr);
                    if (c10.isNull(e15)) {
                        bArr2 = null;
                    } else {
                        bArr2 = c10.getBlob(e15);
                    }
                    androidx.work.e g11 = androidx.work.e.g(bArr2);
                    long j10 = c10.getLong(e16);
                    long j11 = c10.getLong(e17);
                    long j12 = c10.getLong(e18);
                    int i17 = c10.getInt(e19);
                    androidx.work.a c11 = r3.y.c(c10.getInt(e20));
                    long j13 = c10.getLong(e21);
                    long j14 = c10.getLong(e22);
                    int i18 = i16;
                    long j15 = c10.getLong(i18);
                    int i19 = e10;
                    int i20 = e24;
                    long j16 = c10.getLong(i20);
                    e24 = i20;
                    int i21 = e25;
                    if (c10.getInt(i21) != 0) {
                        e25 = i21;
                        i11 = e26;
                        z10 = true;
                    } else {
                        e25 = i21;
                        i11 = e26;
                        z10 = false;
                    }
                    androidx.work.t e37 = r3.y.e(c10.getInt(i11));
                    e26 = i11;
                    int i22 = e27;
                    int i23 = c10.getInt(i22);
                    e27 = i22;
                    int i24 = e28;
                    int i25 = c10.getInt(i24);
                    e28 = i24;
                    int i26 = e29;
                    q d11 = r3.y.d(c10.getInt(i26));
                    e29 = i26;
                    int i27 = e30;
                    if (c10.getInt(i27) != 0) {
                        e30 = i27;
                        i12 = e31;
                        z11 = true;
                    } else {
                        e30 = i27;
                        i12 = e31;
                        z11 = false;
                    }
                    if (c10.getInt(i12) != 0) {
                        e31 = i12;
                        i13 = e32;
                        z12 = true;
                    } else {
                        e31 = i12;
                        i13 = e32;
                        z12 = false;
                    }
                    if (c10.getInt(i13) != 0) {
                        e32 = i13;
                        i14 = e33;
                        z13 = true;
                    } else {
                        e32 = i13;
                        i14 = e33;
                        z13 = false;
                    }
                    if (c10.getInt(i14) != 0) {
                        e33 = i14;
                        i15 = e34;
                        z14 = true;
                    } else {
                        e33 = i14;
                        i15 = e34;
                        z14 = false;
                    }
                    long j17 = c10.getLong(i15);
                    e34 = i15;
                    int i28 = e35;
                    long j18 = c10.getLong(i28);
                    e35 = i28;
                    int i29 = e36;
                    if (c10.isNull(i29)) {
                        bArr3 = null;
                    } else {
                        bArr3 = c10.getBlob(i29);
                    }
                    e36 = i29;
                    arrayList.add(new a(str, f10, str2, str3, g10, g11, j10, j11, j12, new androidx.work.c(d11, z11, z12, z13, z14, j17, j18, r3.y.b(bArr3)), i17, c11, j13, j14, j15, j16, z10, e37, i23, i25));
                    e10 = i19;
                    i16 = i18;
                }
                c10.close();
                p0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                c10.close();
                p0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            p0Var = d10;
            c10.close();
            p0Var.release();
            throw th;
        }
    }

    public int q(y.a aVar, String str) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7583e.acquire();
        acquire.w0(1, (long) r3.y.j(aVar));
        if (str == null) {
            acquire.H0(2);
        } else {
            acquire.o0(2, str);
        }
        this.f7579a.beginTransaction();
        try {
            int v10 = acquire.v();
            this.f7579a.setTransactionSuccessful();
            return v10;
        } finally {
            this.f7579a.endTransaction();
            this.f7583e.release(acquire);
        }
    }

    public void r(String str, androidx.work.e eVar) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7585g.acquire();
        byte[] n10 = androidx.work.e.n(eVar);
        if (n10 == null) {
            acquire.H0(1);
        } else {
            acquire.y0(1, n10);
        }
        if (str == null) {
            acquire.H0(2);
        } else {
            acquire.o0(2, str);
        }
        this.f7579a.beginTransaction();
        try {
            acquire.v();
            this.f7579a.setTransactionSuccessful();
        } finally {
            this.f7579a.endTransaction();
            this.f7585g.release(acquire);
        }
    }

    public List<a> s() {
        p0 p0Var;
        String str;
        String str2;
        String str3;
        byte[] bArr;
        byte[] bArr2;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        int i14;
        byte[] bArr3;
        p0 d10 = p0.d("SELECT * FROM workspec WHERE state=1", 0);
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            int e10 = a3.a.e(c10, TtmlNode.ATTR_ID);
            int e11 = a3.a.e(c10, RemoteConfigConstants.ResponseFieldKey.STATE);
            int e12 = a3.a.e(c10, "worker_class_name");
            int e13 = a3.a.e(c10, "input_merger_class_name");
            int e14 = a3.a.e(c10, "input");
            int e15 = a3.a.e(c10, "output");
            int e16 = a3.a.e(c10, "initial_delay");
            int e17 = a3.a.e(c10, "interval_duration");
            int e18 = a3.a.e(c10, "flex_duration");
            int e19 = a3.a.e(c10, "run_attempt_count");
            int e20 = a3.a.e(c10, "backoff_policy");
            int e21 = a3.a.e(c10, "backoff_delay_duration");
            int e22 = a3.a.e(c10, "last_enqueue_time");
            int e23 = a3.a.e(c10, "minimum_retention_duration");
            p0Var = d10;
            try {
                int e24 = a3.a.e(c10, "schedule_requested_at");
                int e25 = a3.a.e(c10, "run_in_foreground");
                int e26 = a3.a.e(c10, "out_of_quota_policy");
                int e27 = a3.a.e(c10, "period_count");
                int e28 = a3.a.e(c10, "generation");
                int e29 = a3.a.e(c10, "required_network_type");
                int e30 = a3.a.e(c10, "requires_charging");
                int e31 = a3.a.e(c10, "requires_device_idle");
                int e32 = a3.a.e(c10, "requires_battery_not_low");
                int e33 = a3.a.e(c10, "requires_storage_not_low");
                int e34 = a3.a.e(c10, "trigger_content_update_delay");
                int e35 = a3.a.e(c10, "trigger_max_content_delay");
                int e36 = a3.a.e(c10, "content_uri_triggers");
                int i15 = e23;
                ArrayList arrayList = new ArrayList(c10.getCount());
                while (c10.moveToNext()) {
                    if (c10.isNull(e10)) {
                        str = null;
                    } else {
                        str = c10.getString(e10);
                    }
                    y.a f10 = r3.y.f(c10.getInt(e11));
                    if (c10.isNull(e12)) {
                        str2 = null;
                    } else {
                        str2 = c10.getString(e12);
                    }
                    if (c10.isNull(e13)) {
                        str3 = null;
                    } else {
                        str3 = c10.getString(e13);
                    }
                    if (c10.isNull(e14)) {
                        bArr = null;
                    } else {
                        bArr = c10.getBlob(e14);
                    }
                    androidx.work.e g10 = androidx.work.e.g(bArr);
                    if (c10.isNull(e15)) {
                        bArr2 = null;
                    } else {
                        bArr2 = c10.getBlob(e15);
                    }
                    androidx.work.e g11 = androidx.work.e.g(bArr2);
                    long j10 = c10.getLong(e16);
                    long j11 = c10.getLong(e17);
                    long j12 = c10.getLong(e18);
                    int i16 = c10.getInt(e19);
                    androidx.work.a c11 = r3.y.c(c10.getInt(e20));
                    long j13 = c10.getLong(e21);
                    long j14 = c10.getLong(e22);
                    int i17 = i15;
                    long j15 = c10.getLong(i17);
                    int i18 = e10;
                    int i19 = e24;
                    long j16 = c10.getLong(i19);
                    e24 = i19;
                    int i20 = e25;
                    if (c10.getInt(i20) != 0) {
                        e25 = i20;
                        i10 = e26;
                        z10 = true;
                    } else {
                        e25 = i20;
                        i10 = e26;
                        z10 = false;
                    }
                    androidx.work.t e37 = r3.y.e(c10.getInt(i10));
                    e26 = i10;
                    int i21 = e27;
                    int i22 = c10.getInt(i21);
                    e27 = i21;
                    int i23 = e28;
                    int i24 = c10.getInt(i23);
                    e28 = i23;
                    int i25 = e29;
                    q d11 = r3.y.d(c10.getInt(i25));
                    e29 = i25;
                    int i26 = e30;
                    if (c10.getInt(i26) != 0) {
                        e30 = i26;
                        i11 = e31;
                        z11 = true;
                    } else {
                        e30 = i26;
                        i11 = e31;
                        z11 = false;
                    }
                    if (c10.getInt(i11) != 0) {
                        e31 = i11;
                        i12 = e32;
                        z12 = true;
                    } else {
                        e31 = i11;
                        i12 = e32;
                        z12 = false;
                    }
                    if (c10.getInt(i12) != 0) {
                        e32 = i12;
                        i13 = e33;
                        z13 = true;
                    } else {
                        e32 = i12;
                        i13 = e33;
                        z13 = false;
                    }
                    if (c10.getInt(i13) != 0) {
                        e33 = i13;
                        i14 = e34;
                        z14 = true;
                    } else {
                        e33 = i13;
                        i14 = e34;
                        z14 = false;
                    }
                    long j17 = c10.getLong(i14);
                    e34 = i14;
                    int i27 = e35;
                    long j18 = c10.getLong(i27);
                    e35 = i27;
                    int i28 = e36;
                    if (c10.isNull(i28)) {
                        bArr3 = null;
                    } else {
                        bArr3 = c10.getBlob(i28);
                    }
                    e36 = i28;
                    arrayList.add(new a(str, f10, str2, str3, g10, g11, j10, j11, j12, new androidx.work.c(d11, z11, z12, z13, z14, j17, j18, r3.y.b(bArr3)), i16, c11, j13, j14, j15, j16, z10, e37, i22, i24));
                    e10 = i18;
                    i15 = i17;
                }
                c10.close();
                p0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                c10.close();
                p0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            p0Var = d10;
            c10.close();
            p0Var.release();
            throw th;
        }
    }

    public boolean t() {
        boolean z10 = false;
        p0 d10 = p0.d("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f7579a.assertNotSuspendingTransaction();
        Cursor c10 = a3.b.c(this.f7579a, d10, false, (CancellationSignal) null);
        try {
            if (c10.moveToFirst() && c10.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            c10.close();
            d10.release();
        }
    }

    public int u(String str) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7588j.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f7579a.beginTransaction();
        try {
            int v10 = acquire.v();
            this.f7579a.setTransactionSuccessful();
            return v10;
        } finally {
            this.f7579a.endTransaction();
            this.f7588j.release(acquire);
        }
    }

    public int v(String str) {
        this.f7579a.assertNotSuspendingTransaction();
        n acquire = this.f7587i.acquire();
        if (str == null) {
            acquire.H0(1);
        } else {
            acquire.o0(1, str);
        }
        this.f7579a.beginTransaction();
        try {
            int v10 = acquire.v();
            this.f7579a.setTransactionSuccessful();
            return v10;
        } finally {
            this.f7579a.endTransaction();
            this.f7587i.release(acquire);
        }
    }
}
