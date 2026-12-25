package F;

import G.c2;
import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p001a0.Y;
import p001a0.Z;
import p253s.AbstractC2954c;
import p253s.C2953b;
import p253s.InterfaceC2960i;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c2 f4931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2953b f4932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f4933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p309w.h f4934e;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4935u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f4937w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ InterfaceC2960i f4938x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, InterfaceC2960i interfaceC2960i, Qa.e eVar) {
            super(2, eVar);
            this.f4937w = f10;
            this.f4938x = interfaceC2960i;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return p.this.new a(this.f4937w, this.f4938x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4935u;
            if (i10 == 0) {
                r.b(obj);
                C2953b c2953b = p.this.f4932c;
                Float fB = Sa.b.b(this.f4937w);
                InterfaceC2960i interfaceC2960i = this.f4938x;
                this.f4935u = 1;
                if (C2953b.f(c2953b, fB, interfaceC2960i, null, null, this, 12, null) == objE) {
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

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4939u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ InterfaceC2960i f4941w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC2960i interfaceC2960i, Qa.e eVar) {
            super(2, eVar);
            this.f4941w = interfaceC2960i;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return p.this.new b(this.f4941w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4939u;
            if (i10 == 0) {
                r.b(obj);
                C2953b c2953b = p.this.f4932c;
                Float fB = Sa.b.b(0.0f);
                InterfaceC2960i interfaceC2960i = this.f4941w;
                this.f4939u = 1;
                if (C2953b.f(c2953b, fB, interfaceC2960i, null, null, this, 12, null) == objE) {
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
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    public p(boolean z10, c2 c2Var) {
        p026bb.n.g(c2Var, "rippleAlpha");
        this.f4930a = z10;
        this.f4931b = c2Var;
        this.f4932c = AbstractC2954c.b(0.0f, 0.0f, 2, null);
        this.f4933d = new ArrayList();
    }

    public final void b(p029c0.f fVar, float f10, long j10) {
        p026bb.n.g(fVar, "$receiver");
        float fA = Float.isNaN(f10) ? h.a(fVar, this.f4930a, fVar.B()) : fVar.S0(f10);
        float fFloatValue = ((Number) this.f4932c.m()).floatValue();
        if (fFloatValue > 0.0f) {
            long jK = Z.k(j10, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
            if (!this.f4930a) {
                p029c0.f.H0(fVar, jK, fA, 0L, 0.0f, null, null, 0, 124, null);
                return;
            }
            float fI = Z.k.i(fVar.B());
            float fG = Z.k.g(fVar.B());
            int iB = Y.f19736a.b();
            p029c0.d dVarT0 = fVar.T0();
            long jB = dVarT0.B();
            dVarT0.F().l();
            dVarT0.D().b(0.0f, 0.0f, fI, fG, iB);
            p029c0.f.H0(fVar, jK, fA, 0L, 0.0f, null, null, 0, 124, null);
            dVarT0.F().g();
            dVarT0.G(jB);
        }
    }

    public final void c(p309w.h hVar, N n10) {
        p026bb.n.g(hVar, "interaction");
        p026bb.n.g(n10, "scope");
        boolean z10 = hVar instanceof p309w.b;
        if (z10) {
            this.f4933d.add(hVar);
        } else if (hVar instanceof p309w.c) {
            this.f4933d.remove(((p309w.c) hVar).a());
        } else if (!(hVar instanceof p309w.a)) {
            return;
        } else {
            this.f4933d.remove(((p309w.a) hVar).a());
        }
        p309w.h hVar2 = (p309w.h) AbstractC1199u.x0(this.f4933d);
        if (p026bb.n.c(this.f4934e, hVar2)) {
            return;
        }
        if (hVar2 != null) {
            AbstractC3149k.d(n10, null, null, new a(z10 ? ((f) this.f4931b.getValue()).a() : 0.0f, m.c(hVar2), null), 3, null);
        } else {
            AbstractC3149k.d(n10, null, null, new b(m.d(this.f4934e), null), 3, null);
        }
        this.f4934e = hVar2;
    }
}
