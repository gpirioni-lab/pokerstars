package kj;

import android.text.style.StrikethroughSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.l;
import bj.s;
import bj.t;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import fj.f;
import fj.j;
import fj.m;
import java.util.Arrays;
import java.util.Collection;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;

public class i extends m {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f39062a;

    static {
        boolean z10;
        try {
            Class.forName("org.commonmark.ext.gfm.strikethrough.Strikethrough");
            z10 = true;
        } catch (Throwable unused) {
            z10 = false;
        }
        f39062a = z10;
    }

    @Nullable
    private static Object d(@NonNull l lVar) {
        g v10 = lVar.v();
        s sVar = v10.c().get(Strikethrough.class);
        if (sVar == null) {
            return null;
        }
        return sVar.a(v10, lVar.n());
    }

    public void a(@NonNull l lVar, @NonNull j jVar, @NonNull f fVar) {
        Object obj;
        if (fVar.b()) {
            m.c(lVar, jVar, fVar.a());
        }
        t builder = lVar.builder();
        if (f39062a) {
            obj = d(lVar);
        } else {
            obj = new StrikethroughSpan();
        }
        t.j(builder, obj, fVar.start(), fVar.end());
    }

    @NonNull
    public Collection<String> b() {
        return Arrays.asList(new String[]{CmcdHeadersFactory.STREAMING_FORMAT_SS, "del"});
    }
}
