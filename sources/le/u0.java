package le;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w1;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.VectorTournamentTicketInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.j;

public final class u0 {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f27015i = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f27016a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f27017b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f27018c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f27019d;

    /* renamed from: e  reason: collision with root package name */
    private long f27020e;

    /* renamed from: f  reason: collision with root package name */
    private long f27021f;

    /* renamed from: g  reason: collision with root package name */
    private int f27022g;

    /* renamed from: h  reason: collision with root package name */
    private int f27023h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            String z10 = w1.z(MfLobbyService.n1().h2("tickets"), "uri");
            if (j.d(z10, new Object[0])) {
                return z10;
            }
            return null;
        }

        @NotNull
        public final List<u0> b(@NotNull VectorTournamentTicketInfo vectorTournamentTicketInfo) {
            ArrayList arrayList = new ArrayList();
            Iterator it = vectorTournamentTicketInfo.iterator();
            while (it.hasNext()) {
                Lobby.TournamentTicketInfo tournamentTicketInfo = (Lobby.TournamentTicketInfo) it.next();
                arrayList.add(new u0((int) tournamentTicketInfo.getTicketId(), tournamentTicketInfo.getTicketName(), tournamentTicketInfo.getMultiTourn(), tournamentTicketInfo.getCurrency(), tournamentTicketInfo.getIssued(), tournamentTicketInfo.getExpireAt(), (int) tournamentTicketInfo.getTournNumber(), (int) tournamentTicketInfo.getPppNumber()));
            }
            return arrayList;
        }
    }

    public u0(int i10, @NotNull String str, boolean z10, @NotNull String str2, long j10, long j11, int i11, int i12) {
        this.f27016a = i10;
        this.f27017b = str;
        this.f27018c = z10;
        this.f27019d = str2;
        this.f27020e = j10;
        this.f27021f = j11;
        this.f27022g = i11;
        this.f27023h = i12;
    }

    public static final String c() {
        return f27015i.a();
    }

    public final long a() {
        return this.f27021f;
    }

    public final long b() {
        return this.f27020e;
    }

    public final int d() {
        return this.f27023h;
    }

    @NotNull
    public final String e() {
        return this.f27017b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f27016a == u0Var.f27016a && Intrinsics.a(this.f27017b, u0Var.f27017b) && this.f27018c == u0Var.f27018c && Intrinsics.a(this.f27019d, u0Var.f27019d) && this.f27020e == u0Var.f27020e && this.f27021f == u0Var.f27021f && this.f27022g == u0Var.f27022g && this.f27023h == u0Var.f27023h;
    }

    public final int f() {
        return this.f27022g;
    }

    public int hashCode() {
        int hashCode = ((this.f27016a * 31) + this.f27017b.hashCode()) * 31;
        boolean z10 = this.f27018c;
        if (z10) {
            z10 = true;
        }
        return ((((((((((hashCode + (z10 ? 1 : 0)) * 31) + this.f27019d.hashCode()) * 31) + d.a(this.f27020e)) * 31) + d.a(this.f27021f)) * 31) + this.f27022g) * 31) + this.f27023h;
    }

    @NotNull
    public String toString() {
        int i10 = this.f27016a;
        String str = this.f27017b;
        boolean z10 = this.f27018c;
        String str2 = this.f27019d;
        long j10 = this.f27020e;
        long j11 = this.f27021f;
        int i11 = this.f27022g;
        int i12 = this.f27023h;
        return "TournamentTicket(ticketId=" + i10 + ", ticketName=" + str + ", multiTourn=" + z10 + ", currency=" + str2 + ", issued=" + j10 + ", expireAt=" + j11 + ", tournNumber=" + i11 + ", pppNumber=" + i12 + ")";
    }
}
