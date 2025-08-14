package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.util.UUID;

public class UUIDSerializer extends q<UUID> {

    /* renamed from: c  reason: collision with root package name */
    static final char[] f10444c = "0123456789abcdef".toCharArray();

    public UUIDSerializer() {
        super(UUID.class);
    }

    private static void _appendInt(int i10, char[] cArr, int i11) {
        _appendShort(i10 >> 16, cArr, i11);
        _appendShort(i10, cArr, i11 + 4);
    }

    private static void _appendShort(int i10, char[] cArr, int i11) {
        char[] cArr2 = f10444c;
        cArr[i11] = cArr2[(i10 >> 12) & 15];
        int i12 = i11 + 1;
        cArr[i12] = cArr2[(i10 >> 8) & 15];
        int i13 = i12 + 1;
        cArr[i13] = cArr2[(i10 >> 4) & 15];
        cArr[i13 + 1] = cArr2[i10 & 15];
    }

    private static final byte[] _asBytes(UUID uuid) {
        byte[] bArr = new byte[16];
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        _appendInt((int) (mostSignificantBits >> 32), bArr, 0);
        _appendInt((int) mostSignificantBits, bArr, 4);
        _appendInt((int) (leastSignificantBits >> 32), bArr, 8);
        _appendInt((int) leastSignificantBits, bArr, 12);
        return bArr;
    }

    /* renamed from: u */
    public boolean d(SerializerProvider serializerProvider, UUID uuid) {
        if (uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public void f(UUID uuid, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (!jsonGenerator.b() || (jsonGenerator instanceof TokenBuffer)) {
            char[] cArr = new char[36];
            long mostSignificantBits = uuid.getMostSignificantBits();
            _appendInt((int) (mostSignificantBits >> 32), cArr, 0);
            cArr[8] = '-';
            int i10 = (int) mostSignificantBits;
            _appendShort(i10 >>> 16, cArr, 9);
            cArr[13] = '-';
            _appendShort(i10, cArr, 14);
            cArr[18] = '-';
            long leastSignificantBits = uuid.getLeastSignificantBits();
            _appendShort((int) (leastSignificantBits >>> 48), cArr, 19);
            cArr[23] = '-';
            _appendShort((int) (leastSignificantBits >>> 32), cArr, 24);
            _appendInt((int) leastSignificantBits, cArr, 28);
            jsonGenerator.C1(cArr, 0, 36);
            return;
        }
        jsonGenerator.J0(_asBytes(uuid));
    }

    private static final void _appendInt(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >> 24);
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >> 16);
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i10 >> 8);
        bArr[i13 + 1] = (byte) i10;
    }
}
