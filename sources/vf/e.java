package vf;

import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mppoker.VectorHomeGameClubInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f40132a = new e();

    /* renamed from: b  reason: collision with root package name */
    private static HomeGamesProvider f40133b;

    /* renamed from: c  reason: collision with root package name */
    private static VectorHomeGameClubInfo f40134c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static List<HomeGamesProvider.HgClubInfo> f40135d = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static WeakReference<c> f40136e;

    public static final class a extends HomeGamesProvider {
        a() {
        }

        public void onJoinHomeClub(long j10) {
            c cVar;
            requestUserClubs();
            WeakReference a10 = e.f40136e;
            if (a10 != null && (cVar = (c) a10.get()) != null) {
                cVar.c(j10);
            }
        }

        public void onJoinHomeClubError(@NotNull Error error) {
            c cVar;
            WeakReference a10 = e.f40136e;
            if (a10 != null && (cVar = (c) a10.get()) != null) {
                cVar.b(error);
            }
        }

        public void onLeaveHomeClub(long j10) {
            c cVar;
            requestUserClubs();
            WeakReference a10 = e.f40136e;
            if (a10 != null && (cVar = (c) a10.get()) != null) {
                cVar.c(j10);
            }
        }

        public void onLeaveHomeClubError(@NotNull Error error) {
            c cVar;
            WeakReference a10 = e.f40136e;
            if (a10 != null && (cVar = (c) a10.get()) != null) {
                cVar.b(error);
            }
        }

        public void onUserClubsUpdated(long j10) {
            c cVar;
            e.f40132a.h();
            WeakReference a10 = e.f40136e;
            if (a10 != null && (cVar = (c) a10.get()) != null) {
                cVar.a();
            }
        }
    }

    private e() {
    }

    public static /* synthetic */ HomeGamesProvider f(e eVar, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = null;
        }
        return eVar.e(cVar);
    }

    @NotNull
    public final String b(long j10) {
        String str;
        T t10;
        boolean z10;
        Iterator<T> it = f40135d.iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((HomeGamesProvider.HgClubInfo) t10).getClubId() == j10) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        HomeGamesProvider.HgClubInfo hgClubInfo = (HomeGamesProvider.HgClubInfo) t10;
        if (hgClubInfo != null) {
            str = hgClubInfo.getClubName();
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String c(long j10) {
        T t10;
        boolean z10;
        Iterator<T> it = f40135d.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((HomeGamesProvider.HgClubInfo) t10).getClubId() == j10) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        HomeGamesProvider.HgClubInfo hgClubInfo = (HomeGamesProvider.HgClubInfo) t10;
        if (hgClubInfo != null) {
            return hgClubInfo.getClubColor();
        }
        return null;
    }

    @NotNull
    public final List<HomeGamesProvider.HgClubInfo> d() {
        return f40135d;
    }

    public final HomeGamesProvider e(c cVar) {
        f40136e = new WeakReference<>(cVar);
        if (f40133b == null) {
            f40133b = new a();
        }
        return f40133b;
    }

    public final boolean g() {
        return !f40135d.isEmpty();
    }

    public final void h() {
        HomeGamesProvider homeGamesProvider = f40133b;
        if (homeGamesProvider != null) {
            f40134c = homeGamesProvider.getClubInfo();
            f40135d.clear();
            VectorHomeGameClubInfo vectorHomeGameClubInfo = f40134c;
            if (vectorHomeGameClubInfo != null) {
                Iterator it = vectorHomeGameClubInfo.iterator();
                while (it.hasNext()) {
                    f40135d.add((HomeGamesProvider.HgClubInfo) it.next());
                }
            }
        }
    }
}
