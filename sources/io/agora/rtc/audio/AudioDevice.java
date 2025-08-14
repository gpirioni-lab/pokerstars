package io.agora.rtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.os.Build;
import android.os.Process;
import com.google.android.exoplayer2.audio.AacUtil;
import io.agora.rtc.internal.Logging;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantLock;

class AudioDevice {
    private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private final int LAST_READ_TIME = 5;
    private final int LAST_WRITE_TIME = 2;
    private final int POSITION_PLAY_APP = 0;
    private final int POSITION_PLAY_SYS = 1;
    private final int POSITION_REC_APP = 3;
    private final int POSITION_REC_SYS = 4;
    final String TAG = "AudioDevice Java";
    private final int _MaxRecPlay10msBlocks = 4;
    private AudioManager _audioManager;
    private AudioRecord _audioRecord = null;
    private long[] _audioStatistic = new long[6];
    private AudioTrack _audioTrack = null;
    private int _bufferedPlaySamples = 0;
    private int _bufferedRecSamples = 0;
    private Context _context;
    private long _currentTotalPostion = 0;
    private boolean _doPlayInit = true;
    private boolean _doRecInit = true;
    private long _firstRenderTS = 0;
    private long _framePostion = 0;
    private boolean _isPlaying = false;
    private boolean _isRecording = false;
    private long _lastRecDelay = 0;
    private int _playBufSize = 0;
    private ByteBuffer _playBuffer;
    private int _playChannel = 0;
    private final ReentrantLock _playLock = new ReentrantLock();
    private int _playPosition = 0;
    private int _playPreviousUnderrun = 0;
    private int _playbackRestartCount = 0;
    private int _playbackSampleRate = 0;
    private ByteBuffer _recBuffer;
    private long _recDelay = 10;
    private final ReentrantLock _recLock = new ReentrantLock();
    private long _recPosition = 0;
    private int _recStartDelay = 0;
    private long _recStartTS = 0;
    private int _recordBufSize = 0;
    private int _recordChannel = 0;
    private int _recordRestartCount = 0;
    private int _recordSampleRate = 0;
    private int _recordSource = 0;
    private boolean _renderStart = false;
    private int _sdkVer = Build.VERSION.SDK_INT;
    private int _streamType = 0;
    private byte[] _tempBufPlay;
    private byte[] _tempBufRec;
    private AcousticEchoCanceler aec = null;
    private int currentPlayoutVolume = -1;
    private long current_time_ms = 0;
    private long mNativeHandle;
    private VolumeBroadcastReceiver mVolumeBroadcastReceiver = null;
    private int maxDelay = 0;
    private int playWriten = 0;
    private long previous_time_ms = 0;
    private int totalDelay = 0;
    private boolean useBuiltInAEC = false;

    AudioDevice(long j10) {
        this.mNativeHandle = j10;
        try {
            this._playBuffer = ByteBuffer.allocateDirect(7680);
            this._recBuffer = ByteBuffer.allocateDirect(7680);
        } catch (Exception e10) {
            Logging.e("AudioDevice Java", "failed to allocate bytebuffer", e10);
        }
        this._tempBufPlay = new byte[7680];
        this._tempBufRec = new byte[7680];
        Context context = this._context;
        if (context != null) {
            HardwareEarbackController.getInstance(context);
        }
    }

    private boolean BuiltInAECIsAvailable() {
        try {
            return AcousticEchoCanceler.isAvailable();
        } catch (ExceptionInInitializerError e10) {
            Logging.e("AudioDevice Java", "Unable to create AEC object ", e10);
            return false;
        } catch (Exception unused) {
            Logging.e("AudioDevice Java", "Unable to query Audio Effect: Acoustic Echo Cancellation");
            return false;
        }
    }

    private boolean BuiltInAECIsEnabled() {
        return this.useBuiltInAEC;
    }

    private int CheckAudioStatus(int i10) {
        int i11 = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            int i12 = -1;
            if (this._audioManager == null) {
                Context context = this._context;
                if (context != null) {
                    this._audioManager = (AudioManager) context.getSystemService("audio");
                } else {
                    Logging.e("AudioDevice Java", "CheckAudioStatus error");
                    return -1;
                }
            }
            if (i10 == 0) {
                if (this._context.checkPermission("android.permission.RECORD_AUDIO", Process.myPid(), Process.myUid()) != 0 || this._context.checkPermission("android.permission.MODIFY_AUDIO_SETTINGS", Process.myPid(), Process.myUid()) != 0) {
                    Logging.e("AudioDevice Java", "CheckAudioStatus Microphone Permission denied");
                    return 2;
                } else if (this._audioManager != null) {
                    AudioRecord audioRecord = this._audioRecord;
                    if (audioRecord != null) {
                        i12 = audioRecord.getAudioSessionId();
                    }
                    for (AudioRecordingConfiguration clientAudioSessionId : this._audioManager.getActiveRecordingConfigurations()) {
                        if (clientAudioSessionId.getClientAudioSessionId() != i12) {
                            i11 = 1033;
                        }
                    }
                } else {
                    Logging.e("AudioDevice Java", "CheckAudioStatus unkonwn error");
                    return -1;
                }
            }
        }
        return i11;
    }

    private boolean EnableBuiltInAEC(boolean z10) {
        this.useBuiltInAEC = z10;
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler == null) {
            return true;
        }
        if (acousticEchoCanceler.setEnabled(z10) != 0) {
            Logging.e("AudioDevice Java", "AcousticEchoCanceler.setEnabled failed");
            return false;
        }
        Logging.e("AudioDevice Java", "AcousticEchoCanceler.getEnabled: " + this.aec.getEnabled());
        return true;
    }

    private int GetAudioMode() {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getMode();
        }
        Logging.e("AudioDevice Java", "Could not change audio routing - no audio manager");
        return -1;
    }

    private int GetNativePlayDelay() {
        if (this._recDelay < 0) {
            this._recDelay = -1;
        }
        if (this.totalDelay < 0) {
            this.totalDelay = -1;
        }
        return this.totalDelay + ((int) this._recDelay);
    }

    private int GetNativeSampleRate() {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.w("AudioDevice Java", "Could not set audio mode - no audio manager");
            return 44100;
        }
        String property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (property != null) {
            return Integer.parseInt(property);
        }
        return 44100;
    }

    private int GetPlayoutMaxVolume() {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(this._streamType);
        }
        return -1;
    }

    private int GetPlayoutVolume() {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getStreamVolume(this._streamType);
        }
        return -1;
    }

    private int GetPreferedSampleRate() {
        int i10;
        Context context;
        try {
            if (this._audioManager == null && (context = this._context) != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
            i10 = Integer.parseInt(this._audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
        } catch (Exception e10) {
            Logging.e("AudioDevice Java", "GetPreferedSampleRate error", e10);
            i10 = 0;
        }
        if (i10 == 0) {
            return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
        }
        return i10;
    }

    private int GetUnderrunCount() {
        if (Build.VERSION.SDK_INT >= 24) {
            return GetUnderrunCountOnNougatOrHigher();
        }
        return GetUnderrunCountOnLowerThanNougat();
    }

    private int GetUnderrunCountOnLowerThanNougat() {
        return -1;
    }

    @TargetApi(24)
    private int GetUnderrunCountOnNougatOrHigher() {
        int i10;
        int i11 = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                i10 = this._audioTrack.getUnderrunCount();
            } catch (Exception e10) {
                Logging.e("AudioDevice Java", "getUnderrun fail ", e10);
                i10 = 0;
            }
            int i12 = i10 - this._playPreviousUnderrun;
            if (i12 >= 0) {
                i11 = i12;
            }
            this._playPreviousUnderrun = i10;
            if (i11 > 0) {
                Logging.d("AudioDevice Java", "Android AudioTrack underrun count: " + i11);
            }
        }
        return i11;
    }

    private int InitPlayback(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        Context context;
        int i16 = i10;
        int i17 = i11;
        this._playLock.lock();
        this._streamType = i12;
        int i18 = (((i13 * i16) * i17) * 2) / 1000;
        int i19 = 4;
        if (i17 == 2) {
            i14 = 12;
        } else {
            i14 = 4;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i16, i14, 2);
        Logging.d("AudioDevice Java", "Java minimum playback buffer size is " + minBufferSize + ", profiledMiniOutBufferSize is " + i18 + " stream type " + this._streamType);
        if (minBufferSize < i18) {
            i15 = i18;
        } else {
            i15 = minBufferSize;
        }
        this._bufferedPlaySamples = 0;
        this._currentTotalPostion = 0;
        Logging.d("AudioDevice Java", "Java playback buffer size is " + i15 + ", duration is " + ((i15 * 1000) / ((i16 * i17) * 2)) + " ms");
        AudioTrack audioTrack = this._audioTrack;
        if (audioTrack != null) {
            audioTrack.release();
            this._audioTrack = null;
        }
        try {
            int i20 = this._streamType;
            if (i17 == 2) {
                i19 = 12;
            }
            AudioTrack audioTrack2 = new AudioTrack(i20, i10, i19, 2, i15, 1);
            this._audioTrack = audioTrack2;
            this._playbackSampleRate = i16;
            this._playChannel = i17;
            this._playBufSize = i15;
            this._playbackRestartCount = 0;
            if (audioTrack2.getState() != 1) {
                Logging.e("AudioDevice Java", "Java playback not initialized " + i16);
                this._playLock.unlock();
                return -1;
            }
            Logging.d("AudioDevice Java", "Java play sample rate is set to " + i16);
            if (this._audioManager == null && (context = this._context) != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
            if (this._audioManager == null) {
                this._playLock.unlock();
                return 0;
            }
            this._playLock.unlock();
            return this._audioManager.getStreamMaxVolume(this._streamType);
        } catch (Exception e10) {
            Logging.e("AudioDevice Java", "Unable to new AudioTrack: ", e10);
            this._playLock.unlock();
            return -1;
        }
    }

    private int InitRecording(int i10, int i11, int i12) {
        int i13;
        int i14;
        this._recLock.lock();
        if (i12 == 2) {
            i13 = 12;
        } else {
            i13 = 16;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(i11, i13, 2);
        Logging.d("AudioDevice Java", "Java minimum recording buffer size is " + minBufferSize);
        this._bufferedRecSamples = (i11 * 5) / 200;
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
            this.aec = null;
        }
        AudioRecord audioRecord = this._audioRecord;
        if (audioRecord != null) {
            audioRecord.release();
            this._audioRecord = null;
        }
        try {
            if (i12 == 2) {
                i14 = 12;
            } else {
                i14 = 16;
            }
            AudioRecord audioRecord2 = new AudioRecord(i10, i11, i14, 2, minBufferSize);
            this._audioRecord = audioRecord2;
            if (audioRecord2.getState() != 1) {
                Logging.e("AudioDevice Java", "Java recording not initialized " + i11);
                this._recLock.unlock();
                return -2;
            }
            this._recordSampleRate = i11;
            this._recordChannel = i12;
            this._recordSource = i10;
            this._recordBufSize = minBufferSize;
            this._recordRestartCount = 0;
            Logging.d("AudioDevice Java", "Java recording sample rate set to " + i11);
            Logging.d("AudioDevice Java", "AcousticEchoCanceler.isAvailable: " + BuiltInAECIsAvailable());
            if (!BuiltInAECIsAvailable()) {
                this._recLock.unlock();
                return this._bufferedRecSamples;
            }
            AcousticEchoCanceler create = AcousticEchoCanceler.create(this._audioRecord.getAudioSessionId());
            this.aec = create;
            if (create == null) {
                Logging.e("AudioDevice Java", "AcousticEchoCanceler.create failed");
            } else {
                AudioEffect.Descriptor descriptor = create.getDescriptor();
                if (descriptor == null) {
                    Logging.e("AudioDevice Java", "getDescriptor() failed");
                } else {
                    Logging.d("AudioDevice Java", "AcousticEchoCanceler name: " + descriptor.name + ", implementor: " + descriptor.implementor + ", uuid: " + descriptor.uuid);
                }
                EnableBuiltInAEC(this.useBuiltInAEC);
            }
            this._recLock.unlock();
            return this._bufferedRecSamples;
        } catch (Exception e10) {
            Logging.e("AudioDevice Java", "Unable to new AudioRecord: ", e10);
            this._recLock.unlock();
            return -1;
        }
    }

    private int PlayAudio(int i10) {
        int i11;
        this._playLock.lock();
        try {
            if (this._audioTrack == null) {
                this._playLock.unlock();
                return -2;
            } else if (!this._isPlaying) {
                Logging.w("AudioDevice Java", "PlayAudio not ready!");
                this._playLock.unlock();
                return 0;
            } else {
                if (this._doPlayInit) {
                    try {
                        Process.setThreadPriority(-19);
                    } catch (Exception e10) {
                        Logging.e("AudioDevice Java", "Set play thread priority failed: ", e10);
                    }
                    this._doPlayInit = false;
                    this.previous_time_ms = (System.nanoTime() / 1000) / 1000;
                }
                this._playBuffer.get(this._tempBufPlay);
                int write = this._audioTrack.write(this._tempBufPlay, 0, i10);
                this._playBuffer.rewind();
                int i12 = write >> 1;
                this._bufferedPlaySamples += i12;
                this.playWriten += write;
                this._currentTotalPostion += (long) (i12 / this._playChannel);
                if (Build.VERSION.SDK_INT >= 24) {
                    long nanoTime = (System.nanoTime() / 1000) / 1000;
                    this.current_time_ms = nanoTime;
                    if (nanoTime - this.previous_time_ms >= 50) {
                        AudioTimestamp audioTimestamp = new AudioTimestamp();
                        this._audioTrack.getTimestamp(audioTimestamp);
                        long j10 = audioTimestamp.framePosition;
                        this._framePostion = j10;
                        if (this.current_time_ms - this.previous_time_ms > 65) {
                            this._bufferedPlaySamples = (int) (this._currentTotalPostion - ((long) (this._playPosition / this._playChannel)));
                        } else {
                            this._bufferedPlaySamples = (int) (this._currentTotalPostion - j10);
                        }
                        this.previous_time_ms = (audioTimestamp.nanoTime / 1000) / 1000;
                    }
                }
                int playbackHeadPosition = this._audioTrack.getPlaybackHeadPosition() * this._playChannel;
                if (playbackHeadPosition < this._playPosition) {
                    this._playPosition = 0;
                }
                this._playPosition = playbackHeadPosition;
                long[] jArr = this._audioStatistic;
                int i13 = this._playbackSampleRate;
                jArr[0] = (this._currentTotalPostion * 1000) / ((long) i13);
                jArr[1] = (((long) playbackHeadPosition) * 1000) / ((long) i13);
                jArr[2] = (System.nanoTime() / 1000) / 1000;
                boolean z10 = this._isRecording;
                if (write != i10) {
                    if (this._playbackRestartCount <= 20) {
                        Logging.e("AudioDevice Java", "Error writing AudioTrack! Restart AudioTrack " + this._playbackRestartCount);
                        this._playbackRestartCount = this._playbackRestartCount + 1;
                        this._audioTrack.stop();
                        this._audioTrack.release();
                        this._audioTrack = null;
                        try {
                            int i14 = this._streamType;
                            int i15 = this._playbackSampleRate;
                            if (this._playChannel == 2) {
                                i11 = 12;
                            } else {
                                i11 = 4;
                            }
                            AudioTrack audioTrack = new AudioTrack(i14, i15, i11, 2, this._playBufSize, 1);
                            this._audioTrack = audioTrack;
                            audioTrack.play();
                        } catch (Exception e11) {
                            Logging.e("AudioDevice Java", "restart audio fail", e11);
                        }
                    }
                    this._playLock.unlock();
                    return write;
                }
                this._playLock.unlock();
                return this._bufferedPlaySamples * this._playChannel;
            }
        } catch (Exception e12) {
            Logging.e("AudioDevice Java", "PlayAudio got fatal error ", e12);
        } catch (Throwable th2) {
            this._playLock.unlock();
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0076, code lost:
        if (r1._playbackRestartCount <= 20) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        io.agora.rtc.internal.Logging.e("AudioDevice Java", "Error writing AudioTrack! Restart AudioTrack " + r8);
        r1._playbackRestartCount = r1._playbackRestartCount + 1;
        r1._audioTrack.stop();
        r1._audioTrack.release();
        r1._audioTrack = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r12 = r1._streamType;
        r13 = r1._playbackSampleRate;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b1, code lost:
        if (r1._playChannel != 2) goto L_0x00b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b3, code lost:
        r14 = 12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b8, code lost:
        r14 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ba, code lost:
        r11 = new android.media.AudioTrack(r12, r13, r14, 2, r1._playBufSize, 1);
        r1._audioTrack = r11;
        r11.play();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00cb, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        io.agora.rtc.internal.Logging.e("AudioDevice Java", "restart audio fail", r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int PlayNoBlockAudio(int r19) {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = -2
            java.lang.String r4 = "AudioDevice Java"
            r5 = 23
            if (r0 >= r5) goto L_0x0022
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Play failed,  SDK_INT "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            io.agora.rtc.internal.Logging.e(r4, r0)
            return r3
        L_0x0022:
            java.util.concurrent.locks.ReentrantLock r0 = r1._playLock
            r0.lock()
            android.media.AudioTrack r0 = r1._audioTrack     // Catch:{ Exception -> 0x0176 }
            if (r0 != 0) goto L_0x003b
            java.lang.String r0 = "Play failed, _audioTrack == null "
            io.agora.rtc.internal.Logging.e(r4, r0)     // Catch:{ Exception -> 0x0176 }
            java.nio.ByteBuffer r0 = r1._playBuffer
            r0.rewind()
            java.util.concurrent.locks.ReentrantLock r0 = r1._playLock
            r0.unlock()
            return r3
        L_0x003b:
            boolean r0 = r1._doPlayInit     // Catch:{ Exception -> 0x0176 }
            r3 = 0
            r5 = 1
            r6 = 1000(0x3e8, double:4.94E-321)
            if (r0 != r5) goto L_0x005a
            r0 = -19
            android.os.Process.setThreadPriority(r0)     // Catch:{ Exception -> 0x0049 }
            goto L_0x0050
        L_0x0049:
            r0 = move-exception
            r8 = r0
            java.lang.String r0 = "Set play thread priority failed: "
            io.agora.rtc.internal.Logging.e(r4, r0, r8)     // Catch:{ Exception -> 0x0176 }
        L_0x0050:
            r1._doPlayInit = r3     // Catch:{ Exception -> 0x0176 }
            long r8 = java.lang.System.nanoTime()     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 / r6
            long r8 = r8 / r6
            r1.previous_time_ms = r8     // Catch:{ Exception -> 0x0176 }
        L_0x005a:
            java.nio.ByteBuffer r0 = r1._playBuffer     // Catch:{ Exception -> 0x0176 }
            byte[] r8 = r1._tempBufPlay     // Catch:{ Exception -> 0x0176 }
            r0.get(r8)     // Catch:{ Exception -> 0x0176 }
            r0 = r2
            r8 = 0
        L_0x0063:
            boolean r9 = r1._isPlaying     // Catch:{ Exception -> 0x0176 }
            r10 = 2
            if (r9 == 0) goto L_0x00e6
            android.media.AudioTrack r9 = r1._audioTrack     // Catch:{ Exception -> 0x0176 }
            byte[] r11 = r1._tempBufPlay     // Catch:{ Exception -> 0x0176 }
            int r9 = r9.write(r11, r8, r0, r5)     // Catch:{ Exception -> 0x0176 }
            if (r9 >= 0) goto L_0x00d2
            int r0 = r1._playbackRestartCount     // Catch:{ Exception -> 0x0176 }
            r2 = 20
            if (r0 <= r2) goto L_0x0083
        L_0x0078:
            java.nio.ByteBuffer r0 = r1._playBuffer
            r0.rewind()
            java.util.concurrent.locks.ReentrantLock r0 = r1._playLock
            r0.unlock()
            return r8
        L_0x0083:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0176 }
            r0.<init>()     // Catch:{ Exception -> 0x0176 }
            java.lang.String r2 = "Error writing AudioTrack! Restart AudioTrack "
            r0.append(r2)     // Catch:{ Exception -> 0x0176 }
            r0.append(r8)     // Catch:{ Exception -> 0x0176 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0176 }
            io.agora.rtc.internal.Logging.e(r4, r0)     // Catch:{ Exception -> 0x0176 }
            int r0 = r1._playbackRestartCount     // Catch:{ Exception -> 0x0176 }
            int r0 = r0 + r5
            r1._playbackRestartCount = r0     // Catch:{ Exception -> 0x0176 }
            android.media.AudioTrack r0 = r1._audioTrack     // Catch:{ Exception -> 0x0176 }
            r0.stop()     // Catch:{ Exception -> 0x0176 }
            android.media.AudioTrack r0 = r1._audioTrack     // Catch:{ Exception -> 0x0176 }
            r0.release()     // Catch:{ Exception -> 0x0176 }
            r0 = 0
            r1._audioTrack = r0     // Catch:{ Exception -> 0x0176 }
            android.media.AudioTrack r0 = new android.media.AudioTrack     // Catch:{ Exception -> 0x00cb }
            int r12 = r1._streamType     // Catch:{ Exception -> 0x00cb }
            int r13 = r1._playbackSampleRate     // Catch:{ Exception -> 0x00cb }
            int r2 = r1._playChannel     // Catch:{ Exception -> 0x00cb }
            if (r2 != r10) goto L_0x00b8
            r2 = 12
            r14 = 12
            goto L_0x00ba
        L_0x00b8:
            r2 = 4
            r14 = 4
        L_0x00ba:
            r15 = 2
            int r2 = r1._playBufSize     // Catch:{ Exception -> 0x00cb }
            r17 = 1
            r11 = r0
            r16 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x00cb }
            r1._audioTrack = r0     // Catch:{ Exception -> 0x00cb }
            r0.play()     // Catch:{ Exception -> 0x00cb }
            goto L_0x0078
        L_0x00cb:
            r0 = move-exception
            java.lang.String r2 = "restart audio fail"
            io.agora.rtc.internal.Logging.e(r4, r2, r0)     // Catch:{ Exception -> 0x0176 }
            goto L_0x0078
        L_0x00d2:
            int r8 = r8 + r9
            if (r8 != r2) goto L_0x00d6
            goto L_0x00e6
        L_0x00d6:
            if (r9 >= r0) goto L_0x00e2
            int r0 = r18.getPlayBufferMs()     // Catch:{ Exception -> 0x0176 }
            int r0 = r0 / 3
            long r9 = (long) r0     // Catch:{ Exception -> 0x0176 }
            java.lang.Thread.sleep(r9)     // Catch:{ Exception -> 0x0176 }
        L_0x00e2:
            int r0 = r2 - r8
            goto L_0x0063
        L_0x00e6:
            int r0 = r1._bufferedPlaySamples     // Catch:{ Exception -> 0x0176 }
            int r2 = r8 >> 1
            int r0 = r0 + r2
            r1._bufferedPlaySamples = r0     // Catch:{ Exception -> 0x0176 }
            int r0 = r1.playWriten     // Catch:{ Exception -> 0x0176 }
            int r0 = r0 + r8
            r1.playWriten = r0     // Catch:{ Exception -> 0x0176 }
            long r8 = r1._currentTotalPostion     // Catch:{ Exception -> 0x0176 }
            int r0 = r1._playChannel     // Catch:{ Exception -> 0x0176 }
            int r2 = r2 / r0
            long r11 = (long) r2     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 + r11
            r1._currentTotalPostion = r8     // Catch:{ Exception -> 0x0176 }
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0176 }
            r2 = 24
            if (r0 < r2) goto L_0x0144
            long r8 = java.lang.System.nanoTime()     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 / r6
            long r8 = r8 / r6
            r1.current_time_ms = r8     // Catch:{ Exception -> 0x0176 }
            long r11 = r1.previous_time_ms     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 - r11
            r11 = 50
            int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x0144
            android.media.AudioTimestamp r0 = new android.media.AudioTimestamp     // Catch:{ Exception -> 0x0176 }
            r0.<init>()     // Catch:{ Exception -> 0x0176 }
            android.media.AudioTrack r2 = r1._audioTrack     // Catch:{ Exception -> 0x0176 }
            r2.getTimestamp(r0)     // Catch:{ Exception -> 0x0176 }
            long r8 = r0.framePosition     // Catch:{ Exception -> 0x0176 }
            r1._framePostion = r8     // Catch:{ Exception -> 0x0176 }
            long r11 = r1.current_time_ms     // Catch:{ Exception -> 0x0176 }
            long r13 = r1.previous_time_ms     // Catch:{ Exception -> 0x0176 }
            long r11 = r11 - r13
            r13 = 65
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 <= 0) goto L_0x0138
            long r8 = r1._currentTotalPostion     // Catch:{ Exception -> 0x0176 }
            int r2 = r1._playPosition     // Catch:{ Exception -> 0x0176 }
            int r11 = r1._playChannel     // Catch:{ Exception -> 0x0176 }
            int r2 = r2 / r11
            long r11 = (long) r2     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 - r11
            int r2 = (int) r8     // Catch:{ Exception -> 0x0176 }
            r1._bufferedPlaySamples = r2     // Catch:{ Exception -> 0x0176 }
            goto L_0x013e
        L_0x0138:
            long r11 = r1._currentTotalPostion     // Catch:{ Exception -> 0x0176 }
            long r11 = r11 - r8
            int r2 = (int) r11     // Catch:{ Exception -> 0x0176 }
            r1._bufferedPlaySamples = r2     // Catch:{ Exception -> 0x0176 }
        L_0x013e:
            long r8 = r0.nanoTime     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 / r6
            long r8 = r8 / r6
            r1.previous_time_ms = r8     // Catch:{ Exception -> 0x0176 }
        L_0x0144:
            android.media.AudioTrack r0 = r1._audioTrack     // Catch:{ Exception -> 0x0176 }
            int r0 = r0.getPlaybackHeadPosition()     // Catch:{ Exception -> 0x0176 }
            int r2 = r1._playChannel     // Catch:{ Exception -> 0x0176 }
            int r0 = r0 * r2
            int r2 = r1._playPosition     // Catch:{ Exception -> 0x0176 }
            if (r0 >= r2) goto L_0x0154
            r1._playPosition = r3     // Catch:{ Exception -> 0x0176 }
        L_0x0154:
            r1._playPosition = r0     // Catch:{ Exception -> 0x0176 }
            long[] r2 = r1._audioStatistic     // Catch:{ Exception -> 0x0176 }
            long r8 = r1._currentTotalPostion     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 * r6
            int r11 = r1._playbackSampleRate     // Catch:{ Exception -> 0x0176 }
            long r12 = (long) r11     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 / r12
            r2[r3] = r8     // Catch:{ Exception -> 0x0176 }
            long r8 = (long) r0     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 * r6
            long r11 = (long) r11     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 / r11
            r2[r5] = r8     // Catch:{ Exception -> 0x0176 }
            long r8 = java.lang.System.nanoTime()     // Catch:{ Exception -> 0x0176 }
            long r8 = r8 / r6
            long r8 = r8 / r6
            r2[r10] = r8     // Catch:{ Exception -> 0x0176 }
            boolean r0 = r1._isRecording     // Catch:{ Exception -> 0x0176 }
            goto L_0x017c
        L_0x0174:
            r0 = move-exception
            goto L_0x018d
        L_0x0176:
            r0 = move-exception
            java.lang.String r2 = "PlayNBAudio got fatal error "
            io.agora.rtc.internal.Logging.e(r4, r2, r0)     // Catch:{ all -> 0x0174 }
        L_0x017c:
            java.nio.ByteBuffer r0 = r1._playBuffer
            r0.rewind()
            java.util.concurrent.locks.ReentrantLock r0 = r1._playLock
            r0.unlock()
            int r0 = r1._bufferedPlaySamples
            int r2 = r1._playChannel
            int r0 = r0 * r2
            return r0
        L_0x018d:
            java.nio.ByteBuffer r2 = r1._playBuffer
            r2.rewind()
            java.util.concurrent.locks.ReentrantLock r2 = r1._playLock
            r2.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.PlayNoBlockAudio(int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b2 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int QuerySpeakerStatus() {
        /*
            r13 = this;
            java.lang.String r0 = "bluetooth"
            java.lang.String r1 = "headset"
            java.lang.String r2 = "phone"
            java.lang.String r3 = "AudioDevice Java"
            android.media.AudioManager r4 = r13._audioManager
            if (r4 != 0) goto L_0x001a
            android.content.Context r4 = r13._context
            if (r4 == 0) goto L_0x001a
            java.lang.String r5 = "audio"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            r13._audioManager = r4
        L_0x001a:
            r4 = 0
            r5 = 1
            r6 = 5
            r7 = -1
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x00b3 }
            r9 = 26
            if (r8 < r9) goto L_0x00bc
            android.content.Context r8 = r13._context     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r9 = "media_router"
            java.lang.Object r8 = r8.getSystemService(r9)     // Catch:{ Exception -> 0x00b3 }
            android.media.MediaRouter r8 = (android.media.MediaRouter) r8     // Catch:{ Exception -> 0x00b3 }
            android.media.MediaRouter$RouteInfo r8 = r8.getSelectedRoute(r5)     // Catch:{ Exception -> 0x00b3 }
            java.lang.CharSequence r9 = r8.getName()     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x00b3 }
            r9.compareToIgnoreCase(r2)     // Catch:{ Exception -> 0x00b3 }
            android.content.Context r9 = r13._context     // Catch:{ Exception -> 0x00b3 }
            android.content.res.Resources r9 = r9.getResources()     // Catch:{ Exception -> 0x00b3 }
            android.content.res.Configuration r9 = r9.getConfiguration()     // Catch:{ Exception -> 0x00b3 }
            android.os.LocaleList r10 = r9.getLocales()     // Catch:{ Exception -> 0x00b3 }
            android.content.Context r11 = r13._context     // Catch:{ Exception -> 0x00b3 }
            android.content.res.Resources r11 = r11.getResources()     // Catch:{ Exception -> 0x00b3 }
            android.util.DisplayMetrics r11 = r11.getDisplayMetrics()     // Catch:{ Exception -> 0x00b3 }
            java.util.Locale r12 = java.util.Locale.ENGLISH     // Catch:{ Exception -> 0x00b3 }
            r9.setLocale(r12)     // Catch:{ Exception -> 0x00b3 }
            android.content.Context r12 = r13._context     // Catch:{ Exception -> 0x00b3 }
            android.content.res.Resources r12 = r12.getResources()     // Catch:{ Exception -> 0x00b3 }
            r12.updateConfiguration(r9, r11)     // Catch:{ Exception -> 0x00b3 }
            android.content.Context r12 = r13._context     // Catch:{ Exception -> 0x00b3 }
            java.lang.CharSequence r12 = r8.getName(r12)     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x00b3 }
            int r2 = r12.compareToIgnoreCase(r2)     // Catch:{ Exception -> 0x00b3 }
            if (r2 != 0) goto L_0x0079
            java.lang.String r0 = "speaker"
            io.agora.rtc.internal.Logging.e(r3, r0)     // Catch:{ Exception -> 0x00b3 }
            goto L_0x00a3
        L_0x0079:
            android.content.Context r2 = r13._context     // Catch:{ Exception -> 0x00b3 }
            java.lang.CharSequence r2 = r8.getName(r2)     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x00b3 }
            int r2 = r2.compareToIgnoreCase(r1)     // Catch:{ Exception -> 0x00b3 }
            if (r2 != 0) goto L_0x008e
            io.agora.rtc.internal.Logging.e(r3, r1)     // Catch:{ Exception -> 0x00b3 }
            r0 = 0
            goto L_0x00a4
        L_0x008e:
            android.content.Context r1 = r13._context     // Catch:{ Exception -> 0x00b3 }
            java.lang.CharSequence r1 = r8.getName(r1)     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x00b3 }
            int r1 = r1.compareToIgnoreCase(r0)     // Catch:{ Exception -> 0x00b3 }
            if (r1 != 0) goto L_0x00a3
            io.agora.rtc.internal.Logging.e(r3, r0)     // Catch:{ Exception -> 0x00b3 }
            r0 = 5
            goto L_0x00a4
        L_0x00a3:
            r0 = -1
        L_0x00a4:
            r9.setLocales(r10)     // Catch:{ Exception -> 0x00b3 }
            android.content.Context r1 = r13._context     // Catch:{ Exception -> 0x00b3 }
            android.content.res.Resources r1 = r1.getResources()     // Catch:{ Exception -> 0x00b3 }
            r1.updateConfiguration(r9, r11)     // Catch:{ Exception -> 0x00b3 }
            if (r0 == r7) goto L_0x00bc
            return r0
        L_0x00b3:
            r0 = move-exception
            java.lang.String r1 = "error in Query audio route "
            io.agora.rtc.internal.Logging.e(r1)
            r0.printStackTrace()
        L_0x00bc:
            android.media.AudioManager r0 = r13._audioManager
            if (r0 != 0) goto L_0x00c6
            java.lang.String r0 = "Could not get audio routing - no audio manager"
            io.agora.rtc.internal.Logging.e(r3, r0)
            return r7
        L_0x00c6:
            boolean r0 = r0.isBluetoothA2dpOn()
            if (r0 == 0) goto L_0x00cd
            return r6
        L_0x00cd:
            android.media.AudioManager r0 = r13._audioManager
            boolean r0 = r0.isSpeakerphoneOn()
            if (r0 == 0) goto L_0x00d7
            r0 = 3
            return r0
        L_0x00d7:
            android.media.AudioManager r0 = r13._audioManager
            boolean r0 = r0.isBluetoothScoOn()
            if (r0 == 0) goto L_0x00e0
            return r6
        L_0x00e0:
            android.media.AudioManager r0 = r13._audioManager
            boolean r0 = r0.isWiredHeadsetOn()
            if (r0 == 0) goto L_0x00e9
            return r4
        L_0x00e9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.QuerySpeakerStatus():int");
    }

    private int RecordAudio(int i10) {
        int i11;
        int i12;
        this._recLock.lock();
        int i13 = 0;
        try {
            if (!this._isRecording) {
                Logging.w("AudioDevice Java", "RecordAudio not ready!");
                this._recLock.unlock();
                return 0;
            }
            if (this._audioRecord == null) {
                i12 = -4;
            } else {
                if (this._doRecInit) {
                    try {
                        Process.setThreadPriority(-19);
                    } catch (Exception e10) {
                        Logging.e("AudioDevice Java", "Set rec thread priority failed: ", e10);
                    }
                    this._doRecInit = false;
                }
                this._recBuffer.rewind();
                int read = this._audioRecord.read(this._tempBufRec, 0, i10);
                this._recBuffer.put(this._tempBufRec);
                if (this._recDelay == 10) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        AudioTimestamp audioTimestamp = new AudioTimestamp();
                        int unused = this._audioRecord.getTimestamp(audioTimestamp, 0);
                        long nanoTime = ((System.nanoTime() - audioTimestamp.nanoTime) / 1000) / 1000;
                        this._recDelay = nanoTime;
                        if (nanoTime > 50) {
                            this._recDelay = 10;
                        }
                    } else {
                        this._recDelay = 10;
                    }
                    if (this._recStartDelay == 0) {
                        this._recStartDelay = (((int) (System.nanoTime() - this._recStartTS)) / 1000) / 1000;
                    }
                    this._recDelay += (long) this._recStartDelay;
                }
                if (this._lastRecDelay != this._recDelay) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        int a10 = this._audioRecord.getBufferSizeInFrames();
                        Logging.i("AudioDevice Java", "frames  " + a10 + " recDelay " + this._recDelay + " caculated frames delay " + (a10 / (this._audioRecord.getSampleRate() / 1000)));
                    } else {
                        Logging.i("AudioDevice Java", "_recDelay: " + this._recDelay);
                    }
                    this._lastRecDelay = this._recDelay;
                }
                if (read >= 0) {
                    this._recPosition += (long) ((read / this._recordChannel) / 2);
                }
                long[] jArr = this._audioStatistic;
                jArr[3] = (this._recPosition * 1000) / ((long) this._recordSampleRate);
                jArr[5] = (System.nanoTime() / 1000) / 1000;
                if (read != i10) {
                    if (this._recordRestartCount % 10 == 0) {
                        Logging.e("AudioDevice Java", "Error reading AudioRecord! AudioRecord.read returns " + read);
                    }
                    int i14 = this._recordRestartCount;
                    if (i14 > 100) {
                        Logging.e("AudioDevice Java", "Failed to restart AudioRecord,  readBytes : " + read);
                        this._recordRestartCount = 0;
                        i12 = -20;
                    } else {
                        this._recordRestartCount = i14 + 1;
                        this._audioRecord.stop();
                        this._audioRecord.release();
                        this._audioRecord = null;
                        int i15 = this._recordSource;
                        int i16 = this._recordSampleRate;
                        if (this._recordChannel == 2) {
                            i11 = 12;
                        } else {
                            i11 = 16;
                        }
                        AudioRecord audioRecord = new AudioRecord(i15, i16, i11, 2, this._recordBufSize);
                        this._audioRecord = audioRecord;
                        audioRecord.startRecording();
                        this._recStartTS = System.nanoTime();
                        this._recStartDelay = 0;
                        this._recLock.unlock();
                        return read;
                    }
                } else {
                    this._recordRestartCount = 0;
                    this._recLock.unlock();
                    return i13;
                }
            }
            this._recLock.unlock();
            return i12;
        } catch (Exception e11) {
            i13 = -10;
            Logging.e("AudioDevice Java", "RecordAudio try failed: ", e11);
        } catch (Throwable th2) {
            this._recLock.unlock();
            throw th2;
        }
    }

    private int SetAudioMode(int i10) {
        int i11;
        Context context;
        try {
            if (this._audioManager == null && (context = this._context) != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
            AudioManager audioManager = this._audioManager;
            if (audioManager == null) {
                Logging.e("AudioDevice Java", "Could not change audio routing - no audio manager");
                return -1;
            }
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            int streamVolume = this._audioManager.getStreamVolume(3);
            int streamMaxVolume2 = this._audioManager.getStreamMaxVolume(0);
            int streamVolume2 = this._audioManager.getStreamVolume(0);
            int i12 = streamMaxVolume - streamMaxVolume2;
            double d10 = ((double) streamMaxVolume2) / ((double) streamMaxVolume);
            if (this._audioManager.getMode() == i10) {
                return 0;
            }
            if (this._isPlaying) {
                Logging.e("AudioDevice Java", "_audioManager.getMode() = " + this._audioManager.getMode() + " target mode = " + i10 + "factorX = " + i12 + "mMediaMaxVolume=" + streamMaxVolume + "mCommMaxVolume=" + streamMaxVolume2 + "mCurrMediaVolume=" + streamVolume + "mCurrCommVolume=" + streamVolume2 + "delta" + d10);
                if (i10 == 3) {
                    if (i12 < 12) {
                        i11 = streamVolume - i12;
                        if (i11 < 1) {
                            i11 = 1;
                        }
                    } else {
                        i11 = (int) ((((double) streamVolume) * d10) + 0.5d);
                    }
                    if (i11 < 1) {
                        i11 = 1;
                    }
                    Logging.d("[Java AudioDevice] set voice call vol = " + i11);
                    this._audioManager.setStreamVolume(0, i11, 0);
                } else if (i10 == 0) {
                    if (i12 < 12) {
                        int i13 = streamVolume2 + i12;
                        if (i13 < streamMaxVolume) {
                            streamMaxVolume = i13;
                        }
                    } else {
                        streamMaxVolume = (int) ((((double) streamVolume2) / d10) + 0.5d);
                    }
                    if (streamMaxVolume < 1) {
                        streamMaxVolume = 1;
                    }
                    this._audioManager.setStreamVolume(3, streamMaxVolume, 0);
                    Logging.d("[Java AudioDevice] set music vol = " + streamMaxVolume);
                }
            }
            if (i10 == 0) {
                this._audioManager.setMode(0);
            } else if (i10 == 1) {
                this._audioManager.setMode(1);
            } else if (i10 == 2) {
                this._audioManager.setMode(2);
            } else if (i10 != 3) {
                this._audioManager.setMode(0);
            } else {
                this._audioManager.setMode(3);
            }
            return 0;
        } catch (Exception unused) {
            Logging.e("AudioDevice Java", "set audio mode failed! ");
        }
    }

    private int SetPlayoutSpeaker(boolean z10) {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.e("AudioDevice Java", "Could not change audio routing - no audio manager");
            return -1;
        }
        audioManager.setSpeakerphoneOn(z10);
        return 0;
    }

    private int SetPlayoutVolume(int i10) {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            return -1;
        }
        int streamMaxVolume = audioManager.getStreamMaxVolume(this._streamType);
        if (i10 < 255) {
            streamMaxVolume = (i10 * streamMaxVolume) / 255;
        }
        this._audioManager.setStreamVolume(this._streamType, streamMaxVolume, 0);
        return 0;
    }

    private int StartPlayback() {
        this._playLock.lock();
        this._firstRenderTS = 0;
        this._renderStart = false;
        try {
            this.playWriten = 0;
            this._playBuffer.rewind();
            this._audioTrack.play();
            this.maxDelay = 0;
            this.totalDelay = 0;
            this._isPlaying = true;
            this._playLock.unlock();
            monitorPlayoutVolumeChange(true);
            notifyPlayoutVolumeChange();
            return 0;
        } catch (IllegalStateException e10) {
            e10.printStackTrace();
            this._playLock.unlock();
            return -1;
        } catch (Exception e11) {
            Logging.e("AudioDevice Java", "startplayback fail", e11);
            this._playLock.unlock();
            return -1;
        } catch (Throwable th2) {
            this._playLock.unlock();
            throw th2;
        }
    }

    private int StartRecording() {
        this._recLock.lock();
        try {
            AudioRecord audioRecord = this._audioRecord;
            if (audioRecord != null) {
                audioRecord.startRecording();
                Logging.e("AudioDevice Java", "Recording start time " + System.nanoTime());
                this._recStartTS = System.nanoTime();
                this._recStartDelay = 0;
                this._recDelay = 10;
                this._isRecording = true;
                this._recPosition = 0;
                this._recLock.unlock();
                return 0;
            }
        } catch (IllegalStateException e10) {
            Logging.e("AudioDevice Java", "failed to startRecording", e10);
            this._recLock.unlock();
            return -1;
        } catch (Exception e11) {
            Logging.e("AudioDevice Java", "failed to startRecording Exception", e11);
        } catch (Throwable th2) {
            this._recLock.unlock();
            throw th2;
        }
        this._recLock.unlock();
        return -2;
    }

    private int StopPlayback() {
        this._firstRenderTS = 0;
        this._isPlaying = false;
        this._playLock.lock();
        try {
            this._audioTrack.setVolume(0.0f);
            if (this._audioTrack.getPlayState() == 3) {
                this._audioTrack.stop();
                this._audioTrack.flush();
            }
            this._audioTrack.release();
            this._audioTrack = null;
        } catch (IllegalStateException e10) {
            Logging.e("AudioDevice Java", "Unable to stop playback: ", e10);
            AudioTrack audioTrack = this._audioTrack;
            if (audioTrack != null) {
                audioTrack.flush();
                this._audioTrack.release();
                this._audioTrack = null;
            }
            this._doPlayInit = true;
            this._playLock.unlock();
            return -1;
        } catch (Exception e11) {
            Logging.e("AudioDevice Java", "Stop playback fail", e11);
            AudioTrack audioTrack2 = this._audioTrack;
            if (audioTrack2 != null) {
                audioTrack2.flush();
                this._audioTrack.release();
                this._audioTrack = null;
            }
        } catch (Throwable th2) {
            AudioTrack audioTrack3 = this._audioTrack;
            if (audioTrack3 != null) {
                audioTrack3.flush();
                this._audioTrack.release();
                this._audioTrack = null;
            }
            this._doPlayInit = true;
            this._playLock.unlock();
            throw th2;
        }
        this._doPlayInit = true;
        this._playLock.unlock();
        monitorPlayoutVolumeChange(false);
        return 0;
    }

    private int StopRecording() {
        this._recLock.lock();
        try {
            if (this._audioRecord.getRecordingState() == 3) {
                this._audioRecord.stop();
            }
            AcousticEchoCanceler acousticEchoCanceler = this.aec;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.release();
                this.aec = null;
            }
            this._audioRecord.release();
            this._audioRecord = null;
            this._isRecording = false;
        } catch (Exception e10) {
            Logging.e("AudioDevice Java", "error in StopRecording ", e10);
            AudioRecord audioRecord = this._audioRecord;
            if (audioRecord != null) {
                audioRecord.release();
                this._audioRecord = null;
            }
        } catch (Throwable th2) {
            AudioRecord audioRecord2 = this._audioRecord;
            if (audioRecord2 != null) {
                audioRecord2.release();
                this._audioRecord = null;
            }
            this._doRecInit = true;
            this._recLock.unlock();
            throw th2;
        }
        this._doRecInit = true;
        this._recLock.unlock();
        return 0;
    }

    private int enableHardwareEarback(boolean z10) {
        Logging.i("AudioDevice Java", "enableHardwareEarback " + z10);
        int enableHardwareEarback = HardwareEarbackController.getInstance(this._context).enableHardwareEarback(z10);
        Logging.i("AudioDevice Java", "enableHardwareEarback " + z10 + " ret " + enableHardwareEarback);
        return enableHardwareEarback;
    }

    private int getPlayBufferMs() {
        int i10;
        int i11 = this._playbackSampleRate;
        if (i11 == 0 || (i10 = this._playChannel) == 0) {
            return 10;
        }
        return ((this._playBufSize / (i10 * 2)) * 1000) / i11;
    }

    private boolean isHardwareEarbackSupported() {
        Context context = this._context;
        if (context != null) {
            return HardwareEarbackController.getInstance(context).isHardwareEarbackSupported();
        }
        return false;
    }

    private int setHardwareEarbackVolume(int i10) {
        Context context = this._context;
        if (context != null) {
            return HardwareEarbackController.getInstance(context).setHardwareEarbackVolume(i10);
        }
        return -1;
    }

    public void monitorPlayoutVolumeChange(boolean z10) {
        VolumeBroadcastReceiver volumeBroadcastReceiver;
        if (!z10) {
            try {
                Context context = this._context;
                if (!(context == null || (volumeBroadcastReceiver = this.mVolumeBroadcastReceiver) == null)) {
                    context.unregisterReceiver(volumeBroadcastReceiver);
                }
            } catch (IllegalArgumentException unused) {
            }
            this.mVolumeBroadcastReceiver = null;
        } else if (this.mVolumeBroadcastReceiver == null) {
            try {
                this.mVolumeBroadcastReceiver = new VolumeBroadcastReceiver(this);
                Context context2 = this._context;
                if (context2 != null) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction(VOLUME_CHANGED_ACTION);
                    context2.registerReceiver(this.mVolumeBroadcastReceiver, intentFilter);
                }
            } catch (Exception e10) {
                Logging.e("AudioDevice Java", "Unable to create VolumeBroadcastReceiver, ", e10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public native void nativeNotifyPlayoutVolumeChange(long j10, int i10);

    public void notifyPlayoutVolumeChange() {
        synchronized (this) {
            int GetPlayoutVolume = GetPlayoutVolume();
            if (this.currentPlayoutVolume != GetPlayoutVolume) {
                nativeNotifyPlayoutVolumeChange(this.mNativeHandle, GetPlayoutVolume);
                this.currentPlayoutVolume = GetPlayoutVolume;
                Logging.i("AudioDevice Java", " notifyPlayoutVolumeChange: " + GetPlayoutVolume);
            }
        }
    }
}
