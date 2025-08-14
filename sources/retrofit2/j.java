package retrofit2;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Objects;

public class j extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final int f45960a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45961b;

    /* renamed from: c  reason: collision with root package name */
    private final transient u<?> f45962c;

    public j(u<?> uVar) {
        super(a(uVar));
        this.f45960a = uVar.b();
        this.f45961b = uVar.g();
        this.f45962c = uVar;
    }

    private static String a(u<?> uVar) {
        Objects.requireNonNull(uVar, "response == null");
        return "HTTP " + uVar.b() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + uVar.g();
    }
}
