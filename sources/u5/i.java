package u5;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import g6.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import r5.h;
import r5.j;

public class i<DataType, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<DataType> f15476a;

    /* renamed from: b  reason: collision with root package name */
    private final List<? extends j<DataType, ResourceType>> f15477b;

    /* renamed from: c  reason: collision with root package name */
    private final e<ResourceType, Transcode> f15478c;

    /* renamed from: d  reason: collision with root package name */
    private final f<List<Throwable>> f15479d;

    /* renamed from: e  reason: collision with root package name */
    private final String f15480e;

    interface a<ResourceType> {
        @NonNull
        v<ResourceType> a(@NonNull v<ResourceType> vVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends j<DataType, ResourceType>> list, e<ResourceType, Transcode> eVar, f<List<Throwable>> fVar) {
        this.f15476a = cls;
        this.f15477b = list;
        this.f15478c = eVar;
        this.f15479d = fVar;
        this.f15480e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    @NonNull
    private v<ResourceType> b(s5.e<DataType> eVar, int i10, int i11, @NonNull h hVar) throws q {
        List list = (List) n6.j.d(this.f15479d.acquire());
        try {
            return c(eVar, i10, i11, hVar, list);
        } finally {
            this.f15479d.a(list);
        }
    }

    @NonNull
    private v<ResourceType> c(s5.e<DataType> eVar, int i10, int i11, @NonNull h hVar, List<Throwable> list) throws q {
        int size = this.f15477b.size();
        v<ResourceType> vVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            j jVar = (j) this.f15477b.get(i12);
            try {
                if (jVar.b(eVar.a(), hVar)) {
                    vVar = jVar.a(eVar.a(), i10, i11, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + jVar, e10);
                }
                list.add(e10);
            }
            if (vVar != null) {
                break;
            }
        }
        if (vVar != null) {
            return vVar;
        }
        throw new q(this.f15480e, (List<Throwable>) new ArrayList(list));
    }

    public v<Transcode> a(s5.e<DataType> eVar, int i10, int i11, @NonNull h hVar, a<ResourceType> aVar) throws q {
        return this.f15478c.a(aVar.a(b(eVar, i10, i11, hVar)), hVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f15476a + ", decoders=" + this.f15477b + ", transcoder=" + this.f15478c + '}';
    }
}
