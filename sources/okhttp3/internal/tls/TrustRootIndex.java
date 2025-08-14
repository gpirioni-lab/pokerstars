package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import org.jetbrains.annotations.NotNull;

public interface TrustRootIndex {
    X509Certificate findByIssuerAndSignature(@NotNull X509Certificate x509Certificate);
}
