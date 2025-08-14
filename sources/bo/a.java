package bo;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0005\bB\t\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00032\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H¦\u0002\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lbo/a;", "", "", "Lwn/c;", "typeArgumentsSerializers", "a", "<init>", "()V", "b", "Lbo/a$a;", "Lbo/a$b;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class a {

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00032\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\u0002J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001b\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lbo/a$a;", "Lbo/a;", "", "Lwn/c;", "typeArgumentsSerializers", "a", "", "other", "", "equals", "", "hashCode", "Lwn/c;", "b", "()Lwn/c;", "serializer", "<init>", "(Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    /* renamed from: bo.a$a  reason: collision with other inner class name */
    public static final class C0741a extends a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c<?> f41441a;

        public C0741a(@NotNull c<?> cVar) {
            super((DefaultConstructorMarker) null);
            this.f41441a = cVar;
        }

        @NotNull
        public c<?> a(@NotNull List<? extends c<?>> list) {
            return this.f41441a;
        }

        @NotNull
        public final c<?> b() {
            return this.f41441a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C0741a) && Intrinsics.a(((C0741a) obj).f41441a, this.f41441a);
        }

        public int hashCode() {
            return this.f41441a.hashCode();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012 \u0010\n\u001a\u001c\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00032\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\u0002R1\u0010\n\u001a\u001c\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lbo/a$b;", "Lbo/a;", "", "Lwn/c;", "typeArgumentsSerializers", "a", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "provider", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class b extends a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Function1<List<? extends c<?>>, c<?>> f41442a;

        public b(@NotNull Function1<? super List<? extends c<?>>, ? extends c<?>> function1) {
            super((DefaultConstructorMarker) null);
            this.f41442a = function1;
        }

        @NotNull
        public c<?> a(@NotNull List<? extends c<?>> list) {
            return this.f41442a.invoke(list);
        }

        @NotNull
        public final Function1<List<? extends c<?>>, c<?>> b() {
            return this.f41442a;
        }
    }

    private a() {
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract c<?> a(@NotNull List<? extends c<?>> list);
}
