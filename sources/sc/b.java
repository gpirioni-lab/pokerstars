package sc;

import java.util.Map;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class b implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map f28120a;

    public /* synthetic */ b(Map map) {
        this.f28120a = map;
    }

    public final Object invoke() {
        return String.format("OAuth request headers -> %s", new Object[]{this.f28120a.toString()});
    }
}
