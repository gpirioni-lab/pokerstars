package bj;

import androidx.annotation.NonNull;
import bj.g;
import bj.j;
import bj.l;
import cj.c;
import ko.s;
import lo.d;

public interface i {

    public interface a<P extends i> {
        void a(@NonNull P p10);
    }

    public interface b {
        <P extends i> void a(@NonNull Class<P> cls, @NonNull a<? super P> aVar);
    }

    void afterRender(@NonNull s sVar, @NonNull l lVar);

    void beforeRender(@NonNull s sVar);

    void configure(@NonNull b bVar);

    void configureConfiguration(@NonNull g.b bVar);

    void configureParser(@NonNull d.b bVar);

    void configureSpansFactory(@NonNull j.a aVar);

    void configureTheme(@NonNull c.a aVar);

    void configureVisitor(@NonNull l.b bVar);

    @NonNull
    String processMarkdown(@NonNull String str);
}
