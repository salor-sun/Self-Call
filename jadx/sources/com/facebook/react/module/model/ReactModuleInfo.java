package com.facebook.react.module.model;

import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactModuleInfo {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f29618g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f29622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f29623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f29624f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Class cls) {
            n.g(cls, "clazz");
            return TurboModule.class.isAssignableFrom(cls);
        }

        private a() {
        }
    }

    public ReactModuleInfo(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13) {
        n.g(str, "name");
        n.g(str2, "className");
        this.f29619a = str;
        this.f29620b = str2;
        this.f29621c = z10;
        this.f29622d = z11;
        this.f29623e = z12;
        this.f29624f = z13;
    }

    public final boolean a() {
        return this.f29621c;
    }

    public final String b() {
        return this.f29620b;
    }

    public final boolean c() {
        return this.f29623e;
    }

    public final boolean d() {
        return this.f29624f;
    }

    public final String e() {
        return this.f29619a;
    }

    public final boolean f() {
        return this.f29622d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReactModuleInfo(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this(str, str2, z10, z11, z13, z14);
        n.g(str, "name");
        n.g(str2, "className");
    }
}
