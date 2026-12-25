package p337y;

import G.AbstractC0807b1;
import G.AbstractC0823h;
import G.AbstractC0867w;
import G.I;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.g2;
import K0.b;
import Ma.D;
import T.d;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p170m0.r;
import p170m0.s;
import p170m0.t;
import p198o0.InterfaceC2696g;
import p225q.O;

/* JADX INFO: renamed from: y.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3185f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final O f45446a = f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final O f45447b = f(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f45448c = new C3189j(d.f16442a.n(), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s f45449d = a.f45450a;

    /* JADX INFO: renamed from: y.f$a */
    static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45450a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D b(m.a aVar) {
            return D.f10906a;
        }

        @Override // p170m0.s
        public final t d(j jVar, List list, long j10) {
            return j.k0(jVar, b.n(j10), b.m(j10), null, new Function1() { // from class: y.e
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return AbstractC3185f.a.b((m.a) obj);
                }
            }, 4, null);
        }
    }

    public static final void b(final e eVar, InterfaceC0838m interfaceC0838m, final int i10) {
        int i11;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-211209833);
        if ((i10 & 6) == 0) {
            i11 = (interfaceC0838mJ.W(eVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (interfaceC0838mJ.p((i11 & 3) != 2, i11 & 1)) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-211209833, i11, -1, "androidx.compose.foundation.layout.Box (Box.kt:232)");
            }
            s sVar = f45449d;
            int iHashCode = Long.hashCode(AbstractC0823h.b(interfaceC0838mJ, 0));
            e eVarE = c.e(interfaceC0838mJ, eVar);
            I iS = interfaceC0838mJ.s();
            InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
            p012ab.a aVarA = aVar.a();
            if (interfaceC0838mJ.l() == null) {
                AbstractC0823h.d();
            }
            interfaceC0838mJ.J();
            if (interfaceC0838mJ.g()) {
                interfaceC0838mJ.b(aVarA);
            } else {
                interfaceC0838mJ.t();
            }
            InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838mJ);
            g2.b(interfaceC0838mA, sVar, aVar.e());
            g2.b(interfaceC0838mA, iS, aVar.g());
            g2.b(interfaceC0838mA, eVarE, aVar.f());
            Function2 function2B = aVar.b();
            if (interfaceC0838mA.g() || !n.c(interfaceC0838mA.C(), Integer.valueOf(iHashCode))) {
                interfaceC0838mA.u(Integer.valueOf(iHashCode));
                interfaceC0838mA.n(Integer.valueOf(iHashCode), function2B);
            }
            interfaceC0838mJ.w();
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: y.d
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return AbstractC3185f.c(eVar, i10, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D c(e eVar, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        b(eVar, interfaceC0838m, AbstractC0807b1.a(i10 | 1));
        return D.f10906a;
    }

    private static final O f(boolean z10) {
        O o10 = new O(9);
        d.a aVar = d.f16442a;
        o10.x(aVar.n(), new C3189j(aVar.n(), z10));
        o10.x(aVar.l(), new C3189j(aVar.l(), z10));
        o10.x(aVar.m(), new C3189j(aVar.m(), z10));
        o10.x(aVar.g(), new C3189j(aVar.g(), z10));
        o10.x(aVar.d(), new C3189j(aVar.d(), z10));
        o10.x(aVar.e(), new C3189j(aVar.e(), z10));
        o10.x(aVar.c(), new C3189j(aVar.c(), z10));
        o10.x(aVar.a(), new C3189j(aVar.a(), z10));
        o10.x(aVar.b(), new C3189j(aVar.b(), z10));
        return o10;
    }

    private static final AbstractC3182c g(r rVar) {
        rVar.b();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(r rVar) {
        g(rVar);
        return false;
    }

    public static final s i(d dVar, boolean z10) {
        s sVar = (s) (z10 ? f45446a : f45447b).e(dVar);
        return sVar == null ? new C3189j(dVar, z10) : sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(m.a aVar, m mVar, r rVar, K0.t tVar, int i10, int i11, d dVar) {
        g(rVar);
        m.a.P(aVar, mVar, dVar.a(K0.r.c((((long) mVar.C0()) << 32) | (((long) mVar.t0()) & 4294967295L)), K0.r.c((((long) i10) << 32) | (((long) i11) & 4294967295L)), tVar), 0.0f, 2, null);
    }

    public static final s k(d dVar, boolean z10, InterfaceC0838m interfaceC0838m, int i10) {
        s sVar;
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(56522820, i10, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:109)");
        }
        if (!n.c(dVar, d.f16442a.n()) || z10) {
            interfaceC0838m.X(244414741);
            boolean z11 = ((((i10 & 14) ^ 6) > 4 && interfaceC0838m.W(dVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && interfaceC0838m.a(z10)) || (i10 & 48) == 32);
            Object objC = interfaceC0838m.C();
            if (z11 || objC == InterfaceC0838m.f5942a.a()) {
                objC = new C3189j(dVar, z10);
                interfaceC0838m.u(objC);
            }
            sVar = (C3189j) objC;
            interfaceC0838m.P();
        } else {
            interfaceC0838m.X(244367063);
            interfaceC0838m.P();
            sVar = f45448c;
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return sVar;
    }
}
