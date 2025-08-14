package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J0\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\tR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0000X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0000X\u0004¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b \u0010\u0014R&\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00198\u0000X\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014R \u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u00198\u0000X\u0004¢\u0006\f\n\u0004\b#\u0010\u0012\u001a\u0004\b#\u0010\u0014¨\u0006'"}, d2 = {"Lkotlinx/serialization/descriptors/a;", "", "", "elementName", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "", "annotations", "", "isOptional", "", "a", "Ljava/lang/String;", "getSerialName", "()Ljava/lang/String;", "serialName", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "getAnnotations$annotations", "()V", "", "f", "elementNames", "", "d", "Ljava/util/Set;", "uniqueNames", "e", "elementDescriptors", "elementAnnotations", "g", "elementOptionality", "<init>", "(Ljava/lang/String;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f43414a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private List<? extends Annotation> f43415b = r.j();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f43416c = new ArrayList();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Set<String> f43417d = new HashSet();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<f> f43418e = new ArrayList();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<List<Annotation>> f43419f = new ArrayList();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<Boolean> f43420g = new ArrayList();

    public a(@NotNull String str) {
        this.f43414a = str;
    }

    public static /* synthetic */ void b(a aVar, String str, f fVar, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = r.j();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        aVar.a(str, fVar, list, z10);
    }

    public final void a(@NotNull String str, @NotNull f fVar, @NotNull List<? extends Annotation> list, boolean z10) {
        if (this.f43417d.add(str)) {
            this.f43416c.add(str);
            this.f43418e.add(fVar);
            this.f43419f.add(list);
            this.f43420g.add(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered").toString());
    }

    @NotNull
    public final List<Annotation> c() {
        return this.f43415b;
    }

    @NotNull
    public final List<List<Annotation>> d() {
        return this.f43419f;
    }

    @NotNull
    public final List<f> e() {
        return this.f43418e;
    }

    @NotNull
    public final List<String> f() {
        return this.f43416c;
    }

    @NotNull
    public final List<Boolean> g() {
        return this.f43420g;
    }

    public final void h(@NotNull List<? extends Annotation> list) {
        this.f43415b = list;
    }
}
