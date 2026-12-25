package Pb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final List a(List list) {
        n.g(list, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ob.a.e.c cVar = (Ob.a.e.c) it.next();
            int iF = cVar.F();
            for (int i10 = 0; i10 < iF; i10++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
