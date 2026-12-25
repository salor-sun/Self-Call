package p070ec;

import Lb.b;
import Lb.e;
import Lb.h;
import Lb.j;
import Lb.o;
import Lb.r;
import Lb.t;
import Lb.v;
import Na.AbstractC1199u;
import Nb.d;
import Sb.i;
import Sb.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p056dc.a;

/* JADX INFO: renamed from: ec.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2359a implements InterfaceC2366h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f34712a;

    /* JADX INFO: renamed from: ec.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0456a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34713a;

        static {
            int[] iArr = new int[EnumC2362d.values().length];
            try {
                iArr[EnumC2362d.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2362d.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2362d.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34713a = iArr;
        }
    }

    public AbstractC2359a(a aVar) {
        n.g(aVar, "protocol");
        this.f34712a = aVar;
    }

    @Override // p070ec.InterfaceC2366h
    public List a(N n10, o oVar) {
        n.g(n10, "container");
        n.g(oVar, "proto");
        i.f fVarJ = this.f34712a.j();
        List listL = fVarJ != null ? (List) oVar.u(fVarJ) : null;
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), n10.b()));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List b(t tVar, d dVar) {
        n.g(tVar, "proto");
        n.g(dVar, "nameResolver");
        List listL = (List) tVar.u(this.f34712a.p());
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), dVar));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List c(N n10, p pVar, EnumC2362d enumC2362d) {
        List listL;
        n.g(n10, "container");
        n.g(pVar, "proto");
        n.g(enumC2362d, "kind");
        if (pVar instanceof e) {
            listL = (List) ((e) pVar).u(this.f34712a.c());
        } else if (pVar instanceof j) {
            listL = (List) ((j) pVar).u(this.f34712a.f());
        } else {
            if (!(pVar instanceof o)) {
                throw new IllegalStateException(("Unknown message: " + pVar).toString());
            }
            int i10 = C0456a.f34713a[enumC2362d.ordinal()];
            if (i10 == 1) {
                listL = (List) ((o) pVar).u(this.f34712a.i());
            } else if (i10 == 2) {
                listL = (List) ((o) pVar).u(this.f34712a.m());
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listL = (List) ((o) pVar).u(this.f34712a.n());
            }
        }
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), n10.b()));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List e(N n10, o oVar) {
        n.g(n10, "container");
        n.g(oVar, "proto");
        i.f fVarK = this.f34712a.k();
        List listL = fVarK != null ? (List) oVar.u(fVarK) : null;
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), n10.b()));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List f(N n10, p pVar, EnumC2362d enumC2362d) {
        n.g(n10, "container");
        n.g(pVar, "proto");
        n.g(enumC2362d, "kind");
        List listL = null;
        if (pVar instanceof j) {
            i.f fVarG = this.f34712a.g();
            if (fVarG != null) {
                listL = (List) ((j) pVar).u(fVarG);
            }
        } else {
            if (!(pVar instanceof o)) {
                throw new IllegalStateException(("Unknown message: " + pVar).toString());
            }
            int i10 = C0456a.f34713a[enumC2362d.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + enumC2362d).toString());
            }
            i.f fVarL = this.f34712a.l();
            if (fVarL != null) {
                listL = (List) ((o) pVar).u(fVarL);
            }
        }
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), n10.b()));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List g(r rVar, d dVar) {
        n.g(rVar, "proto");
        n.g(dVar, "nameResolver");
        List listL = (List) rVar.u(this.f34712a.o());
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), dVar));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List h(N n10, h hVar) {
        n.g(n10, "container");
        n.g(hVar, "proto");
        List listL = (List) hVar.u(this.f34712a.d());
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), n10.b()));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List j(N.a aVar) {
        n.g(aVar, "container");
        List listL = (List) aVar.f().u(this.f34712a.a());
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), aVar.b()));
        }
        return arrayList;
    }

    @Override // p070ec.InterfaceC2366h
    public List k(N n10, p pVar, EnumC2362d enumC2362d, int i10, v vVar) {
        n.g(n10, "container");
        n.g(pVar, "callableProto");
        n.g(enumC2362d, "kind");
        n.g(vVar, "proto");
        List listL = (List) vVar.u(this.f34712a.h());
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((b) it.next(), n10.b()));
        }
        return arrayList;
    }

    protected final a m() {
        return this.f34712a;
    }
}
