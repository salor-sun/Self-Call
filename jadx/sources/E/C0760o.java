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

/* JADX INFO: renamed from: E.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0760o implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f4320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4321b;

    /* JADX INFO: renamed from: E.o$a */
    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4322u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.i f4323v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Q.F f4324w;

        /* JADX INFO: renamed from: E.o$a$a, reason: collision with other inner class name */
        public static final class C0049a implements InterfaceC0652d {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Q.F f4325q;

            public C0049a(Q.F f10) {
                this.f4325q = f10;
            }

            @Override // Ac.InterfaceC0652d
            public Object d(Object obj, Qa.e eVar) {
                p309w.h hVar = (p309w.h) obj;
                if (hVar instanceof p309w.n) {
                    this.f4325q.add(hVar);
                } else if (hVar instanceof p309w.o) {
                    this.f4325q.remove(((p309w.o) hVar).a());
                } else if (hVar instanceof p309w.m) {
                    this.f4325q.remove(((p309w.m) hVar).a());
                }
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p309w.i iVar, Q.F f10, Qa.e eVar) {
            super(2, eVar);
            this.f4323v = iVar;
            this.f4324w = f10;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f4323v, this.f4324w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4322u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC0651c interfaceC0651cB = this.f4323v.b();
                C0049a c0049a = new C0049a(this.f4324w);
                this.f4322u = 1;
                if (interfaceC0651cB.a(c0049a, this) == objE) {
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

    /* JADX INFO: renamed from: E.o$b */
    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4326u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2953b f4327v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ C0760o f4328w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ float f4329x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p309w.h f4330y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C2953b c2953b, C0760o c0760o, float f10, p309w.h hVar, Qa.e eVar) {
            super(2, eVar);
            this.f4327v = c2953b;
            this.f4328w = c0760o;
            this.f4329x = f10;
            this.f4330y = hVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new b(this.f4327v, this.f4328w, this.f4329x, this.f4330y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4326u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.n nVar = K0.h.m(((K0.h) this.f4327v.k()).p(), this.f4328w.f4321b) ? new p309w.n(Z.e.f19049b.c(), null) : null;
                C2953b c2953b = this.f4327v;
                float f10 = this.f4329x;
                p309w.h hVar = this.f4330y;
                this.f4326u = 1;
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
            return ((b) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public /* synthetic */ C0760o(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    @Override // E.D
    public c2 a(p309w.i iVar, InterfaceC0838m interfaceC0838m, int i10) {
        p026bb.n.g(iVar, "interactionSource");
        interfaceC0838m.B(786266079);
        interfaceC0838m.B(-3687241);
        Object objC = interfaceC0838m.C();
        InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
        if (objC == aVar.a()) {
            objC = Q1.c();
            interfaceC0838m.u(objC);
        }
        interfaceC0838m.V();
        Q.F f10 = (Q.F) objC;
        AbstractC0806b0.d(iVar, new a(iVar, f10, null), interfaceC0838m, i10 & 14);
        p309w.h hVar = (p309w.h) AbstractC1199u.x0(f10);
        float f11 = hVar instanceof p309w.n ? this.f4321b : this.f4320a;
        interfaceC0838m.B(-3687241);
        Object objC2 = interfaceC0838m.C();
        if (objC2 == aVar.a()) {
            C2953b c2953b = new C2953b(K0.h.f(f11), p0.L(K0.h.f8075r), null, 4, null);
            interfaceC0838m.u(c2953b);
            objC2 = c2953b;
        }
        interfaceC0838m.V();
        C2953b c2953b2 = (C2953b) objC2;
        AbstractC0806b0.d(K0.h.f(f11), new b(c2953b2, this, f11, hVar, null), interfaceC0838m, 0);
        c2 c2VarG = c2953b2.g();
        interfaceC0838m.V();
        return c2VarG;
    }

    private C0760o(float f10, float f11) {
        this.f4320a = f10;
        this.f4321b = f11;
    }
}
