package com.pokerstars.mf;

import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Handler;
import android.os.Looper;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.util.HashMap;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class b7 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b7 f31014a = new b7();

    /* renamed from: b  reason: collision with root package name */
    private static SoundPool f31015b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f31016c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<Integer, a> f31017d = new HashMap<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f31018e = new int[0];
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static Handler f31019f = new Handler(Looper.getMainLooper());

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private int f31020a;

        /* renamed from: b  reason: collision with root package name */
        private int f31021b;

        public a(int i10, int i11) {
            this.f31020a = i10;
            this.f31021b = i11;
        }
    }

    private b7() {
    }

    public static final void c() {
        if (!f31016c && f31015b == null) {
            f31016c = true;
            SrvApplicationImpl.executeAsync(new z6(), new a7());
        }
    }

    /* access modifiers changed from: private */
    public static final void d() {
        f31015b = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).setMaxStreams(3).build();
        for (int i10 : f31018e) {
            SoundPool soundPool = f31015b;
            if (soundPool != null) {
                f31017d.put(Integer.valueOf(i10), new a(soundPool.load(f0.y0(), i10, 1), 0));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void e() {
        f31016c = false;
    }
}
