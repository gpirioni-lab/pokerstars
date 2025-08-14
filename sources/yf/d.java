package yf;

import com.pokerstars.mpbba.api.components.starsweb.BaseStarsWebModule;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public final class d extends BaseStarsWebModule {
    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
    }

    @NotNull
    public String objectName() {
        return "starsweb.powerpath";
    }
}
