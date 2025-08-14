package ff;

import android.app.Application;
import android.content.Context;
import com.pokerstars.mpsrv.impl.ApplicationDelegate;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f38411a = new c();

    public static final class a implements ApplicationDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f38412a;

        a(Application application) {
            this.f38412a = application;
        }

        @NotNull
        public Context getApplicationContext() {
            return this.f38412a.getApplicationContext();
        }

        @NotNull
        public Application getApplicationInstance() {
            return this.f38412a;
        }

        public void onApplicationRestart() {
            f0.A0().onApplicationRestart();
        }
    }

    private c() {
    }

    public void a(@NotNull Application application, @NotNull b bVar) {
        a.f38392a.b(bVar);
        a aVar = new a(application);
        f0 A0 = f0.A0();
        A0.applicationDelegate = aVar;
        A0.onCreate();
    }
}
