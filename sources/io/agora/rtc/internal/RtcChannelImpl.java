package io.agora.rtc.internal;

import io.agora.rtc.IMetadataObserver;
import io.agora.rtc.RtcChannel;
import io.agora.rtc.internal.RtcEngineMessage;
import io.agora.rtc.live.LiveInjectStreamConfig;
import io.agora.rtc.mediaio.AgoraDefaultRender;
import io.agora.rtc.mediaio.IVideoSink;
import io.agora.rtc.models.ChannelMediaOptions;
import io.agora.rtc.models.ClientRoleOptions;
import io.agora.rtc.models.DataStreamConfig;

public class RtcChannelImpl extends RtcChannel {
    private boolean mInitialized = false;
    private boolean mJoined = false;
    private long mNativeHandle = 0;
    private RtcEngineImpl mRtcEngineImpl = null;

    private native int nativeRtcChannelAddInjectStreamUrl(long j10, String str, byte[] bArr);

    private native int nativeRtcChannelAddPublishStreamUrl(long j10, String str, boolean z10);

    private native int nativeRtcChannelAddRemoteVideoRender(long j10, int i10, IVideoSink iVideoSink, int i11);

    private native int nativeRtcChannelAdjustUserPlaybackSignalVolume(long j10, int i10, int i11);

    private native String nativeRtcChannelChannelId(long j10);

    private native int nativeRtcChannelCreateDataStream(long j10, boolean z10, boolean z11);

    private native int nativeRtcChannelCreateDataStream2(long j10, boolean z10, boolean z11);

    private native int nativeRtcChannelEnableEncryption(long j10, boolean z10, int i10, String str, byte[] bArr);

    private native int nativeRtcChannelEnableRemoteSuperResolution(long j10, int i10, boolean z10);

    private native String nativeRtcChannelGetCallId(long j10);

    private native int nativeRtcChannelGetConncetionState(long j10);

    private native int nativeRtcChannelJoinChannel(long j10, String str, String str2, int i10, Object obj);

    private native int nativeRtcChannelJoinChannelWithUserAccount(long j10, String str, String str2, Object obj);

    private native int nativeRtcChannelLeaveChannel(long j10);

    private native int nativeRtcChannelMuteAllRemoteAudioStreams(long j10, boolean z10);

    private native int nativeRtcChannelMuteAllRemoteVideoStreams(long j10, boolean z10);

    private native int nativeRtcChannelMuteLocalAudioStream(long j10, boolean z10);

    private native int nativeRtcChannelMuteLocalVideoStream(long j10, boolean z10);

    private native int nativeRtcChannelMuteRemoteAudioStream(long j10, int i10, boolean z10);

    private native int nativeRtcChannelMuteRemoteVideoStream(long j10, int i10, boolean z10);

    private native int nativeRtcChannelPublish(long j10);

    private native int nativeRtcChannelRegisterMediaMetadataObserver(long j10, Object obj, int i10);

    private native int nativeRtcChannelRemoveInjectStreamUrl(long j10, String str);

    private native int nativeRtcChannelRemovePublishStreamUrl(long j10, String str);

    private native int nativeRtcChannelRenewToken(long j10, String str);

    private native int nativeRtcChannelSendStreamMessage(long j10, int i10, byte[] bArr);

    private native int nativeRtcChannelSetClientRole(long j10, int i10);

    private native int nativeRtcChannelSetClientRoleOptions(long j10, int i10, Object obj);

    private native int nativeRtcChannelSetDefaultMuteAllRemoteAudioStreams(long j10, boolean z10);

    private native int nativeRtcChannelSetDefaultMuteAllRemoteVideoStreams(long j10, boolean z10);

    private native int nativeRtcChannelSetEncryptionMode(long j10, String str);

    private native int nativeRtcChannelSetEncryptionSecret(long j10, String str);

    private native int nativeRtcChannelSetLiveTranscoding(long j10, byte[] bArr);

    private native int nativeRtcChannelSetRemoteDefaultVideoStreamType(long j10, int i10);

    private native int nativeRtcChannelSetRemoteRenderMode(long j10, int i10, int i11);

    private native int nativeRtcChannelSetRemoteRenderModeWithMirrorMode(long j10, int i10, int i11, int i12);

    private native int nativeRtcChannelSetRemoteUserPriority(long j10, int i10, int i11);

    private native int nativeRtcChannelSetRemoteVideoStreamType(long j10, int i10, int i11);

    private native int nativeRtcChannelSetRemoteVoicePosition(long j10, int i10, double d10, double d11);

    private native int nativeRtcChannelStartChannelMediaRelay(long j10, byte[] bArr);

    private native int nativeRtcChannelStopChannelMediaRelay(long j10);

    private native int nativeRtcChannelUnpublish(long j10);

    private native int nativeRtcChannelUpdateChannelMediaRelay(long j10, byte[] bArr);

    public int addInjectStreamUrl(String str, LiveInjectStreamConfig liveInjectStreamConfig) {
        if (!this.mInitialized) {
            return -7;
        }
        if (str == null || liveInjectStreamConfig == null) {
            return -2;
        }
        return nativeRtcChannelAddInjectStreamUrl(this.mNativeHandle, str, new RtcEngineMessage.PInjectStreamConfig().marshall(liveInjectStreamConfig));
    }

    public int addPublishStreamUrl(String str, boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelAddPublishStreamUrl(this.mNativeHandle, str, z10);
    }

    public int adjustUserPlaybackSignalVolume(int i10, int i11) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelAdjustUserPlaybackSignalVolume(this.mNativeHandle, i10, i11);
    }

    public String channelId() {
        if (!this.mInitialized) {
            return "";
        }
        return nativeRtcChannelChannelId(this.mNativeHandle);
    }

    public int createDataStream(boolean z10, boolean z11) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelCreateDataStream(this.mNativeHandle, z10, z11);
    }

    public int destroy() {
        if (!this.mInitialized) {
            return -7;
        }
        int destroyRtcChannel = this.mRtcEngineImpl.destroyRtcChannel(channelId());
        this.mInitialized = false;
        return destroyRtcChannel;
    }

    public int enableEncryption(boolean z10, EncryptionConfig encryptionConfig) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelEnableEncryption(this.mNativeHandle, z10, encryptionConfig.encryptionMode.getValue(), encryptionConfig.encryptionKey, encryptionConfig.encryptionKdfSalt);
    }

    public int enableRemoteSuperResolution(int i10, boolean z10) {
        if (!this.mInitialized) {
            return 1;
        }
        return nativeRtcChannelEnableRemoteSuperResolution(this.mNativeHandle, i10, z10);
    }

    public String getCallId() {
        if (!this.mInitialized) {
            return "";
        }
        return nativeRtcChannelGetCallId(this.mNativeHandle);
    }

    public int getConnectionState() {
        if (!this.mInitialized) {
            return 1;
        }
        return nativeRtcChannelGetConncetionState(this.mNativeHandle);
    }

    public long getNativeHandle() {
        return this.mNativeHandle;
    }

    public boolean hasJoined() {
        return this.mJoined;
    }

    public int initialize(RtcEngineImpl rtcEngineImpl, long j10) {
        this.mRtcEngineImpl = rtcEngineImpl;
        this.mNativeHandle = j10;
        this.mInitialized = true;
        return 0;
    }

    public boolean isInitialized() {
        return this.mInitialized;
    }

    public int joinChannel(String str, String str2, int i10, ChannelMediaOptions channelMediaOptions) {
        if (!this.mInitialized || this.mRtcEngineImpl.getContext() == null) {
            return -7;
        }
        if (channelMediaOptions == null) {
            return -2;
        }
        this.mRtcEngineImpl.onRtcChannelJoinChannel();
        this.mJoined = true;
        return nativeRtcChannelJoinChannel(this.mNativeHandle, str, str2, i10, channelMediaOptions);
    }

    public int joinChannelWithUserAccount(String str, String str2, ChannelMediaOptions channelMediaOptions) {
        if (!this.mInitialized || this.mRtcEngineImpl.getContext() == null) {
            return -7;
        }
        if (channelMediaOptions == null) {
            return -2;
        }
        this.mRtcEngineImpl.onRtcChannelJoinChannel();
        this.mJoined = true;
        return nativeRtcChannelJoinChannelWithUserAccount(this.mNativeHandle, str, str2, channelMediaOptions);
    }

    public int leaveChannel() {
        if (!this.mInitialized) {
            return -7;
        }
        this.mJoined = false;
        this.mRtcEngineImpl.onRtcChannelLeaveChannel();
        return nativeRtcChannelLeaveChannel(this.mNativeHandle);
    }

    public int muteAllRemoteAudioStreams(boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteAllRemoteAudioStreams(this.mNativeHandle, z10);
    }

    public int muteAllRemoteVideoStreams(boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteAllRemoteVideoStreams(this.mNativeHandle, z10);
    }

    public int muteLocalAudioStream(boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteLocalAudioStream(this.mNativeHandle, z10);
    }

    public int muteLocalVideoStream(boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteLocalVideoStream(this.mNativeHandle, z10);
    }

    public int muteRemoteAudioStream(int i10, boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteRemoteAudioStream(this.mNativeHandle, i10, z10);
    }

    public int muteRemoteVideoStream(int i10, boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteRemoteVideoStream(this.mNativeHandle, i10, z10);
    }

    public void onEngineDestroy() {
        this.mNativeHandle = 0;
        this.mInitialized = false;
    }

    public int publish() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelPublish(this.mNativeHandle);
    }

    public int registerMediaMetadataObserver(IMetadataObserver iMetadataObserver, int i10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRegisterMediaMetadataObserver(this.mNativeHandle, iMetadataObserver, i10);
    }

    public int removeInjectStreamUrl(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRemoveInjectStreamUrl(this.mNativeHandle, str);
    }

    public int removePublishStreamUrl(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRemovePublishStreamUrl(this.mNativeHandle, str);
    }

    public int renewToken(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRenewToken(this.mNativeHandle, str);
    }

    public int sendStreamMessage(int i10, byte[] bArr) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSendStreamMessage(this.mNativeHandle, i10, bArr);
    }

    public int setClientRole(int i10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetClientRole(this.mNativeHandle, i10);
    }

    public int setDefaultMuteAllRemoteAudioStreams(boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetDefaultMuteAllRemoteAudioStreams(this.mNativeHandle, z10);
    }

    public int setDefaultMuteAllRemoteVideoStreams(boolean z10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetDefaultMuteAllRemoteVideoStreams(this.mNativeHandle, z10);
    }

    public int setEncryptionMode(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetEncryptionMode(this.mNativeHandle, str);
    }

    public int setEncryptionSecret(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetEncryptionSecret(this.mNativeHandle, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int setLiveTranscoding(io.agora.rtc.live.LiveTranscoding r4) {
        /*
            r3 = this;
            boolean r0 = r3.mInitialized
            if (r0 != 0) goto L_0x0006
            r4 = -7
            return r4
        L_0x0006:
            if (r4 != 0) goto L_0x000a
            r4 = -2
            return r4
        L_0x000a:
            java.util.ArrayList r0 = r4.getUsers()
            if (r0 == 0) goto L_0x0035
            java.util.ArrayList r0 = r4.getUsers()
            java.util.Iterator r0 = r0.iterator()
        L_0x0018:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0035
            java.lang.Object r1 = r0.next()
            io.agora.rtc.live.LiveTranscoding$TranscodingUser r1 = (io.agora.rtc.live.LiveTranscoding.TranscodingUser) r1
            int r2 = r1.width
            if (r2 <= 0) goto L_0x002d
            int r1 = r1.height
            if (r1 <= 0) goto L_0x002d
            goto L_0x0018
        L_0x002d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "transcoding user's width and height must be >0"
            r4.<init>(r0)
            throw r4
        L_0x0035:
            io.agora.rtc.internal.RtcEngineMessage$PLiveTranscoding r0 = new io.agora.rtc.internal.RtcEngineMessage$PLiveTranscoding
            r0.<init>()
            byte[] r4 = r0.marshall((io.agora.rtc.live.LiveTranscoding) r4)
            long r0 = r3.mNativeHandle
            int r4 = r3.nativeRtcChannelSetLiveTranscoding(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcChannelImpl.setLiveTranscoding(io.agora.rtc.live.LiveTranscoding):int");
    }

    public int setRemoteDefaultVideoStreamType(int i10) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteDefaultVideoStreamType(this.mNativeHandle, i10);
    }

    public int setRemoteRenderMode(int i10, int i11, int i12) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteRenderModeWithMirrorMode(this.mNativeHandle, i10, i11, i12);
    }

    public int setRemoteUserPriority(int i10, int i11) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteUserPriority(this.mNativeHandle, i10, i11);
    }

    public int setRemoteVideoRenderer(int i10, IVideoSink iVideoSink) {
        int i11;
        if (!this.mInitialized) {
            return -7;
        }
        if (iVideoSink == null) {
            i11 = 0;
        } else if (iVideoSink instanceof AgoraDefaultRender) {
            i11 = 1;
        } else {
            i11 = 2;
        }
        return nativeRtcChannelAddRemoteVideoRender(this.mNativeHandle, i10, iVideoSink, i11);
    }

    public int setRemoteVideoStreamType(int i10, int i11) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteVideoStreamType(this.mNativeHandle, i10, i11);
    }

    public int setRemoteVoicePosition(int i10, double d10, double d11) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteVoicePosition(this.mNativeHandle, i10, d10, d11);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int startChannelMediaRelay(io.agora.rtc.video.ChannelMediaRelayConfiguration r5) {
        /*
            r4 = this;
            boolean r0 = r4.mInitialized
            if (r0 != 0) goto L_0x0006
            r5 = -7
            return r5
        L_0x0006:
            r0 = -2
            if (r5 == 0) goto L_0x005b
            java.util.Map r1 = r5.getDestChannelMediaInfos()
            int r1 = r1.size()
            if (r1 == 0) goto L_0x005b
            io.agora.rtc.video.ChannelMediaInfo r1 = r5.getSrcChannelMediaInfo()
            if (r1 != 0) goto L_0x001a
            goto L_0x005b
        L_0x001a:
            java.util.Map r1 = r5.getDestChannelMediaInfos()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0026:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x004b
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            io.agora.rtc.video.ChannelMediaInfo r3 = (io.agora.rtc.video.ChannelMediaInfo) r3
            java.lang.String r3 = r3.channelName
            if (r3 == 0) goto L_0x004a
            java.lang.Object r2 = r2.getValue()
            io.agora.rtc.video.ChannelMediaInfo r2 = (io.agora.rtc.video.ChannelMediaInfo) r2
            java.lang.String r2 = r2.channelName
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0026
        L_0x004a:
            return r0
        L_0x004b:
            io.agora.rtc.internal.RtcEngineMessage$PChannelMediaRelayConfiguration r0 = new io.agora.rtc.internal.RtcEngineMessage$PChannelMediaRelayConfiguration
            r0.<init>()
            byte[] r5 = r0.marshall((io.agora.rtc.video.ChannelMediaRelayConfiguration) r5)
            long r0 = r4.mNativeHandle
            int r5 = r4.nativeRtcChannelStartChannelMediaRelay(r0, r5)
            return r5
        L_0x005b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcChannelImpl.startChannelMediaRelay(io.agora.rtc.video.ChannelMediaRelayConfiguration):int");
    }

    public int stopChannelMediaRelay() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelStopChannelMediaRelay(this.mNativeHandle);
    }

    public int unpublish() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelUnpublish(this.mNativeHandle);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int updateChannelMediaRelay(io.agora.rtc.video.ChannelMediaRelayConfiguration r5) {
        /*
            r4 = this;
            boolean r0 = r4.mInitialized
            if (r0 != 0) goto L_0x0006
            r5 = -7
            return r5
        L_0x0006:
            r0 = -2
            if (r5 == 0) goto L_0x005b
            java.util.Map r1 = r5.getDestChannelMediaInfos()
            int r1 = r1.size()
            if (r1 == 0) goto L_0x005b
            io.agora.rtc.video.ChannelMediaInfo r1 = r5.getSrcChannelMediaInfo()
            if (r1 != 0) goto L_0x001a
            goto L_0x005b
        L_0x001a:
            java.util.Map r1 = r5.getDestChannelMediaInfos()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0026:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x004b
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            io.agora.rtc.video.ChannelMediaInfo r3 = (io.agora.rtc.video.ChannelMediaInfo) r3
            java.lang.String r3 = r3.channelName
            if (r3 == 0) goto L_0x004a
            java.lang.Object r2 = r2.getValue()
            io.agora.rtc.video.ChannelMediaInfo r2 = (io.agora.rtc.video.ChannelMediaInfo) r2
            java.lang.String r2 = r2.channelName
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0026
        L_0x004a:
            return r0
        L_0x004b:
            io.agora.rtc.internal.RtcEngineMessage$PChannelMediaRelayConfiguration r0 = new io.agora.rtc.internal.RtcEngineMessage$PChannelMediaRelayConfiguration
            r0.<init>()
            byte[] r5 = r0.marshall((io.agora.rtc.video.ChannelMediaRelayConfiguration) r5)
            long r0 = r4.mNativeHandle
            int r5 = r4.nativeRtcChannelUpdateChannelMediaRelay(r0, r5)
            return r5
        L_0x005b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcChannelImpl.updateChannelMediaRelay(io.agora.rtc.video.ChannelMediaRelayConfiguration):int");
    }

    public int createDataStream(DataStreamConfig dataStreamConfig) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelCreateDataStream2(this.mNativeHandle, dataStreamConfig.ordered, dataStreamConfig.syncWithAudio);
    }

    public int setClientRole(int i10, ClientRoleOptions clientRoleOptions) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetClientRoleOptions(this.mNativeHandle, i10, clientRoleOptions);
    }
}
