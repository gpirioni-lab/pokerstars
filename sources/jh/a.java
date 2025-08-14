package jh;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.google.android.gms.tasks.OnSuccessListener;
import com.sumsub.sns.core.domain.e;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class a implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f39011a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f39012b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e f39013c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ RectF f39014d;

    public /* synthetic */ a(Function1 function1, Bitmap bitmap, e eVar, RectF rectF) {
        this.f39011a = function1;
        this.f39012b = bitmap;
        this.f39013c = eVar;
        this.f39014d = rectF;
    }

    public final void onSuccess(Object obj) {
        e.a(this.f39011a, this.f39012b, this.f39013c, this.f39014d, (List) obj);
    }
}
