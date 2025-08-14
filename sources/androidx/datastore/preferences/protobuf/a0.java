package androidx.datastore.preferences.protobuf;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;
import org.bouncycastle.i18n.LocalizedMessage;

public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    static final Charset f4991a = Charset.forName(WebComponentsConstants.UTF_8);

    /* renamed from: b  reason: collision with root package name */
    static final Charset f4992b = Charset.forName(LocalizedMessage.DEFAULT_ENCODING);

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f4993c;

    /* renamed from: d  reason: collision with root package name */
    public static final ByteBuffer f4994d;

    /* renamed from: e  reason: collision with root package name */
    public static final i f4995e;

    public interface a extends i<Boolean> {
    }

    public interface b extends i<Double> {
    }

    public interface c {
        int getNumber();
    }

    public interface d<T extends c> {
        T findValueByNumber(int i10);
    }

    public interface e {
        boolean isInRange(int i10);
    }

    public interface f extends i<Float> {
    }

    public interface g extends i<Integer> {
    }

    public interface h extends i<Long> {
    }

    public interface i<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        i<E> mutableCopyWithCapacity(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f4993c = bArr;
        f4994d = ByteBuffer.wrap(bArr);
        f4995e = i.h(bArr);
    }

    static <T> T a(T t10) {
        t10.getClass();
        return t10;
    }

    static <T> T b(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i10, int i11) {
        int i12 = i(i11, bArr, i10, i11);
        if (i12 == 0) {
            return 1;
        }
        return i12;
    }

    public static int f(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean g(byte[] bArr) {
        return s1.m(bArr);
    }

    static Object h(Object obj, Object obj2) {
        return ((r0) obj).toBuilder().d((r0) obj2).buildPartial();
    }

    static int i(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static String j(byte[] bArr) {
        return new String(bArr, f4991a);
    }
}
