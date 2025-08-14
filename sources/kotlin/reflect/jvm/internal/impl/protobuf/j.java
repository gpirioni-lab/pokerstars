package kotlin.reflect.jvm.internal.impl.protobuf;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f42726a;

    /* renamed from: b  reason: collision with root package name */
    public static final ByteBuffer f42727b;

    public interface a {
        int getNumber();
    }

    public interface b<T extends a> {
        T findValueByNumber(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f42726a = bArr;
        f42727b = ByteBuffer.wrap(bArr);
    }

    public static boolean a(byte[] bArr) {
        return y.e(bArr);
    }

    public static String b(byte[] bArr) {
        try {
            return new String(bArr, WebComponentsConstants.UTF_8);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }
}
