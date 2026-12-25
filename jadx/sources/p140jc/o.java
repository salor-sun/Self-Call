package p140jc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.G0;
import p126ic.M0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.w0;
import p182mc.b;
import p196nc.d;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    private static final List a(M0 m10, b bVar) {
        if (m10.S0().size() != m10.U0().b().size()) {
            return null;
        }
        List listS0 = m10.S0();
        if (listS0 == null || !listS0.isEmpty()) {
            Iterator it = listS0.iterator();
            while (it.hasNext()) {
                if (((B0) it.next()).b() != N0.INVARIANT) {
                    List listB = m10.U0().b();
                    n.f(listB, "getParameters(...)");
                    List<Pair> listC1 = AbstractC1199u.c1(listS0, listB);
                    ArrayList arrayList = new ArrayList(AbstractC1199u.w(listC1, 10));
                    for (Pair pair : listC1) {
                        B0 b0D = (B0) pair.getFirst();
                        m0 m0Var = (m0) pair.getSecond();
                        if (b0D.b() != N0.INVARIANT) {
                            M0 m0X0 = (b0D.a() || b0D.b() != N0.IN_VARIANCE) ? null : b0D.getType().X0();
                            n.d(m0Var);
                            b0D = d.d(new i(bVar, m0X0, b0D, m0Var));
                        }
                        arrayList.add(b0D);
                    }
                    G0 g0C = w0.f37936c.b(m10.U0(), arrayList).c();
                    int size = listS0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        B0 b10 = (B0) listS0.get(i10);
                        B0 b11 = (B0) arrayList.get(i10);
                        if (b10.b() != N0.INVARIANT) {
                            List upperBounds = ((m0) m10.U0().b().get(i10)).getUpperBounds();
                            n.f(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(f.a.f38408a.a(g0C.n((S) it2.next(), N0.INVARIANT).X0()));
                            }
                            if (!b10.a() && b10.b() == N0.OUT_VARIANCE) {
                                arrayList2.add(f.a.f38408a.a(b10.getType().X0()));
                            }
                            S type = b11.getType();
                            n.e(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((i) type).U0().k(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    public static final AbstractC2530d0 b(AbstractC2530d0 abstractC2530d0, b bVar) {
        n.g(abstractC2530d0, "type");
        n.g(bVar, "status");
        List listA = a(abstractC2530d0, bVar);
        if (listA != null) {
            return c(abstractC2530d0, listA);
        }
        return null;
    }

    private static final AbstractC2530d0 c(M0 m10, List list) {
        return V.k(m10.T0(), m10.U0(), list, m10.V0(), null, 16, null);
    }
}
