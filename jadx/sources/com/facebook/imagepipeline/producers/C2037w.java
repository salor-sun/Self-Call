package com.facebook.imagepipeline.producers;

import p133j5.InterfaceC2565c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2037w implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p132j4.n f29043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p105h5.k f29044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f29045c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w$a */
    private static class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f29046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p132j4.n f29047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p105h5.k f29048e;

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            this.f29046c.u().d(this.f29046c, "DiskCacheWriteProducer");
            if (AbstractC2018c.f(i10) || kVar == null || AbstractC2018c.m(i10, 10) || kVar.z() == p006a5.c.f19939d) {
                this.f29046c.u().j(this.f29046c, "DiskCacheWriteProducer", null);
                p().c(kVar, i10);
                return;
            }
            p287u5.b bVarE = this.f29046c.E();
            p048d4.d dVarD = this.f29048e.d(bVarE, this.f29046c.a());
            InterfaceC2565c interfaceC2565c = (InterfaceC2565c) this.f29047d.get();
            p105h5.j jVarA = C2035u.a(bVarE, interfaceC2565c.a(), interfaceC2565c.b(), interfaceC2565c.c());
            if (jVarA != null) {
                jVarA.p(dVarD, kVar);
                this.f29046c.u().j(this.f29046c, "DiskCacheWriteProducer", null);
                p().c(kVar, i10);
                return;
            }
            this.f29046c.u().k(this.f29046c, "DiskCacheWriteProducer", new C2035u.a("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarE.c().ordinal()).toString()), null);
            p().c(kVar, i10);
        }

        private a(InterfaceC2029n interfaceC2029n, e0 e0Var, p132j4.n nVar, p105h5.k kVar) {
            super(interfaceC2029n);
            this.f29046c = e0Var;
            this.f29047d = nVar;
            this.f29048e = kVar;
        }
    }

    public C2037w(p132j4.n nVar, p105h5.k kVar, d0 d0Var) {
        this.f29043a = nVar;
        this.f29044b = kVar;
        this.f29045c = d0Var;
    }

    private void c(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        e0 e0Var2;
        if (e0Var.S().f() >= u5.b.c.DISK_CACHE.f()) {
            e0Var.j("disk", "nil-result_write");
            interfaceC2029n.c(null, 1);
            return;
        }
        if (e0Var.E().y(32)) {
            e0Var2 = e0Var;
            interfaceC2029n = new a(interfaceC2029n, e0Var2, this.f29043a, this.f29044b);
        } else {
            e0Var2 = e0Var;
        }
        this.f29045c.b(interfaceC2029n, e0Var2);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        c(interfaceC2029n, e0Var);
    }
}
