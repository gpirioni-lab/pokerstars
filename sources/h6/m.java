package h6;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.bumptech.glide.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import n6.k;

public class m implements Handler.Callback {

    /* renamed from: i  reason: collision with root package name */
    private static final b f11583i = new a();

    /* renamed from: a  reason: collision with root package name */
    private volatile j f11584a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final Map<FragmentManager, k> f11585b = new HashMap();
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    final Map<androidx.fragment.app.FragmentManager, p> f11586c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Handler f11587d;

    /* renamed from: e  reason: collision with root package name */
    private final b f11588e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.collection.a<View, Fragment> f11589f = new androidx.collection.a<>();

    /* renamed from: g  reason: collision with root package name */
    private final androidx.collection.a<View, android.app.Fragment> f11590g = new androidx.collection.a<>();

    /* renamed from: h  reason: collision with root package name */
    private final Bundle f11591h = new Bundle();

    class a implements b {
        a() {
        }

        @NonNull
        public j a(@NonNull com.bumptech.glide.b bVar, @NonNull h hVar, @NonNull n nVar, @NonNull Context context) {
            return new j(bVar, hVar, nVar, context);
        }
    }

    public interface b {
        @NonNull
        j a(@NonNull com.bumptech.glide.b bVar, @NonNull h hVar, @NonNull n nVar, @NonNull Context context);
    }

    public m(@Nullable b bVar) {
        this.f11588e = bVar == null ? f11583i : bVar;
        this.f11587d = new Handler(Looper.getMainLooper(), this);
    }

    @TargetApi(17)
    private static void a(@NonNull Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @Nullable
    private static Activity b(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(26)
    @Deprecated
    private void c(@NonNull FragmentManager fragmentManager, @NonNull androidx.collection.a<View, android.app.Fragment> aVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    c(fragment.getChildFragmentManager(), aVar);
                }
            }
            return;
        }
        d(fragmentManager, aVar);
    }

    @Deprecated
    private void d(@NonNull FragmentManager fragmentManager, @NonNull androidx.collection.a<View, android.app.Fragment> aVar) {
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            this.f11591h.putInt("key", i10);
            android.app.Fragment fragment = null;
            try {
                fragment = fragmentManager.getFragment(this.f11591h, "key");
            } catch (Exception unused) {
            }
            if (fragment != null) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    c(fragment.getChildFragmentManager(), aVar);
                }
                i10 = i11;
            } else {
                return;
            }
        }
    }

    private static void e(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection != null) {
            for (Fragment next : collection) {
                if (!(next == null || next.getView() == null)) {
                    map.put(next.getView(), next);
                    e(next.getChildFragmentManager().A0(), map);
                }
            }
        }
    }

    @Deprecated
    @Nullable
    private android.app.Fragment f(@NonNull View view, @NonNull Activity activity) {
        this.f11590g.clear();
        c(activity.getFragmentManager(), this.f11590g);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f11590g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f11590g.clear();
        return fragment;
    }

    @Nullable
    private Fragment g(@NonNull View view, @NonNull s sVar) {
        this.f11589f.clear();
        e(sVar.getSupportFragmentManager().A0(), this.f11589f);
        View findViewById = sVar.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f11589f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f11589f.clear();
        return fragment;
    }

    @NonNull
    @Deprecated
    private j h(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z10) {
        k q10 = q(fragmentManager, fragment, z10);
        j e10 = q10.e();
        if (e10 != null) {
            return e10;
        }
        j a10 = this.f11588e.a(com.bumptech.glide.b.c(context), q10.c(), q10.f(), context);
        q10.k(a10);
        return a10;
    }

    @NonNull
    private j o(@NonNull Context context) {
        if (this.f11584a == null) {
            synchronized (this) {
                if (this.f11584a == null) {
                    this.f11584a = this.f11588e.a(com.bumptech.glide.b.c(context.getApplicationContext()), new b(), new g(), context.getApplicationContext());
                }
            }
        }
        return this.f11584a;
    }

    @NonNull
    private k q(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z10) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar == null && (kVar = this.f11585b.get(fragmentManager)) == null) {
            kVar = new k();
            kVar.j(fragment);
            if (z10) {
                kVar.c().d();
            }
            this.f11585b.put(fragmentManager, kVar);
            fragmentManager.beginTransaction().add(kVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f11587d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar;
    }

    @NonNull
    private p s(@NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment, boolean z10) {
        p pVar = (p) fragmentManager.n0("com.bumptech.glide.manager");
        if (pVar == null && (pVar = this.f11586c.get(fragmentManager)) == null) {
            pVar = new p();
            pVar.I0(fragment);
            if (z10) {
                pVar.A0().d();
            }
            this.f11586c.put(fragmentManager, pVar);
            fragmentManager.q().e(pVar, "com.bumptech.glide.manager").j();
            this.f11587d.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return pVar;
    }

    private static boolean t(Context context) {
        Activity b10 = b(context);
        if (b10 == null || !b10.isFinishing()) {
            return true;
        }
        return false;
    }

    @NonNull
    private j u(@NonNull Context context, @NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment, boolean z10) {
        p s10 = s(fragmentManager, fragment, z10);
        j C0 = s10.C0();
        if (C0 != null) {
            return C0;
        }
        j a10 = this.f11588e.a(com.bumptech.glide.b.c(context), s10.A0(), s10.D0(), context);
        s10.J0(a10);
        return a10;
    }

    public boolean handleMessage(Message message) {
        Object obj;
        Object obj2;
        Object obj3;
        int i10 = message.what;
        Object obj4 = null;
        boolean z10 = true;
        if (i10 == 1) {
            obj3 = (FragmentManager) message.obj;
            obj2 = this.f11585b.remove(obj3);
        } else if (i10 != 2) {
            z10 = false;
            obj = null;
            if (z10 && obj4 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj);
            }
            return z10;
        } else {
            obj3 = (androidx.fragment.app.FragmentManager) message.obj;
            obj2 = this.f11586c.remove(obj3);
        }
        Object obj5 = obj3;
        obj4 = obj2;
        obj = obj5;
        Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj);
        return z10;
    }

    @NonNull
    public j i(@NonNull Activity activity) {
        if (k.o()) {
            return k(activity.getApplicationContext());
        }
        a(activity);
        return h(activity, activity.getFragmentManager(), (android.app.Fragment) null, t(activity));
    }

    @TargetApi(17)
    @NonNull
    @Deprecated
    public j j(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        } else if (k.o()) {
            return k(fragment.getActivity().getApplicationContext());
        } else {
            return h(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
    }

    @NonNull
    public j k(@NonNull Context context) {
        if (context != null) {
            if (k.p() && !(context instanceof Application)) {
                if (context instanceof s) {
                    return n((s) context);
                }
                if (context instanceof Activity) {
                    return i((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return k(contextWrapper.getBaseContext());
                    }
                }
            }
            return o(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    public j l(@NonNull View view) {
        if (k.o()) {
            return k(view.getContext().getApplicationContext());
        }
        n6.j.d(view);
        n6.j.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity b10 = b(view.getContext());
        if (b10 == null) {
            return k(view.getContext().getApplicationContext());
        }
        if (b10 instanceof s) {
            s sVar = (s) b10;
            Fragment g10 = g(view, sVar);
            if (g10 != null) {
                return m(g10);
            }
            return n(sVar);
        }
        android.app.Fragment f10 = f(view, b10);
        if (f10 == null) {
            return i(b10);
        }
        return j(f10);
    }

    @NonNull
    public j m(@NonNull Fragment fragment) {
        n6.j.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (k.o()) {
            return k(fragment.getContext().getApplicationContext());
        }
        return u(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @NonNull
    public j n(@NonNull s sVar) {
        if (k.o()) {
            return k(sVar.getApplicationContext());
        }
        a(sVar);
        return u(sVar, sVar.getSupportFragmentManager(), (Fragment) null, t(sVar));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    @Deprecated
    public k p(Activity activity) {
        return q(activity.getFragmentManager(), (android.app.Fragment) null, t(activity));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public p r(Context context, androidx.fragment.app.FragmentManager fragmentManager) {
        return s(fragmentManager, (Fragment) null, t(context));
    }
}
