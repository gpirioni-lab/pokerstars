package hf;

import com.pokerstars.mpsrv.Authentication;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class z implements Function0 {
    public final Object invoke() {
        return Long.valueOf(Authentication.requestSessionStatus());
    }
}
