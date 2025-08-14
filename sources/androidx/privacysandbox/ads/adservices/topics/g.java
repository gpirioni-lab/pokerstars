package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import android.content.Context;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"NewApi", "ClassVerificationFailure"})
public final class g extends i {
    public g(@NotNull Context context) {
        super((TopicsManager) context.getSystemService(TopicsManager.class));
    }
}
