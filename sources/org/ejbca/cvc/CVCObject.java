package org.ejbca.cvc;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;

public abstract class CVCObject implements Serializable {
    public static final int CVC_VERSION = 0;
    private static final int INT_LENGTH = 4;
    private static final int LONG_LENGTH = 8;
    public static final String NEWLINE = System.getProperty("line.separator");
    private static final long serialVersionUID = 1;
    private AbstractSequence parent;
    private final CVCTagEnum tag;

    public CVCObject(CVCTagEnum cVCTagEnum) {
        this.tag = cVCTagEnum;
    }

    protected static int decodeLength(DataInputStream dataInputStream) throws IOException {
        int read = dataInputStream.read();
        if (read <= 127) {
            return read;
        }
        if ((read & 15) == 1) {
            return dataInputStream.readUnsignedByte();
        }
        return dataInputStream.readShort();
    }

    protected static byte[] encodeLength(int i10) {
        int i11;
        if (i10 <= 127) {
            i11 = 0;
        } else if (i10 > 255) {
            i11 = 2;
        } else {
            i11 = 1;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i11 + 1);
        if (i11 == 0) {
            allocate.put(0, (byte) i10);
        } else {
            allocate.put(0, (byte) (i11 + 128));
            if (i11 == 1) {
                allocate.put(1, (byte) i10);
            } else {
                allocate.putShort(1, (short) i10);
            }
        }
        return allocate.array();
    }

    protected static byte[] toByteArray(Integer num) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(num.intValue());
        return trimByteArray(allocate.array());
    }

    protected static byte[] trimByteArray(byte[] bArr) {
        int i10 = 0;
        boolean z10 = false;
        while (i10 < bArr.length) {
            if (bArr[i10] != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                break;
            }
            i10++;
        }
        if (z10) {
            byte[] bArr2 = new byte[(bArr.length - i10)];
            System.arraycopy(bArr, i10, bArr2, 0, bArr.length - i10);
            return bArr2;
        }
        return new byte[]{0};
    }

    /* access modifiers changed from: protected */
    public abstract int encode(DataOutputStream dataOutputStream) throws IOException;

    public String getAsText() {
        return getAsText("", true);
    }

    public AbstractSequence getParent() {
        return this.parent;
    }

    public CVCTagEnum getTag() {
        return this.tag;
    }

    public void setParent(AbstractSequence abstractSequence) {
        this.parent = abstractSequence;
    }

    public String getAsText(boolean z10) {
        return getAsText("", z10);
    }

    public String getAsText(String str) {
        return getAsText(str, true);
    }

    protected static byte[] toByteArray(Long l10) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(l10.longValue());
        return trimByteArray(allocate.array());
    }

    public String getAsText(String str, boolean z10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (z10) {
            stringBuffer.append(Integer.toHexString(getTag().getValue()));
            stringBuffer.append(' ');
        }
        stringBuffer.append(getTag().name());
        stringBuffer.append("  ");
        return stringBuffer.toString();
    }
}
