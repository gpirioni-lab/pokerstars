package s;

import androidx.recyclerview.widget.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.i;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorDiffCallBack;", "Landroidx/recyclerview/widget/h$f;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "oldItem", "newItem", "", "areContentsTheSame", "areItemsTheSame", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class k0 extends h.f<i> {
    public boolean areContentsTheSame(Object obj, Object obj2) {
        i iVar = (i) obj;
        i iVar2 = (i) obj2;
        if (!Intrinsics.a(iVar.f12195b, iVar2.f12195b) || iVar.f12196c != iVar2.f12196c) {
            return false;
        }
        return true;
    }

    public boolean areItemsTheSame(Object obj, Object obj2) {
        return Intrinsics.a(((i) obj).f12194a, ((i) obj2).f12194a);
    }
}
