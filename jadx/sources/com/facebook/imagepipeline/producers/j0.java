package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f28931a;

    private final class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j0 f28932c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j0 j0Var, InterfaceC2029n interfaceC2029n) {
            super(interfaceC2029n);
            p026bb.n.g(interfaceC2029n, "consumer");
            this.f28932c = j0Var;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            p188n4.a aVarM = null;
            try {
                if (p203o5.k.a0(kVar) && kVar != null) {
                    aVarM = kVar.m();
                }
                p().c(aVarM, i10);
            } finally {
                p188n4.a.E(aVarM);
            }
        }
    }

    public j0(d0 d0Var) {
        p026bb.n.g(d0Var, "inputProducer");
        this.f28931a = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        p026bb.n.g(interfaceC2029n, "consumer");
        p026bb.n.g(e0Var, "context");
        this.f28931a.b(new a(this, interfaceC2029n), e0Var);
    }
}
