package ml;

import nm.b;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public enum n {
    UBYTE(b.e("kotlin/UByte")),
    USHORT(b.e("kotlin/UShort")),
    UINT(b.e("kotlin/UInt")),
    ULONG(b.e("kotlin/ULong"));
    
    @NotNull
    private final b arrayClassId;
    @NotNull
    private final b classId;
    @NotNull
    private final f typeName;

    private n(b bVar) {
        this.classId = bVar;
        f j10 = bVar.j();
        this.typeName = j10;
        c h10 = bVar.h();
        this.arrayClassId = new b(h10, f.m(j10.c() + "Array"));
    }

    @NotNull
    public final b getArrayClassId() {
        return this.arrayClassId;
    }

    @NotNull
    public final b getClassId() {
        return this.classId;
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
