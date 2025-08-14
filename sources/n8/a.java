package n8;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u001a"}, d2 = {"Ln8/a;", "", "other", "", "equals", "", "toString", "", "hashCode", "Lk7/a;", "a", "Lk7/a;", "c", "()Lk7/a;", "lpAuthenticationParams", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "brandId", "consumerId", "d", "e", "originalConsumerId", "lpToken", "<init>", "(Lk7/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final k7.a f18717a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18718b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18719c;

    /* renamed from: d  reason: collision with root package name */
    private final String f18720d;

    /* renamed from: e  reason: collision with root package name */
    private final String f18721e;

    public a(k7.a aVar, String str, String str2, String str3, String str4) {
        this.f18717a = aVar;
        this.f18718b = str;
        this.f18719c = str2;
        this.f18720d = str3;
        this.f18721e = str4;
    }

    public final String a() {
        return this.f18718b;
    }

    public final String b() {
        return this.f18719c;
    }

    public final k7.a c() {
        return this.f18717a;
    }

    public final String d() {
        return this.f18721e;
    }

    public final String e() {
        return this.f18720d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && Intrinsics.a(this.f18719c, ((a) obj).f18719c);
    }

    public int hashCode() {
        k7.a aVar = this.f18717a;
        int i10 = 0;
        int hashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        String str = this.f18718b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18719c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f18720d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f18721e;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode4 + i10;
    }

    @NotNull
    public String toString() {
        return "Consumer(lpAuthenticationParams=" + this.f18717a + ", brandId=" + this.f18718b + ", consumerId=" + this.f18719c + ", originalConsumerId=" + this.f18720d + ", lpToken=" + this.f18721e + ')';
    }
}
