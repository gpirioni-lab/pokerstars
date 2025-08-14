package com.plaid.link.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/plaid/link/exception/LinkConfigurationNoClientNameException;", "Lcom/plaid/link/exception/InvalidLinkConfigurationException;", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkConfigurationNoClientNameException extends InvalidLinkConfigurationException {
    @NotNull
    public static final LinkConfigurationNoClientNameException INSTANCE = new LinkConfigurationNoClientNameException();

    private LinkConfigurationNoClientNameException() {
        super("Client name must not be null or empty.", (DefaultConstructorMarker) null);
    }
}
