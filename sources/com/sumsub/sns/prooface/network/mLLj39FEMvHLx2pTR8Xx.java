package com.sumsub.sns.prooface.network;

import android.util.Base64;
import com.sumsub.log.a;
import com.sumsub.log.c;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\bH\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J \u0010\u0003\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\u0010\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u0018\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sns/prooface/network/mLLj39FEMvHLx2pTR8Xx;", "Lcom/sumsub/sns/prooface/network/iJNefb8LtyDElPoR;", "Ljava/security/KeyPair;", "wrgwWYmEq4lCRZfeconmk", "Ljava/security/Key;", "privateKey", "publicKey", "Ljavax/crypto/SecretKey;", "", "rhufr61DvVVf22Pd4Yxnl5Nae", "", "data", "salt", "buf", "", "off", "length", "Ljava/math/BigInteger;", "serverPublicKeyBase64", "", "Ljava/security/KeyPair;", "keyPair", "Ljavax/crypto/SecretKey;", "secretKey", "<init>", "()V", "JZGsHunypk7G5c2xy2nb0z", "iJNefb8LtyDElPoR", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class mLLj39FEMvHLx2pTR8Xx implements iJNefb8LtyDElPoR {
    @NotNull
    public static final iJNefb8LtyDElPoR JZGsHunypk7G5c2xy2nb0z = new iJNefb8LtyDElPoR((DefaultConstructorMarker) null);
    private SecretKey rhufr61DvVVf22Pd4Yxnl5Nae;
    @NotNull
    private final KeyPair wrgwWYmEq4lCRZfeconmk = wrgwWYmEq4lCRZfeconmk();

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/prooface/network/mLLj39FEMvHLx2pTR8Xx$iJNefb8LtyDElPoR;", "", "", "CIPHER_TRANSFORMATION", "Ljava/lang/String;", "EC_NAME", "SECRET_ALG", "", "VERSION", "B", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
    public static final class iJNefb8LtyDElPoR {
        private iJNefb8LtyDElPoR() {
        }

        public /* synthetic */ iJNefb8LtyDElPoR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final Key rhufr61DvVVf22Pd4Yxnl5Nae(String str) {
        byte[] decode = Base64.decode(str, 2);
        return KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(new ECPoint(wrgwWYmEq4lCRZfeconmk(decode, 1, 32), wrgwWYmEq4lCRZfeconmk(decode, 33, 32)), QoFVcIjl0Mw4HXgC.wrgwWYmEq4lCRZfeconmk.rhufr61DvVVf22Pd4Yxnl5Nae()));
    }

    public void wrgwWYmEq4lCRZfeconmk(@NotNull String str) {
        this.rhufr61DvVVf22Pd4Yxnl5Nae = wrgwWYmEq4lCRZfeconmk((Key) this.wrgwWYmEq4lCRZfeconmk.getPrivate(), rhufr61DvVVf22Pd4Yxnl5Nae(str));
    }

    private final KeyPair wrgwWYmEq4lCRZfeconmk() {
        KeyPairGenerator instance = KeyPairGenerator.getInstance("EC");
        instance.initialize(QoFVcIjl0Mw4HXgC.wrgwWYmEq4lCRZfeconmk.rhufr61DvVVf22Pd4Yxnl5Nae());
        return instance.generateKeyPair();
    }

    private final SecretKey wrgwWYmEq4lCRZfeconmk(Key key, Key key2) {
        KeyAgreement instance = KeyAgreement.getInstance("ECDH");
        instance.init(key);
        instance.doPhase(key2, true);
        SecretKey generateSecret = instance.generateSecret("AES");
        a aVar = a.f32454a;
        String a10 = c.a(this);
        wg.a.a(aVar, a10, "Crypto: secret=" + Base64.encodeToString(generateSecret.getEncoded(), 2), (Throwable) null, 4, (Object) null);
        return generateSecret;
    }

    private final byte[] rhufr61DvVVf22Pd4Yxnl5Nae(byte[] bArr, byte[] bArr2) {
        if (this.rhufr61DvVVf22Pd4Yxnl5Nae != null) {
            Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
            instance.init(1, this.rhufr61DvVVf22Pd4Yxnl5Nae, new IvParameterSpec(bArr2));
            return instance.doFinal(bArr);
        }
        throw new InvalidParameterException("Session key is not set");
    }

    @NotNull
    public byte[] wrgwWYmEq4lCRZfeconmk(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        byte[] rhufr61DvVVf22Pd4Yxnl5Nae2 = rhufr61DvVVf22Pd4Yxnl5Nae(bArr, bArr2);
        byte[] encoded = this.wrgwWYmEq4lCRZfeconmk.getPublic().getEncoded();
        ByteBuffer allocate = ByteBuffer.allocate(encoded.length + 3 + bArr2.length + 4 + rhufr61DvVVf22Pd4Yxnl5Nae2.length);
        allocate.put((byte) 2);
        allocate.putShort((short) encoded.length);
        allocate.put(encoded);
        allocate.put(bArr2);
        allocate.putInt(rhufr61DvVVf22Pd4Yxnl5Nae2.length);
        allocate.put(rhufr61DvVVf22Pd4Yxnl5Nae2);
        return allocate.array();
    }

    private final BigInteger wrgwWYmEq4lCRZfeconmk(byte[] bArr, int i10, int i11) {
        if (!(i10 == 0 && i11 == bArr.length)) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }
}
