package of;

import android.net.Uri;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.deeplinks.amelco.MfSportsLobbyServiceDelegate;
import com.pokerstars.mf.i3;
import java.util.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class a extends nf.a<MfSportsLobbyServiceDelegate> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f39403d = new a();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final m f39404e = o.a(C0690a.f39405l);

    /* renamed from: of.a$a  reason: collision with other inner class name */
    static final class C0690a extends t implements Function0<ArrayDeque<String>> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0690a f39405l = new C0690a();

        C0690a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final ArrayDeque<String> invoke() {
            return new ArrayDeque<>();
        }
    }

    public static final class b extends i3<MfSportsLobbyServiceDelegate>.a {
        b() {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull MfSportsLobbyServiceDelegate mfSportsLobbyServiceDelegate) {
            mfSportsLobbyServiceDelegate.d();
        }
    }

    private a() {
    }

    private final ArrayDeque<String> k() {
        return (ArrayDeque) f39404e.getValue();
    }

    public static final void m(@NotNull String str, boolean z10) {
        a aVar = f39403d;
        aVar.k().addLast(str);
        if (z10) {
            x7.A0.c().Q1("sn.sports");
        }
        aVar.b(new b());
    }

    public static /* synthetic */ void n(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        m(str, z10);
    }

    @NotNull
    public String d(@NotNull String str) {
        return str.substring(15);
    }

    @NotNull
    public String e() {
        return "sports/location";
    }

    public void h(@NotNull Exception exc, @NotNull Uri uri) {
        d1.g(exc, "MfSportsLobbyService: Attempt to process deep link \"" + uri + "\" failed.");
    }

    public final String l() {
        if (!k().isEmpty()) {
            return k().pop();
        }
        return null;
    }
}
