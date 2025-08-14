package sf;

import android.view.View;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f39692a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f39693b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f39694c;

    public /* synthetic */ b(Function0 function0, View view, long j10) {
        this.f39692a = function0;
        this.f39693b = view;
        this.f39694c = j10;
    }

    public final void onClick(View view) {
        e.s(this.f39692a, this.f39693b, this.f39694c, view);
    }
}
