package yi;

import androidx.core.util.a;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f40821a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f40822b;

    public /* synthetic */ b(a aVar, int[] iArr) {
        this.f40821a = aVar;
        this.f40822b = iArr;
    }

    public final void run() {
        this.f40821a.accept(this.f40822b);
    }
}
