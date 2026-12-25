package F;

import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import G.AbstractC0806b0;
import G.InterfaceC0838m;
import G.Q1;
import G.c2;
import Ma.D;
import Ma.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.Z;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements p281u.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c2 f4863c;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4864u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f4865v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.i f4866w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l f4867x;

        /* JADX INFO: renamed from: F.e$a$a, reason: collision with other inner class name */
        public static final class C0063a implements InterfaceC0652d {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ l f4868q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ N f4869r;

            public C0063a(l lVar, N n10) {
                this.f4868q = lVar;
                this.f4869r = n10;
            }

            @Override // Ac.InterfaceC0652d
            public Object d(Object obj, Qa.e eVar) {
                p309w.h hVar = (p309w.h) obj;
                if (hVar instanceof p309w.n) {
                    this.f4868q.e((p309w.n) hVar, this.f4869r);
                } else if (hVar instanceof p309w.o) {
                    this.f4868q.g(((p309w.o) hVar).a());
                } else if (hVar instanceof p309w.m) {
                    this.f4868q.g(((p309w.m) hVar).a());
                } else {
                    this.f4868q.h(hVar, this.f4869r);
                }
                return D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p309w.i iVar, l lVar, Qa.e eVar) {
            super(2, eVar);
            this.f4866w = iVar;
            this.f4867x = lVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = new a(this.f4866w, this.f4867x, eVar);
            aVar.f4865v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4864u;
            if (i10 == 0) {
                r.b(obj);
                N n10 = (N) this.f4865v;
                InterfaceC0651c interfaceC0651cB = this.f4866w.b();
                C0063a c0063a = new C0063a(this.f4867x, n10);
                this.f4864u = 1;
                if (interfaceC0651cB.a(c0063a, this) == objE) {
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

    public /* synthetic */ e(boolean z10, float f10, c2 c2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, c2Var);
    }

    @Override // p281u.m
    public final p281u.n a(p309w.i iVar, InterfaceC0838m interfaceC0838m, int i10) {
        long jB;
        p026bb.n.g(iVar, "interactionSource");
        interfaceC0838m.B(-1524341367);
        n nVar = (n) interfaceC0838m.R(o.d());
        if (((Z) this.f4863c.getValue()).u() != Z.f19739b.e()) {
            interfaceC0838m.B(-1524341137);
            interfaceC0838m.V();
            jB = ((Z) this.f4863c.getValue()).u();
        } else {
            interfaceC0838m.B(-1524341088);
            jB = nVar.b(interfaceC0838m, 0);
            interfaceC0838m.V();
        }
        l lVarC = c(iVar, this.f4861a, this.f4862b, Q1.i(Z.g(jB), interfaceC0838m, 0), Q1.i(nVar.a(interfaceC0838m, 0), interfaceC0838m, 0), interfaceC0838m, (i10 & 14) | ((i10 << 12) & 458752));
        AbstractC0806b0.c(lVarC, iVar, new a(iVar, lVarC, null), interfaceC0838m, ((i10 << 3) & 112) | 8);
        interfaceC0838m.V();
        return lVarC;
    }

    public abstract l c(p309w.i iVar, boolean z10, float f10, c2 c2Var, c2 c2Var2, InterfaceC0838m interfaceC0838m, int i10);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f4861a == eVar.f4861a && K0.h.m(this.f4862b, eVar.f4862b) && p026bb.n.c(this.f4863c, eVar.f4863c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f4861a) * 31) + K0.h.n(this.f4862b)) * 31) + this.f4863c.hashCode();
    }

    private e(boolean z10, float f10, c2 c2Var) {
        this.f4861a = z10;
        this.f4862b = f10;
        this.f4863c = c2Var;
    }
}
