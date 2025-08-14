package pg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import qg.i;
import rg.d;
import ug.e;

public class b {

    /* renamed from: r  reason: collision with root package name */
    private static final String f39430r = "b";

    /* renamed from: a  reason: collision with root package name */
    private String f39431a;

    /* renamed from: b  reason: collision with root package name */
    private volatile int f39432b = 0;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f39433c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f39434d = 0;

    /* renamed from: e  reason: collision with root package name */
    private e f39435e = null;

    /* renamed from: f  reason: collision with root package name */
    private final AtomicBoolean f39436f = new AtomicBoolean(false);

    /* renamed from: g  reason: collision with root package name */
    private long f39437g;

    /* renamed from: h  reason: collision with root package name */
    private final AtomicBoolean f39438h = new AtomicBoolean(true);

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f39439i;

    /* renamed from: j  reason: collision with root package name */
    private long f39440j;

    /* renamed from: k  reason: collision with root package name */
    private long f39441k;

    /* renamed from: l  reason: collision with root package name */
    private Runnable f39442l = null;

    /* renamed from: m  reason: collision with root package name */
    private Runnable f39443m = null;

    /* renamed from: n  reason: collision with root package name */
    private Runnable f39444n = null;

    /* renamed from: o  reason: collision with root package name */
    private Runnable f39445o = null;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public androidx.core.util.a<e> f39446p;

    /* renamed from: q  reason: collision with root package name */
    private SharedPreferences f39447q;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f39448a;

        a(e eVar) {
            this.f39448a = eVar;
        }

        public void run() {
            b.this.f39446p.accept(this.f39448a);
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public b(long j10, long j11, @NonNull TimeUnit timeUnit, @Nullable String str, @NonNull Context context) {
        String str2;
        Map<String, Object> i10;
        this.f39440j = timeUnit.toMillis(j10);
        this.f39441k = timeUnit.toMillis(j11);
        this.f39439i = true;
        if (str == null || str.isEmpty()) {
            str2 = "snowplow_session_vars";
        } else {
            str2 = "snowplow_session_vars_" + str.replaceAll("[^a-zA-Z0-9_]+", "-");
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            i10 = i(context, str2);
            if (i10 == null && (i10 = h(context, str2)) == null) {
                i10 = g(context);
            }
        } catch (Exception e10) {
            i.h(f39430r, String.format("Exception occurred retrieving session info from file: %s", new Object[]{e10}), e10);
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th2;
        }
        if (i10 == null) {
            i.h(f39430r, "No previous session info available", new Object[0]);
        } else {
            this.f39435e = e.a(i10);
        }
        this.f39431a = l(context, this.f39435e);
        this.f39447q = context.getSharedPreferences(str2, 0);
        this.f39437g = System.currentTimeMillis();
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        i.j(f39430r, "Tracker Session Object created.", new Object[0]);
    }

    private void a(e eVar) {
        if (this.f39446p != null) {
            Thread thread = new Thread(new a(eVar));
            thread.setDaemon(true);
            thread.start();
        }
    }

    private void b(Runnable runnable) {
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Exception unused) {
                i.b(f39430r, "Session event callback failed", new Object[0]);
            }
        }
    }

    @NonNull
    public static synchronized b e(@NonNull Context context, long j10, long j11, @NonNull TimeUnit timeUnit, @Nullable String str, @Nullable Runnable[] runnableArr) {
        b bVar;
        synchronized (b.class) {
            bVar = new b(j10, j11, timeUnit, str, context);
            Runnable[] runnableArr2 = {null, null, null, null};
            Runnable[] runnableArr3 = runnableArr;
            if (runnableArr3.length == 4) {
                runnableArr2 = runnableArr3;
            }
            bVar.f39442l = runnableArr2[0];
            bVar.f39443m = runnableArr2[1];
            bVar.f39444n = runnableArr2[2];
            bVar.f39445o = runnableArr2[3];
        }
        return bVar;
    }

    @Nullable
    private Map<String, Object> g(@NonNull Context context) {
        Map<String, Object> a10 = a.a("snowplow_session_vars", context);
        a10.put("firstEventId", "");
        a10.put("previousSessionId", (Object) null);
        a10.put("storageMechanism", "LOCAL_STORAGE");
        return a10;
    }

    @Nullable
    private Map<String, Object> h(@NonNull Context context, @NonNull String str) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            if (!sharedPreferences.contains("sessionId")) {
                sharedPreferences = context.getSharedPreferences("snowplow_session_vars", 0);
                if (!sharedPreferences.contains("sessionId")) {
                    return null;
                }
            }
            HashMap hashMap = new HashMap();
            String string = sharedPreferences.getString("sessionId", (String) null);
            if (string == null) {
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                return null;
            }
            hashMap.put("sessionId", string);
            String string2 = sharedPreferences.getString("userId", (String) null);
            if (string2 == null) {
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                return null;
            }
            hashMap.put("userId", string2);
            hashMap.put("sessionIndex", Integer.valueOf(sharedPreferences.getInt("sessionIndex", 0)));
            hashMap.put("firstEventId", "");
            hashMap.put("previousSessionId", (Object) null);
            hashMap.put("storageMechanism", "LOCAL_STORAGE");
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return hashMap;
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    @Nullable
    private Map<String, Object> i(@NonNull Context context, @NonNull String str) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            if (!sharedPreferences.contains("session_state")) {
                return null;
            }
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("session_state", (String) null));
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.get(next));
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return hashMap;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    private static synchronized String l(Context context, e eVar) {
        String str;
        synchronized (b.class) {
            if (eVar != null) {
                str = eVar.f();
            } else {
                str = d.j();
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("snowplow_general_vars", 0);
            String string = sharedPreferences.getString("SPInstallationUserId", (String) null);
            if (string != null) {
                str = string;
            } else {
                sharedPreferences.edit().putString("SPInstallationUserId", str).commit();
            }
        }
        return str;
    }

    private boolean o() {
        long j10;
        if (this.f39438h.get()) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f39436f.get()) {
            j10 = this.f39441k;
        } else {
            j10 = this.f39440j;
        }
        long j11 = this.f39437g;
        if (currentTimeMillis < j11 || currentTimeMillis - j11 > j10) {
            return true;
        }
        return false;
    }

    private void p(e eVar) {
        String jSONObject = new JSONObject(eVar.d()).toString();
        SharedPreferences.Editor edit = this.f39447q.edit();
        edit.putString("session_state", jSONObject);
        edit.apply();
    }

    private synchronized void q(String str, long j10) {
        String str2;
        int i10;
        String str3;
        this.f39438h.set(false);
        String j11 = d.j();
        String e10 = d.e(j10);
        this.f39434d = 0;
        e eVar = this.f39435e;
        if (eVar != null) {
            String b10 = this.f39435e.b();
            i10 = eVar.c() + 1;
            str3 = b10;
            str2 = this.f39435e.e();
        } else {
            str3 = null;
            str2 = "LOCAL_STORAGE";
            i10 = 1;
        }
        e eVar2 = new e(str, e10, j11, str3, i10, this.f39431a, str2);
        this.f39435e = eVar2;
        p(eVar2);
        a(this.f39435e);
    }

    public int c() {
        return this.f39432b;
    }

    public int d() {
        return this.f39433c;
    }

    @Nullable
    public synchronized tg.b f(@NonNull String str, long j10, boolean z10) {
        String str2 = f39430r;
        i.j(str2, "Getting session context...", new Object[0]);
        if (this.f39439i) {
            if (o()) {
                i.a(str2, "Update session information.", new Object[0]);
                q(str, j10);
                if (this.f39436f.get()) {
                    b(this.f39445o);
                } else {
                    b(this.f39444n);
                }
            }
            this.f39437g = System.currentTimeMillis();
        }
        e j11 = j();
        if (j11 == null) {
            return null;
        }
        this.f39434d++;
        HashMap hashMap = new HashMap(j11.d());
        hashMap.put("eventIndex", Integer.valueOf(this.f39434d));
        if (z10) {
            hashMap.put("userId", "00000000-0000-0000-0000-000000000000");
            hashMap.put("previousSessionId", (Object) null);
        }
        return new tg.b("iglu:com.snowplowanalytics.snowplow/client_session/jsonschema/1-0-2", (Object) hashMap);
    }

    @Nullable
    public e j() {
        return this.f39435e;
    }

    public boolean k() {
        return this.f39436f.get();
    }

    public void m(boolean z10) {
        if (this.f39436f.compareAndSet(!z10, z10)) {
            if (!z10) {
                i.a(f39430r, "Application moved to foreground", new Object[0]);
                b(this.f39442l);
                try {
                    n(false);
                } catch (Exception e10) {
                    i.b(f39430r, "Could not resume checking as tracker not setup. Exception: %s", e10);
                }
                this.f39433c++;
                return;
            }
            i.a(f39430r, "Application moved to background", new Object[0]);
            b(this.f39443m);
            this.f39432b++;
        }
    }

    public void n(boolean z10) {
        i.a(f39430r, "Session is suspended: %s", Boolean.valueOf(z10));
        this.f39439i = !z10;
    }
}
