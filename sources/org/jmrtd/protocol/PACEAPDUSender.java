package org.jmrtd.protocol;

import com.plaid.internal.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.smartcards.APDUWrapper;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.CommandAPDU;
import net.sf.scuba.smartcards.ResponseAPDU;
import net.sf.scuba.tlv.TLVUtil;
import org.jmrtd.APDULevelPACECapable;
import org.jmrtd.Util;

public class PACEAPDUSender implements APDULevelPACECapable {
    public static final byte CAN_PACE_KEY_REFERENCE = 2;
    private static final byte INS_PACE_GENERAL_AUTHENTICATE = -122;
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd.protocol");
    public static final byte MRZ_PACE_KEY_REFERENCE = 1;
    public static final byte NO_PACE_KEY_REFERENCE = 0;
    public static final byte PIN_PACE_KEY_REFERENCE = 3;
    public static final byte PUK_PACE_KEY_REFERENCE = 4;
    private SecureMessagingAPDUSender secureMessagingSender;

    public PACEAPDUSender(CardService cardService) {
        this.secureMessagingSender = new SecureMessagingAPDUSender(cardService);
    }

    public synchronized byte[] sendGeneralAuthenticate(APDUWrapper aPDUWrapper, byte[] bArr, int i10, boolean z10) throws CardServiceException {
        int i11;
        ResponseAPDU transmit;
        byte[] wrapDO = TLVUtil.wrapDO(124, bArr);
        if (z10) {
            i11 = 0;
        } else {
            i11 = 16;
        }
        transmit = this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(i11, -122, 0, 0, wrapDO, i10));
        short sw = (short) transmit.getSW();
        if (sw == -28672) {
        } else {
            throw new CardServiceException("Sending general authenticate failed", (int) sw);
        }
        return TLVUtil.unwrapDO(124, transmit.getData());
    }

    public synchronized void sendMSESetATMutualAuth(APDUWrapper aPDUWrapper, String str, int i10, byte[] bArr) throws CardServiceException {
        if (str != null) {
            try {
                byte[] oIDBytes = Util.toOIDBytes(str);
                if (!(i10 == 1 || i10 == 2 || i10 == 3)) {
                    if (i10 != 4) {
                        throw new IllegalArgumentException("Unsupported key type reference (MRZ, CAN, etc), found " + i10);
                    }
                }
                byte[] wrapDO = TLVUtil.wrapDO(131, new byte[]{(byte) i10});
                if (bArr != null) {
                    bArr = TLVUtil.wrapDO(132, bArr);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(oIDBytes);
                byteArrayOutputStream.write(wrapDO);
                if (bArr != null) {
                    byteArrayOutputStream.write(bArr);
                }
                short sw = (short) this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(0, 34, (int) f.SDK_ASSET_ILLUSTRATION_WARNING_EXIT_SPOT_2_VALUE, (int) f.SDK_ASSET_ILLUSTRATION_SIGNIN_HEADER_VALUE, byteArrayOutputStream.toByteArray())).getSW();
                if (sw != -28672) {
                    throw new CardServiceException("Sending MSE AT failed", (int) sw);
                }
            } catch (IOException e10) {
                LOGGER.log(Level.WARNING, "Error while copying data", e10);
                throw new IllegalStateException("Error while copying data");
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            throw new IllegalArgumentException("OID cannot be null");
        }
    }
}
