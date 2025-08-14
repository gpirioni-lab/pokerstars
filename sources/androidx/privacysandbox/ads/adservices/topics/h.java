package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import android.content.Context;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"NewApi", "ClassVerificationFailure"})
public final class h extends i {
    public h(@NotNull Context context) {
        super((TopicsManager) context.getSystemService(TopicsManager.class));
    }

    @NotNull
    public GetTopicsRequest c(@NotNull b bVar) {
        return new GetTopicsRequest.Builder().setAdsSdkName(bVar.a()).setShouldRecordObservation(bVar.b()).build();
    }
}
