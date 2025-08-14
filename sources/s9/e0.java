package s9;

import android.speech.SpeechRecognizer;
import com.liveperson.infra.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Ls9/e0;", "", "Landroid/speech/SpeechRecognizer;", "b", "Lsk/m;", "a", "()Landroid/speech/SpeechRecognizer;", "instance", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class e0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e0 f27872a = new e0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f27873b = o.a(a.f27874l);

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/speech/SpeechRecognizer;", "kotlin.jvm.PlatformType", "b", "()Landroid/speech/SpeechRecognizer;"}, k = 3, mv = {1, 6, 0})
    static final class a extends t implements Function0<SpeechRecognizer> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f27874l = new a();

        a() {
            super(0);
        }

        /* renamed from: b */
        public final SpeechRecognizer invoke() {
            return SpeechRecognizer.createSpeechRecognizer(i.instance.getApplicationContext());
        }
    }

    private e0() {
    }

    @NotNull
    public final SpeechRecognizer a() {
        return (SpeechRecognizer) f27873b.getValue();
    }
}
