package kj;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.q;
import bj.s;
import cj.b;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.util.Collection;
import java.util.Collections;
import ko.o;

public class f extends h {
    @NonNull
    public Collection<String> b() {
        return Collections.singleton(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY);
    }

    @Nullable
    public Object d(@NonNull g gVar, @NonNull q qVar, @NonNull fj.f fVar) {
        s sVar;
        String str = fVar.c().get("href");
        if (TextUtils.isEmpty(str) || (sVar = gVar.c().get(o.class)) == null) {
            return null;
        }
        b.f30380e.d(qVar, str);
        return sVar.a(gVar, qVar);
    }
}
