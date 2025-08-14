package bj;

import androidx.annotation.NonNull;
import bj.g;
import bj.i;
import bj.j;
import bj.l;
import cj.c;
import ko.s;
import lo.d;

public abstract class a implements i {
    public void afterRender(@NonNull s sVar, @NonNull l lVar) {
    }

    public void beforeRender(@NonNull s sVar) {
    }

    public void configure(@NonNull i.b bVar) {
    }

    public void configureConfiguration(@NonNull g.b bVar) {
    }

    public void configureParser(@NonNull d.b bVar) {
    }

    public void configureSpansFactory(@NonNull j.a aVar) {
    }

    public void configureTheme(@NonNull c.a aVar) {
    }

    public void configureVisitor(@NonNull l.b bVar) {
    }

    @NonNull
    public String processMarkdown(@NonNull String str) {
        return str;
    }
}
