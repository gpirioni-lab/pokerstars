package b5;

import b5.m;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0003B+\b\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u0003\u001a\u00020\u0002R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lb5/c;", "", "Lb5/c$a;", "a", "Lb5/m$a;", "Lb5/m$a;", "variables", "", "Lb5/j;", "b", "Ljava/util/Set;", "mergedDeferredFragmentIds", "", "c", "Z", "getSerializeVariablesWithDefaultBooleanValues", "()Z", "serializeVariablesWithDefaultBooleanValues", "<init>", "(Lb5/m$a;Ljava/util/Set;Z)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final m.a f8036a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<j> f8037b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f8038c;

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0016\u0010\b\u001a\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u000e\u001a\u00020\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0014"}, d2 = {"Lb5/c$a;", "", "Lb5/m$a;", "variables", "d", "", "Lb5/j;", "mergedDeferredFragmentIds", "b", "", "serializeVariablesWithDefaultBooleanValues", "c", "(Ljava/lang/Boolean;)Lb5/c$a;", "Lb5/c;", "a", "Lb5/m$a;", "Ljava/util/Set;", "Ljava/lang/Boolean;", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private m.a f8039a;

        /* renamed from: b  reason: collision with root package name */
        private Set<j> f8040b;

        /* renamed from: c  reason: collision with root package name */
        private Boolean f8041c;

        @NotNull
        public final c a() {
            return new c(this.f8039a, this.f8040b, Intrinsics.a(this.f8041c, Boolean.TRUE), (DefaultConstructorMarker) null);
        }

        @NotNull
        public final a b(Set<j> set) {
            this.f8040b = set;
            return this;
        }

        @NotNull
        public final a c(Boolean bool) {
            this.f8041c = bool;
            return this;
        }

        @NotNull
        public final a d(m.a aVar) {
            this.f8039a = aVar;
            return this;
        }
    }

    private c(m.a aVar, Set<j> set, boolean z10) {
        this.f8036a = aVar;
        this.f8037b = set;
        this.f8038c = z10;
    }

    public /* synthetic */ c(m.a aVar, Set set, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, set, z10);
    }

    @NotNull
    public final a a() {
        return new a().d(this.f8036a).b(this.f8037b).c(Boolean.valueOf(this.f8038c));
    }
}
