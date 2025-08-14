package c5;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.e;
import okio.g;
import okio.h;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0003B3\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0015¨\u0006\u0019"}, d2 = {"Lc5/j;", "", "", "a", "I", "c", "()I", "statusCode", "", "Lc5/e;", "b", "Ljava/util/List;", "()Ljava/util/List;", "headers", "Lokio/g;", "Lokio/g;", "bodySource", "Lokio/h;", "d", "Lokio/h;", "bodyString", "()Lokio/g;", "body", "<init>", "(ILjava/util/List;Lokio/g;Lokio/h;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final int f8535a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<e> f8536b;

    /* renamed from: c  reason: collision with root package name */
    private final g f8537c;

    /* renamed from: d  reason: collision with root package name */
    private final h f8538d;

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\b\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0006\u0010\n\u001a\u00020\tR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178BX\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001c"}, d2 = {"Lc5/j$a;", "", "Lokio/g;", "bodySource", "b", "", "Lc5/e;", "headers", "a", "Lc5/j;", "c", "", "I", "getStatusCode", "()I", "statusCode", "Lokio/g;", "Lokio/h;", "Lokio/h;", "bodyString", "", "d", "Ljava/util/List;", "", "()Z", "hasBody", "<init>", "(I)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f8539a;

        /* renamed from: b  reason: collision with root package name */
        private g f8540b;

        /* renamed from: c  reason: collision with root package name */
        private h f8541c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<e> f8542d = new ArrayList();

        public a(int i10) {
            this.f8539a = i10;
        }

        private final boolean d() {
            return (this.f8540b == null && this.f8541c == null) ? false : true;
        }

        @NotNull
        public final a a(@NotNull List<e> list) {
            this.f8542d.addAll(list);
            return this;
        }

        @NotNull
        public final a b(@NotNull g gVar) {
            if (!d()) {
                this.f8540b = gVar;
                return this;
            }
            throw new IllegalStateException("body() can only be called once".toString());
        }

        @NotNull
        public final j c() {
            return new j(this.f8539a, this.f8542d, this.f8540b, this.f8541c, (DefaultConstructorMarker) null);
        }
    }

    private j(int i10, List<e> list, g gVar, h hVar) {
        this.f8535a = i10;
        this.f8536b = list;
        this.f8537c = gVar;
        this.f8538d = hVar;
    }

    public /* synthetic */ j(int i10, List list, g gVar, h hVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, gVar, hVar);
    }

    public final g a() {
        g gVar = this.f8537c;
        if (gVar != null) {
            return gVar;
        }
        h hVar = this.f8538d;
        if (hVar != null) {
            return new e().O0(hVar);
        }
        return null;
    }

    @NotNull
    public final List<e> b() {
        return this.f8536b;
    }

    public final int c() {
        return this.f8535a;
    }
}
