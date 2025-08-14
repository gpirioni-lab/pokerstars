package com.plaid.link;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.plaid.link.configuration.LinkPublicKeyConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/plaid/link/PlaidHandler;", "", "linkConfiguration", "Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;", "(Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;)V", "open", "", "activity", "Landroid/app/Activity;", "fragment", "Landroidx/fragment/app/Fragment;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PlaidHandler {
    @NotNull
    private final LinkPublicKeyConfiguration linkConfiguration;

    public PlaidHandler(@NotNull LinkPublicKeyConfiguration linkPublicKeyConfiguration) {
        this.linkConfiguration = linkPublicKeyConfiguration;
    }

    public final boolean open(@NotNull Activity activity) {
        return Plaid.INSTANCE.openLinkInternal$link_sdk_release(activity, this.linkConfiguration);
    }

    public final boolean open(@NotNull Fragment fragment) {
        return Plaid.INSTANCE.openLinkInternal$link_sdk_release(fragment, this.linkConfiguration);
    }
}
