package n7;

import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\"\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000f"}, d2 = {"Ln7/d;", "", "", "transformation", "", "opmode", "Ljava/security/Key;", "key", "Ljava/security/spec/AlgorithmParameterSpec;", "params", "Ln7/c;", "b", "a", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class d {
    @NotNull
    public c a(@NotNull String str, int i10, Key key) {
        return new c(str, i10, key).e();
    }

    @NotNull
    public c b(@NotNull String str, int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec) {
        return new c(str, i10, key, algorithmParameterSpec).e();
    }
}
