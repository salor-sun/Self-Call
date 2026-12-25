package com.facebook.imagepipeline.producers;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class k0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p174m4.i f28946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f28947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f28948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p315w5.d f28949e;

    private class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f28950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p315w5.d f28951d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final e0 f28952e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f28953f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final G f28954g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k0$a$a, reason: collision with other inner class name */
        class C0393a implements G.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k0 f28956a;

            C0393a(k0 k0Var) {
                this.f28956a = k0Var;
            }

            @Override // com.facebook.imagepipeline.producers.G.d
            public void a(p203o5.k kVar, int i10) throws Throwable {
                if (kVar == null) {
                    a.this.p().c(null, i10);
                } else {
                    a aVar = a.this;
                    aVar.w(kVar, i10, (p315w5.c) p132j4.k.g(aVar.f28951d.createImageTranscoder(kVar.z(), a.this.f28950c)));
                }
            }
        }

        class b extends AbstractC2021f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k0 f28958a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC2029n f28959b;

            b(k0 k0Var, InterfaceC2029n interfaceC2029n) {
                this.f28958a = k0Var;
                this.f28959b = interfaceC2029n;
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC2021f, com.facebook.imagepipeline.producers.f0
            public void a() {
                if (a.this.f28952e.z()) {
                    a.this.f28954g.h();
                }
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                a.this.f28954g.c();
                a.this.f28953f = true;
                this.f28959b.b();
            }
        }

        a(InterfaceC2029n interfaceC2029n, e0 e0Var, boolean z10, p315w5.d dVar) {
            super(interfaceC2029n);
            this.f28953f = false;
            this.f28952e = e0Var;
            Boolean boolS = e0Var.E().s();
            this.f28950c = boolS != null ? boolS.booleanValue() : z10;
            this.f28951d = dVar;
            this.f28954g = new G(k0.this.f28945a, new C0393a(k0.this), 100);
            e0Var.b(new b(k0.this, interfaceC2029n));
        }

        private p203o5.k A(p203o5.k kVar) {
            p119i5.h hVarT = this.f28952e.E().t();
            return (hVarT.h() || !hVarT.g()) ? kVar : y(kVar, hVarT.f());
        }

        private p203o5.k B(p203o5.k kVar) {
            return (this.f28952e.E().t().d() || kVar.u0() == 0 || kVar.u0() == -1) ? kVar : y(kVar, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(p203o5.k kVar, int i10, p315w5.c cVar) throws Throwable {
            this.f28952e.u().d(this.f28952e, "ResizeAndRotateProducer");
            p287u5.b bVarE = this.f28952e.E();
            p174m4.k kVarC = k0.this.f28946b.c();
            try {
                try {
                    p315w5.b bVarD = cVar.d(kVar, kVarC, bVarE.t(), bVarE.r(), null, 85, kVar.s());
                    if (bVarD.a() == 2) {
                        throw new RuntimeException("Error while transcoding the image");
                    }
                    Map mapZ = z(kVar, bVarE.r(), bVarD, cVar.a());
                    p188n4.a aVarW = p188n4.a.W(kVarC.a());
                    try {
                        p203o5.k kVar2 = new p203o5.k(aVarW);
                        kVar2.G0(p006a5.b.f19923b);
                        try {
                            kVar2.b0();
                            this.f28952e.u().j(this.f28952e, "ResizeAndRotateProducer", mapZ);
                            if (bVarD.a() != 1) {
                                i10 |= 16;
                            }
                            p().c(kVar2, i10);
                            p203o5.k.e(kVar2);
                            p188n4.a.E(aVarW);
                            kVarC.close();
                        } catch (Throwable th) {
                            p203o5.k.e(kVar2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        p188n4.a.E(aVarW);
                        throw th2;
                    }
                } catch (Exception e10) {
                    this.f28952e.u().k(this.f28952e, "ResizeAndRotateProducer", e10, null);
                    if (AbstractC2018c.e(i10)) {
                        p().a(e10);
                    }
                    kVarC.close();
                }
            } catch (Throwable th3) {
                kVarC.close();
                throw th3;
            }
        }

        private void x(p203o5.k kVar, int i10, p006a5.c cVar) {
            p().c((cVar == p006a5.b.f19923b || cVar == p006a5.b.f19933l) ? B(kVar) : A(kVar), i10);
        }

        private p203o5.k y(p203o5.k kVar, int i10) {
            p203o5.k kVarB = p203o5.k.b(kVar);
            if (kVarB != null) {
                kVarB.M0(i10);
            }
            return kVarB;
        }

        private Map z(p203o5.k kVar, p119i5.g gVar, p315w5.b bVar, String str) {
            String str2;
            if (!this.f28952e.u().f(this.f28952e, "ResizeAndRotateProducer")) {
                return null;
            }
            String str3 = kVar.getWidth() + "x" + kVar.getHeight();
            if (gVar != null) {
                str2 = gVar.f37667a + "x" + gVar.f37668b;
            } else {
                str2 = "Unspecified";
            }
            HashMap map = new HashMap();
            map.put("Image format", String.valueOf(kVar.z()));
            map.put("Original size", str3);
            map.put("Requested size", str2);
            map.put("queueTime", String.valueOf(this.f28954g.f()));
            map.put("Transcoder id", str);
            map.put("Transcoding result", String.valueOf(bVar));
            return p132j4.g.c(map);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            if (this.f28953f) {
                return;
            }
            boolean zE = AbstractC2018c.e(i10);
            if (kVar == null) {
                if (zE) {
                    p().c(null, 1);
                    return;
                }
                return;
            }
            p006a5.c cVarZ = kVar.z();
            p244r4.e eVarH = k0.h(this.f28952e.E(), kVar, (p315w5.c) p132j4.k.g(this.f28951d.createImageTranscoder(cVarZ, this.f28950c)));
            if (zE || eVarH != p244r4.e.UNSET) {
                if (eVarH != p244r4.e.YES) {
                    x(kVar, i10, cVarZ);
                } else if (this.f28954g.k(kVar, i10)) {
                    if (zE || this.f28952e.z()) {
                        this.f28954g.h();
                    }
                }
            }
        }
    }

    public k0(Executor executor, p174m4.i iVar, d0 d0Var, boolean z10, p315w5.d dVar) {
        this.f28945a = (Executor) p132j4.k.g(executor);
        this.f28946b = (p174m4.i) p132j4.k.g(iVar);
        this.f28947c = (d0) p132j4.k.g(d0Var);
        this.f28949e = (p315w5.d) p132j4.k.g(dVar);
        this.f28948d = z10;
    }

    private static boolean f(p119i5.h hVar, p203o5.k kVar) {
        if (hVar.d()) {
            return false;
        }
        return p315w5.e.e(hVar, kVar) != 0 || g(hVar, kVar);
    }

    private static boolean g(p119i5.h hVar, p203o5.k kVar) {
        if (hVar.g() && !hVar.d()) {
            return p315w5.e.f44942b.contains(Integer.valueOf(kVar.i0()));
        }
        kVar.x0(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p244r4.e h(p287u5.b bVar, p203o5.k kVar, p315w5.c cVar) {
        if (kVar == null || kVar.z() == p006a5.c.f19939d) {
            return p244r4.e.UNSET;
        }
        if (cVar.c(kVar.z())) {
            return p244r4.e.g(f(bVar.t(), kVar) || cVar.b(kVar, bVar.t(), bVar.r()));
        }
        return p244r4.e.NO;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        this.f28947c.b(new a(interfaceC2029n, e0Var, this.f28948d, this.f28949e), e0Var);
    }
}
