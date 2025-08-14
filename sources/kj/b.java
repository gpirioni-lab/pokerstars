package kj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.q;
import bj.s;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import fj.f;
import java.util.Arrays;
import java.util.Collection;

public class b extends h {
    @NonNull
    public Collection<String> b() {
        return Arrays.asList(new String[]{CmcdHeadersFactory.OBJECT_TYPE_INIT_SEGMENT, "em", "cite", "dfn"});
    }

    @Nullable
    public Object d(@NonNull g gVar, @NonNull q qVar, @NonNull f fVar) {
        s sVar = gVar.c().get(ko.g.class);
        if (sVar == null) {
            return null;
        }
        return sVar.a(gVar, qVar);
    }
}
