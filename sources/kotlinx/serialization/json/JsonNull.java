package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;
import wn.c;
import wn.j;
import zn.r;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002HÆ\u0001R\u001a\u0010\t\u001a\u00020\u00048\u0016XD¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8VX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lkotlinx/serialization/json/JsonNull;", "Lkotlinx/serialization/json/JsonPrimitive;", "Lwn/c;", "serializer", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "content", "", "c", "()Z", "isString", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
@j(with = r.class)
public final class JsonNull extends JsonPrimitive {
    @NotNull
    public static final JsonNull INSTANCE = new JsonNull();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final String f43621a = "null";

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ m<c<Object>> f43622b = o.b(q.PUBLICATION, a.f43623l);

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<c<Object>> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f43623l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final c<Object> invoke() {
            return r.f47182a;
        }
    }

    private JsonNull() {
        super((DefaultConstructorMarker) null);
    }

    private final /* synthetic */ m d() {
        return f43622b;
    }

    @NotNull
    public String b() {
        return f43621a;
    }

    public boolean c() {
        return false;
    }

    @NotNull
    public final c<JsonNull> serializer() {
        return (c) d().getValue();
    }
}
