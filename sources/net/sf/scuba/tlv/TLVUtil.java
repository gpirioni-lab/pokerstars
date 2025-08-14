package net.sf.scuba.tlv;

import com.google.common.primitives.SignedBytes;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.smartcards.ISO7816;

public class TLVUtil implements ASN1Constants {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba.tlv");

    private TLVUtil() {
    }

    public static byte[] getLengthAsBytes(int i10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (i10 < 128) {
            byteArrayOutputStream.write(i10);
        } else {
            int log = log(i10, 256);
            byteArrayOutputStream.write(log | 128);
            for (int i11 = 0; i11 < log; i11++) {
                int i12 = ((log - i11) - 1) * 8;
                byteArrayOutputStream.write(((255 << i12) & i10) >> i12);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static int getLengthLength(int i10) {
        return getLengthAsBytes(i10).length;
    }

    public static byte[] getTagAsBytes(int i10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int log = ((int) (Math.log((double) i10) / Math.log(256.0d))) + 1;
        for (int i11 = 0; i11 < log; i11++) {
            int i12 = ((log - i11) - 1) * 8;
            byteArrayOutputStream.write(((255 << i12) & i10) >> i12);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int tagClass = getTagClass(i10);
        if (tagClass == 1) {
            byteArray[0] = (byte) (byteArray[0] | SignedBytes.MAX_POWER_OF_TWO);
        } else if (tagClass == 2) {
            byteArray[0] = (byte) (byteArray[0] | 128);
        } else if (tagClass == 3) {
            byteArray[0] = (byte) (byteArray[0] | ISO7816.INS_GET_RESPONSE);
        }
        if (!isPrimitive(i10)) {
            byteArray[0] = (byte) (byteArray[0] | 32);
        }
        return byteArray;
    }

    static int getTagClass(int i10) {
        int i11 = 3;
        while (i11 >= 0 && ((255 << (i11 * 8)) & i10) == 0) {
            i11--;
        }
        int i12 = i11 * 8;
        int i13 = ((i10 & (255 << i12)) >> i12) & 255 & 192;
        if (i13 == 0) {
            return 0;
        }
        if (i13 != 64) {
            return i13 != 128 ? 3 : 2;
        }
        return 1;
    }

    public static int getTagLength(int i10) {
        return getTagAsBytes(i10).length;
    }

    public static boolean isPrimitive(int i10) {
        int i11 = 3;
        while (i11 >= 0 && ((255 << (i11 * 8)) & i10) == 0) {
            i11--;
        }
        int i12 = i11 * 8;
        return ((((i10 & (255 << i12)) >> i12) & 255) & 32) == 0;
    }

    private static int log(int i10, int i11) {
        int i12 = 0;
        while (i10 > 0) {
            i10 /= i11;
            i12++;
        }
        return i12;
    }

    public static byte[] unwrapDO(int i10, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            throw new IllegalArgumentException("Wrapped data is null or length < 2");
        }
        TLVInputStream tLVInputStream = new TLVInputStream(new ByteArrayInputStream(bArr));
        try {
            int readTag = tLVInputStream.readTag();
            if (readTag == i10) {
                int readLength = tLVInputStream.readLength();
                byte[] bArr2 = new byte[readLength];
                System.arraycopy(tLVInputStream.readValue(), 0, bArr2, 0, readLength);
                try {
                    tLVInputStream.close();
                } catch (IOException e10) {
                    LOGGER.log(Level.FINE, "Error closing stream", e10);
                }
                return bArr2;
            }
            throw new IllegalArgumentException("Expected tag " + Integer.toHexString(i10) + ", found tag " + Integer.toHexString(readTag));
        } catch (IOException e11) {
            throw new IllegalStateException("Error reading from stream", e11);
        } catch (Throwable th2) {
            try {
                tLVInputStream.close();
            } catch (IOException e12) {
                LOGGER.log(Level.FINE, "Error closing stream", e12);
            }
            throw th2;
        }
    }

    public static byte[] wrapDO(int i10, byte[] bArr) {
        if (bArr != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                TLVOutputStream tLVOutputStream = new TLVOutputStream(byteArrayOutputStream);
                tLVOutputStream.writeTag(i10);
                tLVOutputStream.writeValue(bArr);
                tLVOutputStream.flush();
                tLVOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e10) {
                    LOGGER.log(Level.FINE, "Error closing stream", e10);
                }
                return byteArray;
            } catch (IOException e11) {
                throw new IllegalStateException("Error writing stream", e11);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e12) {
                    LOGGER.log(Level.FINE, "Error closing stream", e12);
                }
                throw th2;
            }
        } else {
            throw new IllegalArgumentException("Data to wrap is null");
        }
    }
}
