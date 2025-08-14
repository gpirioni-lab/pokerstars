package u5;

import androidx.annotation.NonNull;
import androidx.core.util.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n6.j;
import r5.h;
import s5.e;
import u5.i;

public class t<Data, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<Data> f15571a;

    /* renamed from: b  reason: collision with root package name */
    private final f<List<Throwable>> f15572b;

    /* renamed from: c  reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f15573c;

    /* renamed from: d  reason: collision with root package name */
    private final String f15574d;

    public t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, f<List<Throwable>> fVar) {
        this.f15571a = cls;
        this.f15572b = fVar;
        this.f15573c = (List) j.c(list);
        this.f15574d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private v<Transcode> b(e<Data> eVar, @NonNull h hVar, int i10, int i11, i.a<ResourceType> aVar, List<Throwable> list) throws q {
        List<Throwable> list2 = list;
        int size = this.f15573c.size();
        v<Transcode> vVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                vVar = ((i) this.f15573c.get(i12)).a(eVar, i10, i11, hVar, aVar);
            } catch (q e10) {
                list2.add(e10);
            }
            if (vVar != null) {
                break;
            }
        }
        if (vVar != null) {
            return vVar;
        }
        throw new q(this.f15574d, (List<Throwable>) new ArrayList(list2));
    }

    public v<Transcode> a(e<Data> eVar, @NonNull h hVar, int i10, int i11, i.a<ResourceType> aVar) throws q {
        List list = (List) j.d(this.f15572b.acquire());
        try {
            return b(eVar, hVar, i10, i11, aVar, list);
        } finally {
            this.f15572b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f15573c.toArray()) + '}';
    }
}
