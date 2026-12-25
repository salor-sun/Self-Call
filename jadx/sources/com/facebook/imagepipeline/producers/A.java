package com.facebook.imagepipeline.producers;

import p105h5.C2479d;
import p133j5.InterfaceC2565c;

/* JADX INFO: loaded from: classes.dex */
public class A implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p132j4.n f28736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p105h5.k f28737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f28738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2479d f28739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2479d f28740e;

    private static class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f28741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p132j4.n f28742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p105h5.k f28743e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C2479d f28744f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C2479d f28745g;

        public a(InterfaceC2029n interfaceC2029n, e0 e0Var, p132j4.n nVar, p105h5.k kVar, C2479d c2479d, C2479d c2479d2) {
            super(interfaceC2029n);
            this.f28741c = e0Var;
            this.f28742d = nVar;
            this.f28743e = kVar;
            this.f28744f = c2479d;
            this.f28745g = c2479d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            boolean zD;
            try {
                if (p301v5.b.d()) {
                    p301v5.b.a("EncodedProbeProducer#onNewResultImpl");
                }
                if (!AbstractC2018c.f(i10) && kVar != null && !AbstractC2018c.m(i10, 10) && kVar.z() != p006a5.c.f19939d) {
                    p287u5.b bVarE = this.f28741c.E();
                    p048d4.d dVarD = this.f28743e.d(bVarE, this.f28741c.a());
                    this.f28744f.a(dVarD);
                    if ("memory_encoded".equals(this.f28741c.P("origin"))) {
                        if (!this.f28745g.b(dVarD)) {
                            boolean z10 = bVarE.c() == p287u5.b.EnumC0588b.SMALL;
                            InterfaceC2565c interfaceC2565c = (InterfaceC2565c) this.f28742d.get();
                            (z10 ? interfaceC2565c.a() : interfaceC2565c.b()).f(dVarD);
                            this.f28745g.a(dVarD);
                        }
                    } else if ("disk".equals(this.f28741c.P("origin"))) {
                        this.f28745g.a(dVarD);
                    }
                    p().c(kVar, i10);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                p().c(kVar, i10);
            } finally {
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
            }
        }
    }

    public A(p132j4.n nVar, p105h5.k kVar, C2479d c2479d, C2479d c2479d2, d0 d0Var) {
        this.f28736a = nVar;
        this.f28737b = kVar;
        this.f28739d = c2479d;
        this.f28740e = c2479d2;
        this.f28738c = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("EncodedProbeProducer#produceResults");
            }
            g0 g0VarU = e0Var.u();
            g0VarU.d(e0Var, c());
            a aVar = new a(interfaceC2029n, e0Var, this.f28736a, this.f28737b, this.f28739d, this.f28740e);
            g0VarU.j(e0Var, "EncodedProbeProducer", null);
            if (p301v5.b.d()) {
                p301v5.b.a("mInputProducer.produceResult");
            }
            this.f28738c.b(aVar, e0Var);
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
        return "EncodedProbeProducer";
    }
}
