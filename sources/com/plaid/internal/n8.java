package com.plaid.internal;

import com.plaid.link.event.LinkEvent;
import com.plaid.link.event.LinkEventMetadata;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkSuccess;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

public final class n8 {

    /* renamed from: d  reason: collision with root package name */
    public static final Locale f22917d = Locale.ENGLISH;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final a f22918a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final zn.a f22919b;

    /* renamed from: c  reason: collision with root package name */
    public String f22920c;

    public interface a {
        void a(@NotNull LinkEvent linkEvent);

        void a(@NotNull LinkExit linkExit);

        void a(@NotNull LinkSuccess linkSuccess);

        void a(String str);

        void a(@NotNull String str, @NotNull LinkEventMetadata linkEventMetadata);

        void a(@NotNull Throwable th2);

        void a(@NotNull Map<String, String> map);

        void c(@NotNull String str);
    }

    public n8(@NotNull a aVar, @NotNull zn.a aVar2) {
        this.f22918a = aVar;
        this.f22919b = aVar2;
    }

    public final void a(Map<String, String> map) {
        try {
            this.f22918a.a(LinkEvent.Companion.fromMap$link_sdk_release(map));
        } catch (NoSuchElementException unused) {
            this.f22918a.a((Throwable) new x4("Failed to parse event"));
        }
    }
}
