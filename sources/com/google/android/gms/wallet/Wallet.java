package com.google.android.gms.wallet;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.wallet.zzaa;
import com.google.android.gms.internal.wallet.zzab;
import com.google.android.gms.internal.wallet.zzh;
import com.google.android.gms.internal.wallet.zzs;
import com.google.android.gms.internal.wallet.zzv;
import com.google.android.gms.wallet.wobs.WalletObjects;
import java.util.Locale;

public final class Wallet {
    public static final Api<WalletOptions> API;
    private static final Api.ClientKey<zzv> CLIENT_KEY;
    private static final Api.AbstractClientBuilder<zzv, WalletOptions> zzeb;
    @Deprecated
    private static final zzz zzec = new zzs();
    private static final WalletObjects zzed = new zzaa();
    @ShowFirstParty
    private static final zzh zzee = new zzab();

    public static final class WalletOptions implements Api.ApiOptions.HasAccountOptions {
        @ShowFirstParty
        private final Account account;
        public final int environment;
        public final int theme;
        @VisibleForTesting
        final boolean zzef;

        public static final class Builder {
            /* access modifiers changed from: private */
            public int environment = 3;
            /* access modifiers changed from: private */
            public int theme = 1;
            /* access modifiers changed from: private */
            public boolean zzef = true;

            public final WalletOptions build() {
                return new WalletOptions(this, (zzaj) null);
            }

            public final Builder setEnvironment(int i10) {
                if (i10 == 0 || i10 == 0 || i10 == 2 || i10 == 1 || i10 == 3) {
                    this.environment = i10;
                    return this;
                }
                throw new IllegalArgumentException(String.format(Locale.US, "Invalid environment value %d", new Object[]{Integer.valueOf(i10)}));
            }

            public final Builder setTheme(int i10) {
                if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) {
                    this.theme = i10;
                    return this;
                }
                throw new IllegalArgumentException(String.format(Locale.US, "Invalid theme value %d", new Object[]{Integer.valueOf(i10)}));
            }

            @Deprecated
            public final Builder useGoogleWallet() {
                this.zzef = false;
                return this;
            }
        }

        private WalletOptions() {
            this(new Builder());
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof WalletOptions)) {
                return false;
            }
            WalletOptions walletOptions = (WalletOptions) obj;
            if (!Objects.equal(Integer.valueOf(this.environment), Integer.valueOf(walletOptions.environment)) || !Objects.equal(Integer.valueOf(this.theme), Integer.valueOf(walletOptions.theme)) || !Objects.equal((Object) null, (Object) null) || !Objects.equal(Boolean.valueOf(this.zzef), Boolean.valueOf(walletOptions.zzef))) {
                return false;
            }
            return true;
        }

        public final Account getAccount() {
            return null;
        }

        public final int hashCode() {
            return Objects.hashCode(Integer.valueOf(this.environment), Integer.valueOf(this.theme), null, Boolean.valueOf(this.zzef));
        }

        private WalletOptions(Builder builder) {
            this.environment = builder.environment;
            this.theme = builder.theme;
            this.zzef = builder.zzef;
            this.account = null;
        }

        /* synthetic */ WalletOptions(Builder builder, zzaj zzaj) {
            this(builder);
        }

        /* synthetic */ WalletOptions(zzaj zzaj) {
            this();
        }
    }

    public static abstract class zza<R extends Result> extends BaseImplementation.ApiMethodImpl<R, zzv> {
        public zza(GoogleApiClient googleApiClient) {
            super((Api<?>) Wallet.API, googleApiClient);
        }

        /* access modifiers changed from: protected */
        @VisibleForTesting
        /* renamed from: zza */
        public abstract void doExecute(zzv zzv) throws RemoteException;
    }

    public static abstract class zzb extends zza<Status> {
        public zzb(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* access modifiers changed from: protected */
        public /* synthetic */ Result createFailedResult(Status status) {
            return status;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.wallet.zzs, com.google.android.gms.wallet.zzz] */
    /* JADX WARNING: type inference failed for: r0v3, types: [com.google.android.gms.internal.wallet.zzh, com.google.android.gms.internal.wallet.zzab] */
    static {
        Api.ClientKey<zzv> clientKey = new Api.ClientKey<>();
        CLIENT_KEY = clientKey;
        zzaj zzaj = new zzaj();
        zzeb = zzaj;
        API = new Api<>("Wallet.API", zzaj, clientKey);
    }

    private Wallet() {
    }

    public static PaymentsClient getPaymentsClient(@NonNull Activity activity, @NonNull WalletOptions walletOptions) {
        return new PaymentsClient(activity, walletOptions);
    }

    public static WalletObjectsClient getWalletObjectsClient(@NonNull Activity activity, @Nullable WalletOptions walletOptions) {
        return new WalletObjectsClient(activity, walletOptions);
    }

    public static PaymentsClient getPaymentsClient(@NonNull Context context, @NonNull WalletOptions walletOptions) {
        return new PaymentsClient(context, walletOptions);
    }
}
