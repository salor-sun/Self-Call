package Nb;

import Lb.r;
import Lb.u;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11743a;

    public h(u uVar) {
        n.g(uVar, "typeTable");
        List listA = uVar.A();
        if (uVar.B()) {
            int iX = uVar.x();
            List listA2 = uVar.A();
            n.f(listA2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listA2, 10));
            int i10 = 0;
            for (Object obj : listA2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC1199u.v();
                }
                r rVarR = (r) obj;
                if (i10 >= iX) {
                    rVarR = rVarR.c().K(true).build();
                }
                arrayList.add(rVarR);
                i10 = i11;
            }
            listA = arrayList;
        }
        n.f(listA, "run(...)");
        this.f11743a = listA;
    }

    public final r a(int i10) {
        return (r) this.f11743a.get(i10);
    }
}
