package F;

import G.InterfaceC0877z0;
import G.W1;
import Ma.D;
import Ma.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.Y;
import p001a0.Z;
import p253s.AbstractC2954c;
import p253s.AbstractC2961j;
import p253s.AbstractC2975y;
import p253s.C2953b;
import p253s.U;
import p336xc.AbstractC3149k;
import p336xc.AbstractC3176y;
import p336xc.InterfaceC3172w;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Z.e f4874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Float f4877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Float f4878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Z.e f4879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2953b f4880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2953b f4881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C2953b f4882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC3172w f4883j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0877z0 f4884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final InterfaceC0877z0 f4885l;

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f4886t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f4887u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f4889w;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f4887u = obj;
            this.f4889w |= Integer.MIN_VALUE;
            return g.this.d(this);
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4890u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f4891v;

        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4893u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ g f4894v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g gVar, Qa.e eVar) {
                super(2, eVar);
                this.f4894v = gVar;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f4894v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f4893u;
                if (i10 == 0) {
                    r.b(obj);
                    C2953b c2953b = this.f4894v.f4880g;
                    Float fB = Sa.b.b(1.0f);
                    U uD = AbstractC2961j.d(75, 0, AbstractC2975y.d(), 2, null);
                    this.f4893u = 1;
                    if (C2953b.f(c2953b, fB, uD, null, null, this, 12, null) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(D.f10906a);
            }
        }

        /* JADX INFO: renamed from: F.g$b$b, reason: collision with other inner class name */
        static final class C0064b extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4895u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ g f4896v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0064b(g gVar, Qa.e eVar) {
                super(2, eVar);
                this.f4896v = gVar;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new C0064b(this.f4896v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f4895u;
                if (i10 == 0) {
                    r.b(obj);
                    C2953b c2953b = this.f4896v.f4881h;
                    Float fB = Sa.b.b(1.0f);
                    U uD = AbstractC2961j.d(225, 0, AbstractC2975y.c(), 2, null);
                    this.f4895u = 1;
                    if (C2953b.f(c2953b, fB, uD, null, null, this, 12, null) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((C0064b) m(n10, eVar)).t(D.f10906a);
            }
        }

        static final class c extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4897u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ g f4898v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(g gVar, Qa.e eVar) {
                super(2, eVar);
                this.f4898v = gVar;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new c(this.f4898v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f4897u;
                if (i10 == 0) {
                    r.b(obj);
                    C2953b c2953b = this.f4898v.f4882i;
                    Float fB = Sa.b.b(1.0f);
                    U uD = AbstractC2961j.d(225, 0, AbstractC2975y.d(), 2, null);
                    this.f4897u = 1;
                    if (C2953b.f(c2953b, fB, uD, null, null, this, 12, null) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((c) m(n10, eVar)).t(D.f10906a);
            }
        }

        b(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = g.this.new b(eVar);
            bVar.f4891v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f4890u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f4891v;
            AbstractC3149k.d(n10, null, null, new a(g.this, null), 3, null);
            AbstractC3149k.d(n10, null, null, new C0064b(g.this, null), 3, null);
            return AbstractC3149k.d(n10, null, null, new c(g.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4899u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f4900v;

        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4902u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ g f4903v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g gVar, Qa.e eVar) {
                super(2, eVar);
                this.f4903v = gVar;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f4903v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f4902u;
                if (i10 == 0) {
                    r.b(obj);
                    C2953b c2953b = this.f4903v.f4880g;
                    Float fB = Sa.b.b(0.0f);
                    U uD = AbstractC2961j.d(150, 0, AbstractC2975y.d(), 2, null);
                    this.f4902u = 1;
                    if (C2953b.f(c2953b, fB, uD, null, null, this, 12, null) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(D.f10906a);
            }
        }

        c(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            c cVar = g.this.new c(eVar);
            cVar.f4900v = obj;
            return cVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f4899u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return AbstractC3149k.d((N) this.f4900v, null, null, new a(g.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    public /* synthetic */ g(Z.e eVar, float f10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, f10, z10);
    }

    private final Object f(Qa.e eVar) {
        Object objE = O.e(new b(null), eVar);
        return objE == Ra.b.e() ? objE : D.f10906a;
    }

    private final Object g(Qa.e eVar) {
        Object objE = O.e(new c(null), eVar);
        return objE == Ra.b.e() ? objE : D.f10906a;
    }

    private final boolean i() {
        return ((Boolean) this.f4885l.getValue()).booleanValue();
    }

    private final boolean j() {
        return ((Boolean) this.f4884k.getValue()).booleanValue();
    }

    private final void k(boolean z10) {
        this.f4885l.setValue(Boolean.valueOf(z10));
    }

    private final void l(boolean z10) {
        this.f4884k.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r2.g(r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(Qa.e r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof F.g.a
            if (r0 == 0) goto L13
            r0 = r7
            F.g$a r0 = (F.g.a) r0
            int r1 = r0.f4889w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4889w = r1
            goto L18
        L13:
            F.g$a r0 = new F.g$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f4887u
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f4889w
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            Ma.r.b(r7)
            goto L72
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            java.lang.Object r2 = r0.f4886t
            F.g r2 = (F.g) r2
            Ma.r.b(r7)
            goto L66
        L3f:
            java.lang.Object r2 = r0.f4886t
            F.g r2 = (F.g) r2
            Ma.r.b(r7)
            goto L56
        L47:
            Ma.r.b(r7)
            r0.f4886t = r6
            r0.f4889w = r5
            java.lang.Object r7 = r6.f(r0)
            if (r7 != r1) goto L55
            goto L71
        L55:
            r2 = r6
        L56:
            r2.l(r5)
            xc.w r7 = r2.f4883j
            r0.f4886t = r2
            r0.f4889w = r4
            java.lang.Object r7 = r7.v0(r0)
            if (r7 != r1) goto L66
            goto L71
        L66:
            r7 = 0
            r0.f4886t = r7
            r0.f4889w = r3
            java.lang.Object r7 = r2.g(r0)
            if (r7 != r1) goto L72
        L71:
            return r1
        L72:
            Ma.D r7 = Ma.D.f10906a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: F.g.d(Qa.e):java.lang.Object");
    }

    public final void e(p029c0.f fVar, long j10) {
        p026bb.n.g(fVar, "$receiver");
        if (this.f4877d == null) {
            this.f4877d = Float.valueOf(h.b(fVar.B()));
        }
        if (this.f4878e == null) {
            this.f4878e = Float.isNaN(this.f4875b) ? Float.valueOf(h.a(fVar, this.f4876c, fVar.B())) : Float.valueOf(fVar.S0(this.f4875b));
        }
        if (this.f4874a == null) {
            this.f4874a = Z.e.d(fVar.X0());
        }
        if (this.f4879f == null) {
            this.f4879f = Z.e.d(Z.f.a(Z.k.i(fVar.B()) / 2.0f, Z.k.g(fVar.B()) / 2.0f));
        }
        float fFloatValue = (!i() || j()) ? ((Number) this.f4880g.m()).floatValue() : 1.0f;
        Float f10 = this.f4877d;
        p026bb.n.d(f10);
        float fFloatValue2 = f10.floatValue();
        Float f11 = this.f4878e;
        p026bb.n.d(f11);
        float fB = M0.b.b(fFloatValue2, f11.floatValue(), ((Number) this.f4881h.m()).floatValue());
        Z.e eVar = this.f4874a;
        p026bb.n.d(eVar);
        float fM = Z.e.m(eVar.t());
        Z.e eVar2 = this.f4879f;
        p026bb.n.d(eVar2);
        float fB2 = M0.b.b(fM, Z.e.m(eVar2.t()), ((Number) this.f4882i.m()).floatValue());
        Z.e eVar3 = this.f4874a;
        p026bb.n.d(eVar3);
        float fN = Z.e.n(eVar3.t());
        Z.e eVar4 = this.f4879f;
        p026bb.n.d(eVar4);
        long jA = Z.f.a(fB2, M0.b.b(fN, Z.e.n(eVar4.t()), ((Number) this.f4882i.m()).floatValue()));
        long jK = Z.k(j10, Z.n(j10) * fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.f4876c) {
            p029c0.f.H0(fVar, jK, fB, jA, 0.0f, null, null, 0, 120, null);
            return;
        }
        float fI = Z.k.i(fVar.B());
        float fG = Z.k.g(fVar.B());
        int iB = Y.f19736a.b();
        p029c0.d dVarT0 = fVar.T0();
        long jB = dVarT0.B();
        dVarT0.F().l();
        dVarT0.D().b(0.0f, 0.0f, fI, fG, iB);
        p029c0.f.H0(fVar, jK, fB, jA, 0.0f, null, null, 0, 120, null);
        dVarT0.F().g();
        dVarT0.G(jB);
    }

    public final void h() {
        k(true);
        this.f4883j.Y(D.f10906a);
    }

    private g(Z.e eVar, float f10, boolean z10) {
        this.f4874a = eVar;
        this.f4875b = f10;
        this.f4876c = z10;
        this.f4880g = AbstractC2954c.b(0.0f, 0.0f, 2, null);
        this.f4881h = AbstractC2954c.b(0.0f, 0.0f, 2, null);
        this.f4882i = AbstractC2954c.b(0.0f, 0.0f, 2, null);
        this.f4883j = AbstractC3176y.a(null);
        Boolean bool = Boolean.FALSE;
        this.f4884k = W1.d(bool, null, 2, null);
        this.f4885l = W1.d(bool, null, 2, null);
    }
}
