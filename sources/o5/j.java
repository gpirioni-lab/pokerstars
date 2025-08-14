package o5;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0003\u0010\f¨\u0006\u0010"}, d2 = {"Lo5/j;", "Lo5/d;", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "", "", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "payload", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class j implements d {

    /* renamed from: a  reason: collision with root package name */
    private final String f13246a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f13247b;

    public j(String str, @NotNull Map<String, ? extends Object> map) {
        this.f13246a = str;
        this.f13247b = map;
    }

    @NotNull
    public final Map<String, Object> a() {
        return this.f13247b;
    }

    public String getId() {
        return this.f13246a;
    }
}
