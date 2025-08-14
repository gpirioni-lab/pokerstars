package t;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.e;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import k6.h;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import u5.q;

@Metadata(bv = {}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J2\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J:\u0010\u000f\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u0010"}, d2 = {"com/onetrust/otpublishers/headless/UI/extensions/ImageViewKt$loadImage$requestListener$1", "Lcom/bumptech/glide/request/e;", "Landroid/graphics/drawable/Drawable;", "Lu5/q;", "e", "", "model", "Lk6/h;", "target", "", "isFirstResource", "b", "resource", "Lr5/a;", "dataSource", "onResourceReady", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class a implements e<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f14923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f14924b;

    public a(String str, String str2) {
        this.f14923a = str;
        this.f14924b = str2;
    }

    public boolean a(Object obj, Object obj2, h hVar, r5.a aVar, boolean z10) {
        Drawable drawable = (Drawable) obj;
        String str = this.f14923a;
        OTLogger.a(3, str, "Logo shown for Banner for url " + this.f14924b);
        return false;
    }

    public boolean b(q qVar, @NotNull Object obj, @NotNull h<Drawable> hVar, boolean z10) {
        String str = this.f14923a;
        OTLogger.a(3, str, "Logo shown for Banner failed for url " + this.f14924b);
        return false;
    }
}
