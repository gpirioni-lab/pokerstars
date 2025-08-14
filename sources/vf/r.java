package vf;

import com.pokerstars.mppoker.VectorLobbyListInfo;
import vf.q;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f40475a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VectorLobbyListInfo f40476b;

    public /* synthetic */ r(long j10, VectorLobbyListInfo vectorLobbyListInfo) {
        this.f40475a = j10;
        this.f40476b = vectorLobbyListInfo;
    }

    public final void run() {
        q.g.b(this.f40475a, this.f40476b);
    }
}
