package qg;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.google.android.gms.tagmanager.DataLayer;
import ig.i;
import java.util.Calendar;
import java.util.HashMap;

public class f {

    /* renamed from: c  reason: collision with root package name */
    private static f f39510c;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Boolean f39511a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public SharedPreferences f39512b;

    private class b extends AsyncTask<Context, Void, Boolean> {
        private b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(Context... contextArr) {
            SharedPreferences unused = f.this.f39512b = PreferenceManager.getDefaultSharedPreferences(contextArr[0]);
            if (f.this.f39512b.getString("installed_before", (String) null) == null) {
                SharedPreferences.Editor edit = f.this.f39512b.edit();
                edit.putString("installed_before", "YES");
                edit.putLong("install_timestamp", Calendar.getInstance().getTimeInMillis());
                edit.apply();
                Boolean unused2 = f.this.f39511a = Boolean.TRUE;
            } else {
                Boolean unused3 = f.this.f39511a = Boolean.FALSE;
            }
            return f.this.f39511a;
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(Boolean bool) {
            long j10 = f.this.f39512b.getLong("install_timestamp", 0);
            if (bool.booleanValue() || j10 > 0) {
                f.this.g(j10);
                SharedPreferences.Editor edit = f.this.f39512b.edit();
                edit.remove("install_timestamp");
                edit.commit();
            }
        }
    }

    private f(@NonNull Context context) {
        new b().execute(new Context[]{context});
    }

    @NonNull
    public static synchronized f f(@NonNull Context context) {
        f fVar;
        synchronized (f.class) {
            if (f39510c == null) {
                f39510c = new f(context);
            }
            fVar = f39510c;
        }
        return fVar;
    }

    /* access modifiers changed from: private */
    public void g(long j10) {
        i iVar = new i(new tg.b("iglu:com.snowplowanalytics.mobile/application_install/jsonschema/1-0-0"));
        if (j10 > 0) {
            iVar.g(Long.valueOf(j10));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(DataLayer.EVENT_KEY, iVar);
        rg.b.b("SnowplowInstallTracking", hashMap);
    }
}
