package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2024i implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p105h5.x f28917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p105h5.k f28918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f28919c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i$a */
    class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p048d4.d f28920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28921d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2029n interfaceC2029n, p048d4.d dVar, boolean z10) {
            super(interfaceC2029n);
            this.f28920c = dVar;
            this.f28921d = z10;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p188n4.a aVar, int i10) {
            p188n4.a aVar2;
            try {
                if (p301v5.b.d()) {
                    p301v5.b.a("BitmapMemoryCacheProducer#onNewResultImpl");
                }
                boolean zE = AbstractC2018c.e(i10);
                if (aVar == null) {
                    if (zE) {
                        p().c(null, i10);
                    }
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                        return;
                    }
                    return;
                }
                if (!((p203o5.e) aVar.M()).T0() && !AbstractC2018c.n(i10, 8)) {
                    if (!zE && (aVar2 = C2024i.this.f28917a.get(this.f28920c)) != null) {
                        try {
                            p203o5.p pVarD0 = ((p203o5.e) aVar.M()).D0();
                            p203o5.p pVarD1 = ((p203o5.e) aVar2.M()).D0();
                            if (pVarD1.a() || pVarD1.c() >= pVarD0.c()) {
                                p().c(aVar2, i10);
                                p188n4.a.E(aVar2);
                                if (p301v5.b.d()) {
                                    p301v5.b.b();
                                    return;
                                }
                                return;
                            }
                            p188n4.a.E(aVar2);
                        } catch (Throwable th) {
                            p188n4.a.E(aVar2);
                            throw th;
                        }
                    }
                    p188n4.a aVarF = this.f28921d ? C2024i.this.f28917a.f(this.f28920c, aVar) : null;
                    if (zE) {
                        try {
                            p().d(1.0f);
                        } catch (Throwable th2) {
                            p188n4.a.E(aVarF);
                            throw th2;
                        }
                    }
                    InterfaceC2029n interfaceC2029nP = p();
                    if (aVarF != null) {
                        aVar = aVarF;
                    }
                    interfaceC2029nP.c(aVar, i10);
                    p188n4.a.E(aVarF);
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                        return;
                    }
                    return;
                }
                p().c(aVar, i10);
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
            } catch (Throwable th3) {
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
                throw th3;
            }
        }
    }

    public C2024i(p105h5.x xVar, p105h5.k kVar, d0 d0Var) {
        this.f28917a = xVar;
        this.f28918b = kVar;
        this.f28919c = d0Var;
    }

    private static void f(p203o5.l lVar, e0 e0Var) {
        e0Var.J(lVar.getExtras());
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        boolean zD;
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("BitmapMemoryCacheProducer#produceResults");
            }
            g0 g0VarU = e0Var.u();
            g0VarU.d(e0Var, e());
            p048d4.d dVarB = this.f28918b.b(e0Var.E(), e0Var.a());
            p188n4.a aVar = e0Var.E().y(1) ? this.f28917a.get(dVarB) : null;
            if (aVar != null) {
                f((p203o5.l) aVar.M(), e0Var);
                boolean zA = ((p203o5.e) aVar.M()).D0().a();
                if (zA) {
                    g0VarU.j(e0Var, e(), g0VarU.f(e0Var, e()) ? p132j4.g.of("cached_value_found", "true") : null);
                    g0VarU.b(e0Var, e(), true);
                    e0Var.j("memory_bitmap", d());
                    interfaceC2029n.d(1.0f);
                }
                interfaceC2029n.c(aVar, AbstractC2018c.l(zA));
                aVar.close();
                if (zA) {
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (e0Var.S().f() >= u5.b.c.BITMAP_MEMORY_CACHE.f()) {
                g0VarU.j(e0Var, e(), g0VarU.f(e0Var, e()) ? p132j4.g.of("cached_value_found", "false") : null);
                g0VarU.b(e0Var, e(), false);
                e0Var.j("memory_bitmap", d());
                interfaceC2029n.c(null, 1);
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            InterfaceC2029n interfaceC2029nG = g(interfaceC2029n, dVarB, e0Var.E().y(2));
            g0VarU.j(e0Var, e(), g0VarU.f(e0Var, e()) ? p132j4.g.of("cached_value_found", "false") : null);
            if (p301v5.b.d()) {
                p301v5.b.a("mInputProducer.produceResult");
            }
            this.f28919c.b(interfaceC2029nG, e0Var);
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        } finally {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    protected String d() {
        return "pipe_bg";
    }

    protected String e() {
        return "BitmapMemoryCacheProducer";
    }

    protected InterfaceC2029n g(InterfaceC2029n interfaceC2029n, p048d4.d dVar, boolean z10) {
        return new a(interfaceC2029n, dVar, z10);
    }
}
