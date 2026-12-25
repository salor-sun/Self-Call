package p254s0;

import I.c;
import K0.s;
import Ma.D;
import Qa.e;
import Z.g;
import Z.l;
import p026bb.p;
import p170m0.i;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;
import p198o0.InterfaceC2702j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    static final class a extends p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p012ab.a f42774r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ i f42775s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p012ab.a aVar, i iVar) {
            super(0);
            this.f42774r = aVar;
            this.f42775s = iVar;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            g gVar;
            p012ab.a aVar = this.f42774r;
            if (aVar != null && (gVar = (g) aVar.invoke()) != null) {
                return gVar;
            }
            i iVar = this.f42775s;
            if (!iVar.a()) {
                iVar = null;
            }
            if (iVar != null) {
                return l.b(s.c(iVar.g()));
            }
            return null;
        }
    }

    public static final Object a(InterfaceC2702j interfaceC2702j, p012ab.a aVar, e eVar) {
        Object obj;
        C2687b0 c2687b0Q0;
        if (!interfaceC2702j.e0().t1()) {
            return D.f10906a;
        }
        int iA = AbstractC2695f0.a(524288);
        if (!interfaceC2702j.e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarQ1 = interfaceC2702j.e0().q1();
        I iL = AbstractC2703k.l(interfaceC2702j);
        loop0: while (true) {
            obj = null;
            if (iL == null) {
                break;
            }
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        androidx.compose.ui.e.c cVarH = cVarQ1;
                        c cVar = null;
                        while (cVarH != null) {
                            if (cVarH instanceof p254s0.a) {
                                obj = cVarH;
                                break loop0;
                            }
                            if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i10 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarH = cVarN1;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                Sa.b.a(cVar.b(cVarH));
                                                cVarH = null;
                                            }
                                            Sa.b.a(cVar.b(cVarN1));
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarH = AbstractC2703k.h(cVar);
                        }
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        p254s0.a aVar2 = (p254s0.a) obj;
        if (aVar2 == null) {
            return D.f10906a;
        }
        i iVarK = AbstractC2703k.k(interfaceC2702j);
        Object objA0 = aVar2.A0(iVarK, new a(aVar, iVarK), eVar);
        return objA0 == Ra.b.e() ? objA0 : D.f10906a;
    }

    public static /* synthetic */ Object b(InterfaceC2702j interfaceC2702j, p012ab.a aVar, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        return a(interfaceC2702j, aVar, eVar);
    }
}
