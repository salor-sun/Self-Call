package p084fc;

import Na.AbstractC1199u;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.n;
import p070ec.B;
import p070ec.C2364f;
import p070ec.C2372n;
import p070ec.C2375q;
import p070ec.InterfaceC2371m;
import p070ec.InterfaceC2373o;
import p070ec.InterfaceC2380w;
import p070ec.InterfaceC2381x;
import p209ob.o;
import p251rb.H;
import p251rb.M;
import p251rb.O;
import p251rb.S;
import p279tb.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements p209ob.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f35586b = new d();

    /* synthetic */ class a extends AbstractC1954l implements Function1 {
        a(Object obj) {
            super(1, obj, d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final InputStream c(String str) {
            n.g(str, "p0");
            return ((d) this.f27342r).a(str);
        }
    }

    @Override // p209ob.b
    public O a(p112hc.n nVar, H h10, Iterable iterable, c cVar, p279tb.a aVar, boolean z10) {
        n.g(nVar, "storageManager");
        n.g(h10, "builtInsModule");
        n.g(iterable, "classDescriptorFactories");
        n.g(cVar, "platformDependentDeclarationFilter");
        n.g(aVar, "additionalClassPartsProvider");
        return b(nVar, h10, o.f40848J, iterable, cVar, aVar, z10, new a(this.f35586b));
    }

    public final O b(p112hc.n nVar, H h10, Set set, Iterable iterable, c cVar, p279tb.a aVar, boolean z10, Function1 function1) throws IOException {
        c cVarA;
        p112hc.n nVar2 = nVar;
        H h11 = h10;
        n.g(nVar2, "storageManager");
        n.g(h11, "module");
        n.g(set, "packageFqNames");
        n.g(iterable, "classDescriptorFactories");
        n.g(cVar, "platformDependentDeclarationFilter");
        n.g(aVar, "additionalClassPartsProvider");
        n.g(function1, "loadResource");
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Qb.c cVar2 = (Qb.c) it.next();
            InputStream inputStream = (InputStream) function1.c(p084fc.a.f35585r.r(cVar2));
            if (inputStream != null) {
                H h12 = h11;
                cVarA = c.f35587E.a(cVar2, nVar, h12, inputStream, z10);
                nVar2 = nVar;
                h11 = h12;
            } else {
                cVarA = null;
            }
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        S s10 = new S(arrayList);
        M m10 = new M(nVar2, h11);
        InterfaceC2373o.a aVar2 = InterfaceC2373o.a.f34764a;
        C2375q c2375q = new C2375q(s10);
        p084fc.a aVar3 = p084fc.a.f35585r;
        C2364f c2364f = new C2364f(h11, m10, aVar3);
        B.a aVar4 = B.a.f34639a;
        InterfaceC2380w interfaceC2380w = InterfaceC2380w.f34785a;
        n.f(interfaceC2380w, "DO_NOTHING");
        C2372n c2372n = new C2372n(nVar2, h10, aVar2, c2375q, c2364f, s10, aVar4, interfaceC2380w, zb.c.a.f46109a, InterfaceC2381x.a.f34786a, iterable, m10, InterfaceC2371m.f34740a.a(), aVar, cVar, aVar3.e(), null, new p013ac.b(nVar2, AbstractC1199u.l()), null, null, 851968, null);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((c) it2.next()).S0(c2372n);
        }
        return s10;
    }
}
