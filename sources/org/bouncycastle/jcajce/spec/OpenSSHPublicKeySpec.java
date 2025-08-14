package org.bouncycastle.jcajce.spec;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.security.spec.EncodedKeySpec;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class OpenSSHPublicKeySpec extends EncodedKeySpec {
    private static final String[] allowedTypes = {"ssh-rsa", "ssh-ed25519", "ssh-dss"};
    private final String type;

    public OpenSSHPublicKeySpec(byte[] bArr) {
        super(bArr);
        int i10 = 0;
        int i11 = (((bArr[0] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | ((bArr[1] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[2] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[3] & UnsignedBytes.MAX_VALUE)) + 4;
        if (i11 < bArr.length) {
            String fromByteArray = Strings.fromByteArray(Arrays.copyOfRange(bArr, 4, i11));
            this.type = fromByteArray;
            if (!fromByteArray.startsWith("ecdsa")) {
                while (true) {
                    String[] strArr = allowedTypes;
                    if (i10 >= strArr.length) {
                        throw new IllegalArgumentException("unrecognised public key type " + this.type);
                    } else if (!strArr[i10].equals(this.type)) {
                        i10++;
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("invalid public key blob: type field longer than blob");
        }
    }

    public String getFormat() {
        return "OpenSSH";
    }

    public String getType() {
        return this.type;
    }
}
