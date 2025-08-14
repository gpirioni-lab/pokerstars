package org.jmrtd.protocol;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.smartcards.APDUWrapper;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.CommandAPDU;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ResponseAPDU;
import net.sf.scuba.util.Hex;
import org.jmrtd.APDULevelReadBinaryCapable;

public class ReadBinaryAPDUSender implements APDULevelReadBinaryCapable {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd.protocol");
    private SecureMessagingAPDUSender secureMessagingSender;
    private CardService service;

    public ReadBinaryAPDUSender(CardService cardService) {
        this.service = cardService;
        this.secureMessagingSender = new SecureMessagingAPDUSender(cardService);
    }

    private static void checkStatusWordAfterFileOperation(CommandAPDU commandAPDU, ResponseAPDU responseAPDU) throws CardServiceException {
        if (responseAPDU != null) {
            byte[] data = responseAPDU.getData();
            short sw = (short) responseAPDU.getSW();
            String str = "CAPDU = " + Hex.bytesToHexString(commandAPDU.getBytes()) + ", RAPDU = " + Hex.bytesToHexString(responseAPDU.getBytes());
            if ((sw & ISO7816.SW_WRONG_LENGTH) == 26368 && (data == null || data.length == 0)) {
                throw new CardServiceException("Wrong length, " + str, (int) sw);
            } else if (sw == -28672) {
            } else {
                if (sw != 25218) {
                    if (sw != 27010) {
                        if (sw == 27266) {
                            throw new CardServiceException("File not found, " + str, (int) sw);
                        } else if (!(sw == 27013 || sw == 27014)) {
                            throw new CardServiceException("Error occured, " + str, (int) sw);
                        }
                    }
                    throw new CardServiceException("Access to file denied, " + str, (int) sw);
                } else if (data == null || data.length == 0) {
                    throw new CardServiceException("End of file, " + str, (int) sw);
                }
            }
        } else {
            throw new CardServiceException("No response APDU");
        }
    }

    private static byte[] getResponseData(ResponseAPDU responseAPDU, boolean z10) throws CardServiceException {
        int i10;
        if (responseAPDU == null) {
            return null;
        }
        byte[] data = responseAPDU.getData();
        if (data == null) {
            throw new CardServiceException("Malformed read binary long response data");
        } else if (!z10) {
            return data;
        } else {
            if (data[0] == 83) {
                byte b10 = data[1];
                if (((byte) (b10 & 128)) == Byte.MIN_VALUE) {
                    i10 = (b10 & 15) + 1;
                } else {
                    i10 = 1;
                }
                int i11 = i10 + 1;
                int length = data.length - i11;
                byte[] bArr = new byte[length];
                System.arraycopy(data, i11, bArr, 0, length);
                return bArr;
            }
            throw new CardServiceException("Malformed read binary long response data");
        }
    }

    public synchronized byte[] sendReadBinary(APDUWrapper aPDUWrapper, int i10, int i11, int i12, boolean z10, boolean z11) throws CardServiceException {
        CommandAPDU commandAPDU;
        int i13;
        CommandAPDU commandAPDU2;
        int i14;
        int i15 = i11;
        int i16 = i12;
        boolean z12 = z11;
        synchronized (this) {
            ResponseAPDU responseAPDU = null;
            if (i16 == 0) {
                return null;
            }
            byte b10 = (byte) ((65280 & i15) >> 8);
            byte b11 = (byte) (i15 & 255);
            if (z12) {
                if (i16 < 128) {
                    i14 = i16 + 2;
                } else if (i16 < 256) {
                    i14 = i16 + 3;
                } else {
                    i14 = i16;
                }
                if (i14 > 256) {
                    i14 = 256;
                }
                commandAPDU = new CommandAPDU(0, -79, 0, 0, new byte[]{84, 2, b10, b11}, i14);
                i16 = i14;
            } else {
                if (z10) {
                    commandAPDU2 = new CommandAPDU(0, -80, (int) (byte) i10, (int) b11, i12);
                } else {
                    commandAPDU2 = new CommandAPDU(0, -80, (int) b10, (int) b11, i12);
                }
                commandAPDU = commandAPDU2;
            }
            try {
                responseAPDU = this.secureMessagingSender.transmit(aPDUWrapper, commandAPDU);
                i13 = responseAPDU.getSW();
            } catch (CardServiceException e10) {
                if (!this.service.isConnectionLost(e10)) {
                    LOGGER.log(Level.FINE, "Exception during READ BINARY", e10);
                    i13 = e10.getSW();
                } else {
                    throw e10;
                }
            }
            short s10 = (short) i13;
            byte[] responseData = getResponseData(responseAPDU, z12);
            if (responseData == null || responseData.length == 0) {
                Logger logger = LOGGER;
                logger.warning("Empty response data: response APDU bytes = " + Arrays.toString(responseData) + ", le = " + i16 + ", sw = " + Integer.toHexString(s10));
            }
            checkStatusWordAfterFileOperation(commandAPDU, responseAPDU);
            return responseData;
        }
    }

    public synchronized void sendSelectApplet(APDUWrapper aPDUWrapper, byte[] bArr) throws CardServiceException {
        if (bArr != null) {
            CommandAPDU commandAPDU = new CommandAPDU(0, -92, 4, 12, bArr);
            checkStatusWordAfterFileOperation(commandAPDU, this.secureMessagingSender.transmit(aPDUWrapper, commandAPDU));
        } else {
            throw new IllegalArgumentException("AID cannot be null");
        }
    }

    public synchronized void sendSelectFile(APDUWrapper aPDUWrapper, short s10) throws CardServiceException {
        CommandAPDU commandAPDU = new CommandAPDU(0, -92, 2, 12, new byte[]{(byte) ((s10 >> 8) & 255), (byte) (s10 & 255)}, 0);
        ResponseAPDU transmit = this.secureMessagingSender.transmit(aPDUWrapper, commandAPDU);
        if (transmit != null) {
            checkStatusWordAfterFileOperation(commandAPDU, transmit);
        }
    }

    public synchronized void sendSelectMF() throws CardServiceException {
        CommandAPDU commandAPDU = new CommandAPDU(0, -92, 0, 12, new byte[]{63, 0});
        checkStatusWordAfterFileOperation(commandAPDU, this.secureMessagingSender.transmit((APDUWrapper) null, commandAPDU));
    }
}
