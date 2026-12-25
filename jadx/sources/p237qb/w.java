package p237qb;

import Jb.v;
import Na.AbstractC1199u;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p070ec.AbstractC2361c;
import p070ec.B;
import p070ec.C2364f;
import p070ec.C2372n;
import p070ec.C2375q;
import p070ec.C2383z;
import p070ec.InterfaceC2371m;
import p070ec.InterfaceC2373o;
import p070ec.InterfaceC2380w;
import p070ec.InterfaceC2381x;
import p070ec.r;
import p112hc.n;
import p140jc.p;
import p251rb.H;
import p251rb.M;
import p279tb.c;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends AbstractC2361c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f42277f = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(n nVar, v vVar, H h10, M m10, p279tb.a aVar, c cVar, InterfaceC2373o interfaceC2373o, p pVar, p013ac.a aVar2) {
        super(nVar, vVar, h10);
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(vVar, "finder");
        p026bb.n.g(h10, "moduleDescriptor");
        p026bb.n.g(m10, "notFoundClasses");
        p026bb.n.g(aVar, "additionalClassPartsProvider");
        p026bb.n.g(cVar, "platformDependentDeclarationFilter");
        p026bb.n.g(interfaceC2373o, "deserializationConfiguration");
        p026bb.n.g(pVar, "kotlinTypeChecker");
        p026bb.n.g(aVar2, "samConversionResolver");
        C2375q c2375q = new C2375q(this);
        p084fc.a aVar3 = p084fc.a.f35585r;
        C2364f c2364f = new C2364f(h10, m10, aVar3);
        B.a aVar4 = B.a.f34639a;
        InterfaceC2380w interfaceC2380w = InterfaceC2380w.f34785a;
        p026bb.n.f(interfaceC2380w, "DO_NOTHING");
        k(new C2372n(nVar, h10, interfaceC2373o, c2375q, c2364f, this, aVar4, interfaceC2380w, zb.c.a.f46109a, InterfaceC2381x.a.f34786a, AbstractC1199u.o(new p223pb.a(nVar, h10), new g(nVar, h10, null, 4, null)), m10, InterfaceC2371m.f34740a.a(), aVar, cVar, aVar3.e(), pVar, aVar2, null, C2383z.f34793a, 262144, null));
    }

    @Override // p070ec.AbstractC2361c
    protected r e(Qb.c cVar) {
        p026bb.n.g(cVar, "fqName");
        InputStream inputStreamC = h().c(cVar);
        if (inputStreamC != null) {
            return p084fc.c.f35587E.a(cVar, j(), i(), inputStreamC, false);
        }
        return null;
    }
}
