package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import ig.d;
import ig.f;
import ig.g;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import tg.b;

public class h implements q {
    @NonNull
    public List<String> a() {
        return Arrays.asList(new String[]{"iglu:com.snowplowanalytics.snowplow/application_background/jsonschema/1-0-0", "iglu:com.snowplowanalytics.snowplow/application_foreground/jsonschema/1-0-0"});
    }

    @NonNull
    public List<String> b() {
        return Collections.emptyList();
    }

    @Nullable
    public List<b> c(@NonNull ug.b bVar, @Nullable o oVar) {
        if (oVar == null) {
            return Collections.singletonList(new hg.b(true));
        }
        g gVar = (g) oVar;
        return Collections.singletonList(new hg.b(gVar.f39514a).e(gVar.f39515b));
    }

    @Nullable
    public Map<String, Object> d(@NonNull ug.b bVar, @Nullable o oVar) {
        return null;
    }

    @Nullable
    public o e(@NonNull f fVar, @Nullable o oVar) {
        if (fVar instanceof g) {
            return new g(true, ((g) fVar).f38739c);
        }
        if (fVar instanceof d) {
            return new g(false, ((d) fVar).f38736c);
        }
        return null;
    }

    @NonNull
    public List<String> f() {
        return Collections.singletonList(StyleConstants.SpecialSymbols.WILD_CARD);
    }
}
