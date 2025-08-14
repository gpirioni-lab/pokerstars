package zf;

import com.pokerstars.mpbba.api.Transformer;
import org.jetbrains.annotations.NotNull;

public interface o extends Transformer {

    public static final class a {
        public static boolean a(@NotNull o oVar) {
            return Transformer.DefaultImpls.staticTransformer(oVar);
        }
    }
}
