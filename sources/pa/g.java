package pa;

import kotlin.Metadata;
import pa.l;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
public final /* synthetic */ class g {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f27641a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int[] f27642b;

    static {
        int[] iArr = new int[l.b.values().length];
        f27641a = iArr;
        l.b bVar = l.b.START;
        iArr[bVar.ordinal()] = 1;
        l.b bVar2 = l.b.END;
        iArr[bVar2.ordinal()] = 2;
        l.b bVar3 = l.b.START_END_SAME;
        iArr[bVar3.ordinal()] = 3;
        iArr[l.b.HIDDEN.ordinal()] = 4;
        iArr[l.b.SELECTABLE.ordinal()] = 5;
        iArr[l.b.DISABLE.ordinal()] = 6;
        iArr[l.b.MIDDLE.ordinal()] = 7;
        int[] iArr2 = new int[l.b.values().length];
        f27642b = iArr2;
        iArr2[bVar3.ordinal()] = 1;
        iArr2[bVar.ordinal()] = 2;
        iArr2[bVar2.ordinal()] = 3;
    }
}
