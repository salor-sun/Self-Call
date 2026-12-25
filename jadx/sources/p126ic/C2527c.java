package p126ic;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import p026bb.n;
import p182mc.d;
import p182mc.i;
import p182mc.j;
import p182mc.p;
import p182mc.r;

/* JADX INFO: renamed from: ic.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2527c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2527c f37854a = new C2527c();

    private C2527c() {
    }

    private final boolean c(u0 u0Var, j jVar, p pVar) {
        r rVarJ = u0Var.j();
        if (rVarJ.a0(jVar)) {
            return true;
        }
        if (rVarJ.E0(jVar)) {
            return false;
        }
        if (u0Var.o() && rVarJ.C0(jVar)) {
            return true;
        }
        return rVarJ.p0(rVarJ.a(jVar), pVar);
    }

    private final boolean e(u0 u0Var, j jVar, j jVar2) {
        r rVarJ = u0Var.j();
        if (C2535g.f37871b) {
            if (!rVarJ.c(jVar) && !rVarJ.e0(rVarJ.a(jVar))) {
                u0Var.l(jVar);
            }
            if (!rVarJ.c(jVar2)) {
                u0Var.l(jVar2);
            }
        }
        if (rVarJ.E0(jVar2) || rVarJ.F(jVar) || rVarJ.j0(jVar)) {
            return true;
        }
        if ((jVar instanceof d) && rVarJ.p((d) jVar)) {
            return true;
        }
        C2527c c2527c = f37854a;
        if (c2527c.a(u0Var, jVar, u0.c.b.f37932a)) {
            return true;
        }
        if (rVarJ.F(jVar2) || c2527c.a(u0Var, jVar2, u0.c.d.f37934a) || rVarJ.z0(jVar)) {
            return false;
        }
        return c2527c.b(u0Var, jVar, rVarJ.a(jVar2));
    }

    public final boolean a(u0 u0Var, j jVar, u0.c cVar) {
        n.g(u0Var, "<this>");
        n.g(jVar, "type");
        n.g(cVar, "supertypesPolicy");
        r rVarJ = u0Var.j();
        if ((rVarJ.z0(jVar) && !rVarJ.E0(jVar)) || rVarJ.F(jVar)) {
            return true;
        }
        u0Var.k();
        ArrayDeque arrayDequeH = u0Var.h();
        n.d(arrayDequeH);
        Set setI = u0Var.i();
        n.d(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            j jVar2 = (j) arrayDequeH.pop();
            n.d(jVar2);
            if (setI.add(jVar2)) {
                u0.c cVar2 = rVarJ.E0(jVar2) ? u0.c.C0491c.f37933a : cVar;
                if (n.c(cVar2, u0.c.C0491c.f37933a)) {
                    cVar2 = null;
                }
                if (cVar2 == null) {
                    continue;
                } else {
                    r rVarJ2 = u0Var.j();
                    Iterator it = rVarJ2.B(rVarJ2.a(jVar2)).iterator();
                    while (it.hasNext()) {
                        j jVarA = cVar2.a(u0Var, (i) it.next());
                        if ((rVarJ.z0(jVarA) && !rVarJ.E0(jVarA)) || rVarJ.F(jVarA)) {
                            u0Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        u0Var.e();
        return false;
    }

    public final boolean b(u0 u0Var, j jVar, p pVar) {
        n.g(u0Var, "state");
        n.g(jVar, "start");
        n.g(pVar, "end");
        r rVarJ = u0Var.j();
        if (f37854a.c(u0Var, jVar, pVar)) {
            return true;
        }
        u0Var.k();
        ArrayDeque arrayDequeH = u0Var.h();
        n.d(arrayDequeH);
        Set setI = u0Var.i();
        n.d(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            j jVar2 = (j) arrayDequeH.pop();
            n.d(jVar2);
            if (setI.add(jVar2)) {
                u0.c cVar = rVarJ.E0(jVar2) ? u0.c.C0491c.f37933a : u0.c.b.f37932a;
                if (n.c(cVar, u0.c.C0491c.f37933a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    r rVarJ2 = u0Var.j();
                    Iterator it = rVarJ2.B(rVarJ2.a(jVar2)).iterator();
                    while (it.hasNext()) {
                        j jVarA = cVar.a(u0Var, (i) it.next());
                        if (f37854a.c(u0Var, jVarA, pVar)) {
                            u0Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        u0Var.e();
        return false;
    }

    public final boolean d(u0 u0Var, j jVar, j jVar2) {
        n.g(u0Var, "state");
        n.g(jVar, "subType");
        n.g(jVar2, "superType");
        return e(u0Var, jVar, jVar2);
    }
}
