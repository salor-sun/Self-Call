package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2040z implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p105h5.x f29050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p105h5.k f29051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f29052c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.z$a */
    private static class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p105h5.x f29053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p048d4.d f29054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f29055e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f29056f;

        public a(InterfaceC2029n interfaceC2029n, p105h5.x xVar, p048d4.d dVar, boolean z10, boolean z11) {
            super(interfaceC2029n);
            this.f29053c = xVar;
            this.f29054d = dVar;
            this.f29055e = z10;
            this.f29056f = z11;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            try {
                if (p301v5.b.d()) {
                    p301v5.b.a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!AbstractC2018c.f(i10) && kVar != null && !AbstractC2018c.m(i10, 10) && kVar.z() != p006a5.c.f19939d) {
                    p188n4.a aVarM = kVar.m();
                    if (aVarM != null) {
                        try {
                            p188n4.a aVarF = (this.f29056f && this.f29055e) ? this.f29053c.f(this.f29054d, aVarM) : null;
                            p188n4.a.E(aVarM);
                            if (aVarF != null) {
                                try {
                                    p203o5.k kVar2 = new p203o5.k(aVarF);
                                    kVar2.j(kVar);
                                    p188n4.a.E(aVarF);
                                    try {
                                        p().d(1.0f);
                                        p().c(kVar2, i10);
                                        p203o5.k.e(kVar2);
                                        if (p301v5.b.d()) {
                                            p301v5.b.b();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        p203o5.k.e(kVar2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    p188n4.a.E(aVarF);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            p188n4.a.E(aVarM);
                            throw th3;
                        }
                    }
                    p().c(kVar, i10);
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                        return;
                    }
                    return;
                }
                p().c(kVar, i10);
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
            } catch (Throwable th4) {
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
                throw th4;
            }
        }
    }

    public C2040z(p105h5.x xVar, p105h5.k kVar, d0 d0Var) {
        this.f29050a = xVar;
        this.f29051b = kVar;
        this.f29052c = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("EncodedMemoryCacheProducer#produceResults");
            }
            g0 g0VarU = e0Var.u();
            g0VarU.d(e0Var, "EncodedMemoryCacheProducer");
            p048d4.d dVarD = this.f29051b.d(e0Var.E(), e0Var.a());
            p188n4.a aVar = e0Var.E().y(4) ? this.f29050a.get(dVarD) : null;
            try {
                if (aVar != null) {
                    p203o5.k kVar = new p203o5.k(aVar);
                    try {
                        g0VarU.j(e0Var, "EncodedMemoryCacheProducer", g0VarU.f(e0Var, "EncodedMemoryCacheProducer") ? p132j4.g.of("cached_value_found", "true") : null);
                        g0VarU.b(e0Var, "EncodedMemoryCacheProducer", true);
                        e0Var.s("memory_encoded");
                        interfaceC2029n.d(1.0f);
                        interfaceC2029n.c(kVar, 1);
                        p203o5.k.e(kVar);
                        p188n4.a.E(aVar);
                        if (p301v5.b.d()) {
                            p301v5.b.b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        p203o5.k.e(kVar);
                        throw th;
                    }
                }
                if (e0Var.S().f() < u5.b.c.ENCODED_MEMORY_CACHE.f()) {
                    a aVar2 = new a(interfaceC2029n, this.f29050a, dVarD, e0Var.E().y(8), e0Var.e().H().D());
                    g0VarU.j(e0Var, "EncodedMemoryCacheProducer", g0VarU.f(e0Var, "EncodedMemoryCacheProducer") ? p132j4.g.of("cached_value_found", "false") : null);
                    this.f29052c.b(aVar2, e0Var);
                    p188n4.a.E(aVar);
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                        return;
                    }
                    return;
                }
                g0VarU.j(e0Var, "EncodedMemoryCacheProducer", g0VarU.f(e0Var, "EncodedMemoryCacheProducer") ? p132j4.g.of("cached_value_found", "false") : null);
                g0VarU.b(e0Var, "EncodedMemoryCacheProducer", false);
                e0Var.j("memory_encoded", "nil-result");
                interfaceC2029n.c(null, 1);
                p188n4.a.E(aVar);
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
            } catch (Throwable th2) {
                p188n4.a.E(aVar);
                throw th2;
            }
        } catch (Throwable th3) {
            if (!p301v5.b.d()) {
                throw th3;
            }
            p301v5.b.b();
            throw th3;
        }
    }
}
