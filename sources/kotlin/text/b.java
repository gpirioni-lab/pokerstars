package kotlin.text;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.nio.charset.Charset;
import org.bouncycastle.i18n.LocalizedMessage;
import org.jetbrains.annotations.NotNull;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f43365a = new b();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f43366b = Charset.forName(WebComponentsConstants.UTF_8);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f43367c = Charset.forName("UTF-16");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f43368d = Charset.forName("UTF-16BE");
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f43369e = Charset.forName("UTF-16LE");
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f43370f = Charset.forName("US-ASCII");
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final Charset f43371g = Charset.forName(LocalizedMessage.DEFAULT_ENCODING);

    /* renamed from: h  reason: collision with root package name */
    private static volatile Charset f43372h;

    /* renamed from: i  reason: collision with root package name */
    private static volatile Charset f43373i;

    private b() {
    }

    @NotNull
    public final Charset a() {
        Charset charset = f43373i;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        f43373i = forName;
        return forName;
    }

    @NotNull
    public final Charset b() {
        Charset charset = f43372h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        f43372h = forName;
        return forName;
    }
}
