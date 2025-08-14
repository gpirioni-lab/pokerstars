package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public interface b {
    boolean a() throws IOException;

    byte nextByte() throws IOException;

    public static class a implements b {

        /* renamed from: a  reason: collision with root package name */
        protected final InputStream f9114a;

        /* renamed from: b  reason: collision with root package name */
        protected final byte[] f9115b;

        /* renamed from: c  reason: collision with root package name */
        protected final int f9116c;

        /* renamed from: d  reason: collision with root package name */
        protected int f9117d;

        /* renamed from: e  reason: collision with root package name */
        protected int f9118e;

        public a(InputStream inputStream, byte[] bArr) {
            this.f9114a = inputStream;
            this.f9115b = bArr;
            this.f9116c = 0;
            this.f9118e = 0;
            this.f9117d = 0;
        }

        public boolean a() throws IOException {
            int read;
            int i10 = this.f9118e;
            if (i10 < this.f9117d) {
                return true;
            }
            InputStream inputStream = this.f9114a;
            if (inputStream == null) {
                return false;
            }
            byte[] bArr = this.f9115b;
            int length = bArr.length - i10;
            if (length < 1 || (read = inputStream.read(bArr, i10, length)) <= 0) {
                return false;
            }
            this.f9117d += read;
            return true;
        }

        public a b(JsonFactory jsonFactory, p6.a aVar) {
            InputStream inputStream = this.f9114a;
            byte[] bArr = this.f9115b;
            int i10 = this.f9116c;
            return new a(inputStream, bArr, i10, this.f9117d - i10, jsonFactory, aVar);
        }

        public void c() {
            this.f9118e = this.f9116c;
        }

        public byte nextByte() throws IOException {
            if (this.f9118e < this.f9117d || a()) {
                byte[] bArr = this.f9115b;
                int i10 = this.f9118e;
                this.f9118e = i10 + 1;
                return bArr[i10];
            }
            throw new EOFException("Failed auto-detect: could not read more than " + this.f9118e + " bytes (max buffer size: " + this.f9115b.length + ")");
        }

        public a(byte[] bArr, int i10, int i11) {
            this.f9114a = null;
            this.f9115b = bArr;
            this.f9118e = i10;
            this.f9116c = i10;
            this.f9117d = i10 + i11;
        }
    }
}
