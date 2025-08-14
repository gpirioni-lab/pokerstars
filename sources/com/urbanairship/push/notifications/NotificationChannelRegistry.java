package com.urbanairship.push.notifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.PendingResult;
import com.urbanairship.R;
import com.urbanairship.UALog;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

public class NotificationChannelRegistry {
    /* access modifiers changed from: private */
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    public final NotificationChannelRegistryDataManager f37672a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f37673b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Context f37674c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final NotificationManager f37675d;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f37676a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PendingResult f37677b;

        a(String str, PendingResult pendingResult) {
            this.f37676a = str;
            this.f37677b = pendingResult;
        }

        public void run() {
            NotificationChannelCompat notificationChannelCompat;
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel a10 = NotificationChannelRegistry.this.f37675d.getNotificationChannel(this.f37676a);
                if (a10 != null) {
                    notificationChannelCompat = new NotificationChannelCompat(a10);
                } else {
                    NotificationChannelCompat channel = NotificationChannelRegistry.this.f37672a.getChannel(this.f37676a);
                    if (channel == null) {
                        channel = NotificationChannelRegistry.this.e(this.f37676a);
                    }
                    notificationChannelCompat = channel;
                    if (notificationChannelCompat != null) {
                        NotificationChannelRegistry.this.f37675d.createNotificationChannel(notificationChannelCompat.toNotificationChannel());
                    }
                }
            } else {
                notificationChannelCompat = NotificationChannelRegistry.this.f37672a.getChannel(this.f37676a);
                if (notificationChannelCompat == null) {
                    notificationChannelCompat = NotificationChannelRegistry.this.e(this.f37676a);
                }
            }
            this.f37677b.setResult(notificationChannelCompat);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f37679a;

        b(String str) {
            this.f37679a = str;
        }

        public void run() {
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannelRegistry.this.f37675d.deleteNotificationChannel(this.f37679a);
            }
            NotificationChannelRegistry.this.f37672a.deleteChannel(this.f37679a);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NotificationChannelCompat f37681a;

        c(NotificationChannelCompat notificationChannelCompat) {
            this.f37681a = notificationChannelCompat;
        }

        public void run() {
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannelRegistry.this.f37675d.createNotificationChannel(this.f37681a.toNotificationChannel());
            }
            NotificationChannelRegistry.this.f37672a.createChannel(this.f37681a);
        }
    }

    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NotificationChannelCompat f37683a;

        d(NotificationChannelCompat notificationChannelCompat) {
            this.f37683a = notificationChannelCompat;
        }

        public void run() {
            NotificationChannelRegistry.this.f37672a.createChannel(this.f37683a);
        }
    }

    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f37685a;

        e(int i10) {
            this.f37685a = i10;
        }

        public void run() {
            for (NotificationChannelCompat next : NotificationChannelCompat.fromXml(NotificationChannelRegistry.this.f37674c, this.f37685a)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    NotificationChannelRegistry.this.f37675d.createNotificationChannel(next.toNotificationChannel());
                }
                NotificationChannelRegistry.this.f37672a.createChannel(next);
            }
        }
    }

    public NotificationChannelRegistry(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions) {
        this(context, new NotificationChannelRegistryDataManager(context, airshipConfigOptions.appKey, "ua_notification_channel_registry.db"), AirshipExecutors.newSerialExecutor());
    }

    /* access modifiers changed from: private */
    public NotificationChannelCompat e(@NonNull String str) {
        for (NotificationChannelCompat next : NotificationChannelCompat.fromXml(this.f37674c, R.xml.ua_default_channels)) {
            if (str.equals(next.getId())) {
                this.f37672a.createChannel(next);
                return next;
            }
        }
        return null;
    }

    public void createDeferredNotificationChannel(@NonNull NotificationChannelCompat notificationChannelCompat) {
        this.f37673b.execute(new d(notificationChannelCompat));
    }

    public void createNotificationChannel(@NonNull NotificationChannelCompat notificationChannelCompat) {
        this.f37673b.execute(new c(notificationChannelCompat));
    }

    public void createNotificationChannels(int i10) {
        this.f37673b.execute(new e(i10));
    }

    public void deleteNotificationChannel(@NonNull String str) {
        this.f37673b.execute(new b(str));
    }

    @NonNull
    public PendingResult<NotificationChannelCompat> getNotificationChannel(@NonNull String str) {
        PendingResult<NotificationChannelCompat> pendingResult = new PendingResult<>();
        this.f37673b.execute(new a(str, pendingResult));
        return pendingResult;
    }

    @Nullable
    public NotificationChannelCompat getNotificationChannelSync(@NonNull String str) {
        try {
            return getNotificationChannel(str).get();
        } catch (InterruptedException e10) {
            UALog.e(e10, "Failed to get notification channel.", new Object[0]);
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e11) {
            UALog.e(e11, "Failed to get notification channel.", new Object[0]);
            return null;
        }
    }

    @VisibleForTesting
    NotificationChannelRegistry(@NonNull Context context, @NonNull NotificationChannelRegistryDataManager notificationChannelRegistryDataManager, @NonNull Executor executor) {
        this.f37674c = context;
        this.f37672a = notificationChannelRegistryDataManager;
        this.f37673b = executor;
        this.f37675d = (NotificationManager) context.getSystemService("notification");
    }
}
