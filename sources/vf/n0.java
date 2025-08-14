package vf;

import com.pokerstars.mppoker.GameManager;
import kotlin.jvm.internal.m0;

public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f40291a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GameManager.Message f40292b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m0 f40293c;

    public /* synthetic */ n0(long j10, GameManager.Message message, m0 m0Var) {
        this.f40291a = j10;
        this.f40292b = message;
        this.f40293c = m0Var;
    }

    public final void run() {
        p0.r(this.f40291a, this.f40292b, this.f40293c);
    }
}
