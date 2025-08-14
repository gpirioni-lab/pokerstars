package sg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import tg.a;
import tg.b;
import tg.c;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public final a f39724a;

    /* renamed from: b  reason: collision with root package name */
    public final List<Long> f39725b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f39726c;

    /* renamed from: d  reason: collision with root package name */
    public final String f39727d;

    public h(@NonNull a aVar, long j10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(j10));
        this.f39725b = arrayList;
        this.f39724a = aVar;
        this.f39726c = z10;
        this.f39727d = a(aVar);
    }

    @Nullable
    private String a(@NonNull a aVar) {
        return (String) ((HashMap) aVar.getMap()).get("ua");
    }

    public h(@NonNull List<a> list, @NonNull List<Long> list2) {
        ArrayList arrayList = new ArrayList();
        String str = null;
        for (a next : list) {
            arrayList.add(next.getMap());
            str = a(next);
        }
        c cVar = new c();
        this.f39724a = cVar;
        cVar.b(new b("iglu:com.snowplowanalytics.snowplow/payload_data/jsonschema/1-0-4", (Object) arrayList).a());
        this.f39725b = list2;
        this.f39727d = str;
        this.f39726c = false;
    }
}
