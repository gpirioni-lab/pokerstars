package c6;

import androidx.annotation.NonNull;
import n6.j;
import u5.v;

public class b implements v<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f8550a;

    public b(byte[] bArr) {
        this.f8550a = (byte[]) j.d(bArr);
    }

    public void a() {
    }

    @NonNull
    public Class<byte[]> b() {
        return byte[].class;
    }

    @NonNull
    /* renamed from: c */
    public byte[] get() {
        return this.f8550a;
    }

    public int getSize() {
        return this.f8550a.length;
    }
}
