package io.agora.rtc.internal;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class AudioRoutingController {
    private static final int BLUETOOTH = 5;
    private static final int BLUETOOTH_RESET_BT_DELAY = 3000;
    private static final int BLUETOOTH_SCO_TIMEOUT_MS = 3000;
    private static final int BT_SCO_STATE_CONNECTED = 1;
    private static final int BT_SCO_STATE_CONNECTING = 0;
    private static final int BT_SCO_STATE_DISCONNECTED = 3;
    private static final int BT_SCO_STATE_DISCONNECTING = 2;
    public static final int CMD_DEFAULT_DEVICE = 10;
    public static final int CMD_FORCE_TO_SPEAKER = 11;
    public static final int CMD_MUTE_VIDEO_ALL = 14;
    public static final int CMD_MUTE_VIDEO_LOCAL = 12;
    public static final int CMD_MUTE_VIDEO_REMOTES = 13;
    private static final int EARPIECE = 1;
    public static final int EVT_AUDIO_ADM_ROUTING_UPDATE = 114;
    private static final int EVT_BT_HEADSET_A2DP = 2;
    private static final int EVT_BT_HEADSET_HFP = 4;
    private static final int EVT_BT_SCO = 3;
    private static final int EVT_HEADSET = 1;
    public static final int EVT_PHONE_STATE_CHANGED = 22;
    public static final int EVT_USING_COMM_PARAMETERS = 112;
    public static final int EVT_USING_NORM_PARAMETERS = 113;
    private static final int HEADSET = 0;
    private static final int MAX_SCO_CONNECT_ATTEMPS = 5;
    public static final int OFF = 0;
    public static final int ON = 1;
    private static final int SPEAKER = 3;
    private static final int STOP = 4;
    private static final String TAG = "AudioRoute";
    public static final int UNSET = -1;
    private final Runnable TryConnectBtScoRunnable = new Runnable() {
        public void run() {
            AudioRoutingController.this.tryToConnectBtSco();
        }
    };
    private final Runnable TrytoResetBTRunnable = new Runnable() {
        public void run() {
            if (AudioRoutingController.this.f38855am.isBluetoothA2dpOn() || AudioRoutingController.this.f38855am.isBluetoothScoOn()) {
                Logging.d(AudioRoutingController.TAG, "reset bluetooth failed a2dp: " + AudioRoutingController.this.f38855am.isBluetoothA2dpOn() + " sco:" + AudioRoutingController.this.f38855am.isBluetoothScoOn());
                return;
            }
            AudioRoutingController.this.resetBtAdapter();
        }
    };

    /* renamed from: am  reason: collision with root package name */
    AudioManager f38855am = null;
    private int dynamic_timeout = 0;
    /* access modifiers changed from: private */
    public boolean mA2dpEnable = false;
    /* access modifiers changed from: private */
    public AudioDeviceList mAvailDevices;
    private BluetoothAdapter mBTAdapter;
    /* access modifiers changed from: private */
    public BluetoothHeadset mBTHeadset;
    private BluetoothProfile.ServiceListener mBTHeadsetListener;
    private BTHeadsetBroadcastReceiver mBTHeadsetReceiver;
    private BTState mBTState = null;
    /* access modifiers changed from: private */
    public BluetoothA2dp mBtA2dp;
    /* access modifiers changed from: private */
    public int mBtScoState = 3;
    private int mChannelProfile = 1;
    private WeakReference<Context> mContext;
    private EarpieceState mEarpieceState = null;
    private EventHandler mEventHandler;
    private HeadsetBroadcastReceiver mHeadsetReceiver;
    private HeadsetState mHeadsetState = null;
    /* access modifiers changed from: private */
    public boolean mHfpEnable = false;
    private boolean mIsBTHeadsetPlugged = false;
    private int mLastNotifiedRouting = -1;
    private WeakReference<AudioRoutingListener> mListener;
    /* access modifiers changed from: private */
    public boolean mMuteLocal = false;
    /* access modifiers changed from: private */
    public boolean mMuteRemotes = false;
    /* access modifiers changed from: private */
    public boolean mPhoneInCall = false;
    private int mScoConnectionAttemps;
    private SpeakerState mSpeakerState = null;
    /* access modifiers changed from: private */
    public AudioRouteState mState;
    private StopState mStopState = null;
    /* access modifiers changed from: private */
    public int mStreamType = 0;
    /* access modifiers changed from: private */
    public int mTargetRoute = -1;
    /* access modifiers changed from: private */
    public boolean mVideoDisabled = true;

    public static class AudioDeviceList {
        public int mBTRoute;
        public int mDefaultRoute;
        public int mForcedRoute;
        public int mHeadSetRoute;
    }

    private abstract class AudioRouteBaseState implements AudioRouteState {
        private AudioRouteBaseState() {
        }

        public void btPlugInProcess(int i10, int i11) {
            AudioRoutingController.this.notifyAudioBtProfileChanged();
            AudioRoutingController.this.changeAvailDevices(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process BT plugin event mA2dpEnable= " + AudioRoutingController.this.mA2dpEnable);
        }

        public void btPlugOutProcess(int i10, int i11) {
            AudioRoutingController.this.notifyAudioBtProfileChanged();
            AudioRoutingController.this.changeAvailDevices(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process BT plugout event mA2dpEnable= " + AudioRoutingController.this.mA2dpEnable);
        }

        public void btScoConnectProcess(int i10, int i11) {
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process BT SCO Connect event ");
        }

        public void btScoDisConnectProcess(int i10, int i11) {
            AudioRoutingController.this.notifyAudioBtProfileChanged();
            if (AudioRoutingController.this.getBtDeviceList() > 0) {
                AudioRoutingController.this.mAvailDevices.mBTRoute = 5;
            } else {
                AudioRoutingController.this.mAvailDevices.mBTRoute = -1;
            }
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process BT SCO Disconnect, bt route: " + AudioRoutingController.this.mAvailDevices.mBTRoute);
        }

        public void commStreamEvtProcess(int i10, int i11) {
            int unused = AudioRoutingController.this.mStreamType = 0;
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process Communication stream event ");
        }

        public void forceEarpieceProcess(int i10, int i11) {
            AudioRoutingController.this.changeAvailDevices(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process ForceEarpiece event ");
        }

        public void forceSpkProcess(int i10, int i11) {
            AudioRoutingController.this.changeAvailDevices(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process ForceSpeaker event ");
        }

        public void headSetPlugInProcess(int i10, int i11) {
            AudioRoutingController.this.changeAvailDevices(i10, i11);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Process HeadSet plugin event at AudioRouteBaseState mAvailDevices.mHeadSetRoute = ");
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            sb2.append(audioRoutingController.getAudioRouteDesc(audioRoutingController.mAvailDevices.mHeadSetRoute));
            Logging.i(AudioRoutingController.TAG, sb2.toString());
        }

        public void headSetPlugOutProcess(int i10, int i11) {
            AudioRoutingController.this.changeAvailDevices(i10, i11);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Process HeadSet plugout event at AudioRouteBaseState mAvailDevices.mHeadSetRoute = ");
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            sb2.append(audioRoutingController.getAudioRouteDesc(audioRoutingController.mAvailDevices.mHeadSetRoute));
            Logging.i(AudioRoutingController.TAG, sb2.toString());
        }

        public void musicStreamEvtProcess(int i10, int i11) {
            int unused = AudioRoutingController.this.mStreamType = 3;
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process Music stream event");
        }

        public void phoneChangeEvtProcess(int i10, int i11) {
            boolean z10;
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            if (i11 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean unused = audioRoutingController.mPhoneInCall = z10;
            Logging.i(AudioRoutingController.TAG, "At AudioRouteBaseState Process Phone state change event " + i11);
        }

        public void switchtoTargetRoute() {
        }
    }

    private interface AudioRouteState {
        void btPlugInProcess(int i10, int i11);

        void btPlugOutProcess(int i10, int i11);

        void btScoConnectProcess(int i10, int i11);

        void btScoDisConnectProcess(int i10, int i11);

        void commStreamEvtProcess(int i10, int i11);

        void forceEarpieceProcess(int i10, int i11);

        void forceSpkProcess(int i10, int i11);

        void headSetPlugInProcess(int i10, int i11);

        void headSetPlugOutProcess(int i10, int i11);

        void musicStreamEvtProcess(int i10, int i11);

        void phoneChangeEvtProcess(int i10, int i11);

        void switchtoTargetRoute();
    }

    private class BTHeadsetBroadcastReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private BTHeadsetBroadcastReceiver() {
            this.isRegistered = false;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        public void onReceive(Context context, Intent intent) {
            Intent intent2 = intent;
            String action = intent.getAction();
            try {
                if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent2.getIntExtra("android.bluetooth.profile.extra.STATE", -99);
                    int intExtra2 = intent2.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "Receive Event ACTION_CONNECTION_STATE_CHANGED prev " + intExtra2 + ", " + intExtra);
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent2.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (intExtra == 0) {
                        Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth device " + bluetoothDevice + " disconnected");
                        AudioRoutingController.this.sendEvent(4, 0);
                    } else if (intExtra != 2) {
                        Logging.i(AudioRoutingController.TAG, "Receive hfp Event Bluetooth device " + bluetoothDevice + " unknown event, state=" + intExtra);
                    } else {
                        Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth device " + AudioRoutingController.this.mBTHeadset.getConnectedDevices().get(0).getName() + " connected");
                        AudioRoutingController.this.sendEvent(4, 1);
                    }
                } else if (action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra3 = intent2.getIntExtra("android.bluetooth.profile.extra.STATE", -99);
                    int intExtra4 = intent2.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "Receive Event a2dp ACTION_CONNECTION_STATE_CHANGED prev " + intExtra4 + ", " + intExtra3);
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent2.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (intExtra3 == 0) {
                        AudioRoutingController.this.sendEvent(2, 0);
                    } else if (intExtra3 != 2) {
                        Logging.i(AudioRoutingController.TAG, "Receive a2dp Event Bluetooth device " + bluetoothDevice2 + " unknown event, state=" + intExtra3);
                    } else {
                        AudioRoutingController.this.sendEvent(2, 1);
                    }
                } else if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                    int intExtra5 = intent2.getIntExtra("android.bluetooth.profile.extra.STATE", -99);
                    int intExtra6 = intent2.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "Receive Event ACTION_AUDIO_STATE_CHANGED prev " + intExtra6 + ", " + intExtra5);
                    BluetoothDevice bluetoothDevice3 = AudioRoutingController.this.mBTHeadset.getConnectedDevices().get(0);
                    switch (intExtra5) {
                        case 10:
                            Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth audio device " + bluetoothDevice3.getName() + " disconnected");
                            return;
                        case 11:
                            Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth audio device " + bluetoothDevice3.getName() + " connecting");
                            return;
                        case 12:
                            Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth audio device " + bluetoothDevice3.getName() + " connected");
                            return;
                        default:
                            Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth audio device " + bluetoothDevice3.getName() + " event, state=" + intExtra5);
                            return;
                    }
                    Logging.e(AudioRoutingController.TAG, "BT broadcast receiver onReceive fail ", e);
                } else if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    int intExtra7 = intent2.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -99);
                    int intExtra8 = intent2.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "Receive Event ACTION_SCO_AUDIO_STATE_UPDATED prev " + intExtra8 + ", " + intExtra7);
                    if (intExtra7 == -1) {
                        Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth SCO action error");
                    } else if (intExtra7 == 0) {
                        Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth SCO audio disabled");
                        int unused = AudioRoutingController.this.mBtScoState = 3;
                        AudioRoutingController.this.sendEvent(3, 0);
                    } else if (intExtra7 != 1) {
                        if (intExtra7 != 2) {
                            Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth SCO unknown state=" + intExtra7);
                            return;
                        }
                        Logging.i(AudioRoutingController.TAG, "Receive Event SCO audio enabling");
                    } else if (AudioRoutingController.this.mBTHeadset != null) {
                        Logging.i(AudioRoutingController.TAG, "Receive Event Bluetooth SCO audio enable");
                        int unused2 = AudioRoutingController.this.mBtScoState = 1;
                        AudioRoutingController.this.sendEvent(3, 1);
                    } else {
                        Logging.i(AudioRoutingController.TAG, "Receive Event SCO device connected,but BT profile not connectted Miss this event");
                    }
                } else if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    int intExtra9 = intent2.getIntExtra("android.bluetooth.adapter.extra.STATE", -99);
                    int intExtra10 = intent2.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -99);
                    Logging.d(AudioRoutingController.TAG, "Receive Event BluetoothAdapter.ACTION_STATE_CHANGED prev " + intExtra10 + ", " + intExtra9);
                    if (intExtra9 == 10) {
                        AudioRoutingController.this.sendEvent(4, 0);
                        AudioRoutingController.this.sendEvent(2, 0);
                    }
                }
            } catch (Exception e10) {
                Logging.e(AudioRoutingController.TAG, "BT broadcast receiver onReceive fail ", e10);
            }
        }

        public void setRegistered(boolean z10) {
            this.isRegistered = z10;
        }
    }

    private class BTState extends AudioRouteBaseState {
        private BTState() {
            super();
        }

        public void btPlugInProcess(int i10, int i11) {
            super.btPlugInProcess(i10, i11);
            AudioRoutingController.this.notifyAudioRoutingChanged(5);
        }

        public void btPlugOutProcess(int i10, int i11) {
            super.btPlugOutProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                if (AudioRoutingController.this.getBtDeviceList() > 0 && AudioRoutingController.this.sysRouteToBt()) {
                    AudioRoutingController.this.changeState(5);
                    AudioRoutingController.this.notifyAudioRoutingChanged(5);
                } else if (AudioRoutingController.this.mAvailDevices.mHeadSetRoute != -1) {
                    AudioRoutingController.this.changeState(0);
                } else if (AudioRoutingController.this.mAvailDevices.mForcedRoute != -1) {
                    AudioRoutingController audioRoutingController = AudioRoutingController.this;
                    audioRoutingController.changeState(audioRoutingController.mAvailDevices.mForcedRoute);
                } else {
                    Logging.i(AudioRoutingController.TAG, "At BTState Process btPlugOutProcess default device:" + AudioRoutingController.this.mAvailDevices.mDefaultRoute);
                    AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                    audioRoutingController2.changeState(audioRoutingController2.mAvailDevices.mDefaultRoute);
                }
            }
        }

        public void btScoConnectProcess(int i10, int i11) {
            super.btScoConnectProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                AudioRoutingController.this.f38855am.setBluetoothScoOn(true);
                Logging.i(AudioRoutingController.TAG, "At BTState Process SCO Connect,Nothing todo since already in BT State");
            }
        }

        public void btScoDisConnectProcess(int i10, int i11) {
            Logging.i(AudioRoutingController.TAG, "At BTState Process BT SCO DisConnect");
            super.btScoDisConnectProcess(i10, i11);
            if (AudioRoutingController.this.f38855am.getMode() == 3) {
                if (AudioRoutingController.this.mHfpEnable && AudioRoutingController.this.sysRouteToBt()) {
                    AudioRoutingController audioRoutingController = AudioRoutingController.this;
                    audioRoutingController.changeState(audioRoutingController.mAvailDevices.mDefaultRoute);
                    AudioRoutingController.this.changeState(5);
                } else if (AudioRoutingController.this.mAvailDevices.mHeadSetRoute != -1) {
                    AudioRoutingController.this.changeState(0);
                } else if (AudioRoutingController.this.mAvailDevices.mForcedRoute != -1) {
                    AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                    audioRoutingController2.changeState(audioRoutingController2.mAvailDevices.mForcedRoute);
                } else {
                    AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                    audioRoutingController3.changeState(audioRoutingController3.mAvailDevices.mDefaultRoute);
                }
            } else if (AudioRoutingController.this.mA2dpEnable && AudioRoutingController.this.sysRouteToBt()) {
                AudioRoutingController.this.changeState(5);
            } else if (AudioRoutingController.this.mAvailDevices.mHeadSetRoute != -1) {
                AudioRoutingController.this.changeState(0);
            } else {
                AudioRoutingController audioRoutingController4 = AudioRoutingController.this;
                audioRoutingController4.changeState(audioRoutingController4.mAvailDevices.mDefaultRoute);
            }
            boolean unused = AudioRoutingController.this.mPhoneInCall;
        }

        public void commStreamEvtProcess(int i10, int i11) {
            super.commStreamEvtProcess(i10, i11);
            AudioRoutingController.this.enableBtSco();
            AudioRoutingController.this.startTimer();
            AudioRoutingController.this.f38855am.setMode(3);
            Logging.i(AudioRoutingController.TAG, "At BTState Process CommStream mode =" + AudioRoutingController.this.f38855am.getMode());
        }

        public void forceEarpieceProcess(int i10, int i11) {
            Logging.i(AudioRoutingController.TAG, "At BTState Process Cannot Support ForceEarpiece event ");
        }

        public void forceSpkProcess(int i10, int i11) {
            Logging.i(AudioRoutingController.TAG, "At BTState Process Cannot Support ForceSpeaker event ");
        }

        public void headSetPlugInProcess(int i10, int i11) {
            Logging.i(AudioRoutingController.TAG, "At BTState Process HeadSet connect event param = " + i11);
            super.headSetPlugInProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                if (AudioRoutingController.this.mStreamType == 0) {
                    AudioRoutingController.this.disableBtSco();
                }
                AudioRoutingController.this.changeState(0);
            }
        }

        public void headSetPlugOutProcess(int i10, int i11) {
            super.headSetPlugOutProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At BTState Process HeadSet disconnect,Nothting need todo ");
        }

        public void musicStreamEvtProcess(int i10, int i11) {
            super.musicStreamEvtProcess(i10, i11);
            AudioRoutingController.this.cancelTimer();
            AudioRoutingController.this.disableBtSco();
            Logging.i(AudioRoutingController.TAG, "At BTState Process MusicStream mode =" + AudioRoutingController.this.f38855am.getMode());
        }

        public void switchtoTargetRoute() {
            if (5 != AudioRoutingController.this.mTargetRoute) {
                int unused = AudioRoutingController.this.mTargetRoute = 5;
                AudioRoutingController.this.muteAudioStream(false);
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                audioRoutingController.notifyAudioRoutingChanged(audioRoutingController.mTargetRoute);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("At BT State switchtoTargetRoute:  ");
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                sb2.append(audioRoutingController2.getAudioRouteDesc(audioRoutingController2.mTargetRoute));
                sb2.append(", Audiomode:  ");
                sb2.append(AudioRoutingController.this.f38855am.getMode());
                Logging.i(AudioRoutingController.TAG, sb2.toString());
            }
        }
    }

    private class EarpieceState extends AudioRouteBaseState {
        private EarpieceState() {
            super();
        }

        public void btPlugInProcess(int i10, int i11) {
            super.btPlugInProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                AudioRoutingController.this.changeState(5);
                Logging.i(AudioRoutingController.TAG, "At EarpieceState Process BT connect event");
            }
        }

        public void btScoConnectProcess(int i10, int i11) {
            if (AudioRoutingController.this.f38855am != null) {
                Logging.i(AudioRoutingController.TAG, "At Earpiece Process SCO connect event,Nothing to-do");
            }
        }

        public void commStreamEvtProcess(int i10, int i11) {
            super.commStreamEvtProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At EarpieceState Process CommStream");
        }

        public void forceSpkProcess(int i10, int i11) {
            if (AudioRoutingController.this.f38855am != null) {
                super.forceSpkProcess(i10, i11);
                if (!AudioRoutingController.this.mPhoneInCall) {
                    Logging.i(AudioRoutingController.TAG, "At EarpieceState Process ForceSpeaker event param =  " + i11);
                    if (!AudioRoutingController.this.isSpeakerEnable()) {
                        AudioRoutingController.this.f38855am.setSpeakerphoneOn(true);
                        AudioRoutingController.this.changeState(3);
                    }
                }
            }
        }

        public void headSetPlugInProcess(int i10, int i11) {
            super.headSetPlugInProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                AudioRoutingController.this.muteAudioStream(true);
                Logging.i(AudioRoutingController.TAG, "At EarpieceState Process HeadSet connect event param = " + i11);
                AudioRoutingController.this.changeState(0);
            }
        }

        public void musicStreamEvtProcess(int i10, int i11) {
            super.musicStreamEvtProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At EarpieceState Process MusicStream");
        }

        public void switchtoTargetRoute() {
            if (1 != AudioRoutingController.this.mTargetRoute) {
                int unused = AudioRoutingController.this.mTargetRoute = 1;
                AudioRoutingController.this.f38855am.setSpeakerphoneOn(false);
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                audioRoutingController.notifyAudioRoutingChanged(audioRoutingController.mTargetRoute);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("At Earpiece State switchtoTargetRoute: ");
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                sb2.append(audioRoutingController2.getAudioRouteDesc(audioRoutingController2.mTargetRoute));
                sb2.append(", Audiomode:  ");
                sb2.append(AudioRoutingController.this.f38855am.getMode());
                Logging.i(AudioRoutingController.TAG, sb2.toString());
            }
        }
    }

    private class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            int i10 = message.what;
            int i11 = message.arg1;
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 22) {
                                switch (i10) {
                                    case 11:
                                        if (i11 == 0) {
                                            AudioRoutingController.this.mState.forceEarpieceProcess(i10, i11);
                                            return;
                                        } else {
                                            AudioRoutingController.this.mState.forceSpkProcess(i10, i11);
                                            return;
                                        }
                                    case 12:
                                        AudioRoutingController audioRoutingController = AudioRoutingController.this;
                                        if (i11 <= 0) {
                                            z10 = false;
                                        }
                                        boolean unused = audioRoutingController.mMuteLocal = z10;
                                        return;
                                    case 13:
                                        AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                                        if (i11 <= 0) {
                                            z10 = false;
                                        }
                                        boolean unused2 = audioRoutingController2.mMuteRemotes = z10;
                                        return;
                                    case 14:
                                        AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                                        if (i11 <= 0) {
                                            z10 = false;
                                        }
                                        boolean unused3 = audioRoutingController3.mVideoDisabled = z10;
                                        return;
                                    default:
                                        switch (i10) {
                                            case 112:
                                                AudioRoutingController.this.mState.commStreamEvtProcess(i10, i11);
                                                return;
                                            case 113:
                                                AudioRoutingController.this.mState.musicStreamEvtProcess(i10, i11);
                                                return;
                                            case 114:
                                                AudioRoutingController audioRoutingController4 = AudioRoutingController.this;
                                                int access$600 = audioRoutingController4.routeToState(audioRoutingController4.mTargetRoute);
                                                if (i11 != AudioRoutingController.this.mTargetRoute && access$600 != -1) {
                                                    int unused4 = AudioRoutingController.this.mTargetRoute = i11;
                                                    AudioRoutingController.this.changeState(access$600);
                                                    return;
                                                }
                                                return;
                                            default:
                                                return;
                                        }
                                }
                            } else {
                                AudioRoutingController.this.mState.phoneChangeEvtProcess(i10, i11);
                                return;
                            }
                        }
                    } else if (i11 == 1) {
                        AudioRoutingController.this.mState.btScoConnectProcess(i10, i11);
                        return;
                    } else {
                        AudioRoutingController.this.mState.btScoDisConnectProcess(i10, i11);
                        return;
                    }
                }
                if (i11 == 1) {
                    AudioRoutingController.this.mState.btPlugInProcess(i10, i11);
                } else {
                    AudioRoutingController.this.mState.btPlugOutProcess(i10, i11);
                }
            } else if (i11 >= 0) {
                AudioRoutingController.this.mState.headSetPlugInProcess(i10, i11);
            } else {
                AudioRoutingController.this.mState.headSetPlugOutProcess(i10, i11);
            }
        }
    }

    private class HeadsetBroadcastReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private HeadsetBroadcastReceiver() {
            this.isRegistered = false;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase("android.intent.action.HEADSET_PLUG") && intent.hasExtra(RemoteConfigConstants.ResponseFieldKey.STATE)) {
                int intExtra = intent.getIntExtra(RemoteConfigConstants.ResponseFieldKey.STATE, -1);
                if (intExtra == 1) {
                    if (intent.getIntExtra("microphone", -1) == 1) {
                        Logging.i(AudioRoutingController.TAG, "Receive Event Headset w/ mic connected");
                        AudioRoutingController.this.sendEvent(1, 0);
                        return;
                    }
                    Logging.i(AudioRoutingController.TAG, "Receive Event Headset w/o mic connected");
                    AudioRoutingController.this.sendEvent(1, 2);
                } else if (intExtra == 0) {
                    Logging.i(AudioRoutingController.TAG, "Receive Event Headset disconnected");
                    AudioRoutingController.this.sendEvent(1, -1);
                } else {
                    Logging.i(AudioRoutingController.TAG, "Receive Event Headset unknown event detected, state=" + intExtra);
                }
            }
        }

        public void setRegistered(boolean z10) {
            this.isRegistered = z10;
        }
    }

    private class HeadsetState extends AudioRouteBaseState {
        private HeadsetState() {
            super();
        }

        public void btPlugInProcess(int i10, int i11) {
            super.btPlugInProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                Logging.i(AudioRoutingController.TAG, "At BT HeadSet headSetPlugOutProcess sco:" + AudioRoutingController.this.f38855am.isBluetoothScoOn() + " a2dp:" + AudioRoutingController.this.f38855am.isBluetoothA2dpOn());
                AudioRoutingController.this.changeState(5);
            }
        }

        public void btPlugOutProcess(int i10, int i11) {
            super.btPlugOutProcess(i10, i11);
        }

        public void btScoConnectProcess(int i10, int i11) {
            super.btScoConnectProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At HeadSet btScoConnectProcess Nothing to-do");
            AudioRoutingController.this.changeState(5);
        }

        public void btScoDisConnectProcess(int i10, int i11) {
            super.btScoDisConnectProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At HeadSet btScoDisConnectProcess Nothing to-do");
        }

        public void commStreamEvtProcess(int i10, int i11) {
            super.commStreamEvtProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At HeadSetState Process CommStream");
        }

        public void forceEarpieceProcess(int i10, int i11) {
            Logging.i(AudioRoutingController.TAG, "At HeadState Process Cannot Support ForceEarpiece event ");
        }

        public void forceSpkProcess(int i10, int i11) {
            Logging.i(AudioRoutingController.TAG, "At HeadState Process Cannot Support ForceSpeaker event ");
        }

        public void headSetPlugInProcess(int i10, int i11) {
            super.headSetPlugInProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                Logging.i(AudioRoutingController.TAG, "At HeadSet Process HeadSet connect event param = " + i11);
                AudioRoutingController.this.changeState(0);
            }
        }

        public void headSetPlugOutProcess(int i10, int i11) {
            super.headSetPlugOutProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                Logging.i(AudioRoutingController.TAG, "At BT HeadSet headSetPlugOutProcess sco:" + AudioRoutingController.this.f38855am.isBluetoothScoOn() + " a2dp:" + AudioRoutingController.this.f38855am.isBluetoothA2dpOn());
                if (AudioRoutingController.this.getBtDeviceList() > 0) {
                    AudioRoutingController.this.changeState(5);
                } else if (AudioRoutingController.this.mAvailDevices.mForcedRoute != -1) {
                    AudioRoutingController audioRoutingController = AudioRoutingController.this;
                    audioRoutingController.changeState(audioRoutingController.mAvailDevices.mForcedRoute);
                } else {
                    AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                    audioRoutingController2.changeState(audioRoutingController2.mAvailDevices.mDefaultRoute);
                }
            }
        }

        public void musicStreamEvtProcess(int i10, int i11) {
            super.musicStreamEvtProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At HeadSetState Process MusicStream");
        }

        public void switchtoTargetRoute() {
            if (AudioRoutingController.this.mTargetRoute != AudioRoutingController.this.mAvailDevices.mHeadSetRoute) {
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                int unused = audioRoutingController.mTargetRoute = audioRoutingController.mAvailDevices.mHeadSetRoute;
                AudioRoutingController.this.f38855am.setSpeakerphoneOn(false);
                AudioRoutingController.this.muteAudioStream(false);
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                audioRoutingController2.notifyAudioRoutingChanged(audioRoutingController2.mTargetRoute);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("At HeadSet State switchtoTargetRoute:  ");
                AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                sb2.append(audioRoutingController3.getAudioRouteDesc(audioRoutingController3.mTargetRoute));
                sb2.append(", Audiomode:  ");
                sb2.append(AudioRoutingController.this.f38855am.getMode());
                Logging.i(AudioRoutingController.TAG, sb2.toString());
            }
        }
    }

    private class SpeakerState extends AudioRouteBaseState {
        private SpeakerState() {
            super();
        }

        public void btPlugInProcess(int i10, int i11) {
            if (AudioRoutingController.this.f38855am != null) {
                super.btPlugInProcess(i10, i11);
                if (!AudioRoutingController.this.mPhoneInCall) {
                    Logging.i(AudioRoutingController.TAG, "At SpeakerState Process BT connect event");
                    AudioRoutingController.this.changeState(5);
                }
            }
        }

        public void btScoConnectProcess(int i10, int i11) {
            if (AudioRoutingController.this.f38855am != null) {
                Logging.i(AudioRoutingController.TAG, "At SpeakerState Process SCO connect event,Nothing to-do");
                AudioRoutingController.this.changeState(5);
            }
        }

        public void commStreamEvtProcess(int i10, int i11) {
            super.commStreamEvtProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At SpeakerState Process CommStream");
        }

        public void forceEarpieceProcess(int i10, int i11) {
            if (AudioRoutingController.this.f38855am != null) {
                super.forceEarpieceProcess(i10, i11);
                if (!AudioRoutingController.this.mPhoneInCall) {
                    Logging.i(AudioRoutingController.TAG, "At SpeakerState Process ForceEarpiece event param =  " + i11);
                    AudioRoutingController.this.changeState(1);
                }
            }
        }

        public void forceSpkProcess(int i10, int i11) {
            if (AudioRoutingController.this.f38855am != null) {
                super.forceSpkProcess(i10, i11);
                if (!AudioRoutingController.this.mPhoneInCall) {
                    Logging.i(AudioRoutingController.TAG, "At SpeakerState Process ForceSpeaker event param =  " + i11);
                    if (!AudioRoutingController.this.isSpeakerEnable()) {
                        int mode = AudioRoutingController.this.f38855am.getMode();
                        Logging.i(AudioRoutingController.TAG, "At SpeakerState Process audio mode =  " + mode);
                        AudioRoutingController.this.f38855am.setSpeakerphoneOn(true);
                        AudioRoutingController.this.changeState(3);
                    }
                }
            }
        }

        public void headSetPlugInProcess(int i10, int i11) {
            super.headSetPlugInProcess(i10, i11);
            if (!AudioRoutingController.this.mPhoneInCall) {
                Logging.i(AudioRoutingController.TAG, "At SpeakerState Process HeadSet connect event param = " + i11);
                AudioRoutingController.this.changeState(0);
            }
        }

        public void musicStreamEvtProcess(int i10, int i11) {
            super.musicStreamEvtProcess(i10, i11);
            Logging.i(AudioRoutingController.TAG, "At SpeakerState Process MusicStream");
        }

        public void switchtoTargetRoute() {
            if (AudioRoutingController.this.mTargetRoute != 3) {
                int unused = AudioRoutingController.this.mTargetRoute = 3;
                AudioRoutingController.this.f38855am.setSpeakerphoneOn(true);
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                audioRoutingController.notifyAudioRoutingChanged(audioRoutingController.mTargetRoute);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("At Speaker State switchtoTargetRoute: ");
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                sb2.append(audioRoutingController2.getAudioRouteDesc(audioRoutingController2.mTargetRoute));
                sb2.append(", Audiomode:  ");
                sb2.append(AudioRoutingController.this.f38855am.getMode());
                Logging.i(AudioRoutingController.TAG, sb2.toString());
            }
        }
    }

    private class StopState extends AudioRouteBaseState {
        private StopState() {
            super();
        }

        public void switchtoTargetRoute() {
            int i10;
            int i11;
            Logging.i(AudioRoutingController.TAG, "Coming to Stop state, switchtoTargetRoute");
            AudioRoutingController.this.cancelTimer();
            AudioRoutingController.this.disableBtSco();
            AudioDeviceList access$1600 = AudioRoutingController.this.mAvailDevices;
            if (AudioRoutingController.this.getBtDeviceList() > 0) {
                i10 = 5;
            } else {
                i10 = -1;
            }
            access$1600.mBTRoute = i10;
            AudioDeviceList access$16002 = AudioRoutingController.this.mAvailDevices;
            if (AudioRoutingController.this.isHeadSetConnected()) {
                i11 = 0;
            } else {
                i11 = -1;
            }
            access$16002.mHeadSetRoute = i11;
            AudioRoutingController.this.mAvailDevices.mDefaultRoute = -1;
            AudioRoutingController.this.mAvailDevices.mForcedRoute = -1;
            int unused = AudioRoutingController.this.mTargetRoute = -1;
        }
    }

    public AudioRoutingController(Context context, AudioRoutingListener audioRoutingListener) {
        this.mContext = new WeakReference<>(context);
        this.mListener = new WeakReference<>(audioRoutingListener);
        this.f38855am = getAudioManager();
    }

    private String btStateAsString(int i10) {
        if (i10 == 0) {
            return "SCO_CONNECTING";
        }
        if (i10 == 1) {
            return "SCO_CONNECTED";
        }
        if (i10 == 2) {
            return "SCO_DISCONNECTING";
        }
        if (i10 == 3) {
            return "SCO_DISCONNECTED";
        }
        return "Unknown " + i10;
    }

    /* access modifiers changed from: private */
    public void cancelTimer() {
        Logging.d(TAG, "cancel bluetooth timer");
        this.dynamic_timeout = 0;
        this.mScoConnectionAttemps = 0;
        this.mEventHandler.removeCallbacks(this.TryConnectBtScoRunnable);
    }

    /* access modifiers changed from: private */
    public void changeState(int i10) {
        if (i10 == 0) {
            if (this.mHeadsetState == null) {
                this.mHeadsetState = new HeadsetState();
            }
            this.mState = this.mHeadsetState;
            Logging.d(TAG, "--------------------Comming to HEADSET----------------- ");
        } else if (i10 == 1) {
            if (this.mEarpieceState == null) {
                this.mEarpieceState = new EarpieceState();
            }
            this.mState = this.mEarpieceState;
            Logging.d(TAG, "--------------------Comming to EARPIECE---------------- ");
        } else if (i10 == 3) {
            if (this.mSpeakerState == null) {
                this.mSpeakerState = new SpeakerState();
            }
            this.mState = this.mSpeakerState;
            Logging.d(TAG, "--------------------Comming to SPEAKER----------------- ");
        } else if (i10 == 4) {
            if (this.mStopState == null) {
                this.mStopState = new StopState();
            }
            this.mState = this.mStopState;
            Logging.d(TAG, "--------------------Comming to STOP-------------------- ");
        } else if (i10 != 5) {
            Logging.d(TAG, "--------------------Comming to UNKNOWN STATE----------- ");
            if (this.mSpeakerState == null) {
                this.mSpeakerState = new SpeakerState();
            }
            this.mState = this.mSpeakerState;
        } else {
            if (this.mBTState == null) {
                this.mBTState = new BTState();
            }
            this.mState = this.mBTState;
            Logging.d(TAG, "--------------------Comming to BLUETOOTH--------------- ");
        }
        this.mState.switchtoTargetRoute();
    }

    private void changeStateByPriority() {
        if (getBtDeviceList() > 0) {
            checkNeedResetBT();
            if (this.mStreamType == 0) {
                enableBtSco();
            }
            changeState(5);
            return;
        }
        AudioDeviceList audioDeviceList = this.mAvailDevices;
        if (audioDeviceList.mHeadSetRoute != -1) {
            changeState(0);
            return;
        }
        int i10 = audioDeviceList.mForcedRoute;
        if (i10 != -1) {
            changeState(i10);
        } else {
            changeState(audioDeviceList.mDefaultRoute);
        }
    }

    private void checkNeedResetBT() {
        this.mEventHandler.postDelayed(this.TrytoResetBTRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    private void clearBTResource() {
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter != null) {
            int profileConnectionState = bluetoothAdapter.getProfileConnectionState(1);
            this.mBTAdapter.closeProfileProxy(1, this.mBTHeadset);
            if (profileConnectionState != 2) {
                cancelTimer();
                this.mBTHeadset = null;
            }
            int profileConnectionState2 = this.mBTAdapter.getProfileConnectionState(2);
            this.mBTAdapter.closeProfileProxy(2, this.mBtA2dp);
            if (profileConnectionState2 != 2) {
                this.mBtA2dp = null;
            }
            this.mBTAdapter = null;
        }
        if (this.mBTHeadsetListener != null) {
            this.mBTHeadsetListener = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void connectBTSco() {
        /*
            r4 = this;
            android.bluetooth.BluetoothHeadset r0 = r4.mBTHeadset     // Catch:{ NoSuchMethodException -> 0x0022, IllegalAccessException -> 0x001d, InvocationTargetException -> 0x0018 }
            java.lang.Class r0 = r0.getClass()     // Catch:{ NoSuchMethodException -> 0x0022, IllegalAccessException -> 0x001d, InvocationTargetException -> 0x0018 }
            java.lang.String r1 = "connectAudio"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x0022, IllegalAccessException -> 0x001d, InvocationTargetException -> 0x0018 }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch:{ NoSuchMethodException -> 0x0022, IllegalAccessException -> 0x001d, InvocationTargetException -> 0x0018 }
            android.bluetooth.BluetoothHeadset r1 = r4.mBTHeadset     // Catch:{ NoSuchMethodException -> 0x0022, IllegalAccessException -> 0x001d, InvocationTargetException -> 0x0018 }
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ NoSuchMethodException -> 0x0022, IllegalAccessException -> 0x001d, InvocationTargetException -> 0x0018 }
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch:{ NoSuchMethodException -> 0x0022, IllegalAccessException -> 0x001d, InvocationTargetException -> 0x0018 }
            goto L_0x0027
        L_0x0018:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x0026
        L_0x001d:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x0026
        L_0x0022:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0026:
            r0 = 0
        L_0x0027:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "AudioRoute"
            if (r0 == 0) goto L_0x0037
            java.lang.String r0 = "SCO connected successfully "
            io.agora.rtc.internal.Logging.d(r1, r0)
            goto L_0x003c
        L_0x0037:
            java.lang.String r0 = "SCO connected failed "
            io.agora.rtc.internal.Logging.d(r1, r0)
        L_0x003c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.AudioRoutingController.connectBTSco():void");
    }

    private void disConnectBTSco() {
        try {
            this.mBTHeadset.getClass().getMethod("disconnectAudio", new Class[0]).invoke(this.mBTHeadset, new Object[0]);
        } catch (NoSuchMethodException e10) {
            e10.printStackTrace();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void disableBtSco() {
        if (this.f38855am.isBluetoothScoAvailableOffCall() && this.f38855am.isBluetoothScoOn()) {
            this.f38855am.setBluetoothScoOn(false);
            this.f38855am.stopBluetoothSco();
        }
    }

    /* access modifiers changed from: private */
    public void enableBtSco() {
        if (this.f38855am.isBluetoothScoAvailableOffCall() && !this.f38855am.isBluetoothScoOn()) {
            this.f38855am.startBluetoothSco();
            this.f38855am.setBluetoothScoOn(true);
        }
    }

    private AudioManager getAudioManager() {
        Context context = this.mContext.get();
        if (context == null) {
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
    }

    /* access modifiers changed from: private */
    public String getAudioRouteDesc(int i10) {
        switch (i10) {
            case -1:
                return "UNSET";
            case 0:
                return "Headset";
            case 1:
                return "Earpiece";
            case 2:
                return "HeadsetOnly";
            case 3:
                return "Speakerphone";
            case 4:
                return "Loudspeaker";
            case 5:
                return "HeadsetBluetooth";
            default:
                return mpsrvConstants.PYRStatusUnknown;
        }
    }

    /* access modifiers changed from: private */
    public int getBtDeviceList() {
        List<BluetoothDevice> connectedDevices;
        if (!this.mA2dpEnable && !this.mHfpEnable) {
            return 0;
        }
        BluetoothHeadset bluetoothHeadset = this.mBTHeadset;
        if (bluetoothHeadset == null || (connectedDevices = bluetoothHeadset.getConnectedDevices()) == null || connectedDevices.size() <= 0) {
            return 1;
        }
        for (BluetoothDevice next : connectedDevices) {
            if (next != null) {
                Logging.i(TAG, "device name: " + next.getName());
            }
        }
        return 1;
    }

    private String getEventDesc(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 11 ? i10 != 112 ? i10 != 113 ? "unkown event" : "music stream event" : "communication stream event" : "set forcespeakerphone event" : "bt hfp connect/disconnect event" : "sco connect/disconnect event" : "bt a2dp connect/disconnect event" : "headset connect/disconnect event";
    }

    private boolean isAudioOnly() {
        return this.mVideoDisabled || (this.mMuteLocal && this.mMuteRemotes);
    }

    private boolean isBTConnected() {
        if (this.mBTAdapter == null) {
            this.mBTAdapter = BluetoothAdapter.getDefaultAdapter();
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mBTAdapter = defaultAdapter;
        if (2 == defaultAdapter.getProfileConnectionState(1) || 2 == this.mBTAdapter.getProfileConnectionState(2)) {
            return true;
        }
        return false;
    }

    private boolean isBtScoConnected() {
        List<BluetoothDevice> connectedDevices = this.mBTHeadset.getConnectedDevices();
        if (connectedDevices.size() > 0) {
            BluetoothDevice bluetoothDevice = connectedDevices.get(0);
            Object obj = null;
            if (Build.VERSION.SDK_INT <= 26) {
                try {
                    obj = this.mBTHeadset.getClass().getMethod("isAudioOn", new Class[0]).invoke(this.mBTHeadset, new Object[0]);
                } catch (NoSuchMethodException e10) {
                    e10.printStackTrace();
                } catch (IllegalAccessException e11) {
                    e11.printStackTrace();
                } catch (InvocationTargetException e12) {
                    e12.printStackTrace();
                }
            }
            if (this.mBTHeadset.isAudioConnected(bluetoothDevice) || (obj != null && ((Boolean) obj).booleanValue())) {
                Logging.d(TAG, "SCO connected with " + bluetoothDevice.getName());
                return true;
            }
            Logging.d(TAG, "SCO is not connected with " + bluetoothDevice.getName());
            return false;
        }
        Logging.w(TAG, "no bluetooth device connected.");
        return false;
    }

    /* access modifiers changed from: private */
    public boolean isHeadSetConnected() {
        AudioManager audioManager = this.f38855am;
        if (audioManager == null) {
            return false;
        }
        return audioManager.isWiredHeadsetOn();
    }

    /* access modifiers changed from: private */
    public boolean isSpeakerEnable() {
        AudioManager audioManager = this.f38855am;
        if (audioManager == null) {
            return true;
        }
        return audioManager.isSpeakerphoneOn();
    }

    private String modeAsString(int i10) {
        if (i10 == 0) {
            return "MODE_NORMAL";
        }
        if (i10 == 1) {
            return "MODE_RINGTONE";
        }
        if (i10 == 2) {
            return "MODE_IN_CALL";
        }
        if (i10 == 3) {
            return "MODE_IN_COMMUNICATION";
        }
        return "Unknown " + i10;
    }

    /* access modifiers changed from: private */
    public void notifyAudioBtProfileChanged() {
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        char c10 = 2;
        if (bluetoothAdapter != null) {
            if (2 == bluetoothAdapter.getProfileConnectionState(1)) {
                this.mHfpEnable = true;
            } else {
                this.mHfpEnable = false;
            }
            Logging.i(TAG, "BT headset  mHfpEnable " + this.mHfpEnable);
            if (2 == this.mBTAdapter.getProfileConnectionState(2)) {
                this.mA2dpEnable = true;
            } else {
                this.mA2dpEnable = false;
            }
            Logging.i(TAG, "BT headset  mA2dpEnable " + this.mA2dpEnable);
        } else {
            this.mHfpEnable = false;
            this.mA2dpEnable = false;
        }
        AudioRoutingListener audioRoutingListener = this.mListener.get();
        if (audioRoutingListener != null) {
            boolean z10 = this.mHfpEnable | false;
            if (!this.mA2dpEnable) {
                c10 = 0;
            }
            boolean z11 = c10 | z10;
            audioRoutingListener.onAudioBtProfileChanged(z11 ? 1 : 0);
            Logging.i(TAG, "BT headset  btProfile " + z11);
            return;
        }
        Logging.w(TAG, "failed to get audio routing listener");
    }

    /* access modifiers changed from: private */
    public void notifyAudioRoutingChanged(int i10) {
        AudioRoutingListener audioRoutingListener = this.mListener.get();
        if (audioRoutingListener != null) {
            audioRoutingListener.onAudioRoutingChanged(i10);
        } else {
            Logging.w(TAG, "failed to get audio routing listener");
        }
    }

    /* access modifiers changed from: private */
    public void resetBtAdapter() {
        Context context = this.mContext.get();
        if (this.mBTAdapter != null && hasPermission(context, "android.permission.BLUETOOTH_ADMIN")) {
            this.mBTAdapter.disable();
            try {
                Thread.sleep(500);
            } catch (Exception e10) {
                Logging.e(TAG, "resetBtAdapter failed:", e10);
            }
            this.mBTAdapter.enable();
            Logging.i(TAG, "resetBtAdapter Happened!");
        }
    }

    /* access modifiers changed from: private */
    public int routeToState(int i10) {
        Logging.i(TAG, "routeToState  " + i10);
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 3) {
            return 3;
        }
        if (i10 == 5) {
            return 5;
        }
        Logging.d(TAG, "unknown routing:  " + i10);
        return -1;
    }

    private int setTargetRouteByPriority() {
        try {
            if (this.mAvailDevices.mBTRoute != -1 && isBTConnected() && sysRouteToBt()) {
                return 5;
            }
            if (this.mAvailDevices.mHeadSetRoute != -1 && isHeadSetConnected()) {
                return 0;
            }
            AudioDeviceList audioDeviceList = this.mAvailDevices;
            int i10 = audioDeviceList.mForcedRoute;
            if (i10 != -1) {
                return i10;
            }
            return audioDeviceList.mDefaultRoute;
        } catch (Exception e10) {
            Logging.e(TAG, "fatal error setTargetRouteByPriority", e10);
            return -1;
        }
    }

    /* access modifiers changed from: private */
    public void startTimer() {
        this.dynamic_timeout += AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        Logging.d(TAG, "audio route start bluetooth timer " + this.dynamic_timeout + ", times:" + this.mScoConnectionAttemps);
        this.mEventHandler.postDelayed(this.TryConnectBtScoRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* access modifiers changed from: private */
    public boolean sysRouteToBt() {
        Context context = this.mContext.get();
        if (Build.VERSION.SDK_INT < 24 || context == null || ((MediaRouter) context.getSystemService("media_router")).getSelectedRoute(1).getDeviceType() == 3) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void tryToConnectBtSco() {
        if (this.mBTHeadset == null) {
            Logging.w(TAG, "no bluetooth profile connected");
            return;
        }
        this.mScoConnectionAttemps++;
        boolean isBtScoConnected = isBtScoConnected();
        if (this.mScoConnectionAttemps < 5) {
            startTimer();
            Logging.d(TAG, "Attemp trying sco connected: " + isBtScoConnected + "  times:" + this.mScoConnectionAttemps + "[" + btStateAsString(this.mBtScoState) + "]");
            if (!isBtScoConnected) {
                disableBtSco();
                enableBtSco();
                if (this.mScoConnectionAttemps == 4) {
                    resetBtAdapter();
                }
                Logging.e(TAG, "start bluetooth sco on ? " + this.f38855am.isBluetoothScoOn() + ",audiomode:" + this.f38855am.getMode());
                return;
            }
            cancelTimer();
            return;
        }
        Logging.e(TAG, "start bluetooth sco timeout, actual routing: ");
        cancelTimer();
        if (this.mListener.get() != null) {
            this.mListener.get().onAudioRoutingError(1030);
        }
        if (isBtScoConnected) {
            Logging.e(TAG, "BT sco has already connect ");
            return;
        }
        AudioDeviceList audioDeviceList = this.mAvailDevices;
        int i10 = audioDeviceList.mHeadSetRoute;
        if (i10 != -1) {
            changeState(i10);
            return;
        }
        int i11 = audioDeviceList.mForcedRoute;
        if (i11 != -1) {
            changeState(i11);
        } else {
            changeState(audioDeviceList.mDefaultRoute);
        }
    }

    public void changeAvailDevices(int i10, int i11) {
        int i12 = 2;
        if (i10 != 1) {
            if (i10 == 2 || i10 == 4) {
                if (this.mA2dpEnable || this.mHfpEnable) {
                    this.mAvailDevices.mBTRoute = 5;
                } else {
                    this.mAvailDevices.mBTRoute = -1;
                }
            } else if (i10 == 10) {
                this.mAvailDevices.mDefaultRoute = i11;
            } else if (i10 != 11) {
                Logging.i(TAG, "No device changed!");
            } else if (i11 == 0) {
                this.mAvailDevices.mForcedRoute = 1;
            } else {
                this.mAvailDevices.mForcedRoute = 3;
            }
        } else if (i11 >= 0) {
            AudioDeviceList audioDeviceList = this.mAvailDevices;
            if (i11 <= 0) {
                i12 = 0;
            }
            audioDeviceList.mHeadSetRoute = i12;
        } else {
            this.mAvailDevices.mHeadSetRoute = -1;
        }
        Logging.i(TAG, "event device changed!" + i10 + "  mAvailDevices.mDefaultRoute" + this.mAvailDevices.mDefaultRoute);
    }

    public void clearListenerNativeHandle() {
        Logging.d(TAG, "clearListenerNativeHandle");
        AudioRoutingListener audioRoutingListener = this.mListener.get();
        if (audioRoutingListener != null) {
            audioRoutingListener.onAudioRoutingDestroyed();
        } else {
            Logging.w(TAG, "failed to get audio routing listener");
        }
    }

    /* access modifiers changed from: protected */
    public boolean hasPermission(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public int initialize() {
        Logging.i(TAG, "initialize +");
        AudioDeviceList audioDeviceList = new AudioDeviceList();
        this.mAvailDevices = audioDeviceList;
        audioDeviceList.mDefaultRoute = -1;
        audioDeviceList.mForcedRoute = -1;
        audioDeviceList.mHeadSetRoute = -1;
        audioDeviceList.mBTRoute = -1;
        Context context = this.mContext.get();
        if (context == null || this.f38855am == null) {
            Logging.e(TAG, "Initilize Failed cause of invalid context or invalid audiomanager");
            return -1;
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.mEventHandler = new EventHandler(myLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.mEventHandler = new EventHandler(mainLooper);
            } else {
                this.mEventHandler = null;
            }
        }
        if (this.mHeadsetReceiver == null) {
            this.mHeadsetReceiver = new HeadsetBroadcastReceiver();
        }
        changeState(4);
        if (!this.mHeadsetReceiver.getRegistered()) {
            context.registerReceiver(this.mHeadsetReceiver, new IntentFilter("android.intent.action.HEADSET_PLUG"));
            this.mHeadsetReceiver.setRegistered(true);
        }
        if (this.mBTHeadsetListener != null) {
            Logging.w(TAG, "Bluetooth service Listener already been initialized");
        } else {
            try {
                this.mBTHeadsetListener = new BluetoothProfile.ServiceListener() {
                    public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
                        Logging.i(AudioRoutingController.TAG, "onServiceConnected " + i10 + " =? headset(" + 1 + ")");
                        if (i10 == 1) {
                            Logging.i(AudioRoutingController.TAG, "on BT service connected: " + i10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + bluetoothProfile);
                            BluetoothHeadset unused = AudioRoutingController.this.mBTHeadset = (BluetoothHeadset) bluetoothProfile;
                        } else if (i10 == 2) {
                            BluetoothA2dp unused2 = AudioRoutingController.this.mBtA2dp = (BluetoothA2dp) bluetoothProfile;
                        }
                    }

                    public void onServiceDisconnected(int i10) {
                        Logging.i(AudioRoutingController.TAG, "onServiceDisconnected " + i10 + " =? headset(" + 1 + ")");
                        if (i10 == 1) {
                            AudioRoutingController.this.f38855am.setBluetoothScoOn(false);
                            AudioRoutingController.this.f38855am.stopBluetoothSco();
                            AudioRoutingController.this.cancelTimer();
                            BluetoothHeadset unused = AudioRoutingController.this.mBTHeadset = null;
                            boolean unused2 = AudioRoutingController.this.mHfpEnable = false;
                        } else if (i10 == 2) {
                            boolean unused3 = AudioRoutingController.this.mA2dpEnable = false;
                            BluetoothA2dp unused4 = AudioRoutingController.this.mBtA2dp = null;
                        }
                    }
                };
            } catch (Exception e10) {
                Logging.e(TAG, "initialize failed: unable to create BluetoothProfile.ServiceListener, err=" + e10.getMessage());
            }
        }
        if (!hasPermission(context, "android.permission.BLUETOOTH")) {
            Logging.w(TAG, "lacks BLUETOOTH permission");
            return 0;
        }
        try {
            if (this.mBTHeadsetReceiver == null) {
                this.mBTHeadsetReceiver = new BTHeadsetBroadcastReceiver();
            }
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            this.mBTAdapter = defaultAdapter;
            if (defaultAdapter == null || this.mBTHeadsetListener == null) {
                Logging.e(TAG, "initialize: failed to get bluetooth adapter!!");
                return 0;
            }
            defaultAdapter.getProfileProxy(context.getApplicationContext(), this.mBTHeadsetListener, 1);
            this.mBTAdapter.getProfileProxy(context.getApplicationContext(), this.mBTHeadsetListener, 2);
            if (2 == this.mBTAdapter.getProfileConnectionState(1)) {
                this.mHfpEnable = true;
            }
            if (2 == this.mBTAdapter.getProfileConnectionState(2)) {
                this.mA2dpEnable = true;
            }
            Logging.i(TAG, "BT headset setup: mA2dpEnable = " + this.mA2dpEnable + " mHfpEnable " + this.mHfpEnable + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.mBTHeadset);
            IntentFilter intentFilter = new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            if (!this.mBTHeadsetReceiver.getRegistered()) {
                Intent registerReceiver = context.registerReceiver(this.mBTHeadsetReceiver, intentFilter);
                this.mBTHeadsetReceiver.setRegistered(true);
                if (registerReceiver != null && TextUtils.equals(registerReceiver.getAction(), "android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    if (registerReceiver.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0) != 1) {
                        Logging.i(TAG, "initial Bluetooth SCO device unconnected");
                        this.mBtScoState = 3;
                    } else {
                        Logging.i(TAG, "initial Bluetooth SCO device connected");
                        this.mBtScoState = 1;
                        this.mAvailDevices.mBTRoute = 5;
                    }
                }
            }
            getBtDeviceList();
            Logging.i(TAG, "initialize -");
            return 0;
        } catch (Exception e11) {
            Logging.e(TAG, "unable to create BluetoothHeadsetBroadcastReceiver, err:" + e11.getMessage());
        }
    }

    public void muteAudioStream(boolean z10) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                if (z10) {
                    this.f38855am.adjustStreamVolume(3, -100, 0);
                } else {
                    this.f38855am.adjustStreamVolume(3, 100, 0);
                }
            } else if (z10) {
                this.f38855am.setStreamMute(3, true);
            } else {
                this.f38855am.setStreamMute(3, false);
            }
        } catch (Exception e10) {
            Logging.e(TAG, "muteAudioStream: " + e10);
        }
    }

    public void sendEvent(int i10, int i11) {
        Logging.d(TAG, "sendEvent: [" + getEventDesc(i10) + "], Parameters: " + i11 + "... " + this.mEventHandler);
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            this.mEventHandler.sendMessage(eventHandler.obtainMessage(i10, i11, 0));
        }
    }

    public void startMonitoring(int i10, int i11) {
        Context context = this.mContext.get();
        Logging.i(TAG, "--------------Comming to startMonitoring--------------------");
        notifyAudioBtProfileChanged();
        changeAvailDevices(10, i10);
        this.mChannelProfile = i11;
        if (this.mAvailDevices.mDefaultRoute == -1) {
            if (i11 != 0 || !isAudioOnly()) {
                changeAvailDevices(10, 3);
                this.f38855am.setSpeakerphoneOn(false);
                this.f38855am.setSpeakerphoneOn(true);
            } else {
                changeAvailDevices(10, 1);
                this.f38855am.setSpeakerphoneOn(false);
            }
        }
        this.mTargetRoute = -1;
        if (getBtDeviceList() > 0) {
            this.mAvailDevices.mBTRoute = 5;
            checkNeedResetBT();
        }
        int targetRouteByPriority = setTargetRouteByPriority();
        Logging.i(TAG, "mDefaultRoute: ," + this.mAvailDevices.mDefaultRoute + "  mAvailDevices.mForcedRoute :" + this.mAvailDevices.mForcedRoute);
        Logging.i(TAG, "mBtRoute: " + getAudioRouteDesc(this.mAvailDevices.mBTRoute) + ",mAvailDevices.mHeadSetRoute :" + getAudioRouteDesc(this.mAvailDevices.mHeadSetRoute));
        changeState(targetRouteByPriority);
    }

    public void stopMonitoring() {
        Logging.i(TAG, "Stop Mornitor State process");
        changeState(4);
    }

    public void uninitialize() {
        Logging.d(TAG, "uninitialize");
        try {
            clearBTResource();
            Context context = this.mContext.get();
            if (context != null) {
                HeadsetBroadcastReceiver headsetBroadcastReceiver = this.mHeadsetReceiver;
                if (headsetBroadcastReceiver != null && headsetBroadcastReceiver.getRegistered()) {
                    context.unregisterReceiver(this.mHeadsetReceiver);
                    this.mHeadsetReceiver.setRegistered(false);
                }
                BTHeadsetBroadcastReceiver bTHeadsetBroadcastReceiver = this.mBTHeadsetReceiver;
                if (bTHeadsetBroadcastReceiver != null && bTHeadsetBroadcastReceiver.getRegistered()) {
                    context.unregisterReceiver(this.mBTHeadsetReceiver);
                    this.mBTHeadsetReceiver.setRegistered(false);
                }
            }
            this.mHeadsetReceiver = null;
            this.mBTHeadsetReceiver = null;
        } catch (Exception e10) {
            Logging.e(TAG, "AudioRoutingController uninitialize fail: ", e10);
        }
    }
}
