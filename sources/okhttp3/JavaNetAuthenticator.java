package okhttp3;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public final class JavaNetAuthenticator implements Authenticator {
    public Request authenticate(Route route, @NotNull Response response) throws IOException {
        return Authenticator.JAVA_NET_AUTHENTICATOR.authenticate(route, response);
    }
}
