package p140jc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.E;
import p126ic.I;
import p126ic.L;
import p126ic.M0;
import p126ic.V;
import p126ic.W;
import p154kc.k;
import p154kc.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final M0 a(Collection collection) {
        AbstractC2530d0 abstractC2530d0C1;
        n.g(collection, "types");
        int size = collection.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (M0) AbstractC1199u.H0(collection);
        }
        Collection<M0> collection2 = collection;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection2, 10));
        boolean z10 = false;
        boolean z11 = false;
        for (M0 m10 : collection2) {
            z10 = z10 || W.a(m10);
            if (m10 instanceof AbstractC2530d0) {
                abstractC2530d0C1 = (AbstractC2530d0) m10;
            } else {
                if (!(m10 instanceof I)) {
                    throw new Ma.n();
                }
                if (E.a(m10)) {
                    return m10;
                }
                abstractC2530d0C1 = ((I) m10).c1();
                z11 = true;
            }
            arrayList.add(abstractC2530d0C1);
        }
        if (z10) {
            return l.d(k.f38638K0, collection.toString());
        }
        if (!z11) {
            return z.f38439a.d(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList2.add(L.d((M0) it.next()));
        }
        z zVar = z.f38439a;
        return V.e(zVar.d(arrayList), zVar.d(arrayList2));
    }
}
