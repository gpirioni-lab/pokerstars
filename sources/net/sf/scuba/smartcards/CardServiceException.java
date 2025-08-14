package net.sf.scuba.smartcards;

import com.pokerstars.mpsrv.mpsrvConstants;

public class CardServiceException extends Exception {
    public static final int SW_NONE = -1;
    private static final long serialVersionUID = 4489156194716970879L;
    private final int sw;

    public CardServiceException(String str) {
        this(str, -1);
    }

    private static String statusWordToString(short s10) {
        switch (s10) {
            case -28672:
                return "NO ERROR";
            case 25218:
                return "END OF FILE";
            case 25223:
                return "LESS DATA RESPONDED THAN REQUESTED";
            case 26368:
                return "WRONG LENGTH";
            case 27033:
                return "APPLET SELECT FAILED";
            case 27073:
                return "KEY USAGE ERROR";
            case 27270:
                return "INCORRECT P1P2";
            case 27272:
                return "KEY NOT FOUND";
            case 27392:
                return "WRONG P1P2";
            case 27904:
                return "INS NOT SUPPORTED";
            case 28160:
                return "CLA NOT SUPPORTED";
            case 28416:
                return "UNKNOWN";
            case 28671:
                return "CARD TERMINATED";
            default:
                switch (s10) {
                    case 26753:
                        return "LOGICAL CHANNEL NOT SUPPORTED";
                    case 26754:
                        return "SECURE MESSAGING NOT SUPPORTED";
                    case 26755:
                        return "LAST COMMAND EXPECTED";
                    default:
                        switch (s10) {
                            case 27010:
                                return "SECURITY STATUS NOT SATISFIED";
                            case 27011:
                                return "FILE INVALID";
                            case 27012:
                                return "DATA INVALID";
                            case 27013:
                                return "CONDITIONS NOT SATISFIED";
                            case 27014:
                                return "COMMAND NOT ALLOWED";
                            case 27015:
                                return "EXPECTED SM DATA OBJECTS MISSING";
                            case 27016:
                                return "SM DATA OBJECTS INCORRECT";
                            default:
                                switch (s10) {
                                    case 27264:
                                        return "WRONG DATA or FILEHEADER INCONSISTENT";
                                    case 27265:
                                        return "FUNC NOT SUPPORTED";
                                    case 27266:
                                        return "FILE NOT FOUND";
                                    case 27267:
                                        return "RECORD NOT FOUND";
                                    case 27268:
                                        return "OUT OF MEMORY or FILE FULL";
                                    default:
                                        short s11 = 65280 & s10;
                                        if (s11 == 24832) {
                                            return "BYTES REMAINING " + Integer.toString(s10 & 255);
                                        } else if (s11 == 27648) {
                                            return "CORRECT LENGTH " + Integer.toString(s10 & 255);
                                        } else if ((65520 & s10) != 25536) {
                                            return mpsrvConstants.PYRStatusUnknown;
                                        } else {
                                            return "NON VOLATILE MEMORY CHANGED COUNT " + Integer.toString(s10 & 15);
                                        }
                                }
                        }
                }
        }
    }

    public String getMessage() {
        if (this.sw == -1) {
            return super.getMessage();
        }
        return super.getMessage() + " (SW = 0x" + Integer.toHexString(this.sw).toUpperCase() + ": " + statusWordToString((short) this.sw) + ")";
    }

    public int getSW() {
        return this.sw;
    }

    public CardServiceException(String str, int i10) {
        super(str);
        this.sw = i10;
    }

    private static int getSW(Throwable th2) {
        if (th2 instanceof CardServiceException) {
            return ((CardServiceException) th2).getSW();
        }
        return -1;
    }

    public CardServiceException(String str, Throwable th2) {
        this(str, th2, getSW(th2));
    }

    public CardServiceException(String str, Throwable th2, int i10) {
        super(str, th2);
        this.sw = i10;
    }
}
