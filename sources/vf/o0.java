package vf;

import com.pokerstars.mppoker.GameManager;

public final /* synthetic */ class o0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f40301a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GameManager.Message f40302b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ GameManager.MessageAction f40303c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f40304d;

    public /* synthetic */ o0(long j10, GameManager.Message message, GameManager.MessageAction messageAction, boolean z10) {
        this.f40301a = j10;
        this.f40302b = message;
        this.f40303c = messageAction;
        this.f40304d = z10;
    }

    public final void run() {
        p0.f(this.f40301a, this.f40302b, this.f40303c, this.f40304d);
    }
}
