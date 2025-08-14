package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e3.c;
import h3.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    private static volatile a f6818d;

    /* renamed from: e  reason: collision with root package name */
    private static final Object f6819e = new Object();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Map<Class<?>, Object> f6820a = new HashMap();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Set<Class<? extends e3.a<?>>> f6821b = new HashSet();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final Context f6822c;

    a(@NonNull Context context) {
        this.f6822c = context.getApplicationContext();
    }

    @NonNull
    private <T> T d(@NonNull Class<? extends e3.a<?>> cls, @NonNull Set<Class<?>> set) {
        T t10;
        if (b.d()) {
            try {
                b.a(cls.getSimpleName());
            } catch (Throwable th2) {
                b.b();
                throw th2;
            }
        }
        if (!set.contains(cls)) {
            if (!this.f6820a.containsKey(cls)) {
                set.add(cls);
                e3.a aVar = (e3.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends e3.a<?>>> dependencies = aVar.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class next : dependencies) {
                        if (!this.f6820a.containsKey(next)) {
                            d(next, set);
                        }
                    }
                }
                t10 = aVar.create(this.f6822c);
                set.remove(cls);
                this.f6820a.put(cls, t10);
            } else {
                t10 = this.f6820a.get(cls);
            }
            b.b();
            return t10;
        }
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", new Object[]{cls.getName()}));
    }

    @NonNull
    public static a e(@NonNull Context context) {
        if (f6818d == null) {
            synchronized (f6819e) {
                if (f6818d == null) {
                    f6818d = new a(context);
                }
            }
        }
        return f6818d;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        try {
            b.a("Startup");
            b(this.f6822c.getPackageManager().getProviderInfo(new ComponentName(this.f6822c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            b.b();
        } catch (PackageManager.NameNotFoundException e10) {
            throw new c((Throwable) e10);
        } catch (Throwable th2) {
            b.b();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public void b(@Nullable Bundle bundle) {
        String string = this.f6822c.getString(e3.b.f11106a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String next : bundle.keySet()) {
                    if (string.equals(bundle.getString(next, (String) null))) {
                        Class<?> cls = Class.forName(next);
                        if (e3.a.class.isAssignableFrom(cls)) {
                            this.f6821b.add(cls);
                        }
                    }
                }
                for (Class<? extends e3.a<?>> d10 : this.f6821b) {
                    d(d10, hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new c((Throwable) e10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public <T> T c(@NonNull Class<? extends e3.a<?>> cls) {
        T t10;
        synchronized (f6819e) {
            t10 = this.f6820a.get(cls);
            if (t10 == null) {
                t10 = d(cls, new HashSet());
            }
        }
        return t10;
    }

    @NonNull
    public <T> T f(@NonNull Class<? extends e3.a<T>> cls) {
        return c(cls);
    }

    public boolean g(@NonNull Class<? extends e3.a<?>> cls) {
        return this.f6821b.contains(cls);
    }
}
