package Cb;

import Eb.a0;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import p026bb.n;
import p027bc.k;
import p126ic.S;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.h0;
import p251rb.t0;
import p293ub.V;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final List a(Collection collection, Collection collection2, InterfaceC2927a interfaceC2927a) {
        n.g(collection, "newValueParameterTypes");
        n.g(collection2, "oldValueParameters");
        InterfaceC2927a interfaceC2927a2 = interfaceC2927a;
        n.g(interfaceC2927a2, "newOwner");
        collection.size();
        collection2.size();
        List<Pair> listC1 = AbstractC1199u.c1(collection, collection2);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listC1, 10));
        for (Pair pair : listC1) {
            S s10 = (S) pair.getFirst();
            t0 t0Var = (t0) pair.getSecond();
            int index = t0Var.getIndex();
            p265sb.h annotations = t0Var.getAnnotations();
            Qb.f name = t0Var.getName();
            n.f(name, "getName(...)");
            boolean zF0 = t0Var.F0();
            boolean zU0 = t0Var.u0();
            boolean zT0 = t0Var.t0();
            S sK = t0Var.y0() != null ? Yb.e.s(interfaceC2927a2).p().k(s10) : null;
            h0 h0VarM = t0Var.m();
            n.f(h0VarM, "getSource(...)");
            arrayList.add(new V(interfaceC2927a2, null, index, annotations, name, s10, zF0, zU0, zT0, sK, h0VarM));
            interfaceC2927a2 = interfaceC2927a;
        }
        return arrayList;
    }

    public static final a0 b(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "<this>");
        InterfaceC2931e interfaceC2931eX = Yb.e.x(interfaceC2931e);
        if (interfaceC2931eX == null) {
            return null;
        }
        k kVarQ0 = interfaceC2931eX.q0();
        a0 a0Var = kVarQ0 instanceof a0 ? (a0) kVarQ0 : null;
        return a0Var == null ? b(interfaceC2931eX) : a0Var;
    }
}
