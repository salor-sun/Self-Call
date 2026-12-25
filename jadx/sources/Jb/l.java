package Jb;

import Ab.C0631d;
import Ab.InterfaceC0647u;
import Ab.InterfaceC0648v;
import Ib.C0935g;
import Ib.m0;
import Na.AbstractC1199u;
import java.util.List;
import p070ec.InterfaceC2371m;
import p070ec.InterfaceC2373o;
import p070ec.InterfaceC2380w;
import p126ic.C2560x;
import p251rb.M;
import p251rb.k0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    public static final class a implements Ab.A {
        a() {
        }

        @Override // Ab.A
        public List a(Qb.b bVar) {
            p026bb.n.g(bVar, "classId");
            return null;
        }
    }

    public static final k a(p251rb.H h10, p112hc.n nVar, M m10, Db.j jVar, v vVar, n nVar2, InterfaceC2380w interfaceC2380w, Nb.c cVar) {
        p026bb.n.g(h10, "module");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(m10, "notFoundClasses");
        p026bb.n.g(jVar, "lazyJavaPackageFragmentProvider");
        p026bb.n.g(vVar, "reflectKotlinClassFinder");
        p026bb.n.g(nVar2, "deserializedDescriptorResolver");
        p026bb.n.g(interfaceC2380w, "errorReporter");
        p026bb.n.g(cVar, "metadataVersion");
        return new k(nVar, h10, InterfaceC2373o.a.f34764a, new o(vVar, nVar2), AbstractC0962i.a(h10, m10, nVar, vVar, cVar), jVar, m10, interfaceC2380w, zb.c.a.f46109a, InterfaceC2371m.f34740a.a(), p140jc.p.f38427b.a(), new p168lc.a(AbstractC1199u.e(C2560x.f37939a)));
    }

    public static final Db.j b(InterfaceC0647u interfaceC0647u, p251rb.H h10, p112hc.n nVar, M m10, v vVar, n nVar2, InterfaceC2380w interfaceC2380w, Gb.b bVar, Db.n nVar3, D d10) {
        p026bb.n.g(interfaceC0647u, "javaClassFinder");
        p026bb.n.g(h10, "module");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(m10, "notFoundClasses");
        p026bb.n.g(vVar, "reflectKotlinClassFinder");
        p026bb.n.g(nVar2, "deserializedDescriptorResolver");
        p026bb.n.g(interfaceC2380w, "errorReporter");
        p026bb.n.g(bVar, "javaSourceElementFactory");
        p026bb.n.g(nVar3, "singleModuleClassResolver");
        p026bb.n.g(d10, "packagePartProvider");
        Bb.o oVar = Bb.o.f2169a;
        p026bb.n.f(oVar, "DO_NOTHING");
        Bb.j jVar = Bb.j.f2162a;
        p026bb.n.f(jVar, "EMPTY");
        Bb.i.a aVar = Bb.i.a.f2161a;
        p013ac.b bVar2 = new p013ac.b(nVar, AbstractC1199u.l());
        k0.a aVar2 = k0.a.f42543a;
        zb.c.a aVar3 = zb.c.a.f46109a;
        p209ob.n nVar4 = new p209ob.n(h10, m10);
        Ab.D.b bVar3 = Ab.D.f490d;
        C0631d c0631d = new C0631d(bVar3.a());
        Db.e.a aVar4 = Db.e.a.f3772a;
        return new Db.j(new Db.d(nVar, interfaceC0647u, vVar, nVar2, oVar, interfaceC2380w, jVar, aVar, bVar2, bVar, nVar3, d10, aVar2, aVar3, h10, nVar4, c0631d, new m0(new C0935g(aVar4)), InterfaceC0648v.a.f642a, aVar4, p140jc.p.f38427b.a(), bVar3.a(), new a(), null, 8388608, null));
    }
}
