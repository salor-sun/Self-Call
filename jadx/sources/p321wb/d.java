package p321wb;

import Ab.InterfaceC0647u;
import Hb.g;
import Hb.u;
import Qb.b;
import Qb.c;
import java.util.Set;
import p026bb.n;
import p308vc.q;
import p335xb.B;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements InterfaceC0647u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f45076a;

    public d(ClassLoader classLoader) {
        n.g(classLoader, "classLoader");
        this.f45076a = classLoader;
    }

    @Override // Ab.InterfaceC0647u
    public u a(c cVar, boolean z10) {
        n.g(cVar, "fqName");
        return new B(cVar);
    }

    @Override // Ab.InterfaceC0647u
    public Set b(c cVar) {
        n.g(cVar, "packageFqName");
        return null;
    }

    @Override // Ab.InterfaceC0647u
    public g c(InterfaceC0647u.a aVar) {
        n.g(aVar, "request");
        b bVarA = aVar.a();
        c cVarF = bVarA.f();
        String strG = q.G(bVarA.g().a(), '.', '$', false, 4, null);
        if (!cVarF.c()) {
            strG = cVarF.a() + '.' + strG;
        }
        Class clsA = e.a(this.f45076a, strG);
        if (clsA != null) {
            return new p335xb.q(clsA);
        }
        return null;
    }
}
