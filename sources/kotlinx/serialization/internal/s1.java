package kotlinx.serialization.internal;

import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b!\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u0003H ¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H ¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00038 X \u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlinx/serialization/internal/s1;", "Array", "", "", "requiredCapacity", "", "b", "(I)V", "a", "()Ljava/lang/Object;", "d", "()I", "position", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class s1<Array> {
    public static /* synthetic */ void c(s1 s1Var, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                i10 = s1Var.d() + 1;
            }
            s1Var.b(i10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
    }

    public abstract Array a();

    public abstract void b(int i10);

    public abstract int d();
}
