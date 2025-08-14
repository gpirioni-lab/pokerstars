package io.agora.rtc.audio;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.os.Build;

class AudioManagerAndroid {
    private static final int DEFAULT_FRAMES_PER_BUFFER = 256;
    private static final int DEFAULT_SAMPLING_RATE = 44100;
    private AudioManager audioManager;
    private int mAudioLowLatencyOutputFrameSize = 256;
    private boolean mAudioLowLatencySupported;
    private int mNativeOutputSampleRate = DEFAULT_SAMPLING_RATE;
    private Context mcontext;

    private AudioManagerAndroid(Context context) {
        this.mcontext = context;
        AudioManager audioManager2 = (AudioManager) context.getSystemService("audio");
        this.audioManager = audioManager2;
        String property = audioManager2.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (property != null) {
            this.mNativeOutputSampleRate = Integer.parseInt(property);
        }
        String property2 = this.audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (property2 != null) {
            this.mAudioLowLatencyOutputFrameSize = Integer.parseInt(property2);
        }
        this.mAudioLowLatencySupported = context.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    private int GetAudioMode(int i10) {
        return this.audioManager.getMode();
    }

    private int QuerySpeakerStatus() {
        boolean z10;
        Context context;
        if (this.audioManager.getMode() == 3 || this.audioManager.getMode() == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.audioManager == null && (context = this.mcontext) != null) {
            this.audioManager = (AudioManager) context.getSystemService("audio");
        }
        if (z10) {
            if (this.audioManager.isSpeakerphoneOn()) {
                return 3;
            }
            if (this.audioManager.isBluetoothScoOn()) {
                return 5;
            }
            if (this.audioManager.isWiredHeadsetOn()) {
                return 0;
            }
            return 1;
        } else if (Build.VERSION.SDK_INT >= 24) {
            if (((MediaRouter) this.mcontext.getSystemService("media_router")).getSelectedRoute(1).getDeviceType() == 3) {
                return 5;
            }
            if (this.audioManager.isWiredHeadsetOn()) {
                return 0;
            }
            if (this.audioManager.isSpeakerphoneOn()) {
                return 3;
            }
            return 1;
        } else if (this.audioManager.isBluetoothA2dpOn()) {
            return 5;
        } else {
            if (this.audioManager.isWiredHeadsetOn()) {
                return 0;
            }
            if (this.audioManager.isSpeakerphoneOn()) {
                return 3;
            }
            return 1;
        }
    }

    private int SetAudioMode(int i10) {
        if (i10 == 0) {
            this.audioManager.setMode(0);
        } else if (i10 == 1) {
            this.audioManager.setMode(1);
        } else if (i10 == 2) {
            this.audioManager.setMode(2);
        } else if (i10 != 3) {
            this.audioManager.setMode(0);
        } else {
            this.audioManager.setMode(3);
        }
        return 0;
    }

    private int SetPlayoutSpeaker(boolean z10) {
        this.audioManager.setSpeakerphoneOn(z10);
        return 0;
    }

    private boolean checkAudioPermission() {
        Context context = this.mcontext;
        if (context != null && context.checkCallingOrSelfPermission("android.permission.RECORD_AUDIO") == 0 && this.mcontext.checkCallingOrSelfPermission("android.permission.MODIFY_AUDIO_SETTINGS") == 0) {
            return true;
        }
        return false;
    }

    private int enableHardwareEarback(boolean z10) {
        Context context = this.mcontext;
        if (context != null) {
            return HardwareEarbackController.getInstance(context).enableHardwareEarback(z10);
        }
        return -1;
    }

    private int getAudioLowLatencyOutputFrameSize() {
        return this.mAudioLowLatencyOutputFrameSize;
    }

    private int getNativeOutputSampleRate() {
        return this.mNativeOutputSampleRate;
    }

    private boolean isAudioLowLatencySupported() {
        return this.mAudioLowLatencySupported;
    }

    private boolean isHardwareEarbackSupported() {
        Context context = this.mcontext;
        if (context != null) {
            return HardwareEarbackController.getInstance(context).isHardwareEarbackSupported();
        }
        return false;
    }

    private int setHardwareEarbackVolume(int i10) {
        Context context = this.mcontext;
        if (context != null) {
            return HardwareEarbackController.getInstance(context).setHardwareEarbackVolume(i10);
        }
        return -1;
    }
}
