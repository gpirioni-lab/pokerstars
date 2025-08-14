package y1;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.l2;
import androidx.core.view.m2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006\"(\u0010\u000b\u001a\u00020\t*\u00020\u00002\u0006\u0010\n\u001a\u00020\t8F@FX\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\"\u0018\u0010\u0012\u001a\u00020\u000f*\u00020\u00008BX\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroid/view/View;", "", "a", "Landroid/view/ViewGroup;", "b", "", "I", "PoolingContainerListenerHolderTag", "IsPoolingContainerTag", "", "value", "isPoolingContainer", "(Landroid/view/View;)Z", "d", "(Landroid/view/View;Z)V", "Ly1/c;", "c", "(Landroid/view/View;)Ly1/c;", "poolingContainerListenerHolder", "customview-poolingcontainer_release"}, k = 2, mv = {1, 6, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f16193a = d.pooling_container_listener_holder_tag;

    /* renamed from: b  reason: collision with root package name */
    private static final int f16194b = d.is_pooling_container_tag;

    public static final void a(@NotNull View view) {
        for (View c10 : m2.a(view)) {
            c(c10).a();
        }
    }

    public static final void b(@NotNull ViewGroup viewGroup) {
        for (View c10 : l2.b(viewGroup)) {
            c(c10).a();
        }
    }

    private static final c c(View view) {
        int i10 = f16193a;
        c cVar = (c) view.getTag(i10);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        view.setTag(i10, cVar2);
        return cVar2;
    }

    public static final void d(@NotNull View view, boolean z10) {
        view.setTag(f16194b, Boolean.valueOf(z10));
    }
}
