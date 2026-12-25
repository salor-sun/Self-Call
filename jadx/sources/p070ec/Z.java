package p070ec;

import Lb.c;
import Lb.r;
import Ma.v;
import Na.AbstractC1199u;
import Nb.d;
import Nb.g;
import Nb.h;
import Qb.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p182mc.j;
import p251rb.A;
import p251rb.I;
import p251rb.r0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Z {
    public static final Pair a(c cVar, d dVar, h hVar) {
        List listV0;
        n.g(cVar, "<this>");
        n.g(dVar, "nameResolver");
        n.g(hVar, "typeTable");
        List<Integer> listQ0 = cVar.Q0();
        n.f(listQ0, "getMultiFieldValueClassUnderlyingNameList(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listQ0, 10));
        for (Integer num : listQ0) {
            n.d(num);
            arrayList.add(L.b(dVar, num.intValue()));
        }
        Pair pairA = v.a(Integer.valueOf(cVar.T0()), Integer.valueOf(cVar.S0()));
        if (n.c(pairA, v.a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> listU0 = cVar.U0();
            n.f(listU0, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            listV0 = new ArrayList(AbstractC1199u.w(listU0, 10));
            for (Integer num2 : listU0) {
                n.d(num2);
                listV0.add(hVar.a(num2.intValue()));
            }
        } else {
            if (!n.c(pairA, v.a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + L.b(dVar, cVar.I0()) + " has illegal multi-field value class representation").toString());
            }
            listV0 = cVar.V0();
        }
        return v.a(arrayList, listV0);
    }

    public static final r0 b(c cVar, d dVar, h hVar, Function1 function1, Function1 function2) {
        j jVar;
        n.g(cVar, "<this>");
        n.g(dVar, "nameResolver");
        n.g(hVar, "typeTable");
        n.g(function1, "typeDeserializer");
        n.g(function2, "typeOfPublicProperty");
        if (cVar.P0() > 0) {
            Pair pairA = a(cVar, dVar, hVar);
            List list = (List) pairA.getFirst();
            List list2 = (List) pairA.getSecond();
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(function1.c(it.next()));
            }
            return new I(AbstractC1199u.c1(list, arrayList));
        }
        if (!cVar.r1()) {
            return null;
        }
        f fVarB = L.b(dVar, cVar.M0());
        r rVarI = g.i(cVar, hVar);
        if ((rVarI != null && (jVar = (j) function1.c(rVarI)) != null) || (jVar = (j) function2.c(fVarB)) != null) {
            return new A(fVarB, jVar);
        }
        throw new IllegalStateException(("cannot determine underlying type for value class " + L.b(dVar, cVar.I0()) + " with property " + fVarB).toString());
    }
}
