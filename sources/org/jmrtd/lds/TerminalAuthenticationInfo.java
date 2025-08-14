package org.jmrtd.lds;

import com.google.common.primitives.UnsignedBytes;
import java.util.logging.Logger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DLSequence;

public class TerminalAuthenticationInfo extends SecurityInfo {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd.lds");
    public static final int VERSION_1 = 1;
    private static final int VERSION_2 = 2;
    private static final long serialVersionUID = 6220506985707094044L;
    private transient ASN1Sequence efCVCA;
    private String oid;
    private int version;

    TerminalAuthenticationInfo(String str, int i10, ASN1Sequence aSN1Sequence) {
        this.oid = str;
        this.version = i10;
        this.efCVCA = aSN1Sequence;
        checkFields();
    }

    private void checkFields() {
        try {
            if (checkRequiredIdentifier(this.oid)) {
                int i10 = this.version;
                if (!(i10 == 1 || i10 == 2)) {
                    Logger logger = LOGGER;
                    logger.warning("Wrong version. Was expecting 1 or 2, found " + this.version);
                }
                ASN1Sequence aSN1Sequence = this.efCVCA;
                if (aSN1Sequence == null) {
                    return;
                }
                if (((ASN1OctetString) aSN1Sequence.getObjectAt(0)).getOctets().length != 2) {
                    throw new IllegalArgumentException("Malformed FID.");
                } else if (this.efCVCA.size() != 2) {
                } else {
                    if (((ASN1OctetString) this.efCVCA.getObjectAt(1)).getOctets().length != 1) {
                        throw new IllegalArgumentException("Malformed SFI.");
                    }
                }
            } else {
                throw new IllegalArgumentException("Wrong identifier: " + this.oid);
            }
        } catch (Exception e10) {
            throw new IllegalArgumentException("Malformed TerminalAuthenticationInfo", e10);
        }
    }

    static boolean checkRequiredIdentifier(String str) {
        return SecurityInfo.ID_TA.equals(str);
    }

    private static ASN1Sequence constructEFCVCA(short s10, byte b10) {
        if (b10 != -1) {
            return new DLSequence(new ASN1Encodable[]{new DEROctetString(new byte[]{(byte) ((65280 & s10) >> 8), (byte) (s10 & 255)}), new DEROctetString(new byte[]{(byte) (b10 & UnsignedBytes.MAX_VALUE)})});
        }
        return new DLSequence(new ASN1Encodable[]{new DEROctetString(new byte[]{(byte) ((65280 & s10) >> 8), (byte) (s10 & 255)})});
    }

    private static short getFID(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence == null) {
            return -1;
        }
        byte[] octets = ((ASN1OctetString) aSN1Sequence.getObjectAt(0)).getOctets();
        return (short) ((octets[1] & UnsignedBytes.MAX_VALUE) | ((octets[0] & UnsignedBytes.MAX_VALUE) << 8));
    }

    private static byte getSFI(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence != null && aSN1Sequence.size() == 2) {
            return ((ASN1OctetString) aSN1Sequence.getObjectAt(1)).getOctets()[0];
        }
        return -1;
    }

    private String toProtocolOIDString(String str) {
        if (SecurityInfo.ID_TA.equals(str)) {
            return "id-TA";
        }
        if (SecurityInfo.ID_TA_RSA.equals(str)) {
            return "id-TA-RSA";
        }
        if (SecurityInfo.ID_TA_RSA_V1_5_SHA_1.equals(str)) {
            return "id-TA-RSA-v1-5-SHA-1";
        }
        if (SecurityInfo.ID_TA_RSA_V1_5_SHA_256.equals(str)) {
            return "id-TA-RSA-v1-5-SHA-256";
        }
        if (SecurityInfo.ID_TA_RSA_PSS_SHA_1.equals(str)) {
            return "id-TA-RSA-PSS-SHA-1";
        }
        if (SecurityInfo.ID_TA_RSA_PSS_SHA_256.equals(str)) {
            return "id-TA-RSA-PSS-SHA-256";
        }
        if (SecurityInfo.ID_TA_ECDSA.equals(str)) {
            return "id-TA-ECDSA";
        }
        if (SecurityInfo.ID_TA_ECDSA_SHA_1.equals(str)) {
            return "id-TA-ECDSA-SHA-1";
        }
        if (SecurityInfo.ID_TA_ECDSA_SHA_224.equals(str)) {
            return "id-TA-ECDSA-SHA-224";
        }
        if (SecurityInfo.ID_TA_ECDSA_SHA_256.equals(str)) {
            return "id-TA-ECDSA-SHA-256";
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!TerminalAuthenticationInfo.class.equals(obj.getClass())) {
            return false;
        }
        TerminalAuthenticationInfo terminalAuthenticationInfo = (TerminalAuthenticationInfo) obj;
        ASN1Sequence aSN1Sequence = this.efCVCA;
        if (aSN1Sequence == null && terminalAuthenticationInfo.efCVCA != null) {
            return false;
        }
        if (aSN1Sequence == null || terminalAuthenticationInfo.efCVCA != null) {
            return getDERObject().equals(terminalAuthenticationInfo.getDERObject());
        }
        return false;
    }

    @Deprecated
    public ASN1Primitive getDERObject() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1ObjectIdentifier(this.oid));
        aSN1EncodableVector.add(new ASN1Integer((long) this.version));
        ASN1Sequence aSN1Sequence = this.efCVCA;
        if (aSN1Sequence != null) {
            aSN1EncodableVector.add(aSN1Sequence);
        }
        return new DLSequence(aSN1EncodableVector);
    }

    public int getFileId() {
        return getFID(this.efCVCA);
    }

    public String getObjectIdentifier() {
        return this.oid;
    }

    public String getProtocolOIDString() {
        return toProtocolOIDString(this.oid);
    }

    public byte getShortFileId() {
        return getSFI(this.efCVCA);
    }

    public int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i10;
        int i11;
        String str = this.oid;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int i12 = (i10 * 7) + 123 + (this.version * 5);
        ASN1Sequence aSN1Sequence = this.efCVCA;
        if (aSN1Sequence == null) {
            i11 = 1;
        } else {
            i11 = aSN1Sequence.hashCode();
        }
        return i12 + (i11 * 3);
    }

    public String toString() {
        return "TerminalAuthenticationInfo [" + "protocol: " + toProtocolOIDString(this.oid) + ", " + "version: " + this.version + ", " + "fileID: " + getFileId() + ", " + "shortFileID: " + getShortFileId() + "]";
    }

    TerminalAuthenticationInfo(String str, int i10) {
        this(str, i10, (ASN1Sequence) null);
    }

    public TerminalAuthenticationInfo() {
        this(SecurityInfo.ID_TA, 1);
    }

    public TerminalAuthenticationInfo(short s10, byte b10) {
        this(SecurityInfo.ID_TA, 1, constructEFCVCA(s10, b10));
    }
}
