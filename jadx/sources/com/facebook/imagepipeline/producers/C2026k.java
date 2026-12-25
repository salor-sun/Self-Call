package com.facebook.imagepipeline.producers;

import p105h5.C2479d;
import p133j5.InterfaceC2565c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2026k implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p105h5.x f28933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p132j4.n f28934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p105h5.k f28935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f28936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2479d f28937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C2479d f28938f;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k$a */
    private static class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f28939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p105h5.x f28940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p132j4.n f28941e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p105h5.k f28942f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C2479d f28943g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final C2479d f28944h;

        public a(InterfaceC2029n interfaceC2029n, e0 e0Var, p105h5.x xVar, p132j4.n nVar, p105h5.k kVar, C2479d c2479d, C2479d c2479d2) {
            super(interfaceC2029n);
            this.f28939c = e0Var;
            this.f28940d = xVar;
            this.f28941e = nVar;
            this.f28942f = kVar;
            this.f28943g = c2479d;
            this.f28944h = c2479d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p188n4.a aVar, int i10) {
            boolean zD;
            try {
                if (p301v5.b.d()) {
                    p301v5.b.a("BitmapProbeProducer#onNewResultImpl");
                }
                if (!AbstractC2018c.f(i10) && aVar != null && !AbstractC2018c.m(i10, 8)) {
                    p287u5.b bVarE = this.f28939c.E();
                    p048d4.d dVarD = this.f28942f.d(bVarE, this.f28939c.a());
                    String str = (String) this.f28939c.P("origin");
                    if (str != null && str.equals("memory_bitmap")) {
                        if (this.f28939c.e().H().E() && !this.f28943g.b(dVarD)) {
                            this.f28940d.b(dVarD);
                            this.f28943g.a(dVarD);
                        }
                        if (this.f28939c.e().H().C() && !this.f28944h.b(dVarD)) {
                            boolean z10 = bVarE.c() == p287u5.b.EnumC0588b.SMALL;
                            InterfaceC2565c interfaceC2565c = (InterfaceC2565c) this.f28941e.get();
                            (z10 ? interfaceC2565c.a() : interfaceC2565c.b()).f(dVarD);
                            this.f28944h.a(dVarD);
                        }
                    }
                    p().c(aVar, i10);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                p().c(aVar, i10);
            } finally {
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
            }
        }
    }

    public C2026k(p105h5.x xVar, p132j4.n nVar, p105h5.k kVar, C2479d c2479d, C2479d c2479d2, d0 d0Var) {
        this.f28933a = xVar;
        this.f28934b = nVar;
        this.f28935c = kVar;
        this.f28937e = c2479d;
        this.f28938f = c2479d2;
        this.f28936d = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("BitmapProbeProducer#produceResults");
            }
            g0 g0VarU = e0Var.u();
            g0VarU.d(e0Var, c());
            a aVar = new a(interfaceC2029n, e0Var, this.f28933a, this.f28934b, this.f28935c, this.f28937e, this.f28938f);
            g0VarU.j(e0Var, "BitmapProbeProducer", null);
            if (p301v5.b.d()) {
                p301v5.b.a("mInputProducer.produceResult");
            }
            this.f28936d.b(aVar, e0Var);
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        } finally {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    protected String c() {
        return "BitmapProbeProducer";
    }
}
