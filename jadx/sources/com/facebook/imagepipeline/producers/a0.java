package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p105h5.x f28876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p105h5.k f28877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f28878c;

    public static class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p048d4.d f28879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f28880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p105h5.x f28881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f28882f;

        public a(InterfaceC2029n interfaceC2029n, p048d4.d dVar, boolean z10, p105h5.x xVar, boolean z11) {
            super(interfaceC2029n);
            this.f28879c = dVar;
            this.f28880d = z10;
            this.f28881e = xVar;
            this.f28882f = z11;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p188n4.a aVar, int i10) {
            if (aVar == null) {
                if (AbstractC2018c.e(i10)) {
                    p().c(null, i10);
                }
            } else if (!AbstractC2018c.f(i10) || this.f28880d) {
                p188n4.a aVarF = this.f28882f ? this.f28881e.f(this.f28879c, aVar) : null;
                try {
                    p().d(1.0f);
                    InterfaceC2029n interfaceC2029nP = p();
                    if (aVarF != null) {
                        aVar = aVarF;
                    }
                    interfaceC2029nP.c(aVar, i10);
                } finally {
                    p188n4.a.E(aVarF);
                }
            }
        }
    }

    public a0(p105h5.x xVar, p105h5.k kVar, d0 d0Var) {
        this.f28876a = xVar;
        this.f28877b = kVar;
        this.f28878c = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        g0 g0VarU = e0Var.u();
        p287u5.b bVarE = e0Var.E();
        Object objA = e0Var.a();
        p287u5.d dVarL = bVarE.l();
        if (dVarL == null || dVarL.a() == null) {
            this.f28878c.b(interfaceC2029n, e0Var);
            return;
        }
        g0VarU.d(e0Var, c());
        p048d4.d dVarC = this.f28877b.c(bVarE, objA);
        p188n4.a aVar = e0Var.E().y(1) ? this.f28876a.get(dVarC) : null;
        if (aVar == null) {
            a aVar2 = new a(interfaceC2029n, dVarC, false, this.f28876a, e0Var.E().y(2));
            g0VarU.j(e0Var, c(), g0VarU.f(e0Var, c()) ? p132j4.g.of("cached_value_found", "false") : null);
            this.f28878c.b(aVar2, e0Var);
        } else {
            g0VarU.j(e0Var, c(), g0VarU.f(e0Var, c()) ? p132j4.g.of("cached_value_found", "true") : null);
            g0VarU.b(e0Var, "PostprocessedBitmapMemoryCacheProducer", true);
            e0Var.j("memory_bitmap", "postprocessed");
            interfaceC2029n.d(1.0f);
            interfaceC2029n.c(aVar, 1);
            aVar.close();
        }
    }

    protected String c() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }
}
