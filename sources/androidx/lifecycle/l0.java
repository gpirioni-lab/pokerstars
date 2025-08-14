package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class l0 extends Fragment {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final b f5947b = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private a f5948a;

    public interface a {
        void onCreate();

        void onResume();

        void onStart();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Activity activity, @NotNull m.a aVar) {
            if (activity instanceof y) {
                ((y) activity).getLifecycle().i(aVar);
            } else if (activity instanceof v) {
                m lifecycle = ((v) activity).getLifecycle();
                if (lifecycle instanceof x) {
                    ((x) lifecycle).i(aVar);
                }
            }
        }

        @NotNull
        public final l0 b(@NotNull Activity activity) {
            return (l0) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
        }

        public final void c(@NotNull Activity activity) {
            if (Build.VERSION.SDK_INT >= 29) {
                c.Companion.a(activity);
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
                fragmentManager.beginTransaction().add(new l0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
                fragmentManager.executePendingTransactions();
            }
        }
    }

    @RequiresApi
    public static final class c implements Application.ActivityLifecycleCallbacks {
        @NotNull
        public static final a Companion = new a((DefaultConstructorMarker) null);

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final void a(@NotNull Activity activity) {
                activity.registerActivityLifecycleCallbacks(new c());
            }
        }

        public static final void registerIn(@NotNull Activity activity) {
            Companion.a(activity);
        }

        public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
        }

        public void onActivityDestroyed(@NotNull Activity activity) {
        }

        public void onActivityPaused(@NotNull Activity activity) {
        }

        public void onActivityPostCreated(@NotNull Activity activity, Bundle bundle) {
            l0.f5947b.a(activity, m.a.ON_CREATE);
        }

        public void onActivityPostResumed(@NotNull Activity activity) {
            l0.f5947b.a(activity, m.a.ON_RESUME);
        }

        public void onActivityPostStarted(@NotNull Activity activity) {
            l0.f5947b.a(activity, m.a.ON_START);
        }

        public void onActivityPreDestroyed(@NotNull Activity activity) {
            l0.f5947b.a(activity, m.a.ON_DESTROY);
        }

        public void onActivityPrePaused(@NotNull Activity activity) {
            l0.f5947b.a(activity, m.a.ON_PAUSE);
        }

        public void onActivityPreStopped(@NotNull Activity activity) {
            l0.f5947b.a(activity, m.a.ON_STOP);
        }

        public void onActivityResumed(@NotNull Activity activity) {
        }

        public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        }

        public void onActivityStarted(@NotNull Activity activity) {
        }

        public void onActivityStopped(@NotNull Activity activity) {
        }
    }

    private final void a(m.a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            f5947b.a(getActivity(), aVar);
        }
    }

    private final void b(a aVar) {
        if (aVar != null) {
            aVar.onCreate();
        }
    }

    private final void c(a aVar) {
        if (aVar != null) {
            aVar.onResume();
        }
    }

    private final void d(a aVar) {
        if (aVar != null) {
            aVar.onStart();
        }
    }

    public static final void e(@NotNull Activity activity) {
        f5947b.c(activity);
    }

    public final void f(a aVar) {
        this.f5948a = aVar;
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        b(this.f5948a);
        a(m.a.ON_CREATE);
    }

    public void onDestroy() {
        super.onDestroy();
        a(m.a.ON_DESTROY);
        this.f5948a = null;
    }

    public void onPause() {
        super.onPause();
        a(m.a.ON_PAUSE);
    }

    public void onResume() {
        super.onResume();
        c(this.f5948a);
        a(m.a.ON_RESUME);
    }

    public void onStart() {
        super.onStart();
        d(this.f5948a);
        a(m.a.ON_START);
    }

    public void onStop() {
        super.onStop();
        a(m.a.ON_STOP);
    }
}
