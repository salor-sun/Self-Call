package E;

import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import G.AbstractC0806b0;
import G.InterfaceC0838m;
import G.Q1;
import G.c2;
import Na.AbstractC1199u;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p253s.C2953b;
import p253s.p0;

/* JADX INFO: renamed from: E.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0758m implements InterfaceC0748c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f4304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4306c;

    /* JADX INFO: renamed from: E.m$a */
    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4307u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.i f4308v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Q.F f4309w;

        /* JADX INFO: renamed from: E.m$a$a, reason: collision with other inner class name */
        public static final class C0048a implements InterfaceC0652d {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Q.F f4310q;

            public C0048a(Q.F f10) {
                this.f4310q = f10;
            }

            @Override // Ac.InterfaceC0652d
            public Object d(Object obj, Qa.e eVar) {
                p309w.h hVar = (p309w.h) obj;
                if (hVar instanceof p309w.n) {
                    this.f4310q.add(hVar);
                } else if (hVar instanceof p309w.o) {
                    this.f4310q.remove(((p309w.o) hVar).a());
                } else if (hVar instanceof p309w.m) {
                    this.f4310q.remove(((p309w.m) hVar).a());
                }
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p309w.i iVar, Q.F f10, Qa.e eVar) {
            super(2, eVar);
            this.f4308v = iVar;
            this.f4309w = f10;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f4308v, this.f4309w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4307u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC0651c interfaceC0651cB = this.f4308v.b();
                C0048a c0048a = new C0048a(this.f4309w);
                this.f4307u = 1;
                if (interfaceC0651cB.a(c0048a, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: E.m$b */
    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4311u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2953b f4312v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f4313w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C2953b c2953b, float f10, Qa.e eVar) {
            super(2, eVar);
            this.f4312v = c2953b;
            this.f4313w = f10;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new b(this.f4312v, this.f4313w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4311u;
            if (i10 == 0) {
                Ma.r.b(obj);
                C2953b c2953b = this.f4312v;
                K0.h hVarF = K0.h.f(this.f4313w);
                this.f4311u = 1;
                if (c2953b.s(hVarF, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: E.m$c */
    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4314u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2953b f4315v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ C0758m f4316w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ float f4317x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p309w.h f4318y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2953b c2953b, C0758m c0758m, float f10, p309w.h hVar, Qa.e eVar) {
            super(2, eVar);
            this.f4315v = c2953b;
            this.f4316w = c0758m;
            this.f4317x = f10;
            this.f4318y = hVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new c(this.f4315v, this.f4316w, this.f4317x, this.f4318y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4314u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.n nVar = K0.h.m(((K0.h) this.f4315v.k()).p(), this.f4316w.f4305b) ? new p309w.n(Z.e.f19049b.c(), null) : null;
                C2953b c2953b = this.f4315v;
                float f10 = this.f4317x;
                p309w.h hVar = this.f4318y;
                this.f4314u = 1;
                if (AbstractC0765u.c(c2953b, f10, nVar, hVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((c) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public /* synthetic */ C0758m(float f10, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12);
    }

    @Override // E.InterfaceC0748c
    public c2 a(boolean z10, p309w.i iVar, InterfaceC0838m interfaceC0838m, int i10) {
        float f10;
        p026bb.n.g(iVar, "interactionSource");
        interfaceC0838m.B(-1598810717);
        interfaceC0838m.B(-3687241);
        Object objC = interfaceC0838m.C();
        InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
        if (objC == aVar.a()) {
            objC = Q1.c();
            interfaceC0838m.u(objC);
        }
        interfaceC0838m.V();
        Q.F f11 = (Q.F) objC;
        AbstractC0806b0.d(iVar, new a(iVar, f11, null), interfaceC0838m, (i10 >> 3) & 14);
        p309w.h hVar = (p309w.h) AbstractC1199u.x0(f11);
        if (z10) {
            f10 = hVar instanceof p309w.n ? this.f4305b : this.f4304a;
        } else {
            f10 = this.f4306c;
        }
        interfaceC0838m.B(-3687241);
        Object objC2 = interfaceC0838m.C();
        if (objC2 == aVar.a()) {
            C2953b c2953b = new C2953b(K0.h.f(f10), p0.L(K0.h.f8075r), null, 4, null);
            interfaceC0838m.u(c2953b);
            objC2 = c2953b;
        }
        interfaceC0838m.V();
        C2953b c2953b2 = (C2953b) objC2;
        if (z10) {
            interfaceC0838m.B(-1598809397);
            AbstractC0806b0.d(K0.h.f(f10), new c(c2953b2, this, f10, hVar, null), interfaceC0838m, 0);
            interfaceC0838m.V();
        } else {
            interfaceC0838m.B(-1598809568);
            AbstractC0806b0.d(K0.h.f(f10), new b(c2953b2, f10, null), interfaceC0838m, 0);
            interfaceC0838m.V();
        }
        c2 c2VarG = c2953b2.g();
        interfaceC0838m.V();
        return c2VarG;
    }

    private C0758m(float f10, float f11, float f12) {
        this.f4304a = f10;
        this.f4305b = f11;
        this.f4306c = f12;
    }
}
