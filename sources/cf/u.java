package cf;

import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f30078a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f30079b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f30080c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Function1 f30081d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f30082e;

    public /* synthetic */ u(ImageView imageView, String str, int i10, Function1 function1, boolean z10) {
        this.f30078a = imageView;
        this.f30079b = str;
        this.f30080c = i10;
        this.f30081d = function1;
        this.f30082e = z10;
    }

    public final void run() {
        v.n0(this.f30078a, this.f30079b, this.f30080c, this.f30081d, this.f30082e);
    }
}
