package je;

import android.content.Context;
import androidx.lifecycle.e0;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class a implements e0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f26316a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f26317b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f26318c;

    public /* synthetic */ a(Function0 function0, b bVar, Context context) {
        this.f26316a = function0;
        this.f26317b = bVar;
        this.f26318c = context;
    }

    public final void onChanged(Object obj) {
        b.m(this.f26316a, this.f26317b, this.f26318c, ((Boolean) obj).booleanValue());
    }
}
