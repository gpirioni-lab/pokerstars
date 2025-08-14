package r5;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.nio.charset.Charset;
import java.security.MessageDigest;

public interface f {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f14270a = Charset.forName(WebComponentsConstants.UTF_8);

    void b(@NonNull MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
