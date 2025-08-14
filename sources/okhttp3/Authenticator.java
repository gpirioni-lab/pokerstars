package okhttp3;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.authenticator.JavaNetAuthenticator;
import org.jetbrains.annotations.NotNull;

public interface Authenticator {
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    @NotNull
    public static final Authenticator JAVA_NET_AUTHENTICATOR = new JavaNetAuthenticator((Dns) null, 1, (DefaultConstructorMarker) null);
    @NotNull
    public static final Authenticator NONE = new Companion.AuthenticatorNone();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private static final class AuthenticatorNone implements Authenticator {
            public Request authenticate(Route route, @NotNull Response response) {
                return null;
            }
        }

        private Companion() {
        }
    }

    Request authenticate(Route route, @NotNull Response response) throws IOException;
}
