package n7;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec$Builder;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.text.TextUtils;
import android.util.Base64;
import com.liveperson.infra.i;
import com.liveperson.infra.t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.util.ArrayList;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.jetbrains.annotations.NotNull;
import s9.m;
import s9.w0;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0002$(B\u0007¢\u0006\u0004\b7\u00108J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0012\u0010\u0017\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0018\u001a\u00020\fH\u0002J\u0012\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0016J\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0016J\u0014\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\"\u001a\u00020\u0013H\u0016R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010/R\u0016\u00103\u001a\u0002018\u0002@\u0002X.¢\u0006\u0006\n\u0004\b!\u00102R\u0016\u00106\u001a\u0002048\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000f\u00105¨\u00069"}, d2 = {"Ln7/f;", "", "Ljavax/crypto/spec/IvParameterSpec;", "r", "", "base64ivSpec", "Ljavax/crypto/spec/GCMParameterSpec;", "u", "q", "j", "", "opMode", "Ln7/c;", "o", "encryptedKey", "f", "cipherWrapper", "g", "decryptedKey", "", "i", "k", "key", "t", "m", "Ljava/security/spec/AlgorithmParameterSpec;", "apSpec", "l", "p", "s", "plainText", "h", "cipherText", "e", "d", "Ljava/security/KeyStore;", "a", "Ljava/security/KeyStore;", "androidKeyStore", "Ljavax/crypto/SecretKey;", "b", "Ljavax/crypto/SecretKey;", "dbEncryptionKey", "c", "Ljavax/crypto/spec/IvParameterSpec;", "legacyIvSpec", "", "Z", "onlyKeystore", "Ln7/d;", "Ln7/d;", "cipherWrapperFactory", "Ln7/a;", "Ln7/a;", "androidInterface", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public class f {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final b f17122g = new b((DefaultConstructorMarker) null);

    /* renamed from: h  reason: collision with root package name */
    private static int f17123h;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public KeyStore f17124a;

    /* renamed from: b  reason: collision with root package name */
    private SecretKey f17125b;

    /* renamed from: c  reason: collision with root package name */
    private IvParameterSpec f17126c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f17127d;

    /* renamed from: e  reason: collision with root package name */
    private d f17128e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public a f17129f;

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0002H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0002H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00118B@\u0002X\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001f"}, d2 = {"Ln7/f$a;", "Ln7/a;", "", "d", "", "a", "alias", "", "f", "Ljava/util/Calendar;", "start", "end", "Ljava/security/KeyPairGenerator;", "b", "Ljava/security/KeyStore$PrivateKeyEntry;", "g", "e", "Ljavax/crypto/SecretKey;", "c", "h", "Ljava/security/PublicKey;", "getPublicKey", "clear", "Ljavax/crypto/SecretKey;", "j", "()Ljavax/crypto/SecretKey;", "secretKey", "i", "keyStoreSecretKey", "<init>", "(Ln7/f;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public class a implements a {

        /* renamed from: a  reason: collision with root package name */
        private SecretKey f17130a;

        public a() {
        }

        private final SecretKey j() {
            SecretKey secretKey = this.f17130a;
            if (secretKey != null) {
                return secretKey;
            }
            return i();
        }

        @NotNull
        public String a() {
            try {
                KeyGenerator instance = KeyGenerator.getInstance("AES");
                instance.init(256);
                return Base64.encodeToString(instance.generateKey().getEncoded(), 0);
            } catch (NoSuchAlgorithmException e10) {
                c.f17176a.e("DBEncryptionService", r7.a.ERR_00000037, "Exception while generating AES Encryption Key", e10);
                byte[] bArr = new byte[32];
                new SecureRandom().nextBytes(bArr);
                return Base64.encodeToString(bArr, 0);
            }
        }

        @NotNull
        public KeyPairGenerator b(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
            KeyPairGenerator instance = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            if (Build.VERSION.SDK_INT >= 23) {
                instance.initialize(new KeyGenParameterSpec$Builder("androidInfraDbEncKey", 3).setCertificateSubject(new X500Principal("CN=DBKeyEncryptor, O=Liveperson")).setCertificateSerialNumber(BigInteger.ONE).setKeyValidityStart(calendar.getTime()).setKeyValidityEnd(calendar2.getTime()).build());
            } else {
                instance.initialize(new KeyPairGeneratorSpec.Builder(i.instance.getApplicationContext()).setAlias("androidInfraDbEncKey").setSubject(new X500Principal("CN=DBKeyEncryptor, O=Liveperson")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build());
            }
            return instance;
        }

        public SecretKey c() {
            return j();
        }

        public void clear() {
            try {
                KeyStore b10 = f.this.f17124a;
                if (b10 == null) {
                    b10 = null;
                }
                b10.deleteEntry("androidInfraDbEncKey");
                c.f17176a.a("DBEncryptionService", "clear succeed");
            } catch (Exception e10) {
                c.f17176a.b("DBEncryptionService", "exception deleting key store entry: ", e10);
            }
        }

        @TargetApi(23)
        public void d() {
            try {
                a a10 = f.this.f17129f;
                a aVar = null;
                if (a10 == null) {
                    a10 = null;
                }
                if (!a10.f("androidInfraDbEncKey")) {
                    try {
                        KeyGenerator instance = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                        instance.init(new KeyGenParameterSpec$Builder("androidInfraDbEncKey", 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
                        instance.generateKey();
                        a a11 = f.this.f17129f;
                        if (a11 != null) {
                            aVar = a11;
                        }
                        aVar.h();
                    } catch (Exception e10) {
                        c.f17176a.e("DBEncryptionService", r7.a.ERR_0000014B, "Fatal exception while generating new AES key: ", e10);
                    }
                }
            } catch (KeyStoreException e11) {
                c.f17176a.e("DBEncryptionService", r7.a.ERR_0000014A, "Fatal exception while accessing keystore: ", e11);
            }
        }

        public void e() {
            try {
                f.this.f17124a = KeyStore.getInstance("AndroidKeyStore");
                KeyStore b10 = f.this.f17124a;
                if (b10 == null) {
                    b10 = null;
                }
                b10.load((InputStream) null, (char[]) null);
            } catch (Exception e10) {
                c.f17176a.e("DBEncryptionService", r7.a.ERR_00000034, "Failed to load Keystore.", e10);
            }
        }

        public boolean f(@NotNull String str) {
            KeyStore b10 = f.this.f17124a;
            if (b10 == null) {
                b10 = null;
            }
            return b10.containsAlias(str);
        }

        @NotNull
        public KeyStore.PrivateKeyEntry g() throws IOException {
            KeyStore b10 = f.this.f17124a;
            if (b10 == null) {
                b10 = null;
            }
            KeyStore.Entry entry = b10.getEntry("androidInfraDbEncKey", (KeyStore.ProtectionParameter) null);
            if (entry != null) {
                return (KeyStore.PrivateKeyEntry) entry;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
        }

        @NotNull
        public PublicKey getPublicKey() {
            return g().getCertificate().getPublicKey();
        }

        public void h() {
            this.f17130a = i();
        }

        @NotNull
        public final SecretKey i() {
            KeyStore b10 = f.this.f17124a;
            if (b10 == null) {
                b10 = null;
            }
            KeyStore.Entry entry = b10.getEntry("androidInfraDbEncKey", (KeyStore.ProtectionParameter) null);
            if (entry != null) {
                return ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.KeyStore.SecretKeyEntry");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028FX\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\nR\u0014\u0010\u0016\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\nR\u0014\u0010\u0018\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\nR\u0014\u0010\u0019\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\nR\u0014\u0010\u001a\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\nR\u0014\u0010\u001b\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\nR\u0014\u0010\u001c\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u001c\u0010\nR\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\r¨\u0006\u001f"}, d2 = {"Ln7/f$b;", "", "Ls9/m;", "a", "()Ls9/m;", "getAppEncryptionVersion$annotations", "()V", "appEncryptionVersion", "", "ANDROID_INFRA_DB_ENC_KEY", "Ljava/lang/String;", "", "ANDROID_INFRA_DB_ENC_KEY_SIZE", "I", "ANDROID_KEYSTORE", "DB_ENCRYPTION_KEY", "DB_ENCRYPTION_USES_KEYSTORE", "DB_ENC_CN", "INITIALIZATION_VECTOR", "IV_SEPARATOR", "MDNAME", "MGFNAME", "MGFSPEC_MDNAME", "TAG", "TRANSFORMATION_AES_GCM_NoPadding", "TRANSFORMATION_AES_PKCS5Padding", "TRANSFORMATION_AES_PKCS7Padding", "TRANSFORMATION_RSA_18_PLUS", "TRANSFORMATION_RSA_23_PLUS", "encryptAttempts", "<init>", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final m a() {
            try {
                return m.fromInt(m7.b.g(t.encryptionVersion));
            } catch (Resources.NotFoundException e10) {
                c.f17176a.e("DBEncryptionService", r7.a.ERR_0000003C, "Exception while getting app encryption version.", e10);
                return m.VERSION_1;
            }
        }
    }

    public f() {
        p();
    }

    private final String f(String str) {
        try {
            return g(str, o(2));
        } catch (IOException e10) {
            c cVar = c.f17176a;
            cVar.e("DBEncryptionService", r7.a.ERR_00000035, "IOException while decrypting key. Android SDK Version: " + Build.VERSION.SDK_INT, e10);
            try {
                cVar.p("DBEncryptionService", "fallback: use old RSA algorithm - RSA/ECB/PKCS1Padding, to decrypt key in sharedPref");
                a aVar = this.f17129f;
                if (aVar == null) {
                    aVar = null;
                }
                KeyStore.PrivateKeyEntry g10 = aVar.g();
                d dVar = this.f17128e;
                if (dVar == null) {
                    dVar = null;
                }
                String g11 = g(str, dVar.a("RSA/ECB/PKCS1Padding", 2, g10.getPrivateKey()));
                if (s9.c.g() >= 23 && w7.b.e().c("dbEncryptionKey", "appLevelPreferences")) {
                    cVar.a("DBEncryptionService", "set flag to reset DBEncryptionService");
                    w7.b.e().k("RESET_DB_ENCRYPTION_SERVICE_KEY", "appLevelPreferences", true);
                }
                cVar.a("DBEncryptionService", "Got decrypted key by using old RSA algorithm");
                return g11;
            } catch (Exception e11) {
                c.f17176a.e("DBEncryptionService", r7.a.ERR_00000035, "Exception while decrypting key - fallback", e11);
                return null;
            }
        } catch (Exception e12) {
            c.f17176a.e("DBEncryptionService", r7.a.ERR_00000035, "Exception while decrypting key.", e12);
            return null;
        }
    }

    private final String g(String str, c cVar) {
        CipherInputStream a10 = cVar.a(str);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int read = a10.read();
            if (read == -1) {
                break;
            }
            arrayList.add(Byte.valueOf((byte) read));
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i10 = 0; i10 < size; i10++) {
            bArr[i10] = ((Number) arrayList.get(i10)).byteValue();
        }
        return new String(bArr, 0, size, StandardCharsets.UTF_8);
    }

    private final void i(String str) {
        k();
        boolean z10 = false;
        try {
            c o10 = o(1);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CipherOutputStream b10 = o10.b(byteArrayOutputStream);
            b10.write(str.getBytes(StandardCharsets.UTF_8));
            b10.close();
            str = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            z10 = true;
        } catch (Exception e10) {
            c.f17176a.e("DBEncryptionService", r7.a.ERR_00000036, "Exception while encrypting/saving key.", e10);
        }
        w7.b.e().n("dbEncryptionKey", "appLevelPreferences", str);
        w7.b.e().k("dbEncryptionUsesKeyStore", "appLevelPreferences", z10);
    }

    private final String j() {
        a aVar = this.f17129f;
        if (aVar == null) {
            aVar = null;
        }
        String a10 = aVar.a();
        i(a10);
        return a10;
    }

    private final void k() {
        try {
            a aVar = this.f17129f;
            a aVar2 = null;
            if (aVar == null) {
                aVar = null;
            }
            if (!aVar.f("androidInfraDbEncKey")) {
                Calendar instance = Calendar.getInstance();
                Calendar instance2 = Calendar.getInstance();
                instance2.add(1, 120);
                a aVar3 = this.f17129f;
                if (aVar3 != null) {
                    aVar2 = aVar3;
                }
                aVar2.b(instance, instance2).generateKeyPair();
            }
        } catch (Exception e10) {
            c.f17176a.e("DBEncryptionService", r7.a.ERR_00000038, "Exception while generating KeyPair.", e10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: n7.d} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v2 */
    /* JADX WARNING: type inference failed for: r4v3, types: [n7.a] */
    /* JADX WARNING: type inference failed for: r4v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final n7.c l(java.security.spec.AlgorithmParameterSpec r7) throws java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.UnrecoverableEntryException, java.security.KeyStoreException, java.security.InvalidAlgorithmParameterException, java.security.InvalidKeyException {
        /*
            r6 = this;
            boolean r0 = r6.f17127d
            java.lang.String r1 = "Required value was null."
            r2 = 2
            java.lang.String r3 = "AES/GCM/NoPadding"
            r4 = 0
            if (r0 == 0) goto L_0x0032
            n7.a r0 = r6.f17129f
            if (r0 != 0) goto L_0x000f
            r0 = r4
        L_0x000f:
            r0.d()
            n7.d r0 = r6.f17128e
            if (r0 != 0) goto L_0x0017
            r0 = r4
        L_0x0017:
            n7.a r5 = r6.f17129f
            if (r5 != 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r4 = r5
        L_0x001d:
            javax.crypto.SecretKey r4 = r4.c()
            if (r7 == 0) goto L_0x0028
            n7.c r7 = r0.b(r3, r2, r4, r7)
            goto L_0x0040
        L_0x0028:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r1.toString()
            r7.<init>(r0)
            throw r7
        L_0x0032:
            n7.d r0 = r6.f17128e
            if (r0 != 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r4 = r0
        L_0x0038:
            javax.crypto.SecretKey r0 = r6.f17125b
            if (r7 == 0) goto L_0x0041
            n7.c r7 = r4.b(r3, r2, r0, r7)
        L_0x0040:
            return r7
        L_0x0041:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r1.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.f.l(java.security.spec.AlgorithmParameterSpec):n7.c");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: n7.d} */
    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v2 */
    /* JADX WARNING: type inference failed for: r3v3, types: [n7.a] */
    /* JADX WARNING: type inference failed for: r3v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final n7.c m() throws java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.UnrecoverableEntryException, java.security.KeyStoreException, java.security.InvalidAlgorithmParameterException, java.security.InvalidKeyException {
        /*
            r5 = this;
            n7.d r0 = r5.f17128e
            if (r0 != 0) goto L_0x000b
            n7.d r0 = new n7.d
            r0.<init>()
            r5.f17128e = r0
        L_0x000b:
            boolean r0 = r5.f17127d
            r1 = 1
            java.lang.String r2 = "AES/GCM/NoPadding"
            r3 = 0
            if (r0 == 0) goto L_0x002f
            n7.a r0 = r5.f17129f
            if (r0 != 0) goto L_0x0018
            r0 = r3
        L_0x0018:
            r0.d()
            n7.d r0 = r5.f17128e
            if (r0 != 0) goto L_0x0020
            r0 = r3
        L_0x0020:
            n7.a r4 = r5.f17129f
            if (r4 != 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r3 = r4
        L_0x0026:
            javax.crypto.SecretKey r3 = r3.c()
            n7.c r0 = r0.a(r2, r1, r3)
            goto L_0x003d
        L_0x002f:
            n7.d r0 = r5.f17128e
            if (r0 != 0) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r3 = r0
        L_0x0035:
            javax.crypto.SecretKey r0 = r5.f17125b
            javax.crypto.spec.IvParameterSpec r4 = r5.f17126c
            n7.c r0 = r3.b(r2, r1, r0, r4)
        L_0x003d:
            if (r0 == 0) goto L_0x0040
            return r0
        L_0x0040:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Required value was null."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.f.m():n7.c");
    }

    @NotNull
    public static final m n() {
        return f17122g.a();
    }

    private final c o(int i10) {
        Key key;
        d dVar = null;
        if (i10 == 1) {
            a aVar = this.f17129f;
            if (aVar == null) {
                aVar = null;
            }
            key = aVar.getPublicKey();
        } else {
            key = null;
        }
        if (i10 == 2) {
            a aVar2 = this.f17129f;
            if (aVar2 == null) {
                aVar2 = null;
            }
            key = aVar2.g().getPrivateKey();
        }
        if (s9.c.g() >= 23) {
            OAEPParameterSpec oAEPParameterSpec = new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA1), PSource.PSpecified.DEFAULT);
            d dVar2 = this.f17128e;
            if (dVar2 != null) {
                dVar = dVar2;
            }
            if (key != null) {
                return dVar.b("RSA/ECB/OAEPWithSHA-256AndMGF1Padding", i10, key, oAEPParameterSpec);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        d dVar3 = this.f17128e;
        if (dVar3 != null) {
            dVar = dVar3;
        }
        if (key != null) {
            return dVar.a("RSA/ECB/PKCS1Padding", i10, key);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final String q() {
        KeyStore.PrivateKeyEntry privateKeyEntry = null;
        String i10 = w7.b.e().i("dbEncryptionKey", "appLevelPreferences", (String) null);
        try {
            a aVar = this.f17129f;
            if (aVar == null) {
                aVar = null;
            }
            privateKeyEntry = aVar.g();
        } catch (Exception unused) {
        }
        if (i10 == null || privateKeyEntry == null) {
            return j();
        }
        if (w7.b.e().d("dbEncryptionUsesKeyStore", "appLevelPreferences", false)) {
            return f(i10);
        }
        i(i10);
        return i10;
    }

    private final IvParameterSpec r() {
        String i10 = w7.b.e().i("initializationVector", "appLevelPreferences", (String) null);
        if (i10 == null) {
            return null;
        }
        c.f17176a.p("DBEncryptionService", "Found a legacy Initialization Vector; loading it. Please log out and back in to clear old data.");
        return new IvParameterSpec(Base64.decode(i10, 0));
    }

    private final void t(String str) {
        boolean z10;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            c.f17176a.a("DBEncryptionService", "setDbEncryptionKey - key is NullOrEmpty");
            return;
        }
        byte[] decode = Base64.decode(str, 0);
        decode[0] = (byte) (decode[0] + 1);
        this.f17125b = new SecretKeySpec(decode, "AES");
    }

    private final GCMParameterSpec u(String str) {
        return new GCMParameterSpec(128, Base64.decode(str, 0));
    }

    public void d() {
        c.f17176a.a("DBEncryptionService", "clear()");
        a aVar = this.f17129f;
        if (aVar == null) {
            aVar = null;
        }
        aVar.clear();
    }

    public String e(String str) {
        String str2;
        c cVar = c.f17176a;
        cVar.a("DBEncryptionService", "decrypt() " + str);
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArr = (String[]) new Regex("::").i(str, 0).toArray(new String[0]);
        if (strArr.length > 1) {
            GCMParameterSpec u10 = u(strArr[0]);
            String str3 = strArr[1];
            try {
                String str4 = new String(l(u10).c(Base64.decode(str3, 0)), StandardCharsets.UTF_8);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Successfully Decrypted ");
                if (strArr.length > 1) {
                    str2 = cVar.m("block " + strArr[0] + "\nres = " + str4);
                } else {
                    str2 = "Legacy block";
                }
                sb2.append(str2);
                cVar.n("DBEncryptionService", sb2.toString());
                return str4;
            } catch (InvalidAlgorithmParameterException unused) {
                c cVar2 = c.f17176a;
                u7.b bVar = u7.b.DECRYPTION;
                cVar2.r("DBEncryptionService", bVar, "InvalidAlgorithmParameterException " + str);
                return null;
            } catch (BadPaddingException e10) {
                c cVar3 = c.f17176a;
                u7.b bVar2 = u7.b.DECRYPTION;
                cVar3.s("DBEncryptionService", bVar2, "Caught a bad padding exception!", e10);
                cVar3.c("DBEncryptionService", bVar2, "Using fallback after BadPaddingException");
                try {
                    byte[] c10 = l(u10).c(w0.a(str3));
                    cVar3.c("DBEncryptionService", bVar2, "BadPaddingException fallback worked!");
                    return new String(c10, StandardCharsets.UTF_8);
                } catch (Exception e11) {
                    c.f17176a.g("DBEncryptionService", u7.b.DECRYPTION, r7.a.ERR_0000003A, "BadPaddingException fallback failed.", e11);
                    return str;
                }
            } catch (Exception e12) {
                c.f17176a.g("DBEncryptionService", u7.b.DECRYPTION, r7.a.ERR_0000003B, "Caught an unexpected exception.", e12);
                return str;
            }
        } else {
            cVar.p("DBEncryptionService", "decrypt failure. No gcmParameterSpec.");
            return str;
        }
    }

    public String h(String str) {
        c cVar = c.f17176a;
        cVar.a("DBEncryptionService", "encrypt()");
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            c m10 = m();
            byte[] c10 = m10.c(str.getBytes(StandardCharsets.UTF_8));
            byte[] f10 = m10.f();
            String encodeToString = Base64.encodeToString(c10, 0);
            String encodeToString2 = Base64.encodeToString(f10, 0);
            cVar.n("DBEncryptionService", "Successfully Encrypted block " + cVar.m(encodeToString2));
            f17123h = 0;
            return encodeToString2 + "::" + encodeToString;
        } catch (InvalidKeyException e10) {
            c cVar2 = c.f17176a;
            cVar2.p("DBEncryptionService", "InvalidKeyException " + e10);
            if (Build.VERSION.SDK_INT >= 23 && (e10.getCause() instanceof KeyPermanentlyInvalidatedException)) {
                cVar2.e("DBEncryptionService", r7.a.ERR_00000039, "KeyPermanentlyInvalidatedException while Encrypting text.", e10);
                KeyStore keyStore = this.f17124a;
                if (keyStore == null) {
                    keyStore = null;
                }
                keyStore.deleteEntry("androidInfraDbEncKey");
                int i10 = f17123h;
                if (i10 == 0) {
                    f17123h = i10 + 1;
                    h(str);
                }
            }
            return str;
        } catch (Exception e11) {
            c.f17176a.e("DBEncryptionService", r7.a.ERR_00000039, "Exception while Encrypting text.", e11);
            return str;
        }
    }

    public void p() {
        boolean z10;
        String str;
        if (this.f17129f == null) {
            this.f17129f = new a();
        }
        if (Build.VERSION.SDK_INT < 23 || w7.b.e().c("dbEncryptionKey", "appLevelPreferences")) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f17127d = z10;
        c cVar = c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Using ");
        if (this.f17127d) {
            str = "Keystore";
        } else {
            str = "Legacy";
        }
        sb2.append(str);
        sb2.append(" encryption system.");
        cVar.i("DBEncryptionService", sb2.toString());
        a aVar = this.f17129f;
        if (aVar == null) {
            aVar = null;
        }
        aVar.e();
        this.f17126c = r();
        if (this.f17128e == null) {
            this.f17128e = new d();
        }
        if (this.f17127d) {
            this.f17125b = null;
        } else {
            t(q());
        }
    }

    public void s() {
        c.f17176a.a("DBEncryptionService", "resetDBEncryptionService");
        this.f17127d = true;
        a aVar = null;
        this.f17125b = null;
        this.f17126c = null;
        a aVar2 = this.f17129f;
        if (aVar2 != null) {
            aVar = aVar2;
        }
        aVar.clear();
        w7.b.e().j("dbEncryptionKey", "appLevelPreferences");
        w7.b.e().j("initializationVector", "appLevelPreferences");
    }
}
