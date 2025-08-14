package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.f;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public abstract class ActivityResultRegistry {

    /* renamed from: a  reason: collision with root package name */
    private Random f440a = new Random();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, String> f441b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final Map<String, Integer> f442c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, d> f443d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    ArrayList<String> f444e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    final transient Map<String, c<?>> f445f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    final Map<String, Object> f446g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    final Bundle f447h = new Bundle();

    class a extends c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f452a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0.a f453b;

        a(String str, b0.a aVar) {
            this.f452a = str;
            this.f453b = aVar;
        }

        public void b(I i10, @Nullable f fVar) {
            Integer num = ActivityResultRegistry.this.f442c.get(this.f452a);
            if (num != null) {
                ActivityResultRegistry.this.f444e.add(this.f452a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f453b, i10, fVar);
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f444e.remove(this.f452a);
                    throw e10;
                }
            } else {
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f453b + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }
        }

        public void c() {
            ActivityResultRegistry.this.l(this.f452a);
        }
    }

    class b extends c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f455a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0.a f456b;

        b(String str, b0.a aVar) {
            this.f455a = str;
            this.f456b = aVar;
        }

        public void b(I i10, @Nullable f fVar) {
            Integer num = ActivityResultRegistry.this.f442c.get(this.f455a);
            if (num != null) {
                ActivityResultRegistry.this.f444e.add(this.f455a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f456b, i10, fVar);
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f444e.remove(this.f455a);
                    throw e10;
                }
            } else {
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f456b + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }
        }

        public void c() {
            ActivityResultRegistry.this.l(this.f455a);
        }
    }

    private static class c<O> {

        /* renamed from: a  reason: collision with root package name */
        final b<O> f458a;

        /* renamed from: b  reason: collision with root package name */
        final b0.a<?, O> f459b;

        c(b<O> bVar, b0.a<?, O> aVar) {
            this.f458a = bVar;
            this.f459b = aVar;
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        final m f460a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<s> f461b = new ArrayList<>();

        d(@NonNull m mVar) {
            this.f460a = mVar;
        }

        /* access modifiers changed from: package-private */
        public void a(@NonNull s sVar) {
            this.f460a.a(sVar);
            this.f461b.add(sVar);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            Iterator<s> it = this.f461b.iterator();
            while (it.hasNext()) {
                this.f460a.d(it.next());
            }
            this.f461b.clear();
        }
    }

    private void a(int i10, String str) {
        this.f441b.put(Integer.valueOf(i10), str);
        this.f442c.put(str, Integer.valueOf(i10));
    }

    private <O> void d(String str, int i10, @Nullable Intent intent, @Nullable c<O> cVar) {
        if (cVar == null || cVar.f458a == null || !this.f444e.contains(str)) {
            this.f446g.remove(str);
            this.f447h.putParcelable(str, new a(i10, intent));
            return;
        }
        cVar.f458a.a(cVar.f459b.parseResult(i10, intent));
        this.f444e.remove(str);
    }

    private int e() {
        int nextInt = this.f440a.nextInt(2147418112);
        while (true) {
            int i10 = nextInt + 65536;
            if (!this.f441b.containsKey(Integer.valueOf(i10))) {
                return i10;
            }
            nextInt = this.f440a.nextInt(2147418112);
        }
    }

    private void k(String str) {
        if (this.f442c.get(str) == null) {
            a(e(), str);
        }
    }

    public final boolean b(int i10, int i11, @Nullable Intent intent) {
        String str = this.f441b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        d(str, i11, intent, this.f445f.get(str));
        return true;
    }

    public final <O> boolean c(int i10, @SuppressLint({"UnknownNullness"}) O o10) {
        b<O> bVar;
        String str = this.f441b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        c cVar = this.f445f.get(str);
        if (cVar == null || (bVar = cVar.f458a) == null) {
            this.f447h.remove(str);
            this.f446g.put(str, o10);
            return true;
        } else if (!this.f444e.remove(str)) {
            return true;
        } else {
            bVar.a(o10);
            return true;
        }
    }

    public abstract <I, O> void f(int i10, @NonNull b0.a<I, O> aVar, @SuppressLint({"UnknownNullness"}) I i11, @Nullable f fVar);

    public final void g(@Nullable Bundle bundle) {
        if (bundle != null) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList != null && integerArrayList != null) {
                this.f444e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                this.f440a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                this.f447h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                for (int i10 = 0; i10 < stringArrayList.size(); i10++) {
                    String str = stringArrayList.get(i10);
                    if (this.f442c.containsKey(str)) {
                        Integer remove = this.f442c.remove(str);
                        if (!this.f447h.containsKey(str)) {
                            this.f441b.remove(remove);
                        }
                    }
                    a(integerArrayList.get(i10).intValue(), stringArrayList.get(i10));
                }
            }
        }
    }

    public final void h(@NonNull Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList(this.f442c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList(this.f442c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList(this.f444e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f447h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f440a);
    }

    @NonNull
    public final <I, O> c<I> i(@NonNull final String str, @NonNull v vVar, @NonNull final b0.a<I, O> aVar, @NonNull final b<O> bVar) {
        m lifecycle = vVar.getLifecycle();
        if (!lifecycle.b().isAtLeast(m.b.STARTED)) {
            k(str);
            d dVar = this.f443d.get(str);
            if (dVar == null) {
                dVar = new d(lifecycle);
            }
            dVar.a(new s() {
                public void k(@NonNull v vVar, @NonNull m.a aVar) {
                    if (m.a.ON_START.equals(aVar)) {
                        ActivityResultRegistry.this.f445f.put(str, new c(bVar, aVar));
                        if (ActivityResultRegistry.this.f446g.containsKey(str)) {
                            Object obj = ActivityResultRegistry.this.f446g.get(str);
                            ActivityResultRegistry.this.f446g.remove(str);
                            bVar.a(obj);
                        }
                        a aVar2 = (a) ActivityResultRegistry.this.f447h.getParcelable(str);
                        if (aVar2 != null) {
                            ActivityResultRegistry.this.f447h.remove(str);
                            bVar.a(aVar.parseResult(aVar2.b(), aVar2.a()));
                        }
                    } else if (m.a.ON_STOP.equals(aVar)) {
                        ActivityResultRegistry.this.f445f.remove(str);
                    } else if (m.a.ON_DESTROY.equals(aVar)) {
                        ActivityResultRegistry.this.l(str);
                    }
                }
            });
            this.f443d.put(str, dVar);
            return new a(str, aVar);
        }
        throw new IllegalStateException("LifecycleOwner " + vVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    @NonNull
    public final <I, O> c<I> j(@NonNull String str, @NonNull b0.a<I, O> aVar, @NonNull b<O> bVar) {
        k(str);
        this.f445f.put(str, new c(bVar, aVar));
        if (this.f446g.containsKey(str)) {
            Object obj = this.f446g.get(str);
            this.f446g.remove(str);
            bVar.a(obj);
        }
        a aVar2 = (a) this.f447h.getParcelable(str);
        if (aVar2 != null) {
            this.f447h.remove(str);
            bVar.a(aVar.parseResult(aVar2.b(), aVar2.a()));
        }
        return new b(str, aVar);
    }

    /* access modifiers changed from: package-private */
    public final void l(@NonNull String str) {
        Integer remove;
        if (!this.f444e.contains(str) && (remove = this.f442c.remove(str)) != null) {
            this.f441b.remove(remove);
        }
        this.f445f.remove(str);
        if (this.f446g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f446g.get(str));
            this.f446g.remove(str);
        }
        if (this.f447h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f447h.getParcelable(str));
            this.f447h.remove(str);
        }
        d dVar = this.f443d.get(str);
        if (dVar != null) {
            dVar.b();
            this.f443d.remove(str);
        }
    }
}
