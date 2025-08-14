package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

final class t0 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private TextView f1493a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private TextClassifier f1494b;

    @RequiresApi
    private static final class a {
        @NonNull
        static TextClassifier a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            if (textClassificationManager != null) {
                return textClassificationManager.getTextClassifier();
            }
            return TextClassifier.NO_OP;
        }
    }

    t0(@NonNull TextView textView) {
        this.f1493a = (TextView) i.g(textView);
    }

    @RequiresApi
    @NonNull
    public TextClassifier a() {
        TextClassifier textClassifier = this.f1494b;
        if (textClassifier == null) {
            return a.a(this.f1493a);
        }
        return textClassifier;
    }

    @RequiresApi
    public void b(@Nullable TextClassifier textClassifier) {
        this.f1494b = textClassifier;
    }
}
