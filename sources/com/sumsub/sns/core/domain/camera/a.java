package com.sumsub.sns.core.domain.camera;

import androidx.camera.core.v1;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0016ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/domain/camera/a;", "", "Ljava/io/File;", "file", "", "b", "a", "Landroidx/camera/core/v1;", "image", "Lcom/sumsub/sns/core/domain/camera/b;", "exposure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    void a();

    void a(@NotNull v1 v1Var, @NotNull b bVar);

    void a(@NotNull File file);

    void a(@NotNull Exception exc);

    void b(@NotNull File file);
}
