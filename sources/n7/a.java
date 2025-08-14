package n7;

import java.io.IOException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PublicKey;
import java.util.Calendar;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u0006\u001a\u00020\u0002H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0002H&J\b\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\nH&J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH&J\b\u0010\u0015\u001a\u00020\u0014H&J\b\u0010\u0016\u001a\u00020\u0002H&¨\u0006\u0017"}, d2 = {"Ln7/a;", "", "", "d", "Ljavax/crypto/SecretKey;", "c", "h", "Ljava/security/PublicKey;", "getPublicKey", "e", "", "a", "alias", "", "f", "Ljava/util/Calendar;", "start", "end", "Ljava/security/KeyPairGenerator;", "b", "Ljava/security/KeyStore$PrivateKeyEntry;", "g", "clear", "infra_release"}, k = 1, mv = {1, 6, 0})
public interface a {
    @NotNull
    String a();

    @NotNull
    KeyPairGenerator b(@NotNull Calendar calendar, @NotNull Calendar calendar2);

    SecretKey c();

    void clear();

    void d();

    void e();

    boolean f(@NotNull String str);

    @NotNull
    KeyStore.PrivateKeyEntry g() throws IOException;

    @NotNull
    PublicKey getPublicKey();

    void h();
}
