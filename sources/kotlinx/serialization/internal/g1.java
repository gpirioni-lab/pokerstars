package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0006\u001a\u00020\u0002*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0004J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0004J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0014¨\u0006\u0010"}, d2 = {"Lkotlinx/serialization/internal/g1;", "Lkotlinx/serialization/internal/g2;", "", "Lkotlinx/serialization/descriptors/f;", "", "index", "c0", "nestedName", "d0", "descriptor", "b0", "parentName", "childName", "a0", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class g1 extends g2<String> {
    /* access modifiers changed from: protected */
    @NotNull
    public abstract String a0(@NotNull String str, @NotNull String str2);

    /* access modifiers changed from: protected */
    @NotNull
    public String b0(@NotNull f fVar, int i10) {
        return fVar.e(i10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: c0 */
    public final String X(@NotNull f fVar, int i10) {
        return d0(b0(fVar, i10));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String d0(@NotNull String str) {
        String str2 = (String) W();
        if (str2 == null) {
            str2 = "";
        }
        return a0(str2, str);
    }
}
