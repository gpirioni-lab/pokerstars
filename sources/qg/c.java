package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import hg.a;
import ig.e;
import ig.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import tg.b;

public class c implements q {
    @NonNull
    public List<String> a() {
        return Arrays.asList(new String[]{"iglu:com.snowplowanalytics.mobile/deep_link_received/jsonschema/1-0-0", "iglu:com.snowplowanalytics.mobile/screen_view/jsonschema/1-0-0"});
    }

    @NonNull
    public List<String> b() {
        return new ArrayList();
    }

    @Nullable
    public List<b> c(@NonNull ug.b bVar, @Nullable o oVar) {
        if (oVar == null) {
            return null;
        }
        b bVar2 = (b) oVar;
        if (!bVar2.f39496c) {
            return null;
        }
        return Collections.singletonList(new a(bVar2.f39494a).g(bVar2.f39495b));
    }

    @Nullable
    public Map<String, Object> d(@NonNull ug.b bVar, @Nullable o oVar) {
        return null;
    }

    @Nullable
    public o e(@NonNull f fVar, @Nullable o oVar) {
        if (fVar instanceof e) {
            e eVar = (e) fVar;
            return new b(eVar.f38738d, eVar.f38737c);
        } else if (oVar == null) {
            return null;
        } else {
            b bVar = (b) oVar;
            if (bVar.f39496c) {
                return null;
            }
            b bVar2 = new b(bVar.f39494a, bVar.f39495b);
            bVar2.f39496c = true;
            return bVar2;
        }
    }

    @NonNull
    public List<String> f() {
        return Arrays.asList(new String[]{"iglu:com.snowplowanalytics.mobile/screen_view/jsonschema/1-0-0"});
    }
}
