package com.urbanairship.util;

import com.urbanairship.Predicate;
import com.urbanairship.util.IvyVersionMatcher;

public final /* synthetic */ class c implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f38083a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IvyVersionMatcher.a f38084b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38085c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ IvyVersionMatcher.a f38086d;

    public /* synthetic */ c(String str, IvyVersionMatcher.a aVar, String str2, IvyVersionMatcher.a aVar2) {
        this.f38083a = str;
        this.f38084b = aVar;
        this.f38085c = str2;
        this.f38086d = aVar2;
    }

    public final boolean apply(Object obj) {
        return IvyVersionMatcher.h(this.f38083a, this.f38084b, this.f38085c, this.f38086d, (String) obj);
    }
}
