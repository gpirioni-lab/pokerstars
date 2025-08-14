package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.nio.charset.Charset;
import org.bouncycastle.i18n.LocalizedMessage;

@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
public final class Charsets {
    public static final Charset ISO_8859_1 = Charset.forName(LocalizedMessage.DEFAULT_ENCODING);
    @GwtIncompatible
    public static final Charset US_ASCII = Charset.forName("US-ASCII");
    @GwtIncompatible
    public static final Charset UTF_16 = Charset.forName("UTF-16");
    @GwtIncompatible
    public static final Charset UTF_16BE = Charset.forName("UTF-16BE");
    @GwtIncompatible
    public static final Charset UTF_16LE = Charset.forName("UTF-16LE");
    public static final Charset UTF_8 = Charset.forName(WebComponentsConstants.UTF_8);

    private Charsets() {
    }
}
