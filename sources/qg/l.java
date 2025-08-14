package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import ig.f;
import ig.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tg.b;

public class l implements q {
    @NonNull
    public List<String> a() {
        return Collections.singletonList("iglu:com.snowplowanalytics.mobile/screen_view/jsonschema/1-0-0");
    }

    @NonNull
    public List<String> b() {
        return Collections.singletonList("iglu:com.snowplowanalytics.mobile/screen_view/jsonschema/1-0-0");
    }

    @NonNull
    public List<b> c(@NonNull ug.b bVar, @Nullable o oVar) {
        if (oVar == null) {
            return new ArrayList();
        }
        return Collections.singletonList(((k) oVar).a(true));
    }

    @Nullable
    public Map<String, Object> d(@NonNull ug.b bVar, @Nullable o oVar) {
        if (!(oVar instanceof k)) {
            return null;
        }
        k kVar = (k) oVar;
        HashMap hashMap = new HashMap();
        String c10 = kVar.c();
        if (c10 != null && !c10.isEmpty()) {
            hashMap.put("previousName", c10);
        }
        String b10 = kVar.b();
        if (b10 != null && !b10.isEmpty()) {
            hashMap.put("previousId", b10);
        }
        String d10 = kVar.d();
        if (d10 != null && !d10.isEmpty()) {
            hashMap.put("previousType", d10);
        }
        return hashMap;
    }

    @Nullable
    public o e(@NonNull f fVar, @Nullable o oVar) {
        k kVar;
        h hVar = (h) fVar;
        if (oVar != null) {
            kVar = (k) oVar;
        } else {
            kVar = new k();
        }
        kVar.h(hVar.f38742d, hVar.f38741c, hVar.f38743e, hVar.f38747i, hVar.f38748j, hVar.f38749k, hVar.f38750l, hVar.f38751m);
        return kVar;
    }

    @NonNull
    public List<String> f() {
        return Collections.singletonList(StyleConstants.SpecialSymbols.WILD_CARD);
    }
}
