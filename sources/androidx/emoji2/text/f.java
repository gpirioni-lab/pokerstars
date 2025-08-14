package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.e;
import java.util.concurrent.ThreadPoolExecutor;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer.b f5389a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e.h f5390b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f5391c;

    public /* synthetic */ f(EmojiCompatInitializer.b bVar, e.h hVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f5389a = bVar;
        this.f5390b = hVar;
        this.f5391c = threadPoolExecutor;
    }

    public final void run() {
        this.f5389a.d(this.f5390b, this.f5391c);
    }
}
