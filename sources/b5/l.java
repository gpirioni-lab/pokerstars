package b5;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0004B_\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t\u0012\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013\u0012\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R'\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001e"}, d2 = {"Lb5/l;", "", "", "toString", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "message", "", "Lb5/l$a;", "b", "Ljava/util/List;", "getLocations", "()Ljava/util/List;", "locations", "c", "getPath", "path", "", "d", "Ljava/util/Map;", "getExtensions", "()Ljava/util/Map;", "extensions", "e", "getNonStandardFields", "nonStandardFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f8107a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f8108b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Object> f8109c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Object> f8110d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, Object> f8111e;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u000f"}, d2 = {"Lb5/l$a;", "", "", "toString", "", "a", "I", "getLine", "()I", "line", "b", "getColumn", "column", "<init>", "(II)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f8112a;

        /* renamed from: b  reason: collision with root package name */
        private final int f8113b;

        public a(int i10, int i11) {
            this.f8112a = i10;
            this.f8113b = i11;
        }

        @NotNull
        public String toString() {
            return "Location(line = " + this.f8112a + ", column = " + this.f8113b + ')';
        }
    }

    public l(@NotNull String str, List<a> list, List<? extends Object> list2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.f8107a = str;
        this.f8108b = list;
        this.f8109c = list2;
        this.f8110d = map;
        this.f8111e = map2;
    }

    @NotNull
    public String toString() {
        return "Error(message = " + this.f8107a + ", locations = " + this.f8108b + ", path=" + this.f8109c + ", extensions = " + this.f8110d + ", nonStandardFields = " + this.f8111e + ')';
    }
}
