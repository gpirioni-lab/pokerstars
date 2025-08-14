package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.util.b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class e implements k, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final String f9165a;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f9166b;

    /* renamed from: c  reason: collision with root package name */
    protected byte[] f9167c;

    /* renamed from: d  reason: collision with root package name */
    protected char[] f9168d;

    /* renamed from: e  reason: collision with root package name */
    protected transient String f9169e;

    public e(String str) {
        if (str != null) {
            this.f9165a = str;
            return;
        }
        throw new IllegalStateException("Null String illegal for SerializedString");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f9169e = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.f9165a);
    }

    public final char[] a() {
        char[] cArr = this.f9168d;
        if (cArr != null) {
            return cArr;
        }
        char[] d10 = b.d(this.f9165a);
        this.f9168d = d10;
        return d10;
    }

    public final byte[] b() {
        byte[] bArr = this.f9166b;
        if (bArr != null) {
            return bArr;
        }
        byte[] e10 = b.e(this.f9165a);
        this.f9166b = e10;
        return e10;
    }

    public int c(byte[] bArr, int i10) {
        byte[] bArr2 = this.f9166b;
        if (bArr2 == null) {
            bArr2 = b.e(this.f9165a);
            this.f9166b = bArr2;
        }
        int length = bArr2.length;
        if (i10 + length > bArr.length) {
            return -1;
        }
        System.arraycopy(bArr2, 0, bArr, i10, length);
        return length;
    }

    public final byte[] d() {
        byte[] bArr = this.f9167c;
        if (bArr != null) {
            return bArr;
        }
        byte[] a10 = b.a(this.f9165a);
        this.f9167c = a10;
        return a10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this.f9165a.equals(((e) obj).f9165a);
    }

    public final String getValue() {
        return this.f9165a;
    }

    public final int hashCode() {
        return this.f9165a.hashCode();
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        return new e(this.f9169e);
    }

    public final String toString() {
        return this.f9165a;
    }
}
