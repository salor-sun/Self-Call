package com.swmansion.rnscreens.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0441a f33808c = new C0441a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f33809d = new a(new b(Integer.MIN_VALUE, false), 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f33810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f33811b;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.utils.a$a, reason: collision with other inner class name */
    public static final class C0441a {
        public /* synthetic */ C0441a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a() {
            return a.f33809d;
        }

        private C0441a() {
        }
    }

    public a(b bVar, float f10) {
        n.g(bVar, "cacheKey");
        this.f33810a = bVar;
        this.f33811b = f10;
    }

    public final float b() {
        return this.f33811b;
    }

    public final boolean c(b bVar) {
        n.g(bVar, "key");
        return this.f33810a.a() != Integer.MIN_VALUE && n.c(this.f33810a, bVar);
    }
}
