package cf;

import com.pokerstars.casinog.views.viewholders.BaseJsonWebViewHolder;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseJsonWebViewHolder f29939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f29940b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f29941c;

    public /* synthetic */ p(BaseJsonWebViewHolder baseJsonWebViewHolder, String str, boolean z10) {
        this.f29939a = baseJsonWebViewHolder;
        this.f29940b = str;
        this.f29941c = z10;
    }

    public final void run() {
        BaseJsonWebViewHolder.M(this.f29939a, this.f29940b, this.f29941c);
    }
}
