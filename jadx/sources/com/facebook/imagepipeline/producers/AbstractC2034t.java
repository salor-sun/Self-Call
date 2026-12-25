package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2034t extends AbstractC2018c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2029n f29026b;

    public AbstractC2034t(InterfaceC2029n interfaceC2029n) {
        p026bb.n.g(interfaceC2029n, "consumer");
        this.f29026b = interfaceC2029n;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC2018c
    protected void g() {
        this.f29026b.b();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC2018c
    protected void h(Throwable th) {
        p026bb.n.g(th, "t");
        this.f29026b.a(th);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC2018c
    protected void j(float f10) {
        this.f29026b.d(f10);
    }

    public final InterfaceC2029n p() {
        return this.f29026b;
    }
}
