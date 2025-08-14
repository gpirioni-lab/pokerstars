package org.ejbca.cvc;

import java.math.BigInteger;
import org.ejbca.cvc.util.StringConverter;

public class ByteField extends AbstractDataField {
    private static final long serialVersionUID = 1;
    private byte[] data;
    private boolean showBitLength;

    ByteField(CVCTagEnum cVCTagEnum) {
        super(cVCTagEnum);
        this.showBitLength = false;
    }

    public byte[] getData() {
        return this.data;
    }

    /* access modifiers changed from: protected */
    public byte[] getEncoded() {
        return this.data;
    }

    public boolean isShowBitLength() {
        return this.showBitLength;
    }

    public void setShowBitLength(boolean z10) {
        this.showBitLength = z10;
    }

    /* access modifiers changed from: protected */
    public String valueAsText() {
        String str;
        if (this.showBitLength) {
            int i10 = 0;
            if (this.data != null) {
                i10 = new BigInteger(1, this.data).bitLength();
            }
            str = "[" + i10 + "]  ";
        } else {
            str = "";
        }
        return str + StringConverter.byteToHex(this.data);
    }

    ByteField(CVCTagEnum cVCTagEnum, byte[] bArr) {
        this(cVCTagEnum, bArr, false);
    }

    ByteField(CVCTagEnum cVCTagEnum, byte[] bArr, boolean z10) {
        super(cVCTagEnum);
        this.data = bArr;
        this.showBitLength = z10;
    }
}
