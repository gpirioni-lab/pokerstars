package com.google.android.exoplayer2.analytics;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.PlaybackSessionManager;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

@Deprecated
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {
    public static final Supplier<String> DEFAULT_SESSION_ID_GENERATOR = new s1();
    private static final Random RANDOM = new Random();
    private static final int SESSION_ID_LENGTH = 12;
    @Nullable
    private String currentSessionId;
    private Timeline currentTimeline;
    private long lastRemovedCurrentWindowSequenceNumber;
    private PlaybackSessionManager.Listener listener;
    /* access modifiers changed from: private */
    public final Timeline.Period period;
    private final Supplier<String> sessionIdGenerator;
    private final HashMap<String, SessionDescriptor> sessions;
    /* access modifiers changed from: private */
    public final Timeline.Window window;

    private final class SessionDescriptor {
        /* access modifiers changed from: private */
        public MediaSource.MediaPeriodId adMediaPeriodId;
        /* access modifiers changed from: private */
        public boolean isActive;
        /* access modifiers changed from: private */
        public boolean isCreated;
        /* access modifiers changed from: private */
        public final String sessionId;
        /* access modifiers changed from: private */
        public int windowIndex;
        /* access modifiers changed from: private */
        public long windowSequenceNumber;

        public SessionDescriptor(String str, int i10, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            long j10;
            this.sessionId = str;
            this.windowIndex = i10;
            if (mediaPeriodId == null) {
                j10 = -1;
            } else {
                j10 = mediaPeriodId.windowSequenceNumber;
            }
            this.windowSequenceNumber = j10;
            if (mediaPeriodId != null && mediaPeriodId.isAd()) {
                this.adMediaPeriodId = mediaPeriodId;
            }
        }

        private int resolveWindowIndexToNewTimeline(Timeline timeline, Timeline timeline2, int i10) {
            if (i10 < timeline.getWindowCount()) {
                timeline.getWindow(i10, DefaultPlaybackSessionManager.this.window);
                for (int i11 = DefaultPlaybackSessionManager.this.window.firstPeriodIndex; i11 <= DefaultPlaybackSessionManager.this.window.lastPeriodIndex; i11++) {
                    int indexOfPeriod = timeline2.getIndexOfPeriod(timeline.getUidOfPeriod(i11));
                    if (indexOfPeriod != -1) {
                        return timeline2.getPeriod(indexOfPeriod, DefaultPlaybackSessionManager.this.period).windowIndex;
                    }
                }
                return -1;
            } else if (i10 < timeline2.getWindowCount()) {
                return i10;
            } else {
                return -1;
            }
        }

        public boolean belongsToSession(int i10, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId != null) {
                MediaSource.MediaPeriodId mediaPeriodId2 = this.adMediaPeriodId;
                if (mediaPeriodId2 == null) {
                    if (mediaPeriodId.isAd() || mediaPeriodId.windowSequenceNumber != this.windowSequenceNumber) {
                        return false;
                    }
                    return true;
                } else if (mediaPeriodId.windowSequenceNumber == mediaPeriodId2.windowSequenceNumber && mediaPeriodId.adGroupIndex == mediaPeriodId2.adGroupIndex && mediaPeriodId.adIndexInAdGroup == mediaPeriodId2.adIndexInAdGroup) {
                    return true;
                } else {
                    return false;
                }
            } else if (i10 == this.windowIndex) {
                return true;
            } else {
                return false;
            }
        }

        public boolean isFinishedAtEventTime(AnalyticsListener.EventTime eventTime) {
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.mediaPeriodId;
            if (mediaPeriodId != null) {
                long j10 = this.windowSequenceNumber;
                if (j10 == -1) {
                    return false;
                }
                if (mediaPeriodId.windowSequenceNumber > j10) {
                    return true;
                }
                if (this.adMediaPeriodId == null) {
                    return false;
                }
                int indexOfPeriod = eventTime.timeline.getIndexOfPeriod(mediaPeriodId.periodUid);
                int indexOfPeriod2 = eventTime.timeline.getIndexOfPeriod(this.adMediaPeriodId.periodUid);
                MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.mediaPeriodId;
                if (mediaPeriodId2.windowSequenceNumber < this.adMediaPeriodId.windowSequenceNumber || indexOfPeriod < indexOfPeriod2) {
                    return false;
                }
                if (indexOfPeriod > indexOfPeriod2) {
                    return true;
                }
                if (mediaPeriodId2.isAd()) {
                    MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.mediaPeriodId;
                    int i10 = mediaPeriodId3.adGroupIndex;
                    int i11 = mediaPeriodId3.adIndexInAdGroup;
                    MediaSource.MediaPeriodId mediaPeriodId4 = this.adMediaPeriodId;
                    int i12 = mediaPeriodId4.adGroupIndex;
                    if (i10 > i12) {
                        return true;
                    }
                    if (i10 != i12 || i11 <= mediaPeriodId4.adIndexInAdGroup) {
                        return false;
                    }
                    return true;
                }
                int i13 = eventTime.mediaPeriodId.nextAdGroupIndex;
                if (i13 == -1 || i13 > this.adMediaPeriodId.adGroupIndex) {
                    return true;
                }
                return false;
            } else if (this.windowIndex != eventTime.windowIndex) {
                return true;
            } else {
                return false;
            }
        }

        public void maybeSetWindowSequenceNumber(int i10, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.windowSequenceNumber == -1 && i10 == this.windowIndex && mediaPeriodId != null && mediaPeriodId.windowSequenceNumber >= DefaultPlaybackSessionManager.this.getMinWindowSequenceNumber()) {
                this.windowSequenceNumber = mediaPeriodId.windowSequenceNumber;
            }
        }

        public boolean tryResolvingToNewTimeline(Timeline timeline, Timeline timeline2) {
            int resolveWindowIndexToNewTimeline = resolveWindowIndexToNewTimeline(timeline, timeline2, this.windowIndex);
            this.windowIndex = resolveWindowIndexToNewTimeline;
            if (resolveWindowIndexToNewTimeline == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = this.adMediaPeriodId;
            if (mediaPeriodId != null && timeline2.getIndexOfPeriod(mediaPeriodId.periodUid) == -1) {
                return false;
            }
            return true;
        }
    }

    public DefaultPlaybackSessionManager() {
        this(DEFAULT_SESSION_ID_GENERATOR);
    }

    private void clearCurrentSession(SessionDescriptor sessionDescriptor) {
        if (sessionDescriptor.windowSequenceNumber != -1) {
            this.lastRemovedCurrentWindowSequenceNumber = sessionDescriptor.windowSequenceNumber;
        }
        this.currentSessionId = null;
    }

    /* access modifiers changed from: private */
    public static String generateDefaultSessionId() {
        byte[] bArr = new byte[12];
        RANDOM.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* access modifiers changed from: private */
    public long getMinWindowSequenceNumber() {
        SessionDescriptor sessionDescriptor = this.sessions.get(this.currentSessionId);
        if (sessionDescriptor == null || sessionDescriptor.windowSequenceNumber == -1) {
            return this.lastRemovedCurrentWindowSequenceNumber + 1;
        }
        return sessionDescriptor.windowSequenceNumber;
    }

    private SessionDescriptor getOrAddSession(int i10, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        int i11;
        SessionDescriptor sessionDescriptor = null;
        long j10 = Long.MAX_VALUE;
        for (SessionDescriptor next : this.sessions.values()) {
            next.maybeSetWindowSequenceNumber(i10, mediaPeriodId);
            if (next.belongsToSession(i10, mediaPeriodId)) {
                long access$100 = next.windowSequenceNumber;
                if (access$100 == -1 || access$100 < j10) {
                    sessionDescriptor = next;
                    j10 = access$100;
                } else if (!(i11 != 0 || ((SessionDescriptor) Util.castNonNull(sessionDescriptor)).adMediaPeriodId == null || next.adMediaPeriodId == null)) {
                    sessionDescriptor = next;
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = this.sessionIdGenerator.get();
        SessionDescriptor sessionDescriptor2 = new SessionDescriptor(str, i10, mediaPeriodId);
        this.sessions.put(str, sessionDescriptor2);
        return sessionDescriptor2;
    }

    private void updateCurrentSession(AnalyticsListener.EventTime eventTime) {
        if (eventTime.timeline.isEmpty()) {
            String str = this.currentSessionId;
            if (str != null) {
                clearCurrentSession((SessionDescriptor) Assertions.checkNotNull(this.sessions.get(str)));
                return;
            }
            return;
        }
        SessionDescriptor sessionDescriptor = this.sessions.get(this.currentSessionId);
        SessionDescriptor orAddSession = getOrAddSession(eventTime.windowIndex, eventTime.mediaPeriodId);
        this.currentSessionId = orAddSession.sessionId;
        updateSessions(eventTime);
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.mediaPeriodId;
        if (mediaPeriodId != null && mediaPeriodId.isAd()) {
            if (sessionDescriptor == null || sessionDescriptor.windowSequenceNumber != eventTime.mediaPeriodId.windowSequenceNumber || sessionDescriptor.adMediaPeriodId == null || sessionDescriptor.adMediaPeriodId.adGroupIndex != eventTime.mediaPeriodId.adGroupIndex || sessionDescriptor.adMediaPeriodId.adIndexInAdGroup != eventTime.mediaPeriodId.adIndexInAdGroup) {
                MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.mediaPeriodId;
                this.listener.onAdPlaybackStarted(eventTime, getOrAddSession(eventTime.windowIndex, new MediaSource.MediaPeriodId(mediaPeriodId2.periodUid, mediaPeriodId2.windowSequenceNumber)).sessionId, orAddSession.sessionId);
            }
        }
    }

    public synchronized boolean belongsToSession(AnalyticsListener.EventTime eventTime, String str) {
        SessionDescriptor sessionDescriptor = this.sessions.get(str);
        if (sessionDescriptor == null) {
            return false;
        }
        sessionDescriptor.maybeSetWindowSequenceNumber(eventTime.windowIndex, eventTime.mediaPeriodId);
        return sessionDescriptor.belongsToSession(eventTime.windowIndex, eventTime.mediaPeriodId);
    }

    public synchronized void finishAllSessions(AnalyticsListener.EventTime eventTime) {
        PlaybackSessionManager.Listener listener2;
        String str = this.currentSessionId;
        if (str != null) {
            clearCurrentSession((SessionDescriptor) Assertions.checkNotNull(this.sessions.get(str)));
        }
        Iterator<SessionDescriptor> it = this.sessions.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            it.remove();
            if (next.isCreated && (listener2 = this.listener) != null) {
                listener2.onSessionFinished(eventTime, next.sessionId, false);
            }
        }
    }

    @Nullable
    public synchronized String getActiveSessionId() {
        return this.currentSessionId;
    }

    public synchronized String getSessionForMediaPeriodId(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        return getOrAddSession(timeline.getPeriodByUid(mediaPeriodId.periodUid, this.period).windowIndex, mediaPeriodId).sessionId;
    }

    public void setListener(PlaybackSessionManager.Listener listener2) {
        this.listener = listener2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0111, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void updateSessions(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r25) {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            monitor-enter(r24)
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r2 = r1.listener     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.Timeline r2 = r0.timeline     // Catch:{ all -> 0x0112 }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0112 }
            if (r2 == 0) goto L_0x0014
            monitor-exit(r24)
            return
        L_0x0014:
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.mediaPeriodId     // Catch:{ all -> 0x0112 }
            if (r2 == 0) goto L_0x0044
            long r2 = r2.windowSequenceNumber     // Catch:{ all -> 0x0112 }
            long r4 = r24.getMinWindowSequenceNumber()     // Catch:{ all -> 0x0112 }
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x0024
            monitor-exit(r24)
            return
        L_0x0024:
            java.util.HashMap<java.lang.String, com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r2 = r1.sessions     // Catch:{ all -> 0x0112 }
            java.lang.String r3 = r1.currentSessionId     // Catch:{ all -> 0x0112 }
            java.lang.Object r2 = r2.get(r3)     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r2 = (com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r2     // Catch:{ all -> 0x0112 }
            if (r2 == 0) goto L_0x0044
            long r3 = r2.windowSequenceNumber     // Catch:{ all -> 0x0112 }
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0044
            int r2 = r2.windowIndex     // Catch:{ all -> 0x0112 }
            int r3 = r0.windowIndex     // Catch:{ all -> 0x0112 }
            if (r2 == r3) goto L_0x0044
            monitor-exit(r24)
            return
        L_0x0044:
            int r2 = r0.windowIndex     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r0.mediaPeriodId     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r2 = r1.getOrAddSession(r2, r3)     // Catch:{ all -> 0x0112 }
            java.lang.String r3 = r1.currentSessionId     // Catch:{ all -> 0x0112 }
            if (r3 != 0) goto L_0x0056
            java.lang.String r3 = r2.sessionId     // Catch:{ all -> 0x0112 }
            r1.currentSessionId = r3     // Catch:{ all -> 0x0112 }
        L_0x0056:
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r0.mediaPeriodId     // Catch:{ all -> 0x0112 }
            r4 = 1
            if (r3 == 0) goto L_0x00d3
            boolean r3 = r3.isAd()     // Catch:{ all -> 0x0112 }
            if (r3 == 0) goto L_0x00d3
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r10 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r0.mediaPeriodId     // Catch:{ all -> 0x0112 }
            java.lang.Object r5 = r3.periodUid     // Catch:{ all -> 0x0112 }
            long r6 = r3.windowSequenceNumber     // Catch:{ all -> 0x0112 }
            int r3 = r3.adGroupIndex     // Catch:{ all -> 0x0112 }
            r10.<init>(r5, r6, r3)     // Catch:{ all -> 0x0112 }
            int r3 = r0.windowIndex     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r3 = r1.getOrAddSession(r3, r10)     // Catch:{ all -> 0x0112 }
            boolean r5 = r3.isCreated     // Catch:{ all -> 0x0112 }
            if (r5 != 0) goto L_0x00d3
            boolean unused = r3.isCreated = r4     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.Timeline r5 = r0.timeline     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r0.mediaPeriodId     // Catch:{ all -> 0x0112 }
            java.lang.Object r6 = r6.periodUid     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.Timeline$Period r7 = r1.period     // Catch:{ all -> 0x0112 }
            r5.getPeriodByUid(r6, r7)     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.Timeline$Period r5 = r1.period     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r0.mediaPeriodId     // Catch:{ all -> 0x0112 }
            int r6 = r6.adGroupIndex     // Catch:{ all -> 0x0112 }
            long r5 = r5.getAdGroupTimeUs(r6)     // Catch:{ all -> 0x0112 }
            long r5 = com.google.android.exoplayer2.util.Util.usToMs(r5)     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.Timeline$Period r7 = r1.period     // Catch:{ all -> 0x0112 }
            long r7 = r7.getPositionInWindowMs()     // Catch:{ all -> 0x0112 }
            long r5 = r5 + r7
            r7 = 0
            long r11 = java.lang.Math.max(r7, r5)     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime r15 = new com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime     // Catch:{ all -> 0x0112 }
            long r6 = r0.realtimeMs     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.Timeline r8 = r0.timeline     // Catch:{ all -> 0x0112 }
            int r9 = r0.windowIndex     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.Timeline r13 = r0.currentTimeline     // Catch:{ all -> 0x0112 }
            int r14 = r0.currentWindowIndex     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r0.currentMediaPeriodId     // Catch:{ all -> 0x0112 }
            r16 = r5
            long r4 = r0.currentPlaybackPositionMs     // Catch:{ all -> 0x0112 }
            r20 = r2
            r21 = r3
            long r2 = r0.totalBufferedDurationMs     // Catch:{ all -> 0x0112 }
            r22 = r4
            r4 = r16
            r16 = r22
            r5 = r15
            r0 = r15
            r15 = r4
            r18 = r2
            r5.<init>(r6, r8, r9, r10, r11, r13, r14, r15, r16, r18)     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r2 = r1.listener     // Catch:{ all -> 0x0112 }
            java.lang.String r3 = r21.sessionId     // Catch:{ all -> 0x0112 }
            r2.onSessionCreated(r0, r3)     // Catch:{ all -> 0x0112 }
            goto L_0x00d5
        L_0x00d3:
            r20 = r2
        L_0x00d5:
            boolean r0 = r20.isCreated     // Catch:{ all -> 0x0112 }
            if (r0 != 0) goto L_0x00ed
            r0 = r20
            r2 = 1
            boolean unused = r0.isCreated = r2     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r2 = r1.listener     // Catch:{ all -> 0x0112 }
            java.lang.String r3 = r0.sessionId     // Catch:{ all -> 0x0112 }
            r4 = r25
            r2.onSessionCreated(r4, r3)     // Catch:{ all -> 0x0112 }
            goto L_0x00f1
        L_0x00ed:
            r4 = r25
            r0 = r20
        L_0x00f1:
            java.lang.String r2 = r0.sessionId     // Catch:{ all -> 0x0112 }
            java.lang.String r3 = r1.currentSessionId     // Catch:{ all -> 0x0112 }
            boolean r2 = r2.equals(r3)     // Catch:{ all -> 0x0112 }
            if (r2 == 0) goto L_0x0110
            boolean r2 = r0.isActive     // Catch:{ all -> 0x0112 }
            if (r2 != 0) goto L_0x0110
            r2 = 1
            boolean unused = r0.isActive = r2     // Catch:{ all -> 0x0112 }
            com.google.android.exoplayer2.analytics.PlaybackSessionManager$Listener r2 = r1.listener     // Catch:{ all -> 0x0112 }
            java.lang.String r0 = r0.sessionId     // Catch:{ all -> 0x0112 }
            r2.onSessionActive(r4, r0)     // Catch:{ all -> 0x0112 }
        L_0x0110:
            monitor-exit(r24)
            return
        L_0x0112:
            r0 = move-exception
            monitor-exit(r24)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.analytics.DefaultPlaybackSessionManager.updateSessions(com.google.android.exoplayer2.analytics.AnalyticsListener$EventTime):void");
    }

    public synchronized void updateSessionsWithDiscontinuity(AnalyticsListener.EventTime eventTime, int i10) {
        boolean z10;
        boolean z11;
        Assertions.checkNotNull(this.listener);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Iterator<SessionDescriptor> it = this.sessions.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            if (next.isFinishedAtEventTime(eventTime)) {
                it.remove();
                if (next.isCreated) {
                    boolean equals = next.sessionId.equals(this.currentSessionId);
                    if (!z10 || !equals || !next.isActive) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (equals) {
                        clearCurrentSession(next);
                    }
                    this.listener.onSessionFinished(eventTime, next.sessionId, z11);
                }
            }
        }
        updateCurrentSession(eventTime);
    }

    public synchronized void updateSessionsWithTimelineChange(AnalyticsListener.EventTime eventTime) {
        Assertions.checkNotNull(this.listener);
        Timeline timeline = this.currentTimeline;
        this.currentTimeline = eventTime.timeline;
        Iterator<SessionDescriptor> it = this.sessions.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            if (!next.tryResolvingToNewTimeline(timeline, this.currentTimeline) || next.isFinishedAtEventTime(eventTime)) {
                it.remove();
                if (next.isCreated) {
                    if (next.sessionId.equals(this.currentSessionId)) {
                        clearCurrentSession(next);
                    }
                    this.listener.onSessionFinished(eventTime, next.sessionId, false);
                }
            }
        }
        updateCurrentSession(eventTime);
    }

    public DefaultPlaybackSessionManager(Supplier<String> supplier) {
        this.sessionIdGenerator = supplier;
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        this.sessions = new HashMap<>();
        this.currentTimeline = Timeline.EMPTY;
        this.lastRemovedCurrentWindowSequenceNumber = -1;
    }
}
