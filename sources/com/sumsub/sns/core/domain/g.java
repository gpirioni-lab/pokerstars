package com.sumsub.sns.core.domain;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\n\u000bJ,\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&J\b\u0010\n\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\bH&R\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/domain/g;", "", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/RectF;", "capturingRect", "Lkotlin/Function1;", "Lcom/sumsub/sns/core/domain/g$a;", "", "onResult", "a", "b", "", "getName", "()Ljava/lang/String;", "name", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface g {

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/domain/g$a;", "", "Landroid/graphics/Bitmap;", "a", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "image", "<init>", "(Landroid/graphics/Bitmap;)V", "b", "c", "d", "e", "Lcom/sumsub/sns/core/domain/g$a$a;", "Lcom/sumsub/sns/core/domain/g$a$b;", "Lcom/sumsub/sns/core/domain/g$a$c;", "Lcom/sumsub/sns/core/domain/g$a$d;", "Lcom/sumsub/sns/core/domain/g$a$e;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f34529a;

        @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/domain/g$a$a;", "Lcom/sumsub/sns/core/domain/g$a;", "", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "e", "Landroid/graphics/Bitmap;", "image", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/Throwable;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.domain.g$a$a  reason: collision with other inner class name */
        public static final class C0580a extends a {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final Throwable f34530b;

            public C0580a(@NotNull Bitmap bitmap, @NotNull Throwable th2) {
                super(bitmap, (DefaultConstructorMarker) null);
                this.f34530b = th2;
            }

            @NotNull
            public final Throwable b() {
                return this.f34530b;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/domain/g$a$b;", "Lcom/sumsub/sns/core/domain/g$a;", "Landroid/util/Size;", "b", "Landroid/util/Size;", "c", "()Landroid/util/Size;", "trackSize", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "faceBox", "Landroid/graphics/Bitmap;", "image", "<init>", "(Landroid/graphics/Bitmap;Landroid/util/Size;Landroid/graphics/RectF;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b extends a {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final Size f34531b;
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private final RectF f34532c;

            public b(@NotNull Bitmap bitmap, @NotNull Size size, @NotNull RectF rectF) {
                super(bitmap, (DefaultConstructorMarker) null);
                this.f34531b = size;
                this.f34532c = rectF;
            }

            @NotNull
            public final RectF b() {
                return this.f34532c;
            }

            @NotNull
            public final Size c() {
                return this.f34531b;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/domain/g$a$c;", "Lcom/sumsub/sns/core/domain/g$a;", "Landroid/graphics/Bitmap;", "image", "<init>", "(Landroid/graphics/Bitmap;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class c extends a {
            public c(@NotNull Bitmap bitmap) {
                super(bitmap, (DefaultConstructorMarker) null);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/domain/g$a$d;", "Lcom/sumsub/sns/core/domain/g$a;", "Landroid/graphics/RectF;", "b", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "faceBox", "Landroid/graphics/Bitmap;", "image", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class d extends a {
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final RectF f34533b;

            public d(@NotNull Bitmap bitmap, @NotNull RectF rectF) {
                super(bitmap, (DefaultConstructorMarker) null);
                this.f34533b = rectF;
            }

            @NotNull
            public final RectF b() {
                return this.f34533b;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/domain/g$a$e;", "Lcom/sumsub/sns/core/domain/g$a;", "Landroid/graphics/Bitmap;", "image", "<init>", "(Landroid/graphics/Bitmap;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class e extends a {
            public e(@NotNull Bitmap bitmap) {
                super(bitmap, (DefaultConstructorMarker) null);
            }
        }

        private a(Bitmap bitmap) {
            this.f34529a = bitmap;
        }

        public /* synthetic */ a(Bitmap bitmap, DefaultConstructorMarker defaultConstructorMarker) {
            this(bitmap);
        }

        @NotNull
        public final Bitmap a() {
            return this.f34529a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/domain/g$b;", "", "", "a", "I", "c", "()I", "width", "b", "height", "", "[B", "()[B", "jpeg", "<init>", "(II[B)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f34534a;

        /* renamed from: b  reason: collision with root package name */
        private final int f34535b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f34536c;

        public b(int i10, int i11, @NotNull byte[] bArr) {
            this.f34534a = i10;
            this.f34535b = i11;
            this.f34536c = bArr;
        }

        @NotNull
        public final byte[] b() {
            return this.f34536c;
        }
    }

    void a();

    void a(@NotNull Bitmap bitmap, @NotNull RectF rectF, @NotNull Function1<? super a, Unit> function1);

    void b();

    @NotNull
    String getName();
}
