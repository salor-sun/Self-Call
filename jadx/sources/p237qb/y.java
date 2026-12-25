package p237qb;

import Na.AbstractC1199u;
import Na.O;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.w0;
import p196nc.d;
import p251rb.InterfaceC2931e;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y {
    public static final w0 a(InterfaceC2931e interfaceC2931e, InterfaceC2931e interfaceC2931e2) {
        n.g(interfaceC2931e, "from");
        n.g(interfaceC2931e2, "to");
        interfaceC2931e.u().size();
        interfaceC2931e2.u().size();
        w0.a aVar = w0.f37936c;
        List listU = interfaceC2931e.u();
        n.f(listU, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listU, 10));
        Iterator it = listU.iterator();
        while (it.hasNext()) {
            arrayList.add(((m0) it.next()).n());
        }
        List listU2 = interfaceC2931e2.u();
        n.f(listU2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listU2, 10));
        Iterator it2 = listU2.iterator();
        while (it2.hasNext()) {
            AbstractC2530d0 abstractC2530d0R = ((m0) it2.next()).r();
            n.f(abstractC2530d0R, "getDefaultType(...)");
            arrayList2.add(d.d(abstractC2530d0R));
        }
        return w0.a.e(aVar, O.r(AbstractC1199u.c1(arrayList, arrayList2)), false, 2, null);
    }
}
