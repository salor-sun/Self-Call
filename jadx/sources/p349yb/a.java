package p349yb;

import Qb.f;
import p026bb.n;
import p251rb.InterfaceC2931e;
import p251rb.N;
import p363zb.b;
import p363zb.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final void a(c cVar, b bVar, InterfaceC2931e interfaceC2931e, f fVar) {
        n.g(cVar, "<this>");
        n.g(bVar, "from");
        n.g(interfaceC2931e, "scopeOwner");
        n.g(fVar, "name");
        if (cVar == c.a.f46109a) {
            return;
        }
        bVar.a();
    }

    public static final void b(c cVar, b bVar, N n10, f fVar) {
        n.g(cVar, "<this>");
        n.g(bVar, "from");
        n.g(n10, "scopeOwner");
        n.g(fVar, "name");
        String strA = n10.f().a();
        String strF = fVar.f();
        n.f(strF, "asString(...)");
        c(cVar, bVar, strA, strF);
    }

    public static final void c(c cVar, b bVar, String str, String str2) {
        n.g(cVar, "<this>");
        n.g(bVar, "from");
        n.g(str, "packageFqName");
        n.g(str2, "name");
        if (cVar == c.a.f46109a) {
            return;
        }
        bVar.a();
    }
}
