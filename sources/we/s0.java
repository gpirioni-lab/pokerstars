package we;

import androidx.recyclerview.widget.h;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import me.a;

public final class s0 extends h.b {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<a> f28778a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<a> f28779b;

    public s0(ArrayList<a> arrayList, ArrayList<a> arrayList2) {
        this.f28778a = arrayList;
        this.f28779b = arrayList2;
    }

    public boolean areContentsTheSame(int i10, int i11) {
        ArrayList<a> arrayList = this.f28778a;
        a aVar = null;
        a aVar2 = arrayList != null ? arrayList.get(i10) : null;
        ArrayList<a> arrayList2 = this.f28779b;
        if (arrayList2 != null) {
            aVar = arrayList2.get(i11);
        }
        return Intrinsics.a(aVar2, aVar);
    }

    public boolean areItemsTheSame(int i10, int i11) {
        ArrayList<a> arrayList = this.f28778a;
        a aVar = null;
        a aVar2 = arrayList != null ? arrayList.get(i10) : null;
        ArrayList<a> arrayList2 = this.f28779b;
        if (arrayList2 != null) {
            aVar = arrayList2.get(i11);
        }
        return Intrinsics.a(aVar2, aVar);
    }

    public int getNewListSize() {
        ArrayList<a> arrayList = this.f28779b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public int getOldListSize() {
        ArrayList<a> arrayList = this.f28778a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }
}
