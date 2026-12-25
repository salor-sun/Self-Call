package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public class n0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f28969a;

    class a extends AbstractC2034t {
        a(InterfaceC2029n interfaceC2029n) {
            super(interfaceC2029n);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        protected void i(Object obj, int i10) {
            if (AbstractC2018c.e(i10)) {
                p().c(null, i10);
            }
        }
    }

    public n0(d0 d0Var) {
        this.f28969a = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        this.f28969a.b(new a(interfaceC2029n), e0Var);
    }
}
