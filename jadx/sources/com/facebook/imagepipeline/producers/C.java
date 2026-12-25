package com.facebook.imagepipeline.producers;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2029n f28747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f28748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f28749c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f28750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p119i5.b f28751e;

    public C(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        this.f28747a = interfaceC2029n;
        this.f28748b = e0Var;
    }

    public InterfaceC2029n a() {
        return this.f28747a;
    }

    public e0 b() {
        return this.f28748b;
    }

    public long c() {
        return this.f28749c;
    }

    public g0 d() {
        return this.f28748b.u();
    }

    public int e() {
        return this.f28750d;
    }

    public p119i5.b f() {
        return this.f28751e;
    }

    public Uri g() {
        return this.f28748b.E().v();
    }

    public void h(long j10) {
        this.f28749c = j10;
    }

    public void i(int i10) {
        this.f28750d = i10;
    }

    public void j(p119i5.b bVar) {
        this.f28751e = bVar;
    }
}
