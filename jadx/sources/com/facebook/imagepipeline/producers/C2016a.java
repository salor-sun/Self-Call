package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2016a implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f28875a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a$a, reason: collision with other inner class name */
    private static class C0391a extends AbstractC2034t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            if (kVar == null) {
                p().c(null, i10);
                return;
            }
            if (!p203o5.k.W(kVar)) {
                kVar.b0();
            }
            p().c(kVar, i10);
        }

        private C0391a(InterfaceC2029n interfaceC2029n) {
            super(interfaceC2029n);
        }
    }

    public C2016a(d0 d0Var) {
        this.f28875a = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        this.f28875a.b(new C0391a(interfaceC2029n), e0Var);
    }
}
