package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata;
import com.plaid.internal.xd;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.b;
import org.bouncycastle.asn1.pkcs.RSAPublicKey;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;

public final class t5 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final h f23299a;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23300a;

        static {
            int[] iArr = new int[l2.values().length];
            iArr[l2.SDK_ENCRYPTION_SCHEME_RSA_PKCS1.ordinal()] = 1;
            iArr[l2.SDK_ENCRYPTION_SCHEME_RSA_SHA256_MGF1.ordinal()] = 2;
            iArr[l2.SDK_ENCRYPTION_SCHEME_UNKNOWN.ordinal()] = 3;
            f23300a = iArr;
        }
    }

    public t5(@NotNull h hVar) {
        this.f23299a = hVar;
    }

    public final String a(@NotNull String str, Common$SDKEncryptionMetadata common$SDKEncryptionMetadata) {
        Cipher cipher;
        if (common$SDKEncryptionMetadata != null) {
            String publicEncryptionPemKey = common$SDKEncryptionMetadata.getPublicEncryptionPemKey();
            if (!(publicEncryptionPemKey == null || publicEncryptionPemKey.length() == 0)) {
                try {
                    int i10 = a.f23300a[common$SDKEncryptionMetadata.getScheme().ordinal()];
                    if (i10 == 1) {
                        cipher = Cipher.getInstance("RSA/ECB/PKCS1PADDING");
                    } else if (i10 != 2) {
                        cipher = null;
                    } else {
                        cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                    }
                    if (cipher == null) {
                        xd.a.b(xd.f23627a, Intrinsics.i("This SDK doesn't support encryption scheme: ", common$SDKEncryptionMetadata.getScheme()), false, 2);
                        return null;
                    }
                    cipher.init(1, a(common$SDKEncryptionMetadata.getPublicEncryptionPemKey()));
                    return this.f23299a.a(cipher.doFinal(str.getBytes(b.f43366b)), 2);
                } catch (Exception e10) {
                    xd.a.a(xd.f23627a, (Throwable) e10, false, 2);
                }
            }
        }
        return null;
    }

    public final PublicKey a(String str) {
        String L = r.L(r.L(r.L(r.L(str, "\n", "", false, 4, (Object) null), "\r", "", false, 4, (Object) null), "-----BEGIN RSA PUBLIC KEY-----", "", false, 4, (Object) null), "-----END RSA PUBLIC KEY-----", "", false, 4, (Object) null);
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(this.f23299a.a(L, 0)));
        } catch (Exception unused) {
            RSAPublicKey instance = RSAPublicKey.getInstance(Base64.decode(L));
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(instance.getModulus(), instance.getPublicExponent()));
            if (generatePublic != null) {
                return generatePublic;
            }
            throw new RuntimeException("Unable to generate PKCS1 Public Key");
        }
    }
}
