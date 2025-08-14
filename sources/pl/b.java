package pl;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

public interface b extends a, d0 {

    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean isReal() {
            return this != FAKE_OVERRIDE;
        }
    }

    void B0(@NotNull Collection<? extends b> collection);

    @NotNull
    b a();

    @NotNull
    Collection<? extends b> e();

    @NotNull
    a getKind();

    @NotNull
    b w(m mVar, e0 e0Var, u uVar, a aVar, boolean z10);
}
