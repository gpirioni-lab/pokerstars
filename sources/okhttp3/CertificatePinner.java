package okhttp3;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t0;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class CertificatePinner {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final CertificatePinner DEFAULT = new Builder().build();
    private final CertificateChainCleaner certificateChainCleaner;
    @NotNull
    private final Set<Pin> pins;

    public static final class Builder {
        @NotNull
        private final List<Pin> pins = new ArrayList();

        @NotNull
        public final Builder add(@NotNull String str, @NotNull String... strArr) {
            for (String pin : strArr) {
                this.pins.add(new Pin(str, pin));
            }
            return this;
        }

        @NotNull
        public final CertificatePinner build() {
            return new CertificatePinner(z.X0(this.pins), (CertificateChainCleaner) null, 2, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String pin(@NotNull Certificate certificate) {
            if (certificate instanceof X509Certificate) {
                return "sha256/" + sha256Hash((X509Certificate) certificate).a();
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        @NotNull
        public final h sha1Hash(@NotNull X509Certificate x509Certificate) {
            return h.a.f(h.f44232d, x509Certificate.getPublicKey().getEncoded(), 0, 0, 3, (Object) null).y();
        }

        @NotNull
        public final h sha256Hash(@NotNull X509Certificate x509Certificate) {
            return h.a.f(h.f44232d, x509Certificate.getPublicKey().getEncoded(), 0, 0, 3, (Object) null).z();
        }
    }

    public static final class Pin {
        @NotNull
        private final h hash;
        @NotNull
        private final String hashAlgorithm;
        @NotNull
        private final String pattern;

        public Pin(@NotNull String str, @NotNull String str2) {
            boolean z10;
            if ((!r.R(str, "*.", false, 2, (Object) null) || s.l0(str, StyleConstants.SpecialSymbols.WILD_CARD, 1, false, 4, (Object) null) != -1) && ((!r.R(str, "**.", false, 2, (Object) null) || s.l0(str, StyleConstants.SpecialSymbols.WILD_CARD, 2, false, 4, (Object) null) != -1) && s.l0(str, StyleConstants.SpecialSymbols.WILD_CARD, 0, false, 6, (Object) null) != -1)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                String canonicalHost = HostnamesKt.toCanonicalHost(str);
                if (canonicalHost != null) {
                    this.pattern = canonicalHost;
                    if (r.R(str2, "sha1/", false, 2, (Object) null)) {
                        this.hashAlgorithm = "sha1";
                        h a10 = h.f44232d.a(str2.substring(5));
                        if (a10 != null) {
                            this.hash = a10;
                            return;
                        }
                        throw new IllegalArgumentException("Invalid pin hash: " + str2);
                    } else if (r.R(str2, "sha256/", false, 2, (Object) null)) {
                        this.hashAlgorithm = "sha256";
                        h a11 = h.f44232d.a(str2.substring(7));
                        if (a11 != null) {
                            this.hash = a11;
                            return;
                        }
                        throw new IllegalArgumentException("Invalid pin hash: " + str2);
                    } else {
                        throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
                    }
                } else {
                    throw new IllegalArgumentException("Invalid pattern: " + str);
                }
            } else {
                throw new IllegalArgumentException(("Unexpected pattern: " + str).toString());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            if (Intrinsics.a(this.pattern, pin.pattern) && Intrinsics.a(this.hashAlgorithm, pin.hashAlgorithm) && Intrinsics.a(this.hash, pin.hash)) {
                return true;
            }
            return false;
        }

        @NotNull
        public final h getHash() {
            return this.hash;
        }

        @NotNull
        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        @NotNull
        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
        }

        public final boolean matchesCertificate(@NotNull X509Certificate x509Certificate) {
            String str = this.hashAlgorithm;
            if (Intrinsics.a(str, "sha256")) {
                return Intrinsics.a(this.hash, CertificatePinner.Companion.sha256Hash(x509Certificate));
            }
            if (Intrinsics.a(str, "sha1")) {
                return Intrinsics.a(this.hash, CertificatePinner.Companion.sha1Hash(x509Certificate));
            }
            return false;
        }

        /* JADX WARNING: Removed duplicated region for block: B:7:0x003a A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean matchesHostname(@org.jetbrains.annotations.NotNull java.lang.String r12) {
            /*
                r11 = this;
                java.lang.String r0 = r11.pattern
                java.lang.String r1 = "**."
                r2 = 0
                r3 = 2
                r4 = 0
                boolean r0 = kotlin.text.r.R(r0, r1, r2, r3, r4)
                r1 = 1
                if (r0 == 0) goto L_0x003c
                java.lang.String r0 = r11.pattern
                int r0 = r0.length()
                int r7 = r0 + -3
                int r0 = r12.length()
                int r0 = r0 - r7
                int r3 = r12.length()
                int r4 = r3 - r7
                java.lang.String r5 = r11.pattern
                r6 = 3
                r8 = 0
                r9 = 16
                r10 = 0
                r3 = r12
                boolean r3 = kotlin.text.r.G(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r3 == 0) goto L_0x007d
                if (r0 == 0) goto L_0x003a
                int r0 = r0 - r1
                char r12 = r12.charAt(r0)
                r0 = 46
                if (r12 != r0) goto L_0x007d
            L_0x003a:
                r2 = 1
                goto L_0x007d
            L_0x003c:
                java.lang.String r0 = r11.pattern
                java.lang.String r5 = "*."
                boolean r0 = kotlin.text.r.R(r0, r5, r2, r3, r4)
                if (r0 == 0) goto L_0x0077
                java.lang.String r0 = r11.pattern
                int r0 = r0.length()
                int r7 = r0 + -1
                int r0 = r12.length()
                int r0 = r0 - r7
                int r3 = r12.length()
                int r4 = r3 - r7
                java.lang.String r5 = r11.pattern
                r6 = 1
                r8 = 0
                r9 = 16
                r10 = 0
                r3 = r12
                boolean r3 = kotlin.text.r.G(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r3 == 0) goto L_0x007d
                r5 = 46
                int r6 = r0 + -1
                r7 = 0
                r8 = 4
                r9 = 0
                r4 = r12
                int r12 = kotlin.text.s.p0(r4, r5, r6, r7, r8, r9)
                r0 = -1
                if (r12 != r0) goto L_0x007d
                goto L_0x003a
            L_0x0077:
                java.lang.String r0 = r11.pattern
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r12, r0)
            L_0x007d:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.CertificatePinner.Pin.matchesHostname(java.lang.String):boolean");
        }

        @NotNull
        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.a();
        }
    }

    public CertificatePinner(@NotNull Set<Pin> set, CertificateChainCleaner certificateChainCleaner2) {
        this.pins = set;
        this.certificateChainCleaner = certificateChainCleaner2;
    }

    @NotNull
    public static final String pin(@NotNull Certificate certificate) {
        return Companion.pin(certificate);
    }

    @NotNull
    public static final h sha1Hash(@NotNull X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    @NotNull
    public static final h sha256Hash(@NotNull X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    public final void check(@NotNull String str, @NotNull List<? extends Certificate> list) throws SSLPeerUnverifiedException {
        check$okhttp(str, new CertificatePinner$check$1(this, list, str));
    }

    public final void check$okhttp(@NotNull String str, @NotNull Function0<? extends List<? extends X509Certificate>> function0) {
        List<Pin> findMatchingPins = findMatchingPins(str);
        if (!findMatchingPins.isEmpty()) {
            List<X509Certificate> list = (List) function0.invoke();
            for (X509Certificate x509Certificate : list) {
                Iterator<Pin> it = findMatchingPins.iterator();
                h hVar = null;
                h hVar2 = null;
                while (true) {
                    if (it.hasNext()) {
                        Pin next = it.next();
                        String hashAlgorithm = next.getHashAlgorithm();
                        if (Intrinsics.a(hashAlgorithm, "sha256")) {
                            if (hVar == null) {
                                hVar = Companion.sha256Hash(x509Certificate);
                            }
                            if (Intrinsics.a(next.getHash(), hVar)) {
                                return;
                            }
                        } else if (Intrinsics.a(hashAlgorithm, "sha1")) {
                            if (hVar2 == null) {
                                hVar2 = Companion.sha1Hash(x509Certificate);
                            }
                            if (Intrinsics.a(next.getHash(), hVar2)) {
                                return;
                            }
                        } else {
                            throw new AssertionError("unsupported hashAlgorithm: " + next.getHashAlgorithm());
                        }
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Certificate pinning failure!");
            sb2.append("\n  Peer certificate chain:");
            for (X509Certificate x509Certificate2 : list) {
                sb2.append("\n    ");
                sb2.append(Companion.pin(x509Certificate2));
                sb2.append(": ");
                sb2.append(x509Certificate2.getSubjectDN().getName());
            }
            sb2.append("\n  Pinned certificates for ");
            sb2.append(str);
            sb2.append(":");
            for (Pin append : findMatchingPins) {
                sb2.append("\n    ");
                sb2.append(append);
            }
            throw new SSLPeerUnverifiedException(sb2.toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (!Intrinsics.a(certificatePinner.pins, this.pins) || !Intrinsics.a(certificatePinner.certificateChainCleaner, this.certificateChainCleaner)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final List<Pin> findMatchingPins(@NotNull String str) {
        Set<Pin> set = this.pins;
        List<Pin> j10 = r.j();
        for (T next : set) {
            if (((Pin) next).matchesHostname(str)) {
                if (j10.isEmpty()) {
                    j10 = new ArrayList<>();
                }
                t0.c(j10).add(next);
            }
        }
        return j10;
    }

    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    @NotNull
    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int i10;
        int hashCode = (1517 + this.pins.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner2 = this.certificateChainCleaner;
        if (certificateChainCleaner2 != null) {
            i10 = certificateChainCleaner2.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    @NotNull
    public final CertificatePinner withCertificateChainCleaner$okhttp(@NotNull CertificateChainCleaner certificateChainCleaner2) {
        if (Intrinsics.a(this.certificateChainCleaner, certificateChainCleaner2)) {
            return this;
        }
        return new CertificatePinner(this.pins, certificateChainCleaner2);
    }

    public final void check(@NotNull String str, @NotNull Certificate... certificateArr) throws SSLPeerUnverifiedException {
        check(str, (List<? extends Certificate>) m.r0(certificateArr));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i10 & 2) != 0 ? null : certificateChainCleaner2);
    }
}
