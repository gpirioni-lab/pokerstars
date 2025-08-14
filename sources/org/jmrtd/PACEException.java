package org.jmrtd;

@Deprecated
public class PACEException extends CardServiceProtocolException {
    private static final long serialVersionUID = 8383980807753919040L;

    public PACEException(String str, int i10) {
        super(str, i10);
    }

    public PACEException(String str, int i10, Throwable th2) {
        super(str, i10, th2);
    }

    public PACEException(String str, int i10, int i11) {
        super(str, i10, i11);
    }

    public PACEException(String str, int i10, Throwable th2, int i11) {
        super(str, i10, th2, i11);
    }
}
