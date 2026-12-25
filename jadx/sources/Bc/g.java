package Bc;

import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import Ma.D;
import kotlin.jvm.functions.Function2;
import p336xc.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final InterfaceC0651c f2192t;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2193u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f2194v;

        a(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = g.this.new a(eVar);
            aVar.f2194v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f2193u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC0652d interfaceC0652d = (InterfaceC0652d) this.f2194v;
                g gVar = g.this;
                this.f2193u = 1;
                if (gVar.s(interfaceC0652d, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            return ((a) m(interfaceC0652d, eVar)).t(D.f10906a);
        }
    }

    public g(InterfaceC0651c interfaceC0651c, Qa.i iVar, int i10, p364zc.a aVar) {
        super(iVar, i10, aVar);
        this.f2192t = interfaceC0651c;
    }

    static /* synthetic */ Object p(g gVar, InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        if (gVar.f2183r == -3) {
            Qa.i iVarA = eVar.a();
            Qa.i iVarJ = H.j(iVarA, gVar.f2182q);
            if (p026bb.n.c(iVarJ, iVarA)) {
                Object objS = gVar.s(interfaceC0652d, eVar);
                return objS == Ra.b.e() ? objS : D.f10906a;
            }
            Qa.f.b bVar = Qa.f.f13808c;
            if (p026bb.n.c(iVarJ.m(bVar), iVarA.m(bVar))) {
                Object objR = gVar.r(interfaceC0652d, iVarJ, eVar);
                return objR == Ra.b.e() ? objR : D.f10906a;
            }
        }
        Object objA = super.a(interfaceC0652d, eVar);
        return objA == Ra.b.e() ? objA : D.f10906a;
    }

    static /* synthetic */ Object q(g gVar, p364zc.u uVar, Qa.e eVar) {
        Object objS = gVar.s(new v(uVar), eVar);
        return objS == Ra.b.e() ? objS : D.f10906a;
    }

    private final Object r(InterfaceC0652d interfaceC0652d, Qa.i iVar, Qa.e eVar) {
        return f.c(iVar, f.d(interfaceC0652d, eVar.a()), null, new a(null), eVar, 4, null);
    }

    @Override // Bc.e, Ac.InterfaceC0651c
    public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        return p(this, interfaceC0652d, eVar);
    }

    @Override // Bc.e
    protected Object g(p364zc.u uVar, Qa.e eVar) {
        return q(this, uVar, eVar);
    }

    protected abstract Object s(InterfaceC0652d interfaceC0652d, Qa.e eVar);

    @Override // Bc.e
    public String toString() {
        return this.f2192t + " -> " + super.toString();
    }
}
