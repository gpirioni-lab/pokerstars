package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.impl.e;
import androidx.work.impl.model.a;
import androidx.work.impl.v;
import androidx.work.impl.w;
import androidx.work.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import r3.l;

public class b implements e {

    /* renamed from: e  reason: collision with root package name */
    private static final String f7428e = p.i("CommandHandler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7429a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<l, f> f7430b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Object f7431c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private final w f7432d;

    b(@NonNull Context context, @NonNull w wVar) {
        this.f7429a = context;
        this.f7432d = wVar;
    }

    static Intent a(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent b(@NonNull Context context, @NonNull l lVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return s(intent, lVar);
    }

    static Intent c(@NonNull Context context, @NonNull l lVar, boolean z10) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return s(intent, lVar);
    }

    static Intent e(@NonNull Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    static Intent f(@NonNull Context context, @NonNull l lVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return s(intent, lVar);
    }

    static Intent g(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    static Intent h(@NonNull Context context, @NonNull l lVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return s(intent, lVar);
    }

    private void i(@NonNull Intent intent, int i10, @NonNull g gVar) {
        p e10 = p.e();
        String str = f7428e;
        e10.a(str, "Handling constraints changed " + intent);
        new c(this.f7429a, i10, gVar).a();
    }

    private void j(@NonNull Intent intent, int i10, @NonNull g gVar) {
        synchronized (this.f7431c) {
            l r10 = r(intent);
            p e10 = p.e();
            String str = f7428e;
            e10.a(str, "Handing delay met for " + r10);
            if (!this.f7430b.containsKey(r10)) {
                f fVar = new f(this.f7429a, i10, gVar, this.f7432d.e(r10));
                this.f7430b.put(r10, fVar);
                fVar.g();
            } else {
                p e11 = p.e();
                e11.a(str, "WorkSpec " + r10 + " is is already being handled for ACTION_DELAY_MET");
            }
        }
    }

    private void k(@NonNull Intent intent, int i10) {
        l r10 = r(intent);
        boolean z10 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        p e10 = p.e();
        String str = f7428e;
        e10.a(str, "Handling onExecutionCompleted " + intent + ", " + i10);
        d(r10, z10);
    }

    private void l(@NonNull Intent intent, int i10, @NonNull g gVar) {
        p e10 = p.e();
        String str = f7428e;
        e10.a(str, "Handling reschedule " + intent + ", " + i10);
        gVar.g().v();
    }

    private void m(@NonNull Intent intent, int i10, @NonNull g gVar) {
        l r10 = r(intent);
        p e10 = p.e();
        String str = f7428e;
        e10.a(str, "Handling schedule work for " + r10);
        WorkDatabase r11 = gVar.g().r();
        r11.beginTransaction();
        try {
            a h10 = r11.i().h(r10.b());
            if (h10 == null) {
                p e11 = p.e();
                e11.k(str, "Skipping scheduling " + r10 + " because it's no longer in the DB");
            } else if (h10.f7610b.isFinished()) {
                p e12 = p.e();
                e12.k(str, "Skipping scheduling " + r10 + "because it is finished.");
                r11.endTransaction();
            } else {
                long c10 = h10.c();
                if (!h10.h()) {
                    p e13 = p.e();
                    e13.a(str, "Setting up Alarms for " + r10 + "at " + c10);
                    a.c(this.f7429a, r11, r10, c10);
                } else {
                    p e14 = p.e();
                    e14.a(str, "Opportunistically setting an alarm for " + r10 + "at " + c10);
                    a.c(this.f7429a, r11, r10, c10);
                    gVar.f().a().execute(new g.b(gVar, a(this.f7429a), i10));
                }
                r11.setTransactionSuccessful();
                r11.endTransaction();
            }
        } finally {
            r11.endTransaction();
        }
    }

    private void n(@NonNull Intent intent, @NonNull g gVar) {
        List<v> list;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i10 = extras.getInt("KEY_WORKSPEC_GENERATION");
            list = new ArrayList<>(1);
            v b10 = this.f7432d.b(new l(string, i10));
            if (b10 != null) {
                list.add(b10);
            }
        } else {
            list = this.f7432d.c(string);
        }
        for (v vVar : list) {
            p e10 = p.e();
            String str = f7428e;
            e10.a(str, "Handing stopWork work for " + string);
            gVar.g().A(vVar);
            a.a(this.f7429a, gVar.g().r(), vVar.a());
            gVar.d(vVar.a(), false);
        }
    }

    private static boolean o(@Nullable Bundle bundle, @NonNull String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    static l r(@NonNull Intent intent) {
        return new l(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent s(@NonNull Intent intent, @NonNull l lVar) {
        intent.putExtra("KEY_WORKSPEC_ID", lVar.b());
        intent.putExtra("KEY_WORKSPEC_GENERATION", lVar.a());
        return intent;
    }

    public void d(@NonNull l lVar, boolean z10) {
        synchronized (this.f7431c) {
            f remove = this.f7430b.remove(lVar);
            this.f7432d.b(lVar);
            if (remove != null) {
                remove.h(z10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        boolean z10;
        synchronized (this.f7431c) {
            if (!this.f7430b.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public void q(@NonNull Intent intent, int i10, @NonNull g gVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            i(intent, i10, gVar);
        } else if ("ACTION_RESCHEDULE".equals(action)) {
            l(intent, i10, gVar);
        } else if (!o(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            p e10 = p.e();
            String str = f7428e;
            e10.c(str, "Invalid request for " + action + " , requires " + "KEY_WORKSPEC_ID" + " .");
        } else if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m(intent, i10, gVar);
        } else if ("ACTION_DELAY_MET".equals(action)) {
            j(intent, i10, gVar);
        } else if ("ACTION_STOP_WORK".equals(action)) {
            n(intent, gVar);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            k(intent, i10);
        } else {
            p e11 = p.e();
            String str2 = f7428e;
            e11.k(str2, "Ignoring intent " + intent);
        }
    }
}
