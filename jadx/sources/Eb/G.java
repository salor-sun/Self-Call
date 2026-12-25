package Eb;

import Ab.InterfaceC0647u;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends b0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Hb.u f4658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final D f4659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p112hc.j f4660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p112hc.h f4661q;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Qb.f f4662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Hb.g f4663b;

        public a(Qb.f fVar, Hb.g gVar) {
            p026bb.n.g(fVar, "name");
            this.f4662a = fVar;
            this.f4663b = gVar;
        }

        public final Hb.g a() {
            return this.f4663b;
        }

        public final Qb.f b() {
            return this.f4662a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && p026bb.n.c(this.f4662a, ((a) obj).f4662a);
        }

        public int hashCode() {
            return this.f4662a.hashCode();
        }
    }

    private static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final InterfaceC2931e f4664a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2931e interfaceC2931e) {
                super(null);
                p026bb.n.g(interfaceC2931e, "descriptor");
                this.f4664a = interfaceC2931e;
            }

            public final InterfaceC2931e a() {
                return this.f4664a;
            }
        }

        /* JADX INFO: renamed from: Eb.G$b$b, reason: collision with other inner class name */
        public static final class C0060b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0060b f4665a = new C0060b();

            private C0060b() {
                super(null);
            }
        }

        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f4666a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Db.k kVar, Hb.u uVar, D d10) {
        super(kVar);
        p026bb.n.g(kVar, "c");
        p026bb.n.g(uVar, "jPackage");
        p026bb.n.g(d10, "ownerDescriptor");
        this.f4658n = uVar;
        this.f4659o = d10;
        this.f4660p = kVar.e().h(new E(kVar, this));
        this.f4661q = kVar.e().e(new F(this, kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2931e i0(G g10, Db.k kVar, a aVar) {
        p026bb.n.g(aVar, "request");
        Qb.b bVar = new Qb.b(g10.R().f(), aVar.b());
        Jb.v.a aVarA = aVar.a() != null ? kVar.a().j().a(aVar.a(), g10.m0()) : kVar.a().j().b(bVar, g10.m0());
        Jb.x xVarA = aVarA != null ? aVarA.a() : null;
        Qb.b bVarO = xVarA != null ? xVarA.o() : null;
        if (bVarO != null && (bVarO.j() || bVarO.i())) {
            return null;
        }
        b bVarP0 = g10.p0(xVarA);
        if (bVarP0 instanceof b.a) {
            return ((b.a) bVarP0).a();
        }
        if (bVarP0 instanceof b.c) {
            return null;
        }
        if (!(bVarP0 instanceof b.C0060b)) {
            throw new Ma.n();
        }
        Hb.g gVarA = aVar.a();
        if (gVarA == null) {
            gVarA = kVar.a().d().c(new InterfaceC0647u.a(bVar, null, null, 4, null));
        }
        Hb.g gVar = gVarA;
        if ((gVar != null ? gVar.O() : null) != Hb.D.BINARY) {
            Qb.c cVarF = gVar != null ? gVar.f() : null;
            if (cVarF == null || cVarF.c() || !p026bb.n.c(cVarF.d(), g10.R().f())) {
                return null;
            }
            C0784n c0784n = new C0784n(kVar, g10.R(), gVar, null, 8, null);
            kVar.a().e().a(c0784n);
            return c0784n;
        }
        throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + gVar + "\nClassId: " + bVar + "\nfindKotlinClass(JavaClass) = " + Jb.w.a(kVar.a().j(), gVar, g10.m0()) + "\nfindKotlinClass(ClassId) = " + Jb.w.b(kVar.a().j(), bVar, g10.m0()) + '\n');
    }

    private final InterfaceC2931e j0(Qb.f fVar, Hb.g gVar) {
        if (!Qb.h.f13843a.a(fVar)) {
            return null;
        }
        Set set = (Set) this.f4660p.invoke();
        if (gVar != null || set == null || set.contains(fVar.f())) {
            return (InterfaceC2931e) this.f4661q.c(new a(fVar, gVar));
        }
        return null;
    }

    private final Nb.c m0() {
        return L().a().b().f().g().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set o0(Db.k kVar, G g10) {
        return kVar.a().d().b(g10.R().f());
    }

    private final b p0(Jb.x xVar) {
        if (xVar == null) {
            return b.C0060b.f4665a;
        }
        if (xVar.d().c() != Kb.a.EnumC0130a.CLASS) {
            return b.c.f4666a;
        }
        InterfaceC2931e interfaceC2931eN = L().a().b().n(xVar);
        return interfaceC2931eN != null ? new b.a(interfaceC2931eN) : b.C0060b.f4665a;
    }

    @Override // Eb.U
    protected void B(Collection collection, Qb.f fVar) {
        p026bb.n.g(collection, "result");
        p026bb.n.g(fVar, "name");
    }

    @Override // Eb.U
    protected Set D(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        return Na.X.d();
    }

    @Override // Eb.U, p027bc.l, p027bc.k
    public Collection c(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        return AbstractC1199u.l();
    }

    @Override // Eb.U, p027bc.l, p027bc.n
    public Collection e(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        p026bb.n.g(function1, "nameFilter");
        bc.d.a aVar = p027bc.d.f27366c;
        if (!dVar.a(aVar.e() | aVar.c())) {
            return AbstractC1199u.l();
        }
        Iterable iterable = (Iterable) K().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC2939m interfaceC2939m = (InterfaceC2939m) obj;
            if (interfaceC2939m instanceof InterfaceC2931e) {
                Qb.f name = ((InterfaceC2931e) interfaceC2939m).getName();
                p026bb.n.f(name, "getName(...)");
                if (((Boolean) function1.c(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final InterfaceC2931e k0(Hb.g gVar) {
        p026bb.n.g(gVar, "javaClass");
        return j0(gVar.getName(), gVar);
    }

    @Override // p027bc.l, p027bc.n
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2931e f(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        return j0(fVar, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Eb.U
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public D R() {
        return this.f4659o;
    }

    @Override // Eb.U
    protected Set v(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        if (!dVar.a(p027bc.d.f27366c.e())) {
            return Na.X.d();
        }
        Set set = (Set) this.f4660p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(Qb.f.l((String) it.next()));
            }
            return hashSet;
        }
        Hb.u uVar = this.f4658n;
        if (function1 == null) {
            function1 = p266sc.i.k();
        }
        Collection<Hb.g> collectionJ = uVar.J(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Hb.g gVar : collectionJ) {
            Qb.f name = gVar.O() == Hb.D.SOURCE ? null : gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Eb.U
    protected Set x(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        return Na.X.d();
    }

    @Override // Eb.U
    protected InterfaceC0773c z() {
        return InterfaceC0773c.a.f4720a;
    }
}
