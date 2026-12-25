package p223pb;

import Ma.D;
import Ma.g;
import Na.AbstractC1199u;
import Qb.c;
import Qb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p027bc.k;
import p112hc.n;
import p126ic.AbstractC2525b;
import p126ic.D0;
import p126ic.N0;
import p126ic.V;
import p126ic.r0;
import p126ic.v0;
import p209ob.o;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.AbstractC2950y;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.H;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.N;
import p251rb.h0;
import p251rb.k0;
import p251rb.m0;
import p265sb.h;
import p293ub.AbstractC3010a;
import p293ub.U;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC3010a {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f41487D = new a(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Qb.b f41488E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Qb.b f41489F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final d f41490A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final List f41491B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final c f41492C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final n f41493v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final N f41494w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f f41495x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f41496y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C0550b f41497z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: pb.b$b, reason: collision with other inner class name */
    private final class C0550b extends AbstractC2525b {
        public C0550b() {
            super(b.this.f41493v);
        }

        @Override // p126ic.AbstractC2558v, p126ic.v0
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b r() {
            return b.this;
        }

        @Override // p126ic.v0
        public List b() {
            return b.this.f41491B;
        }

        @Override // p126ic.AbstractC2553p
        protected Collection o() {
            List<Qb.b> listO;
            f fVarB1 = b.this.b1();
            f.a aVar = f.a.f41513f;
            if (p026bb.n.c(fVarB1, aVar)) {
                listO = AbstractC1199u.e(b.f41488E);
            } else if (p026bb.n.c(fVarB1, f.b.f41514f)) {
                listO = AbstractC1199u.o(b.f41489F, new Qb.b(o.f40839A, aVar.c(b.this.X0())));
            } else {
                f.d dVar = f.d.f41516f;
                if (p026bb.n.c(fVarB1, dVar)) {
                    listO = AbstractC1199u.e(b.f41488E);
                } else {
                    if (!p026bb.n.c(fVarB1, f.c.f41515f)) {
                        p280tc.a.b(null, 1, null);
                        throw new g();
                    }
                    listO = AbstractC1199u.o(b.f41489F, new Qb.b(o.f40867s, dVar.c(b.this.X0())));
                }
            }
            H hB = b.this.f41494w.b();
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listO, 10));
            for (Qb.b bVar : listO) {
                InterfaceC2931e interfaceC2931eB = AbstractC2950y.b(hB, bVar);
                if (interfaceC2931eB == null) {
                    throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
                }
                List listP0 = AbstractC1199u.P0(b(), interfaceC2931eB.n().b().size());
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listP0, 10));
                Iterator it = listP0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new D0(((m0) it.next()).r()));
                }
                arrayList.add(V.h(r0.f37907r.k(), interfaceC2931eB, arrayList2));
            }
            return AbstractC1199u.U0(arrayList);
        }

        @Override // p126ic.v0
        public boolean s() {
            return true;
        }

        public String toString() {
            return r().toString();
        }

        @Override // p126ic.AbstractC2553p
        protected k0 w() {
            return k0.a.f42543a;
        }
    }

    static {
        c cVar = o.f40839A;
        f fVarL = f.l("Function");
        p026bb.n.f(fVarL, "identifier(...)");
        f41488E = new Qb.b(cVar, fVarL);
        c cVar2 = o.f40872x;
        f fVarL2 = f.l("KFunction");
        p026bb.n.f(fVarL2, "identifier(...)");
        f41489F = new Qb.b(cVar2, fVarL2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n nVar, N n10, f fVar, int i10) {
        super(nVar, fVar.c(i10));
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(n10, "containingDeclaration");
        p026bb.n.g(fVar, "functionTypeKind");
        this.f41493v = nVar;
        this.f41494w = n10;
        this.f41495x = fVar;
        this.f41496y = i10;
        this.f41497z = new C0550b();
        this.f41490A = new d(nVar, this);
        ArrayList arrayList = new ArrayList();
        p111hb.f fVar2 = new p111hb.f(1, i10);
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(fVar2, 10));
        Iterator it = fVar2.iterator();
        while (it.hasNext()) {
            int iNextInt = ((Na.N) it).nextInt();
            N0 n11 = N0.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(iNextInt);
            R0(arrayList, this, n11, sb2.toString());
            arrayList2.add(D.f10906a);
        }
        R0(arrayList, this, N0.OUT_VARIANCE, "R");
        this.f41491B = AbstractC1199u.U0(arrayList);
        this.f41492C = c.f41499q.a(this.f41495x);
    }

    private static final void R0(ArrayList arrayList, b bVar, N0 n10, String str) {
        arrayList.add(U.Y0(bVar, h.f43060m.b(), false, n10, f.l(str), arrayList.size(), bVar.f41493v));
    }

    @Override // p251rb.InterfaceC2935i
    public boolean F() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public /* bridge */ /* synthetic */ InterfaceC2930d J() {
        return (InterfaceC2930d) f1();
    }

    @Override // p251rb.InterfaceC2931e
    public boolean P0() {
        return false;
    }

    public final int X0() {
        return this.f41496y;
    }

    public Void Y0() {
        return null;
    }

    @Override // p251rb.InterfaceC2931e
    public p251rb.r0 Z() {
        return null;
    }

    @Override // p251rb.InterfaceC2931e
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public List i() {
        return AbstractC1199u.l();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2940n, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public N b() {
        return this.f41494w;
    }

    public final f b1() {
        return this.f41495x;
    }

    @Override // p251rb.D
    public boolean c0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public List E() {
        return AbstractC1199u.l();
    }

    @Override // p251rb.InterfaceC2931e
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public k.b q0() {
        return k.b.f27407b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.z
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public d x0(p140jc.g gVar) {
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        return this.f41490A;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean f0() {
        return false;
    }

    public Void f1() {
        return null;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D, p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946u = AbstractC2945t.f42552e;
        p026bb.n.f(abstractC2946u, "PUBLIC");
        return abstractC2946u;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        return h.f43060m.b();
    }

    @Override // p251rb.InterfaceC2931e
    public boolean j0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public EnumC2932f l() {
        return EnumC2932f.INTERFACE;
    }

    @Override // p251rb.InterfaceC2942p
    public h0 m() {
        h0 h0Var = h0.f42540a;
        p026bb.n.f(h0Var, "NO_SOURCE");
        return h0Var;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        return this.f41497z;
    }

    @Override // p251rb.D
    public boolean o0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public /* bridge */ /* synthetic */ InterfaceC2931e r0() {
        return (InterfaceC2931e) Y0();
    }

    public String toString() {
        String strF = getName().f();
        p026bb.n.f(strF, "asString(...)");
        return strF;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
    public List u() {
        return this.f41491B;
    }

    @Override // p251rb.D
    public boolean v() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D
    public E w() {
        return E.ABSTRACT;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean x() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean z() {
        return false;
    }
}
