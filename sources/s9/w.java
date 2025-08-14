package s9;

import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AacUtil;
import com.liveperson.infra.g;
import com.liveperson.infra.i;
import com.liveperson.infra.t;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import n7.h;

public class w {

    /* renamed from: k  reason: collision with root package name */
    public static String f27952k = "voice/";

    /* renamed from: a  reason: collision with root package name */
    private final File f27953a;

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, d> f27954b = new HashMap<>();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private c f27955c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private MediaRecorder f27956d;

    /* renamed from: e  reason: collision with root package name */
    private File f27957e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public e f27958f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public h f27959g;

    /* renamed from: h  reason: collision with root package name */
    private AudioManager f27960h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f27961i;

    /* renamed from: j  reason: collision with root package name */
    private h f27962j = new a();

    class a extends h {
        a() {
        }

        /* access modifiers changed from: protected */
        public void a() {
            w.this.f27959g.d();
            w.this.D();
        }
    }

    class b implements g<String, Exception> {
        b() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (w.this.f27958f != null) {
                w.this.f27958f.a((String) null);
                e unused = w.this.f27958f = null;
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (w.this.f27958f != null) {
                w.this.f27958f.a(str);
                e unused = w.this.f27958f = null;
            }
        }
    }

    private class c extends MediaPlayer {

        /* renamed from: a  reason: collision with root package name */
        private final String f27965a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final String f27966b;

        c(String str, String str2) {
            this.f27966b = str;
            this.f27965a = str2;
        }

        /* access modifiers changed from: package-private */
        public String b() {
            return this.f27966b;
        }

        /* access modifiers changed from: package-private */
        public String c() {
            return this.f27965a;
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return isPlaying();
        }

        /* access modifiers changed from: package-private */
        public boolean e(String str) {
            return isPlaying() && !TextUtils.isEmpty(str) && str.equals(this.f27965a);
        }
    }

    public interface d {
        void a(boolean z10, String str);

        void b(String str, int i10);
    }

    public interface e {
        void a(@Nullable String str);

        void b(@Nullable String str);
    }

    public interface f {
        void a();

        void b();
    }

    public w() {
        i iVar = i.instance;
        this.f27953a = iVar.getApplicationContext().getFilesDir();
        this.f27959g = new h();
        this.f27960h = (AudioManager) iVar.getApplicationContext().getSystemService("audio");
        this.f27961i = false;
    }

    private void i() {
        c cVar = this.f27955c;
        this.f27955c = null;
        if (cVar != null) {
            cVar.stop();
            cVar.release();
            j();
            try {
                i.instance.getApplicationContext().unregisterReceiver(this.f27962j);
            } catch (IllegalArgumentException e10) {
                u7.c.f17176a.q("LPAudioUtils", "cleanupPlayback: receiver is not registered", e10);
            }
            this.f27954b.remove(cVar.b());
        }
    }

    private void j() {
        if (this.f27961i) {
            u7.c.f17176a.a("LPAudioUtils", "continueExternalAudio: Replaying other audi");
            this.f27960h.dispatchMediaKeyEvent(new KeyEvent(0, 126));
            this.f27960h.dispatchMediaKeyEvent(new KeyEvent(1, 126));
        }
    }

    public static String k() {
        return v0.a() + ".m4a";
    }

    public static void n(String str, g<Integer, Exception> gVar) {
        if (gVar != null) {
            if (TextUtils.isEmpty(str)) {
                gVar.onError(new Exception("file path is empty"));
                return;
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(str);
                mediaPlayer.setOnPreparedListener(new s(gVar));
                mediaPlayer.prepareAsync();
            } catch (IOException e10) {
                u7.c cVar = u7.c.f17176a;
                cVar.q("LPAudioUtils", "getDuration: error getting duration of file " + str, e10);
                gVar.onError(e10);
            }
        }
    }

    @Nullable
    private String p() {
        File file = new File(this.f27953a + "/" + f27952k);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        u7.c.f17176a.d("LPAudioUtils", r7.a.ERR_00000028, "getVoiceFolder: Audio folder could not be created");
        return null;
    }

    private c q(String str, String str2, MediaPlayer.OnCompletionListener onCompletionListener) {
        c cVar = this.f27955c;
        if (cVar != null) {
            cVar.release();
        }
        c cVar2 = new c(str, str2);
        cVar2.setOnCompletionListener(onCompletionListener);
        return cVar2;
    }

    private MediaRecorder r() {
        MediaRecorder mediaRecorder = this.f27956d;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
        MediaRecorder mediaRecorder2 = new MediaRecorder();
        mediaRecorder2.setAudioChannels(1);
        mediaRecorder2.setAudioSource(1);
        mediaRecorder2.setOutputFormat(2);
        mediaRecorder2.setAudioEncoder(3);
        mediaRecorder2.setAudioSamplingRate(AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND);
        return mediaRecorder2;
    }

    private boolean t() {
        return (this.f27957e == null || this.f27956d == null) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(String str, MediaPlayer mediaPlayer) {
        if (mediaPlayer instanceof c) {
            c cVar = (c) mediaPlayer;
            d remove = this.f27954b.remove(cVar.b());
            if (cVar == this.f27955c) {
                i();
                str = cVar.c();
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("LPAudioUtils", "Playback completed: " + str);
            }
            if (remove != null) {
                remove.a(true, str);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(String str, MediaPlayer mediaPlayer) {
        if (this.f27955c == mediaPlayer) {
            y();
            mediaPlayer.start();
            u7.c.f17176a.a("LPAudioUtils", "onPrepared: Registering to detect unplugged headset");
            i.instance.getApplicationContext().registerReceiver(this.f27962j, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            d dVar = this.f27954b.get(this.f27955c.b());
            if (dVar != null) {
                dVar.b(str, mediaPlayer.getDuration());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(MediaRecorder mediaRecorder, int i10, int i11) {
        if (i10 == 800) {
            u7.c.f17176a.a("LPAudioUtils", "onInfo: maximum recoding time reached. Stop the recording and call the callback");
            E(new b());
        }
    }

    private void y() {
        if (this.f27960h.isMusicActive()) {
            this.f27961i = true;
            u7.c.f17176a.a("LPAudioUtils", "pauseExternalAudio: other audio is playing. Pausing it...");
            this.f27960h.dispatchMediaKeyEvent(new KeyEvent(0, 127));
            this.f27960h.dispatchMediaKeyEvent(new KeyEvent(1, 127));
            return;
        }
        this.f27961i = false;
    }

    public Intent A(String str) {
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        if (Build.VERSION.SDK_INT >= 33) {
            intent.putExtra("android.speech.extra.SEGMENTED_SESSION", "android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS");
            intent.putExtra("android.speech.extra.ENABLE_FORMATTING", "latency");
        }
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", m7.b.g(t.f10787b));
        intent.putExtra("android.speech.extra.LANGUAGE", str);
        return intent;
    }

    public String B(byte[] bArr) {
        FileOutputStream fileOutputStream;
        File file = new File(p(), k());
        u7.c cVar = u7.c.f17176a;
        cVar.a("LPAudioUtils", "saveByteArrayToDisk: filePath: " + file.getAbsolutePath());
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (FileNotFoundException e10) {
            u7.c.f17176a.e("LPAudioUtils", r7.a.ERR_00000029, "saveByteArrayToDisk: File not found", e10);
            return null;
        } catch (IOException e11) {
            u7.c.f17176a.e("LPAudioUtils", r7.a.ERR_0000002A, "saveByteArrayToDisk: IOException", e11);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("LPAudioUtils", "saveByteArrayToDisk: file absolute path: " + file.getAbsolutePath());
        return file.getAbsolutePath();
        throw th;
    }

    public void C(String str, int i10, e eVar) {
        boolean z10;
        u7.c cVar = u7.c.f17176a;
        cVar.a("LPAudioUtils", "startRecording: start recording with max duration (ms) : " + i10);
        this.f27957e = new File(p(), str);
        this.f27958f = eVar;
        MediaRecorder r10 = r();
        this.f27956d = r10;
        r10.setOutputFile(this.f27957e.getPath());
        this.f27956d.setMaxDuration(i10);
        this.f27956d.setOnInfoListener(new v(this));
        try {
            y();
            this.f27956d.prepare();
            this.f27956d.start();
            z10 = true;
        } catch (Throwable th2) {
            u7.c.f17176a.e("LPAudioUtils", r7.a.ERR_00000025, "failed to start audio record", th2);
            z10 = false;
        }
        if (z10) {
            a0.a("AUDIO_RECORDING_STARTED_BROADCAST");
        }
    }

    public void D() {
        d remove;
        c cVar = this.f27955c;
        if (cVar != null) {
            if (!(!cVar.d() || this.f27955c.c() == null || this.f27955c.f27966b == null || !this.f27954b.containsKey(this.f27955c.f27966b) || (remove = this.f27954b.remove(this.f27955c.f27966b)) == null)) {
                remove.a(false, this.f27955c.c());
            }
            i();
        }
    }

    public void E(g<String, Exception> gVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("LPAudioUtils", "stopRecording: stop recording");
        if (t()) {
            String path = this.f27957e.getPath();
            cVar.a("LPAudioUtils", "stopRecording: recording file path: " + path);
            try {
                this.f27956d.stop();
                this.f27956d.release();
                j();
                if (gVar != null) {
                    gVar.onSuccess(path);
                }
                e eVar = this.f27958f;
                if (eVar != null) {
                    eVar.b(path);
                }
                a0.a("AUDIO_RECORDING_STOPPED_BROADCAST");
            } catch (IllegalStateException e10) {
                u7.c.f17176a.e("LPAudioUtils", r7.a.ERR_00000026, "failed to stop audio record", e10);
            } catch (Throwable th2) {
                this.f27956d = null;
                this.f27957e = null;
                this.f27958f = null;
                throw th2;
            }
            this.f27956d = null;
            this.f27957e = null;
            this.f27958f = null;
        } else if (gVar != null) {
            gVar.onError(new Exception("missing recorded file"));
        }
    }

    public void h(String str, d dVar) {
        this.f27954b.put(str, dVar);
    }

    public int l() {
        c cVar = this.f27955c;
        if (cVar == null || !cVar.isPlaying()) {
            return -1;
        }
        return this.f27955c.getDuration();
    }

    public int m() {
        c cVar = this.f27955c;
        if (cVar == null || !cVar.isPlaying()) {
            return 0;
        }
        return this.f27955c.getCurrentPosition();
    }

    public h o() {
        return this.f27959g;
    }

    public boolean s(String str) {
        c cVar = this.f27955c;
        return cVar != null && cVar.e(str);
    }

    public void z(String str, String str2, d dVar) {
        d remove;
        if (dVar != null) {
            c cVar = this.f27955c;
            if (cVar != null) {
                if (!cVar.e(str)) {
                    if (this.f27955c.c().equals(str)) {
                        y();
                        this.f27955c.start();
                        dVar.b(str, this.f27955c.getDuration());
                        return;
                    }
                    if (!this.f27955c.c().equals(str) && this.f27954b.containsKey(this.f27955c.f27966b) && (remove = this.f27954b.remove(this.f27955c.f27966b)) != null) {
                        remove.a(false, this.f27955c.c());
                    }
                    this.f27955c.release();
                    this.f27955c = null;
                } else {
                    return;
                }
            }
            if (t()) {
                E((g<String, Exception>) null);
            }
            if (TextUtils.isEmpty(str)) {
                dVar.a(false, str);
            } else if (new File(str).exists()) {
                this.f27954b.put(str2, dVar);
                c q10 = q(str2, str, new t(this, str));
                this.f27955c = q10;
                try {
                    q10.setDataSource(str);
                    this.f27955c.setOnPreparedListener(new u(this, str));
                    this.f27955c.prepareAsync();
                } catch (IOException e10) {
                    u7.c.f17176a.e("LPAudioUtils", r7.a.ERR_00000027, "Exception while opening data source with media player.", e10);
                }
            }
        }
    }
}
