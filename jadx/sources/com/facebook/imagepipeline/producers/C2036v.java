package com.facebook.imagepipeline.producers;

import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p133j5.InterfaceC2565c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2036v implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p132j4.n f29033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p105h5.k f29034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f29035c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v$a */
    class a implements p047d3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0 f29036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f29037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC2029n f29038c;

        a(g0 g0Var, e0 e0Var, InterfaceC2029n interfaceC2029n) {
            this.f29036a = g0Var;
            this.f29037b = e0Var;
            this.f29038c = interfaceC2029n;
        }

        @Override // p047d3.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(p047d3.f fVar) {
            if (C2036v.f(fVar)) {
                this.f29036a.c(this.f29037b, "DiskCacheProducer", null);
                this.f29038c.b();
            } else if (fVar.n()) {
                this.f29036a.k(this.f29037b, "DiskCacheProducer", fVar.i(), null);
                C2036v.this.f29035c.b(this.f29038c, this.f29037b);
            } else {
                p203o5.k kVar = (p203o5.k) fVar.j();
                if (kVar != null) {
                    g0 g0Var = this.f29036a;
                    e0 e0Var = this.f29037b;
                    g0Var.j(e0Var, "DiskCacheProducer", C2036v.e(g0Var, e0Var, true, kVar.M()));
                    this.f29036a.b(this.f29037b, "DiskCacheProducer", true);
                    this.f29037b.s("disk");
                    this.f29038c.d(1.0f);
                    this.f29038c.c(kVar, 1);
                    kVar.close();
                } else {
                    g0 g0Var2 = this.f29036a;
                    e0 e0Var2 = this.f29037b;
                    g0Var2.j(e0Var2, "DiskCacheProducer", C2036v.e(g0Var2, e0Var2, false, 0));
                    C2036v.this.f29035c.b(this.f29038c, this.f29037b);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v$b */
    class b extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f29040a;

        b(AtomicBoolean atomicBoolean) {
            this.f29040a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f29040a.set(true);
        }
    }

    public C2036v(p132j4.n nVar, p105h5.k kVar, d0 d0Var) {
        this.f29033a = nVar;
        this.f29034b = kVar;
        this.f29035c = d0Var;
    }

    static Map e(g0 g0Var, e0 e0Var, boolean z10, int i10) {
        if (g0Var.f(e0Var, "DiskCacheProducer")) {
            return z10 ? p132j4.g.of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : p132j4.g.of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(p047d3.f fVar) {
        if (fVar.l()) {
            return true;
        }
        return fVar.n() && (fVar.i() instanceof CancellationException);
    }

    private void g(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        if (e0Var.S().f() < u5.b.c.DISK_CACHE.f()) {
            this.f29035c.b(interfaceC2029n, e0Var);
        } else {
            e0Var.j("disk", "nil-result_read");
            interfaceC2029n.c(null, 1);
        }
    }

    private p047d3.d h(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        return new a(e0Var.u(), e0Var, interfaceC2029n);
    }

    private void i(AtomicBoolean atomicBoolean, e0 e0Var) {
        e0Var.b(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        p287u5.b bVarE = e0Var.E();
        if (!e0Var.E().y(16)) {
            g(interfaceC2029n, e0Var);
            return;
        }
        e0Var.u().d(e0Var, "DiskCacheProducer");
        p048d4.d dVarD = this.f29034b.d(bVarE, e0Var.a());
        InterfaceC2565c interfaceC2565c = (InterfaceC2565c) this.f29033a.get();
        p105h5.j jVarA = C2035u.a(bVarE, interfaceC2565c.a(), interfaceC2565c.b(), interfaceC2565c.c());
        if (jVarA != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            jVarA.m(dVarD, atomicBoolean).e(h(interfaceC2029n, e0Var));
            i(atomicBoolean, e0Var);
        } else {
            e0Var.u().k(e0Var, "DiskCacheProducer", new C2035u.a("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarE.c().ordinal()).toString()), null);
            g(interfaceC2029n, e0Var);
        }
    }
}
