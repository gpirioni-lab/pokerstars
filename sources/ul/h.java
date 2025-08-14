package ul;

import em.d;
import java.lang.reflect.AnnotatedElement;
import java.util.List;
import nm.c;
import org.jetbrains.annotations.NotNull;

public interface h extends d {
    e a(@NotNull c cVar);

    @NotNull
    List<e> getAnnotations();

    AnnotatedElement getElement();
}
