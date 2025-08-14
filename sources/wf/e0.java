package wf;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum e0 {
    SignUp(mpsrvConstants.PYRErrorContextSignUp, mpsrvConstants.PYRErrorContextSignUp),
    RMF("rmf", "rmf"),
    RMFSignUp("rmfSignUp", "rmf"),
    RMFCashier("rmfCashier", "rmf"),
    Deposit(WebComponentsConstants.DEPOSIT, WebComponentsConstants.DEPOSIT),
    DepositLimits("depositLimits", WebComponentsConstants.DEPOSIT),
    ChangeAddress("changeAddress", "changeAddress"),
    NativeRSAToken("nativeRSAToken", "nativeRSAToken");
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String category;
    @NotNull
    private final String value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e0 a(String str) {
            if (str != null) {
                return e0.valueOf(str);
            }
            return null;
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }

    private e0(String str, String str2) {
        this.value = str;
        this.category = str2;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
