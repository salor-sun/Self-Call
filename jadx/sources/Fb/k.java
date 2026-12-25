package Fb;

import Na.AbstractC1199u;
import Tb.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p026bb.n;
import p126ic.A0;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.I;
import p126ic.InterfaceC2528c0;
import p126ic.S;
import p126ic.r0;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends I implements InterfaceC2528c0 {
    private k(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1, boolean z10) {
        super(abstractC2530d0, abstractC2530d1);
        if (z10) {
            return;
        }
        p140jc.e.f38407a.c(abstractC2530d0, abstractC2530d1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i1(String str) {
        n.g(str, "it");
        return "(raw) " + str;
    }

    private static final boolean j1(String str, String str2) {
        return n.c(str, q.z0(str2, "out ")) || n.c(str2, "*");
    }

    private static final List k1(Tb.n nVar, S s10) {
        List listS0 = s10.S0();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            arrayList.add(nVar.T((B0) it.next()));
        }
        return arrayList;
    }

    private static final String l1(String str, String str2) {
        if (!q.S(str, '<', false, 2, null)) {
            return str;
        }
        return q.Z0(str, '<', null, 2, null) + '<' + str2 + '>' + q.V0(str, '>', null, 2, null);
    }

    @Override // p126ic.I
    public AbstractC2530d0 b1() {
        return c1();
    }

    @Override // p126ic.I
    public String e1(Tb.n nVar, w wVar) {
        Pair pair;
        n.g(nVar, "renderer");
        n.g(wVar, "options");
        String strS = nVar.S(c1());
        String strS2 = nVar.S(d1());
        if (wVar.g()) {
            return "raw (" + strS + ".." + strS2 + ')';
        }
        if (d1().S0().isEmpty()) {
            return nVar.P(strS, strS2, p196nc.d.n(this));
        }
        List listK1 = k1(nVar, c1());
        List listK2 = k1(nVar, d1());
        String strT0 = AbstractC1199u.t0(listK1, ", ", null, null, 0, null, j.f5585q, 30, null);
        List listC1 = AbstractC1199u.c1(listK1, listK2);
        if (listC1 != null && listC1.isEmpty()) {
            strS2 = l1(strS2, strT0);
            break;
        }
        Iterator it = listC1.iterator();
        do {
            if (!it.hasNext()) {
                strS2 = l1(strS2, strT0);
                break;
            }
            pair = (Pair) it.next();
        } while (j1((String) pair.c(), (String) pair.d()));
        String strL1 = l1(strS, strT0);
        return n.c(strL1, strS2) ? strL1 : nVar.P(strL1, strS2, p196nc.d.n(this));
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public k Y0(boolean z10) {
        return new k(c1().Y0(z10), d1().Y0(z10));
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public I e1(p140jc.g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        S sA = gVar.a(c1());
        n.e(sA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        S sA2 = gVar.a(d1());
        n.e(sA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new k((AbstractC2530d0) sA, (AbstractC2530d0) sA2, true);
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public k a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return new k(c1().a1(r0Var), d1().a1(r0Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p126ic.I, p126ic.S
    public p027bc.k q() {
        InterfaceC2934h interfaceC2934hR = U0().r();
        A0 a10 = null;
        Object[] objArr = 0;
        InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
        if (interfaceC2931e != null) {
            p027bc.k kVarE0 = interfaceC2931e.e0(new i(a10, 1, objArr == true ? 1 : 0));
            n.f(kVarE0, "getMemberScope(...)");
            return kVarE0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + U0().r()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        this(abstractC2530d0, abstractC2530d1, false);
        n.g(abstractC2530d0, "lowerBound");
        n.g(abstractC2530d1, "upperBound");
    }
}
