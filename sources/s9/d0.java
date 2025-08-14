package s9;

import android.os.Bundle;
import android.speech.RecognitionListener;
import android.widget.EditText;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import s9.w;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u0001\u0005B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001c\u0012\u0006\u0010%\u001a\u00020\u001f¢\u0006\u0004\b/\u00100J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\u001a\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\"\u0010%\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010*\u001a\u00060&j\u0002`'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00062"}, d2 = {"Ls9/d0;", "Landroid/speech/RecognitionListener;", "Landroid/os/Bundle;", "results", "", "a", "b", "params", "onReadyForSpeech", "segmentResults", "onSegmentResults", "onEndOfSegmentedSession", "onBeginningOfSpeech", "", "rmsdB", "onRmsChanged", "", "buffer", "onBufferReceived", "onEndOfSpeech", "", "error", "onError", "onResults", "partialResults", "onPartialResults", "eventType", "onEvent", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "editText", "Ls9/w$f;", "Ls9/w$f;", "getCallback", "()Ls9/w$f;", "setCallback", "(Ls9/w$f;)V", "callback", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "c", "Ljava/lang/StringBuilder;", "stringBuilder", "", "d", "Z", "speechInProgress", "<init>", "(Landroid/widget/EditText;Ls9/w$f;)V", "e", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class d0 implements RecognitionListener {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f27866e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private EditText f27867a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private w.f f27868b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private StringBuilder f27869c = new StringBuilder();

    /* renamed from: d  reason: collision with root package name */
    private boolean f27870d;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Ls9/d0$a;", "", "", "RMS_LEVEL_THRESHOLD", "F", "", "TEXT_SOURCE_SPEECH_RECOGNITION", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public d0(@NotNull EditText editText, @NotNull w.f fVar) {
        this.f27867a = editText;
        this.f27868b = fVar;
    }

    private final void a(Bundle bundle) {
        boolean z10;
        ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.f27869c.append(stringArrayList.get(0));
            this.f27867a.setTag("TEXT_SOURCE_SPEECH_RECOGNITION");
            this.f27867a.setText(this.f27869c);
            b();
            this.f27867a.setTag((Object) null);
        }
    }

    private final void b() {
        this.f27867a.requestFocus();
        EditText editText = this.f27867a;
        editText.setSelection(editText.length());
    }

    public void onBeginningOfSpeech() {
        this.f27868b.a();
        this.f27870d = true;
        StringBuilder unused = n.i(this.f27869c);
        this.f27869c.append(this.f27867a.getText());
        b();
    }

    public void onBufferReceived(byte[] bArr) {
    }

    public void onEndOfSegmentedSession() {
        this.f27868b.b();
    }

    public void onEndOfSpeech() {
        this.f27870d = false;
    }

    public void onError(int i10) {
        this.f27868b.b();
        this.f27870d = false;
    }

    public void onEvent(int i10, Bundle bundle) {
    }

    public void onPartialResults(@NotNull Bundle bundle) {
        boolean z10;
        ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.f27867a.setTag("TEXT_SOURCE_SPEECH_RECOGNITION");
            this.f27867a.setText("");
            this.f27867a.append(this.f27869c);
            this.f27867a.append(stringArrayList.get(0));
            b();
            this.f27867a.setTag((Object) null);
        }
    }

    public void onReadyForSpeech(Bundle bundle) {
    }

    public void onResults(@NotNull Bundle bundle) {
        a(bundle);
        this.f27868b.b();
    }

    public void onRmsChanged(float f10) {
        if (this.f27870d && Float.compare(f10, 8.0f) >= 0) {
            this.f27868b.a();
        }
    }

    public void onSegmentResults(@NotNull Bundle bundle) {
        a(bundle);
    }
}
