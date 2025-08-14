package k4;

import android.widget.ImageView;
import kotlin.Metadata;
import z3.b;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
public final /* synthetic */ class d {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f11850a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int[] f11851b;

    static {
        int[] iArr = new int[b.values().length];
        f11850a = iArr;
        iArr[b.MEMORY_CACHE.ordinal()] = 1;
        iArr[b.MEMORY.ordinal()] = 2;
        iArr[b.DISK.ordinal()] = 3;
        iArr[b.NETWORK.ordinal()] = 4;
        int[] iArr2 = new int[ImageView.ScaleType.values().length];
        f11851b = iArr2;
        iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
        iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
        iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
        iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
    }
}
