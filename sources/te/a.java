package te;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.google.gson.GsonBuilder;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g9;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.components.WebNotificationFragmentImpl;
import com.pokerstars.mpbba.impl.components.WebRamFragmentImpl;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import retrofit2.d;
import retrofit2.u;
import retrofit2.v;
import we.n0;
import we.p1;
import wo.k;

public final class a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final b f28405d = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Bundle> f28406a = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public b f28407b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f28408c;

    /* renamed from: te.a$a  reason: collision with other inner class name */
    public static final class C0430a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f28409a;

        /* renamed from: te.a$a$a  reason: collision with other inner class name */
        static final class C0431a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0431a f28410l = new C0431a();

            C0431a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "enqueueRequest() - Could not resolve tag 'stars_web'";
            }
        }

        C0430a(a aVar) {
            this.f28409a = aVar;
        }

        public void a(Object obj, Object obj2, Error error) {
            b bVar;
            a aVar = this.f28409a;
            if (g9.o(error, obj2)) {
                Uri safeParseUri = UrlUtils.safeParseUri("TierUpDownClient", p1.B(obj2));
                OkHttpClient f10 = n0.f();
                String str = safeParseUri.getScheme() + "://" + safeParseUri.getHost();
                this.f28409a.f28408c = str;
                bVar = (b) new v.b().g(f10).b(k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c(str).e().b(b.class);
            } else {
                a3.R(a3.f30956a, this, f.GENERAL, (e) null, (f[]) null, C0431a.f28410l, 6, (Object) null);
                bVar = null;
            }
            aVar.f28407b = bVar;
            this.f28409a.f();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bundle a(@NotNull String str, @NotNull String str2) {
            Bundle bundle = new Bundle();
            bundle.putString(WebRamFragmentImpl.PAYLOAD, str);
            bundle.putString(WebRamFragmentImpl.TITLE, str2);
            return bundle;
        }
    }

    public static final class c implements d<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bundle f28411a;

        c(Bundle bundle) {
            this.f28411a = bundle;
        }

        public void onFailure(@NotNull retrofit2.b<String> bVar, @NotNull Throwable th2) {
            f0 A0 = f0.A0();
            Request request = bVar.request();
            A0.onReportError("TierUpDownClient failed for " + request, th2);
        }

        public void onResponse(@NotNull retrofit2.b<String> bVar, @NotNull u<String> uVar) {
            this.f28411a.putString(WebRamFragmentImpl.PAYLOAD, uVar.a());
            this.f28411a.putBoolean(WebNotificationFragmentImpl.SHOW_TITLE, true);
            Notifications.notifyPresentationRequest(Notifications.PresentationActions.OPEN_TIER_UP_DOWN, this.f28411a, (Fragment) null);
        }
    }

    public a() {
        g9.n().x(WebComponentsConstants.STARSWEB_TAG, PYRWebTokenType.PYRT_None, new C0430a(this));
    }

    @NotNull
    public static final Bundle d(@NotNull String str, @NotNull String str2) {
        return f28405d.a(str, str2);
    }

    /* access modifiers changed from: private */
    public final void f() {
        b bVar = this.f28407b;
        if (bVar != null) {
            if (MfRAMService.R1().B3()) {
                Iterator<Bundle> it = this.f28406a.iterator();
                while (it.hasNext()) {
                    Bundle next = it.next();
                    bVar.a(b.f28412a.a(this.f28408c), next.getString(WebRamFragmentImpl.PAYLOAD, "")).enqueue(new c(next));
                }
            }
            this.f28406a.clear();
        }
    }

    public final void e(@NotNull Bundle bundle) {
        this.f28406a.add(bundle);
        f();
    }
}
