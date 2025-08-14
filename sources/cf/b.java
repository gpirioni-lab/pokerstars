package cf;

import android.view.View;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f29402a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f29403b;

    public /* synthetic */ b(String str, long j10) {
        this.f29402a = str;
        this.f29403b = j10;
    }

    public final boolean onLongClick(View view) {
        return d.E(this.f29402a, this.f29403b, view);
    }
}
