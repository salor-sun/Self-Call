package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2027l implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f28961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f28962b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l$a */
    private class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e0 f28963c;

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        protected void h(Throwable th) {
            C2027l.this.f28962b.b(p(), this.f28963c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            p287u5.b bVarE = this.f28963c.E();
            boolean zE = AbstractC2018c.e(i10);
            boolean zC = v0.c(kVar, bVarE.r());
            if (kVar != null && (zC || bVarE.j())) {
                if (zE && zC) {
                    p().c(kVar, i10);
                } else {
                    p().c(kVar, AbstractC2018c.o(i10, 1));
                }
            }
            if (!zE || zC || bVarE.i()) {
                return;
            }
            p203o5.k.e(kVar);
            C2027l.this.f28962b.b(p(), this.f28963c);
        }

        private a(InterfaceC2029n interfaceC2029n, e0 e0Var) {
            super(interfaceC2029n);
            this.f28963c = e0Var;
        }
    }

    public C2027l(d0 d0Var, d0 d0Var2) {
        this.f28961a = d0Var;
        this.f28962b = d0Var2;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        this.f28961a.b(new a(interfaceC2029n, e0Var), e0Var);
    }
}
