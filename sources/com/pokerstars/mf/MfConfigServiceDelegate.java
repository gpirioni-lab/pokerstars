package com.pokerstars.mf;

import com.pokerstars.mpsrv.AvatarGalleryCategory;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.VectorAvatarGalleryImage;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public abstract class MfConfigServiceDelegate {
    protected MfConfigServiceDelegate() {
        f0.M.post(new c1(this));
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(MfConfigServiceDelegate mfConfigServiceDelegate) {
        b1.f30981c.a(mfConfigServiceDelegate);
    }

    public final void b() {
        b1.f30981c.c(this);
    }

    public void c(@NotNull Error error) {
    }

    public void d(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, AvatarGalleryCategory avatarGalleryCategory) {
    }

    public void e() {
    }

    public void f() {
    }

    public void g() {
    }

    public void h(@NotNull String str, @NotNull String str2) {
    }

    public void i(@NotNull Error error) {
    }
}
