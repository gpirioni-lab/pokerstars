package ml;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import nm.f;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;

public enum i {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    public static final Set<i> NUMBER_TYPES = null;
    @NotNull
    private final m arrayTypeFqName$delegate;
    @NotNull
    private final f arrayTypeName;
    @NotNull
    private final m typeFqName$delegate;
    @NotNull
    private final f typeName;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function0<nm.c> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f43883l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(i iVar) {
            super(0);
            this.f43883l = iVar;
        }

        @NotNull
        /* renamed from: b */
        public final nm.c invoke() {
            return k.f43920v.c(this.f43883l.getArrayTypeName());
        }
    }

    static final class c extends t implements Function0<nm.c> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f43884l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(i iVar) {
            super(0);
            this.f43884l = iVar;
        }

        @NotNull
        /* renamed from: b */
        public final nm.c invoke() {
            return k.f43920v.c(this.f43884l.getTypeName());
        }
    }

    static {
        i iVar;
        i iVar2;
        i iVar3;
        i iVar4;
        i iVar5;
        i iVar6;
        i iVar7;
        Companion = new a((DefaultConstructorMarker) null);
        NUMBER_TYPES = t0.i(iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7);
    }

    private i(String str) {
        this.typeName = f.m(str);
        this.arrayTypeName = f.m(str + "Array");
        q qVar = q.PUBLICATION;
        this.typeFqName$delegate = o.b(qVar, new c(this));
        this.arrayTypeFqName$delegate = o.b(qVar, new b(this));
    }

    @NotNull
    public final nm.c getArrayTypeFqName() {
        return (nm.c) this.arrayTypeFqName$delegate.getValue();
    }

    @NotNull
    public final f getArrayTypeName() {
        return this.arrayTypeName;
    }

    @NotNull
    public final nm.c getTypeFqName() {
        return (nm.c) this.typeFqName$delegate.getValue();
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
