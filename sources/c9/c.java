package c9;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u001c\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0004R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0017"}, d2 = {"Lc9/c;", "", "Landroid/content/Context;", "applicationContext", "", "d", "", "key", "Ljava/util/HashSet;", "logs", "f", "", "c", "e", "brandId", "logServiceType", "a", "b", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "preferences", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class c {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f17406b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f17407a;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lc9/c$a;", "", "", "LP_LOG_SHARED_PREF_FILENAME", "Ljava/lang/String;", "TAG", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public final String a(@NotNull String str, @NotNull String str2) {
        return str2 + "::" + str;
    }

    public final void b() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor clear;
        u7.c.f17176a.a("LogPreferences", "Clear all logs from preferences");
        SharedPreferences sharedPreferences = this.f17407a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (clear = edit.clear()) != null) {
            clear.apply();
        }
    }

    public final Set<String> c(@NotNull String str) {
        u7.c.f17176a.a("LogPreferences", "Return logs from preferences");
        SharedPreferences sharedPreferences = this.f17407a;
        if (sharedPreferences != null) {
            return sharedPreferences.getStringSet(str, (Set) null);
        }
        return null;
    }

    public final void d(@NotNull Context context) {
        if (this.f17407a == null) {
            u7.c.f17176a.i("LogPreferences", "Initializing log preferences....");
            this.f17407a = context.getSharedPreferences("lp_log_shared_pref", 0);
        }
    }

    public final void e(@NotNull String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor remove;
        u7.c cVar = u7.c.f17176a;
        cVar.a("LogPreferences", "Clear logs from preferences for a key: {" + str + '}');
        SharedPreferences sharedPreferences = this.f17407a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (remove = edit.remove(str)) != null) {
            remove.apply();
        }
    }

    public final void f(@NotNull String str, @NotNull HashSet<String> hashSet) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putStringSet;
        u7.c.f17176a.a("LogPreferences", "Storing logs in preferences");
        SharedPreferences sharedPreferences = this.f17407a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putStringSet = edit.putStringSet(str, hashSet)) != null) {
            putStringSet.apply();
        }
    }
}
