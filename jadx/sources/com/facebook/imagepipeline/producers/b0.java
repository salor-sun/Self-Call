package com.facebook.imagepipeline.producers;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f28883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p091g5.d f28884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f28885c;

    private class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g0 f28886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e0 f28887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p287u5.d f28888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f28889f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p188n4.a f28890g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f28891h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f28892i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f28893j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.b0$a$a, reason: collision with other inner class name */
        class C0392a extends AbstractC2021f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b0 f28895a;

            C0392a(b0 b0Var) {
                this.f28895a = b0Var;
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                a.this.C();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                p188n4.a aVar;
                int i10;
                synchronized (a.this) {
                    aVar = a.this.f28890g;
                    i10 = a.this.f28891h;
                    a.this.f28890g = null;
                    a.this.f28892i = false;
                }
                if (p188n4.a.U(aVar)) {
                    try {
                        a.this.z(aVar, i10);
                        p188n4.a.E(aVar);
                    } catch (Throwable th) {
                        p188n4.a.E(aVar);
                        throw th;
                    }
                }
                a.this.x();
            }
        }

        public a(InterfaceC2029n interfaceC2029n, g0 g0Var, p287u5.d dVar, e0 e0Var) {
            super(interfaceC2029n);
            this.f28890g = null;
            this.f28891h = 0;
            this.f28892i = false;
            this.f28893j = false;
            this.f28886c = g0Var;
            this.f28888e = dVar;
            this.f28887d = e0Var;
            e0Var.b(new C0392a(b0.this));
        }

        private Map A(g0 g0Var, e0 e0Var, p287u5.d dVar) {
            if (g0Var.f(e0Var, "PostprocessorProducer")) {
                return p132j4.g.of("Postprocessor", dVar.getName());
            }
            return null;
        }

        private synchronized boolean B() {
            return this.f28889f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C() {
            if (y()) {
                p().b();
            }
        }

        private void D(Throwable th) {
            if (y()) {
                p().a(th);
            }
        }

        private void E(p188n4.a aVar, int i10) {
            boolean zE = AbstractC2018c.e(i10);
            if ((zE || B()) && !(zE && y())) {
                return;
            }
            p().c(aVar, i10);
        }

        private p188n4.a G(p203o5.e eVar) {
            p203o5.f fVar = (p203o5.f) eVar;
            p188n4.a aVarB = this.f28888e.b(fVar.H0(), b0.this.f28884b);
            try {
                p203o5.f fVarL0 = p203o5.f.L0(aVarB, eVar.D0(), fVar.u0(), fVar.i0());
                fVarL0.J(fVar.getExtras());
                return p188n4.a.W(fVarL0);
            } finally {
                p188n4.a.E(aVarB);
            }
        }

        private synchronized boolean H() {
            if (this.f28889f || !this.f28892i || this.f28893j || !p188n4.a.U(this.f28890g)) {
                return false;
            }
            this.f28893j = true;
            return true;
        }

        private boolean I(p203o5.e eVar) {
            return eVar instanceof p203o5.f;
        }

        private void J() {
            b0.this.f28885c.execute(new b());
        }

        private void K(p188n4.a aVar, int i10) {
            synchronized (this) {
                try {
                    if (this.f28889f) {
                        return;
                    }
                    p188n4.a aVar2 = this.f28890g;
                    this.f28890g = p188n4.a.u(aVar);
                    this.f28891h = i10;
                    this.f28892i = true;
                    boolean zH = H();
                    p188n4.a.E(aVar2);
                    if (zH) {
                        J();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x() {
            boolean zH;
            synchronized (this) {
                this.f28893j = false;
                zH = H();
            }
            if (zH) {
                J();
            }
        }

        private boolean y() {
            synchronized (this) {
                try {
                    if (this.f28889f) {
                        return false;
                    }
                    p188n4.a aVar = this.f28890g;
                    this.f28890g = null;
                    this.f28889f = true;
                    p188n4.a.E(aVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(p188n4.a aVar, int i10) {
            p132j4.k.b(Boolean.valueOf(p188n4.a.U(aVar)));
            if (!I((p203o5.e) aVar.M())) {
                E(aVar, i10);
                return;
            }
            this.f28886c.d(this.f28887d, "PostprocessorProducer");
            try {
                try {
                    p188n4.a aVarG = G((p203o5.e) aVar.M());
                    g0 g0Var = this.f28886c;
                    e0 e0Var = this.f28887d;
                    g0Var.j(e0Var, "PostprocessorProducer", A(g0Var, e0Var, this.f28888e));
                    E(aVarG, i10);
                    p188n4.a.E(aVarG);
                } catch (Exception e10) {
                    g0 g0Var2 = this.f28886c;
                    e0 e0Var2 = this.f28887d;
                    g0Var2.k(e0Var2, "PostprocessorProducer", e10, A(g0Var2, e0Var2, this.f28888e));
                    D(e10);
                    p188n4.a.E(null);
                }
            } catch (Throwable th) {
                p188n4.a.E(null);
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void i(p188n4.a aVar, int i10) {
            if (p188n4.a.U(aVar)) {
                K(aVar, i10);
            } else if (AbstractC2018c.e(i10)) {
                E(null, i10);
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        protected void g() {
            C();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        protected void h(Throwable th) {
            D(th);
        }
    }

    class b extends AbstractC2034t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p188n4.a aVar, int i10) {
            if (AbstractC2018c.f(i10)) {
                return;
            }
            p().c(aVar, i10);
        }

        private b(a aVar) {
            super(aVar);
        }
    }

    public b0(d0 d0Var, p091g5.d dVar, Executor executor) {
        this.f28883a = (d0) p132j4.k.g(d0Var);
        this.f28884b = dVar;
        this.f28885c = (Executor) p132j4.k.g(executor);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        g0 g0VarU = e0Var.u();
        p287u5.d dVarL = e0Var.E().l();
        p132j4.k.g(dVarL);
        this.f28883a.b(new b(new a(interfaceC2029n, g0VarU, dVarL, e0Var)), e0Var);
    }
}
