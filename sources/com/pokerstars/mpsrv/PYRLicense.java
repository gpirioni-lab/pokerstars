package com.pokerstars.mpsrv;

import com.google.android.exoplayer2.C;
import com.urbanairship.util.PendingIntentCompat;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

public enum PYRLicense {
    PYRL_NONE((String) 0),
    PYRL_COM((String) 1),
    PYRL_NET((String) 2),
    PYRL_LITE((String) 4),
    PYRL_IT((String) 16),
    PYRL_FR((String) 32),
    PYRL_EE((String) 64),
    PYRL_ESPN((String) 128),
    PYRL_FOX((String) 256),
    PYRL_BE((String) 512),
    PYRL_ES((String) 1024),
    PYRL_DK((String) 2048),
    PYRL_EU((String) 4096),
    PYRL_FB((String) 8192),
    PYRL_USNJ((String) 16384),
    PYRL_UK((String) 32768),
    PYRL_BG((String) 65536),
    PYRL_DE_SH((String) 131072),
    PYRL_POR_OLD((String) 262144),
    PYRL_RO((String) 524288),
    PYRL_PT((String) 1048576),
    PYRL_CZ((String) PKIFailureInfo.badSenderNonce),
    PYRL_RUSO((String) 4194304),
    PYRL_RUSOPM((String) 8388608),
    PYRL_IN((String) Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE),
    PYRL_ASIA((String) PendingIntentCompat.FLAG_MUTABLE),
    PYRL_RU((String) 67108864),
    PYRL_USPA((String) C.BUFFER_FLAG_FIRST_SAMPLE),
    PYRL_SE((String) 268435456),
    PYRL_CH((String) 536870912),
    PYRL_ARBA((String) 536870913),
    PYRL_USCO((String) 536870914),
    PYRL_DE((String) 536870915),
    PYRL_USMI((String) 536870916),
    PYRL_NL((String) 536870917),
    PYRL_CAON((String) 536870918),
    PYRL_SISAL((String) 536870919),
    PYRL_GR((String) 536870957),
    PYRL_BR((String) 1879048193);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRLicense swigToEnum(int i10) {
        PYRLicense[] pYRLicenseArr = (PYRLicense[]) PYRLicense.class.getEnumConstants();
        for (PYRLicense pYRLicense : pYRLicenseArr) {
            if (pYRLicense.swigValue == i10) {
                return pYRLicense;
            }
        }
        return pYRLicenseArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRLicense(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRLicense(PYRLicense pYRLicense) {
        int i10 = pYRLicense.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
