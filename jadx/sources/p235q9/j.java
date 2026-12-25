package p235q9;

import p026bb.n;
import p199o1.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final boolean a(a aVar) {
        n.g(aVar, "<this>");
        if (aVar.l()) {
            a[] aVarArrP = aVar.p();
            n.f(aVarArrP, "listFiles(...)");
            for (a aVar2 : aVarArrP) {
                n.d(aVar2);
                a(aVar2);
            }
        }
        return aVar.e();
    }
}
