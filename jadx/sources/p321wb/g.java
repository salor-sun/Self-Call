package p321wb;

import Jb.v;
import Nb.c;
import Qb.b;
import java.io.InputStream;
import p026bb.n;
import p084fc.a;
import p084fc.d;
import p209ob.o;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f45080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f45081b;

    public g(ClassLoader classLoader) {
        n.g(classLoader, "classLoader");
        this.f45080a = classLoader;
        this.f45081b = new d();
    }

    private final v.a d(String str) {
        f fVarA;
        Class clsA = e.a(this.f45080a, str);
        if (clsA == null || (fVarA = f.f45077c.a(clsA)) == null) {
            return null;
        }
        return new v.a.C0124a(fVarA, null, 2, null);
    }

    @Override // Jb.v
    public v.a a(Hb.g gVar, c cVar) {
        String strA;
        n.g(gVar, "javaClass");
        n.g(cVar, "metadataVersion");
        Qb.c cVarF = gVar.f();
        if (cVarF == null || (strA = cVarF.a()) == null) {
            return null;
        }
        return d(strA);
    }

    @Override // Jb.v
    public v.a b(b bVar, c cVar) {
        n.g(bVar, "classId");
        n.g(cVar, "metadataVersion");
        return d(h.b(bVar));
    }

    @Override // p070ec.A
    public InputStream c(Qb.c cVar) {
        n.g(cVar, "packageFqName");
        if (cVar.h(o.f40874z)) {
            return this.f45081b.a(a.f35585r.r(cVar));
        }
        return null;
    }
}
