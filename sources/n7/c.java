package n7;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0015\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b1\u00102B-\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0015\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001c\u0012\b\u00103\u001a\u0004\u0018\u00010#¢\u0006\u0004\b1\u00104J\b\u0010\u0002\u001a\u00020\u0000H\u0016J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00100\u001a\u00020+8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0002\u0010,\u001a\u0004\b$\u0010-\"\u0004\b.\u0010/¨\u00065"}, d2 = {"Ln7/c;", "", "e", "", "data", "c", "f", "", "encryptedKey", "Ljavax/crypto/CipherInputStream;", "a", "Ljava/io/ByteArrayOutputStream;", "byteArrayOutputStream", "Ljavax/crypto/CipherOutputStream;", "b", "Ljava/lang/String;", "getTransformation", "()Ljava/lang/String;", "setTransformation", "(Ljava/lang/String;)V", "transformation", "", "I", "getOpmode", "()I", "setOpmode", "(I)V", "opmode", "Ljava/security/Key;", "Ljava/security/Key;", "getKey", "()Ljava/security/Key;", "setKey", "(Ljava/security/Key;)V", "key", "Ljava/security/spec/AlgorithmParameterSpec;", "d", "Ljava/security/spec/AlgorithmParameterSpec;", "getMParams", "()Ljava/security/spec/AlgorithmParameterSpec;", "setMParams", "(Ljava/security/spec/AlgorithmParameterSpec;)V", "mParams", "Ljavax/crypto/Cipher;", "Ljavax/crypto/Cipher;", "()Ljavax/crypto/Cipher;", "g", "(Ljavax/crypto/Cipher;)V", "cipher", "<init>", "(Ljava/lang/String;ILjava/security/Key;)V", "params", "(Ljava/lang/String;ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f17117a;

    /* renamed from: b  reason: collision with root package name */
    private int f17118b;

    /* renamed from: c  reason: collision with root package name */
    private Key f17119c;

    /* renamed from: d  reason: collision with root package name */
    private AlgorithmParameterSpec f17120d;

    /* renamed from: e  reason: collision with root package name */
    public Cipher f17121e;

    public c(@NotNull String str, int i10, Key key) {
        this.f17117a = str;
        this.f17118b = i10;
        this.f17119c = key;
    }

    @NotNull
    public CipherInputStream a(@NotNull String str) {
        return new CipherInputStream(new ByteArrayInputStream(Base64.decode(str, 0)), d());
    }

    @NotNull
    public CipherOutputStream b(@NotNull ByteArrayOutputStream byteArrayOutputStream) {
        return new CipherOutputStream(byteArrayOutputStream, d());
    }

    @NotNull
    public byte[] c(byte[] bArr) throws BadPaddingException {
        return d().doFinal(bArr);
    }

    @NotNull
    public final Cipher d() {
        Cipher cipher = this.f17121e;
        if (cipher != null) {
            return cipher;
        }
        return null;
    }

    @NotNull
    public c e() {
        if (this.f17121e == null) {
            g(Cipher.getInstance(this.f17117a));
        }
        if (this.f17120d != null) {
            d().init(this.f17118b, this.f17119c, this.f17120d);
        } else {
            d().init(this.f17118b, this.f17119c);
        }
        return this;
    }

    @NotNull
    public byte[] f() {
        return d().getIV();
    }

    public final void g(@NotNull Cipher cipher) {
        this.f17121e = cipher;
    }

    public c(@NotNull String str, int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec) {
        this(str, i10, key);
        this.f17120d = algorithmParameterSpec;
    }
}
