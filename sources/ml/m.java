package ml;

import nm.b;
import nm.f;
import org.jetbrains.annotations.NotNull;

public enum m {
    UBYTEARRAY(b.e("kotlin/UByteArray")),
    USHORTARRAY(b.e("kotlin/UShortArray")),
    UINTARRAY(b.e("kotlin/UIntArray")),
    ULONGARRAY(b.e("kotlin/ULongArray"));
    
    @NotNull
    private final b classId;
    @NotNull
    private final f typeName;

    private m(b bVar) {
        this.classId = bVar;
        this.typeName = bVar.j();
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
