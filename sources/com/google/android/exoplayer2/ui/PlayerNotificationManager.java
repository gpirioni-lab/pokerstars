package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.Nullable;
import androidx.core.app.a0;
import androidx.core.app.e1;
import androidx.media.app.b;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.b3;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Deprecated
public class PlayerNotificationManager {
    private static final String ACTION_DISMISS = "com.google.android.exoplayer.dismiss";
    public static final String ACTION_FAST_FORWARD = "com.google.android.exoplayer.ffwd";
    public static final String ACTION_NEXT = "com.google.android.exoplayer.next";
    public static final String ACTION_PAUSE = "com.google.android.exoplayer.pause";
    public static final String ACTION_PLAY = "com.google.android.exoplayer.play";
    public static final String ACTION_PREVIOUS = "com.google.android.exoplayer.prev";
    public static final String ACTION_REWIND = "com.google.android.exoplayer.rewind";
    public static final String ACTION_STOP = "com.google.android.exoplayer.stop";
    public static final String EXTRA_INSTANCE_ID = "INSTANCE_ID";
    private static final int MSG_START_OR_UPDATE_NOTIFICATION = 0;
    private static final int MSG_UPDATE_NOTIFICATION_BITMAP = 1;
    private static int instanceIdCounter;
    private int badgeIconType;
    @Nullable
    private a0.e builder;
    @Nullable
    private List<a0.a> builderActions;
    private final String channelId;
    private int color;
    private boolean colorized;
    private final Context context;
    private int currentNotificationTag;
    /* access modifiers changed from: private */
    @Nullable
    public final CustomActionReceiver customActionReceiver;
    /* access modifiers changed from: private */
    public final Map<String, a0.a> customActions;
    private int defaults;
    private final PendingIntent dismissPendingIntent;
    @Nullable
    private String groupKey;
    /* access modifiers changed from: private */
    public final int instanceId;
    private final IntentFilter intentFilter;
    /* access modifiers changed from: private */
    public boolean isNotificationStarted;
    private final Handler mainHandler = Util.createHandler(Looper.getMainLooper(), new f(this));
    private final MediaDescriptionAdapter mediaDescriptionAdapter;
    @Nullable
    private MediaSessionCompat.Token mediaSessionToken;
    private final NotificationBroadcastReceiver notificationBroadcastReceiver;
    private final int notificationId;
    @Nullable
    private final NotificationListener notificationListener;
    private final e1 notificationManager;
    private final Map<String, a0.a> playbackActions;
    /* access modifiers changed from: private */
    @Nullable
    public Player player;
    private final Player.Listener playerListener;
    private int priority;
    private int smallIconResourceId;
    private boolean useChronometer;
    private boolean useFastForwardAction;
    private boolean useFastForwardActionInCompactView;
    private boolean useNextAction;
    private boolean useNextActionInCompactView;
    private boolean usePlayPauseActions;
    private boolean usePreviousAction;
    private boolean usePreviousActionInCompactView;
    private boolean useRewindAction;
    private boolean useRewindActionInCompactView;
    private boolean useStopAction;
    private int visibility;

    public final class BitmapCallback {
        private final int notificationTag;

        public void onBitmap(Bitmap bitmap) {
            if (bitmap != null) {
                PlayerNotificationManager.this.postUpdateNotificationBitmap(bitmap, this.notificationTag);
            }
        }

        private BitmapCallback(int i10) {
            this.notificationTag = i10;
        }
    }

    public interface CustomActionReceiver {
        Map<String, a0.a> createCustomActions(Context context, int i10);

        List<String> getCustomActions(Player player);

        void onCustomAction(Player player, String str, Intent intent);
    }

    public interface MediaDescriptionAdapter {
        @Nullable
        PendingIntent createCurrentContentIntent(Player player);

        @Nullable
        CharSequence getCurrentContentText(Player player);

        CharSequence getCurrentContentTitle(Player player);

        @Nullable
        Bitmap getCurrentLargeIcon(Player player, BitmapCallback bitmapCallback);

        @Nullable
        CharSequence getCurrentSubText(Player player);
    }

    private class NotificationBroadcastReceiver extends BroadcastReceiver {
        private NotificationBroadcastReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            Player access$500 = PlayerNotificationManager.this.player;
            if (access$500 != null && PlayerNotificationManager.this.isNotificationStarted && intent.getIntExtra(PlayerNotificationManager.EXTRA_INSTANCE_ID, PlayerNotificationManager.this.instanceId) == PlayerNotificationManager.this.instanceId) {
                String action = intent.getAction();
                if (PlayerNotificationManager.ACTION_PLAY.equals(action)) {
                    Util.handlePlayButtonAction(access$500);
                } else if (PlayerNotificationManager.ACTION_PAUSE.equals(action)) {
                    Util.handlePauseButtonAction(access$500);
                } else if (PlayerNotificationManager.ACTION_PREVIOUS.equals(action)) {
                    if (access$500.isCommandAvailable(7)) {
                        access$500.seekToPrevious();
                    }
                } else if (PlayerNotificationManager.ACTION_REWIND.equals(action)) {
                    if (access$500.isCommandAvailable(11)) {
                        access$500.seekBack();
                    }
                } else if (PlayerNotificationManager.ACTION_FAST_FORWARD.equals(action)) {
                    if (access$500.isCommandAvailable(12)) {
                        access$500.seekForward();
                    }
                } else if (PlayerNotificationManager.ACTION_NEXT.equals(action)) {
                    if (access$500.isCommandAvailable(9)) {
                        access$500.seekToNext();
                    }
                } else if (PlayerNotificationManager.ACTION_STOP.equals(action)) {
                    if (access$500.isCommandAvailable(3)) {
                        access$500.stop();
                    }
                    if (access$500.isCommandAvailable(20)) {
                        access$500.clearMediaItems();
                    }
                } else if (PlayerNotificationManager.ACTION_DISMISS.equals(action)) {
                    PlayerNotificationManager.this.stopNotification(true);
                } else if (action != null && PlayerNotificationManager.this.customActionReceiver != null && PlayerNotificationManager.this.customActions.containsKey(action)) {
                    PlayerNotificationManager.this.customActionReceiver.onCustomAction(access$500, action, intent);
                }
            }
        }
    }

    public interface NotificationListener {
        void onNotificationCancelled(int i10, boolean z10);

        void onNotificationPosted(int i10, Notification notification, boolean z10);
    }

    private class PlayerListener implements Player.Listener {
        private PlayerListener() {
        }

        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            b3.a(this, audioAttributes);
        }

        public /* synthetic */ void onAudioSessionIdChanged(int i10) {
            b3.b(this, i10);
        }

        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            b3.c(this, commands);
        }

        public /* synthetic */ void onCues(CueGroup cueGroup) {
            b3.d(this, cueGroup);
        }

        public /* synthetic */ void onCues(List list) {
            b3.e(this, list);
        }

        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            b3.f(this, deviceInfo);
        }

        public /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            b3.g(this, i10, z10);
        }

        public void onEvents(Player player, Player.Events events) {
            if (events.containsAny(4, 5, 7, 0, 12, 11, 8, 9, 14)) {
                PlayerNotificationManager.this.postStartOrUpdateNotification();
            }
        }

        public /* synthetic */ void onIsLoadingChanged(boolean z10) {
            b3.i(this, z10);
        }

        public /* synthetic */ void onIsPlayingChanged(boolean z10) {
            b3.j(this, z10);
        }

        public /* synthetic */ void onLoadingChanged(boolean z10) {
            b3.k(this, z10);
        }

        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            b3.l(this, j10);
        }

        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i10) {
            b3.m(this, mediaItem, i10);
        }

        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            b3.n(this, mediaMetadata);
        }

        public /* synthetic */ void onMetadata(Metadata metadata) {
            b3.o(this, metadata);
        }

        public /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
            b3.p(this, z10, i10);
        }

        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            b3.q(this, playbackParameters);
        }

        public /* synthetic */ void onPlaybackStateChanged(int i10) {
            b3.r(this, i10);
        }

        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            b3.s(this, i10);
        }

        public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            b3.t(this, playbackException);
        }

        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            b3.u(this, playbackException);
        }

        public /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            b3.v(this, z10, i10);
        }

        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            b3.w(this, mediaMetadata);
        }

        public /* synthetic */ void onPositionDiscontinuity(int i10) {
            b3.x(this, i10);
        }

        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
            b3.y(this, positionInfo, positionInfo2, i10);
        }

        public /* synthetic */ void onRenderedFirstFrame() {
            b3.z(this);
        }

        public /* synthetic */ void onRepeatModeChanged(int i10) {
            b3.A(this, i10);
        }

        public /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            b3.B(this, j10);
        }

        public /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            b3.C(this, j10);
        }

        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            b3.D(this, z10);
        }

        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            b3.E(this, z10);
        }

        public /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            b3.F(this, i10, i11);
        }

        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i10) {
            b3.G(this, timeline, i10);
        }

        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            b3.H(this, trackSelectionParameters);
        }

        public /* synthetic */ void onTracksChanged(Tracks tracks) {
            b3.I(this, tracks);
        }

        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            b3.J(this, videoSize);
        }

        public /* synthetic */ void onVolumeChanged(float f10) {
            b3.K(this, f10);
        }
    }

    @Documented
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Priority {
    }

    @Documented
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Visibility {
    }

    protected PlayerNotificationManager(Context context2, String str, int i10, MediaDescriptionAdapter mediaDescriptionAdapter2, @Nullable NotificationListener notificationListener2, @Nullable CustomActionReceiver customActionReceiver2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, @Nullable String str2) {
        Map<String, a0.a> map;
        CustomActionReceiver customActionReceiver3 = customActionReceiver2;
        Context applicationContext = context2.getApplicationContext();
        this.context = applicationContext;
        this.channelId = str;
        this.notificationId = i10;
        this.mediaDescriptionAdapter = mediaDescriptionAdapter2;
        this.notificationListener = notificationListener2;
        this.customActionReceiver = customActionReceiver3;
        this.smallIconResourceId = i11;
        this.groupKey = str2;
        int i19 = instanceIdCounter;
        instanceIdCounter = i19 + 1;
        this.instanceId = i19;
        this.notificationManager = e1.d(applicationContext);
        this.playerListener = new PlayerListener();
        this.notificationBroadcastReceiver = new NotificationBroadcastReceiver();
        this.intentFilter = new IntentFilter();
        this.usePreviousAction = true;
        this.useNextAction = true;
        this.usePlayPauseActions = true;
        this.useRewindAction = true;
        this.useFastForwardAction = true;
        this.colorized = true;
        this.useChronometer = true;
        this.color = 0;
        this.defaults = 0;
        this.priority = -1;
        this.badgeIconType = 1;
        this.visibility = 1;
        Map<String, a0.a> createPlaybackActions = createPlaybackActions(applicationContext, i19, i12, i13, i14, i15, i16, i17, i18);
        this.playbackActions = createPlaybackActions;
        for (String addAction : createPlaybackActions.keySet()) {
            this.intentFilter.addAction(addAction);
        }
        if (customActionReceiver3 != null) {
            map = customActionReceiver3.createCustomActions(applicationContext, this.instanceId);
        } else {
            map = Collections.emptyMap();
        }
        this.customActions = map;
        for (String addAction2 : map.keySet()) {
            this.intentFilter.addAction(addAction2);
        }
        this.dismissPendingIntent = createBroadcastIntent(ACTION_DISMISS, applicationContext, this.instanceId);
        this.intentFilter.addAction(ACTION_DISMISS);
    }

    private static PendingIntent createBroadcastIntent(String str, Context context2, int i10) {
        int i11;
        Intent intent = new Intent(str).setPackage(context2.getPackageName());
        intent.putExtra(EXTRA_INSTANCE_ID, i10);
        if (Util.SDK_INT >= 23) {
            i11 = 201326592;
        } else {
            i11 = C.BUFFER_FLAG_FIRST_SAMPLE;
        }
        return PendingIntent.getBroadcast(context2, i10, intent, i11);
    }

    private static Map<String, a0.a> createPlaybackActions(Context context2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        HashMap hashMap = new HashMap();
        hashMap.put(ACTION_PLAY, new a0.a(i11, (CharSequence) context2.getString(R.string.exo_controls_play_description), createBroadcastIntent(ACTION_PLAY, context2, i10)));
        hashMap.put(ACTION_PAUSE, new a0.a(i12, (CharSequence) context2.getString(R.string.exo_controls_pause_description), createBroadcastIntent(ACTION_PAUSE, context2, i10)));
        hashMap.put(ACTION_STOP, new a0.a(i13, (CharSequence) context2.getString(R.string.exo_controls_stop_description), createBroadcastIntent(ACTION_STOP, context2, i10)));
        hashMap.put(ACTION_REWIND, new a0.a(i14, (CharSequence) context2.getString(R.string.exo_controls_rewind_description), createBroadcastIntent(ACTION_REWIND, context2, i10)));
        hashMap.put(ACTION_FAST_FORWARD, new a0.a(i15, (CharSequence) context2.getString(R.string.exo_controls_fastforward_description), createBroadcastIntent(ACTION_FAST_FORWARD, context2, i10)));
        hashMap.put(ACTION_PREVIOUS, new a0.a(i16, (CharSequence) context2.getString(R.string.exo_controls_previous_description), createBroadcastIntent(ACTION_PREVIOUS, context2, i10)));
        hashMap.put(ACTION_NEXT, new a0.a(i17, (CharSequence) context2.getString(R.string.exo_controls_next_description), createBroadcastIntent(ACTION_NEXT, context2, i10)));
        return hashMap;
    }

    /* access modifiers changed from: private */
    public boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            Player player2 = this.player;
            if (player2 != null) {
                startOrUpdateNotification(player2, (Bitmap) null);
            }
        } else if (i10 != 1) {
            return false;
        } else {
            Player player3 = this.player;
            if (player3 != null && this.isNotificationStarted && this.currentNotificationTag == message.arg1) {
                startOrUpdateNotification(player3, (Bitmap) message.obj);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void postStartOrUpdateNotification() {
        if (!this.mainHandler.hasMessages(0)) {
            this.mainHandler.sendEmptyMessage(0);
        }
    }

    /* access modifiers changed from: private */
    public void postUpdateNotificationBitmap(Bitmap bitmap, int i10) {
        this.mainHandler.obtainMessage(1, i10, -1, bitmap).sendToTarget();
    }

    private static void setLargeIcon(a0.e eVar, @Nullable Bitmap bitmap) {
        eVar.w(bitmap);
    }

    private void startOrUpdateNotification(Player player2, @Nullable Bitmap bitmap) {
        boolean ongoing = getOngoing(player2);
        a0.e createNotification = createNotification(player2, this.builder, ongoing, bitmap);
        this.builder = createNotification;
        boolean z10 = false;
        if (createNotification == null) {
            stopNotification(false);
            return;
        }
        Notification c10 = createNotification.c();
        this.notificationManager.j(this.notificationId, c10);
        if (!this.isNotificationStarted) {
            Util.registerReceiverNotExported(this.context, this.notificationBroadcastReceiver, this.intentFilter);
        }
        NotificationListener notificationListener2 = this.notificationListener;
        if (notificationListener2 != null) {
            int i10 = this.notificationId;
            if (ongoing || !this.isNotificationStarted) {
                z10 = true;
            }
            notificationListener2.onNotificationPosted(i10, c10, z10);
        }
        this.isNotificationStarted = true;
    }

    /* access modifiers changed from: private */
    public void stopNotification(boolean z10) {
        if (this.isNotificationStarted) {
            this.isNotificationStarted = false;
            this.mainHandler.removeMessages(0);
            this.notificationManager.b(this.notificationId);
            this.context.unregisterReceiver(this.notificationBroadcastReceiver);
            NotificationListener notificationListener2 = this.notificationListener;
            if (notificationListener2 != null) {
                notificationListener2.onNotificationCancelled(this.notificationId, z10);
            }
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public a0.e createNotification(Player player2, @Nullable a0.e eVar, boolean z10, @Nullable Bitmap bitmap) {
        a0.a aVar;
        if (player2.getPlaybackState() != 1 || !player2.isCommandAvailable(17) || !player2.getCurrentTimeline().isEmpty()) {
            List<String> actions = getActions(player2);
            ArrayList arrayList = new ArrayList(actions.size());
            for (int i10 = 0; i10 < actions.size(); i10++) {
                String str = actions.get(i10);
                if (this.playbackActions.containsKey(str)) {
                    aVar = this.playbackActions.get(str);
                } else {
                    aVar = this.customActions.get(str);
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
            if (eVar == null || !arrayList.equals(this.builderActions)) {
                eVar = new a0.e(this.context, this.channelId);
                this.builderActions = arrayList;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    eVar.b((a0.a) arrayList.get(i11));
                }
            }
            b bVar = new b();
            MediaSessionCompat.Token token = this.mediaSessionToken;
            if (token != null) {
                bVar.i(token);
            }
            bVar.j(getActionIndicesForCompactView(actions, player2));
            bVar.k(!z10);
            bVar.h(this.dismissPendingIntent);
            eVar.I(bVar);
            eVar.s(this.dismissPendingIntent);
            eVar.i(this.badgeIconType).A(z10).l(this.color).m(this.colorized).G(this.smallIconResourceId).N(this.visibility).C(this.priority).r(this.defaults);
            if (Util.SDK_INT < 21 || !this.useChronometer || !player2.isCommandAvailable(16) || !player2.isPlaying() || player2.isPlayingAd() || player2.isCurrentMediaItemDynamic() || player2.getPlaybackParameters().speed != 1.0f) {
                eVar.F(false).L(false);
            } else {
                eVar.O(System.currentTimeMillis() - player2.getContentPosition()).F(true).L(true);
            }
            eVar.p(this.mediaDescriptionAdapter.getCurrentContentTitle(player2));
            eVar.o(this.mediaDescriptionAdapter.getCurrentContentText(player2));
            eVar.J(this.mediaDescriptionAdapter.getCurrentSubText(player2));
            if (bitmap == null) {
                MediaDescriptionAdapter mediaDescriptionAdapter2 = this.mediaDescriptionAdapter;
                int i12 = this.currentNotificationTag + 1;
                this.currentNotificationTag = i12;
                bitmap = mediaDescriptionAdapter2.getCurrentLargeIcon(player2, new BitmapCallback(i12));
            }
            setLargeIcon(eVar, bitmap);
            eVar.n(this.mediaDescriptionAdapter.createCurrentContentIntent(player2));
            String str2 = this.groupKey;
            if (str2 != null) {
                eVar.v(str2);
            }
            eVar.B(true);
            return eVar;
        }
        this.builderActions = null;
        return null;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int[] getActionIndicesForCompactView(java.util.List<java.lang.String> r7, com.google.android.exoplayer2.Player r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com.google.android.exoplayer.pause"
            int r0 = r7.indexOf(r0)
            java.lang.String r1 = "com.google.android.exoplayer.play"
            int r1 = r7.indexOf(r1)
            boolean r2 = r6.usePreviousActionInCompactView
            r3 = -1
            if (r2 == 0) goto L_0x0018
            java.lang.String r2 = "com.google.android.exoplayer.prev"
            int r2 = r7.indexOf(r2)
            goto L_0x0024
        L_0x0018:
            boolean r2 = r6.useRewindActionInCompactView
            if (r2 == 0) goto L_0x0023
            java.lang.String r2 = "com.google.android.exoplayer.rewind"
            int r2 = r7.indexOf(r2)
            goto L_0x0024
        L_0x0023:
            r2 = -1
        L_0x0024:
            boolean r4 = r6.useNextActionInCompactView
            if (r4 == 0) goto L_0x002f
            java.lang.String r4 = "com.google.android.exoplayer.next"
            int r7 = r7.indexOf(r4)
            goto L_0x003b
        L_0x002f:
            boolean r4 = r6.useFastForwardActionInCompactView
            if (r4 == 0) goto L_0x003a
            java.lang.String r4 = "com.google.android.exoplayer.ffwd"
            int r7 = r7.indexOf(r4)
            goto L_0x003b
        L_0x003a:
            r7 = -1
        L_0x003b:
            r4 = 3
            int[] r4 = new int[r4]
            r5 = 0
            if (r2 == r3) goto L_0x0044
            r4[r5] = r2
            r5 = 1
        L_0x0044:
            boolean r8 = com.google.android.exoplayer2.util.Util.shouldShowPlayButton(r8)
            if (r0 == r3) goto L_0x0052
            if (r8 != 0) goto L_0x0052
            int r8 = r5 + 1
            r4[r5] = r0
        L_0x0050:
            r5 = r8
            goto L_0x005b
        L_0x0052:
            if (r1 == r3) goto L_0x005b
            if (r8 == 0) goto L_0x005b
            int r8 = r5 + 1
            r4[r5] = r1
            goto L_0x0050
        L_0x005b:
            if (r7 == r3) goto L_0x0062
            int r8 = r5 + 1
            r4[r5] = r7
            r5 = r8
        L_0x0062:
            int[] r7 = java.util.Arrays.copyOf(r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerNotificationManager.getActionIndicesForCompactView(java.util.List, com.google.android.exoplayer2.Player):int[]");
    }

    /* access modifiers changed from: protected */
    public List<String> getActions(Player player2) {
        boolean isCommandAvailable = player2.isCommandAvailable(7);
        boolean isCommandAvailable2 = player2.isCommandAvailable(11);
        boolean isCommandAvailable3 = player2.isCommandAvailable(12);
        boolean isCommandAvailable4 = player2.isCommandAvailable(9);
        ArrayList arrayList = new ArrayList();
        if (this.usePreviousAction && isCommandAvailable) {
            arrayList.add(ACTION_PREVIOUS);
        }
        if (this.useRewindAction && isCommandAvailable2) {
            arrayList.add(ACTION_REWIND);
        }
        if (this.usePlayPauseActions) {
            if (Util.shouldShowPlayButton(player2)) {
                arrayList.add(ACTION_PLAY);
            } else {
                arrayList.add(ACTION_PAUSE);
            }
        }
        if (this.useFastForwardAction && isCommandAvailable3) {
            arrayList.add(ACTION_FAST_FORWARD);
        }
        if (this.useNextAction && isCommandAvailable4) {
            arrayList.add(ACTION_NEXT);
        }
        CustomActionReceiver customActionReceiver2 = this.customActionReceiver;
        if (customActionReceiver2 != null) {
            arrayList.addAll(customActionReceiver2.getCustomActions(player2));
        }
        if (this.useStopAction) {
            arrayList.add(ACTION_STOP);
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public boolean getOngoing(Player player2) {
        int playbackState = player2.getPlaybackState();
        if ((playbackState == 2 || playbackState == 3) && player2.getPlayWhenReady()) {
            return true;
        }
        return false;
    }

    public final void invalidate() {
        if (this.isNotificationStarted) {
            postStartOrUpdateNotification();
        }
    }

    public final void setBadgeIconType(int i10) {
        if (this.badgeIconType != i10) {
            if (i10 == 0 || i10 == 1 || i10 == 2) {
                this.badgeIconType = i10;
                invalidate();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public final void setColor(int i10) {
        if (this.color != i10) {
            this.color = i10;
            invalidate();
        }
    }

    public final void setColorized(boolean z10) {
        if (this.colorized != z10) {
            this.colorized = z10;
            invalidate();
        }
    }

    public final void setDefaults(int i10) {
        if (this.defaults != i10) {
            this.defaults = i10;
            invalidate();
        }
    }

    public final void setMediaSessionToken(MediaSessionCompat.Token token) {
        if (!Util.areEqual(this.mediaSessionToken, token)) {
            this.mediaSessionToken = token;
            invalidate();
        }
    }

    public final void setPlayer(@Nullable Player player2) {
        boolean z10;
        boolean z11 = true;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        Assertions.checkState(z10);
        if (!(player2 == null || player2.getApplicationLooper() == Looper.getMainLooper())) {
            z11 = false;
        }
        Assertions.checkArgument(z11);
        Player player3 = this.player;
        if (player3 != player2) {
            if (player3 != null) {
                player3.removeListener(this.playerListener);
                if (player2 == null) {
                    stopNotification(false);
                }
            }
            this.player = player2;
            if (player2 != null) {
                player2.addListener(this.playerListener);
                postStartOrUpdateNotification();
            }
        }
    }

    public final void setPriority(int i10) {
        if (this.priority != i10) {
            if (i10 == -2 || i10 == -1 || i10 == 0 || i10 == 1 || i10 == 2) {
                this.priority = i10;
                invalidate();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public final void setSmallIcon(int i10) {
        if (this.smallIconResourceId != i10) {
            this.smallIconResourceId = i10;
            invalidate();
        }
    }

    public final void setUseChronometer(boolean z10) {
        if (this.useChronometer != z10) {
            this.useChronometer = z10;
            invalidate();
        }
    }

    public final void setUseFastForwardAction(boolean z10) {
        if (this.useFastForwardAction != z10) {
            this.useFastForwardAction = z10;
            invalidate();
        }
    }

    public final void setUseFastForwardActionInCompactView(boolean z10) {
        if (this.useFastForwardActionInCompactView != z10) {
            this.useFastForwardActionInCompactView = z10;
            if (z10) {
                this.useNextActionInCompactView = false;
            }
            invalidate();
        }
    }

    public final void setUseNextAction(boolean z10) {
        if (this.useNextAction != z10) {
            this.useNextAction = z10;
            invalidate();
        }
    }

    public final void setUseNextActionInCompactView(boolean z10) {
        if (this.useNextActionInCompactView != z10) {
            this.useNextActionInCompactView = z10;
            if (z10) {
                this.useFastForwardActionInCompactView = false;
            }
            invalidate();
        }
    }

    public final void setUsePlayPauseActions(boolean z10) {
        if (this.usePlayPauseActions != z10) {
            this.usePlayPauseActions = z10;
            invalidate();
        }
    }

    public final void setUsePreviousAction(boolean z10) {
        if (this.usePreviousAction != z10) {
            this.usePreviousAction = z10;
            invalidate();
        }
    }

    public final void setUsePreviousActionInCompactView(boolean z10) {
        if (this.usePreviousActionInCompactView != z10) {
            this.usePreviousActionInCompactView = z10;
            if (z10) {
                this.useRewindActionInCompactView = false;
            }
            invalidate();
        }
    }

    public final void setUseRewindAction(boolean z10) {
        if (this.useRewindAction != z10) {
            this.useRewindAction = z10;
            invalidate();
        }
    }

    public final void setUseRewindActionInCompactView(boolean z10) {
        if (this.useRewindActionInCompactView != z10) {
            this.useRewindActionInCompactView = z10;
            if (z10) {
                this.usePreviousActionInCompactView = false;
            }
            invalidate();
        }
    }

    public final void setUseStopAction(boolean z10) {
        if (this.useStopAction != z10) {
            this.useStopAction = z10;
            invalidate();
        }
    }

    public final void setVisibility(int i10) {
        if (this.visibility != i10) {
            if (i10 == -1 || i10 == 0 || i10 == 1) {
                this.visibility = i10;
                invalidate();
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static class Builder {
        protected int channelDescriptionResourceId;
        protected final String channelId;
        protected int channelImportance;
        protected int channelNameResourceId;
        protected final Context context;
        @Nullable
        protected CustomActionReceiver customActionReceiver;
        protected int fastForwardActionIconResourceId;
        @Nullable
        protected String groupKey;
        protected MediaDescriptionAdapter mediaDescriptionAdapter;
        protected int nextActionIconResourceId;
        protected final int notificationId;
        @Nullable
        protected NotificationListener notificationListener;
        protected int pauseActionIconResourceId;
        protected int playActionIconResourceId;
        protected int previousActionIconResourceId;
        protected int rewindActionIconResourceId;
        protected int smallIconResourceId;
        protected int stopActionIconResourceId;

        @Deprecated
        public Builder(Context context2, int i10, String str, MediaDescriptionAdapter mediaDescriptionAdapter2) {
            this(context2, i10, str);
            this.mediaDescriptionAdapter = mediaDescriptionAdapter2;
        }

        public PlayerNotificationManager build() {
            int i10 = this.channelNameResourceId;
            if (i10 != 0) {
                NotificationUtil.createNotificationChannel(this.context, this.channelId, i10, this.channelDescriptionResourceId, this.channelImportance);
            }
            Context context2 = this.context;
            String str = this.channelId;
            int i11 = this.notificationId;
            MediaDescriptionAdapter mediaDescriptionAdapter2 = this.mediaDescriptionAdapter;
            NotificationListener notificationListener2 = this.notificationListener;
            CustomActionReceiver customActionReceiver2 = this.customActionReceiver;
            int i12 = this.smallIconResourceId;
            int i13 = this.playActionIconResourceId;
            int i14 = this.pauseActionIconResourceId;
            int i15 = this.stopActionIconResourceId;
            int i16 = this.rewindActionIconResourceId;
            int i17 = this.fastForwardActionIconResourceId;
            return new PlayerNotificationManager(context2, str, i11, mediaDescriptionAdapter2, notificationListener2, customActionReceiver2, i12, i13, i14, i15, i16, i17, this.previousActionIconResourceId, this.nextActionIconResourceId, this.groupKey);
        }

        public Builder setChannelDescriptionResourceId(int i10) {
            this.channelDescriptionResourceId = i10;
            return this;
        }

        public Builder setChannelImportance(int i10) {
            this.channelImportance = i10;
            return this;
        }

        public Builder setChannelNameResourceId(int i10) {
            this.channelNameResourceId = i10;
            return this;
        }

        public Builder setCustomActionReceiver(CustomActionReceiver customActionReceiver2) {
            this.customActionReceiver = customActionReceiver2;
            return this;
        }

        public Builder setFastForwardActionIconResourceId(int i10) {
            this.fastForwardActionIconResourceId = i10;
            return this;
        }

        public Builder setGroup(String str) {
            this.groupKey = str;
            return this;
        }

        public Builder setMediaDescriptionAdapter(MediaDescriptionAdapter mediaDescriptionAdapter2) {
            this.mediaDescriptionAdapter = mediaDescriptionAdapter2;
            return this;
        }

        public Builder setNextActionIconResourceId(int i10) {
            this.nextActionIconResourceId = i10;
            return this;
        }

        public Builder setNotificationListener(NotificationListener notificationListener2) {
            this.notificationListener = notificationListener2;
            return this;
        }

        public Builder setPauseActionIconResourceId(int i10) {
            this.pauseActionIconResourceId = i10;
            return this;
        }

        public Builder setPlayActionIconResourceId(int i10) {
            this.playActionIconResourceId = i10;
            return this;
        }

        public Builder setPreviousActionIconResourceId(int i10) {
            this.previousActionIconResourceId = i10;
            return this;
        }

        public Builder setRewindActionIconResourceId(int i10) {
            this.rewindActionIconResourceId = i10;
            return this;
        }

        public Builder setSmallIconResourceId(int i10) {
            this.smallIconResourceId = i10;
            return this;
        }

        public Builder setStopActionIconResourceId(int i10) {
            this.stopActionIconResourceId = i10;
            return this;
        }

        public Builder(Context context2, int i10, String str) {
            Assertions.checkArgument(i10 > 0);
            this.context = context2;
            this.notificationId = i10;
            this.channelId = str;
            this.channelImportance = 2;
            this.mediaDescriptionAdapter = new DefaultMediaDescriptionAdapter((PendingIntent) null);
            this.smallIconResourceId = R.drawable.exo_notification_small_icon;
            this.playActionIconResourceId = R.drawable.exo_notification_play;
            this.pauseActionIconResourceId = R.drawable.exo_notification_pause;
            this.stopActionIconResourceId = R.drawable.exo_notification_stop;
            this.rewindActionIconResourceId = R.drawable.exo_notification_rewind;
            this.fastForwardActionIconResourceId = R.drawable.exo_notification_fastforward;
            this.previousActionIconResourceId = R.drawable.exo_notification_previous;
            this.nextActionIconResourceId = R.drawable.exo_notification_next;
        }
    }
}
