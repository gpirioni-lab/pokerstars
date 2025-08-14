package vf;

import com.pokerstars.mppoker.GameManager;

public final /* synthetic */ class m0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f40288a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GameManager.Message f40289b;

    public /* synthetic */ m0(long j10, GameManager.Message message) {
        this.f40288a = j10;
        this.f40289b = message;
    }

    public final void run() {
        p0.p(this.f40288a, this.f40289b);
    }
}
