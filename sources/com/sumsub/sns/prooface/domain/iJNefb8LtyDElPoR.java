package com.sumsub.sns.prooface.domain;

import android.graphics.Bitmap;
import android.graphics.Color;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/prooface/domain/iJNefb8LtyDElPoR;", "", "Landroid/graphics/Bitmap;", "image", "Lkotlin/Pair;", "", "", "wrgwWYmEq4lCRZfeconmk", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class iJNefb8LtyDElPoR {
    @NotNull
    public static final iJNefb8LtyDElPoR wrgwWYmEq4lCRZfeconmk = new iJNefb8LtyDElPoR();

    private iJNefb8LtyDElPoR() {
    }

    @NotNull
    public final Pair<Integer, Float> wrgwWYmEq4lCRZfeconmk(@NotNull Bitmap bitmap) {
        try {
            int pixel = Bitmap.createScaledBitmap(bitmap, 1, 1, false).getPixel(0, 0);
            return new Pair<>(Integer.valueOf(pixel), Float.valueOf(((float) 200) * ((float) (((((double) Color.red(pixel)) / 255.0d) * 0.2126d) + ((((double) Color.green(pixel)) / 255.0d) * 0.7152d) + ((((double) Color.blue(pixel)) / 255.0d) * 0.0722d)))));
        } catch (Exception unused) {
            return new Pair<>(0, Float.valueOf(0.0f));
        }
    }
}
