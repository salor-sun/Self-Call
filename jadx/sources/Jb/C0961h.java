package Jb;

import Na.AbstractC1199u;
import Wb.C1561a;
import Wb.C1564d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p070ec.C2365g;
import p126ic.S;
import p251rb.AbstractC2950y;
import p251rb.InterfaceC2931e;
import p251rb.M;
import p251rb.h0;
import p251rb.t0;

/* JADX INFO: renamed from: Jb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0961h extends AbstractC0957d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p251rb.H f7967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final M f7968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C2365g f7969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Nb.c f7970g;

    /* JADX INFO: renamed from: Jb.h$a */
    private abstract class a implements x.a {

        /* JADX INFO: renamed from: Jb.h$a$a, reason: collision with other inner class name */
        public static final class C0121a implements x.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ x.a f7972a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.a f7973b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f7974c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Qb.f f7975d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ ArrayList f7976e;

            C0121a(x.a aVar, a aVar2, Qb.f fVar, ArrayList arrayList) {
                this.f7973b = aVar;
                this.f7974c = aVar2;
                this.f7975d = fVar;
                this.f7976e = arrayList;
                this.f7972a = aVar;
            }

            @Override // Jb.x.a
            public void a() {
                this.f7973b.a();
                this.f7974c.h(this.f7975d, new C1561a((p265sb.c) AbstractC1199u.I0(this.f7976e)));
            }

            @Override // Jb.x.a
            public x.a b(Qb.f fVar, Qb.b bVar) {
                p026bb.n.g(bVar, "classId");
                return this.f7972a.b(fVar, bVar);
            }

            @Override // Jb.x.a
            public void c(Qb.f fVar, Qb.b bVar, Qb.f fVar2) {
                p026bb.n.g(bVar, "enumClassId");
                p026bb.n.g(fVar2, "enumEntryName");
                this.f7972a.c(fVar, bVar, fVar2);
            }

            @Override // Jb.x.a
            public void d(Qb.f fVar, Wb.f fVar2) {
                p026bb.n.g(fVar2, "value");
                this.f7972a.d(fVar, fVar2);
            }

            @Override // Jb.x.a
            public x.b e(Qb.f fVar) {
                return this.f7972a.e(fVar);
            }

            @Override // Jb.x.a
            public void f(Qb.f fVar, Object obj) {
                this.f7972a.f(fVar, obj);
            }
        }

        /* JADX INFO: renamed from: Jb.h$a$b */
        public static final class b implements x.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ArrayList f7977a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C0961h f7978b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Qb.f f7979c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f7980d;

            /* JADX INFO: renamed from: Jb.h$a$b$a, reason: collision with other inner class name */
            public static final class C0122a implements x.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final /* synthetic */ x.a f7981a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ x.a f7982b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b f7983c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ArrayList f7984d;

                C0122a(x.a aVar, b bVar, ArrayList arrayList) {
                    this.f7982b = aVar;
                    this.f7983c = bVar;
                    this.f7984d = arrayList;
                    this.f7981a = aVar;
                }

                @Override // Jb.x.a
                public void a() {
                    this.f7982b.a();
                    this.f7983c.f7977a.add(new C1561a((p265sb.c) AbstractC1199u.I0(this.f7984d)));
                }

                @Override // Jb.x.a
                public x.a b(Qb.f fVar, Qb.b bVar) {
                    p026bb.n.g(bVar, "classId");
                    return this.f7981a.b(fVar, bVar);
                }

                @Override // Jb.x.a
                public void c(Qb.f fVar, Qb.b bVar, Qb.f fVar2) {
                    p026bb.n.g(bVar, "enumClassId");
                    p026bb.n.g(fVar2, "enumEntryName");
                    this.f7981a.c(fVar, bVar, fVar2);
                }

                @Override // Jb.x.a
                public void d(Qb.f fVar, Wb.f fVar2) {
                    p026bb.n.g(fVar2, "value");
                    this.f7981a.d(fVar, fVar2);
                }

                @Override // Jb.x.a
                public x.b e(Qb.f fVar) {
                    return this.f7981a.e(fVar);
                }

                @Override // Jb.x.a
                public void f(Qb.f fVar, Object obj) {
                    this.f7981a.f(fVar, obj);
                }
            }

            b(C0961h c0961h, Qb.f fVar, a aVar) {
                this.f7978b = c0961h;
                this.f7979c = fVar;
                this.f7980d = aVar;
            }

            @Override // Jb.x.b
            public void a() {
                this.f7980d.g(this.f7979c, this.f7977a);
            }

            @Override // Jb.x.b
            public x.a b(Qb.b bVar) {
                p026bb.n.g(bVar, "classId");
                ArrayList arrayList = new ArrayList();
                C0961h c0961h = this.f7978b;
                h0 h0Var = h0.f42540a;
                p026bb.n.f(h0Var, "NO_SOURCE");
                x.a aVarX = c0961h.x(bVar, h0Var, arrayList);
                p026bb.n.d(aVarX);
                return new C0122a(aVarX, this, arrayList);
            }

            @Override // Jb.x.b
            public void c(Wb.f fVar) {
                p026bb.n.g(fVar, "value");
                this.f7977a.add(new Wb.s(fVar));
            }

            @Override // Jb.x.b
            public void d(Object obj) {
                this.f7977a.add(this.f7978b.O(this.f7979c, obj));
            }

            @Override // Jb.x.b
            public void e(Qb.b bVar, Qb.f fVar) {
                p026bb.n.g(bVar, "enumClassId");
                p026bb.n.g(fVar, "enumEntryName");
                this.f7977a.add(new Wb.k(bVar, fVar));
            }
        }

        public a() {
        }

        @Override // Jb.x.a
        public x.a b(Qb.f fVar, Qb.b bVar) {
            p026bb.n.g(bVar, "classId");
            ArrayList arrayList = new ArrayList();
            C0961h c0961h = C0961h.this;
            h0 h0Var = h0.f42540a;
            p026bb.n.f(h0Var, "NO_SOURCE");
            x.a aVarX = c0961h.x(bVar, h0Var, arrayList);
            p026bb.n.d(aVarX);
            return new C0121a(aVarX, this, fVar, arrayList);
        }

        @Override // Jb.x.a
        public void c(Qb.f fVar, Qb.b bVar, Qb.f fVar2) {
            p026bb.n.g(bVar, "enumClassId");
            p026bb.n.g(fVar2, "enumEntryName");
            h(fVar, new Wb.k(bVar, fVar2));
        }

        @Override // Jb.x.a
        public void d(Qb.f fVar, Wb.f fVar2) {
            p026bb.n.g(fVar2, "value");
            h(fVar, new Wb.s(fVar2));
        }

        @Override // Jb.x.a
        public x.b e(Qb.f fVar) {
            return new b(C0961h.this, fVar, this);
        }

        @Override // Jb.x.a
        public void f(Qb.f fVar, Object obj) {
            h(fVar, C0961h.this.O(fVar, obj));
        }

        public abstract void g(Qb.f fVar, ArrayList arrayList);

        public abstract void h(Qb.f fVar, Wb.g gVar);
    }

    /* JADX INFO: renamed from: Jb.h$b */
    public static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HashMap f7985b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC2931e f7987d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Qb.b f7988e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f7989f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ h0 f7990g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC2931e interfaceC2931e, Qb.b bVar, List list, h0 h0Var) {
            super();
            this.f7987d = interfaceC2931e;
            this.f7988e = bVar;
            this.f7989f = list;
            this.f7990g = h0Var;
            this.f7985b = new HashMap();
        }

        @Override // Jb.x.a
        public void a() {
            if (C0961h.this.F(this.f7988e, this.f7985b) || C0961h.this.w(this.f7988e)) {
                return;
            }
            this.f7989f.add(new p265sb.d(this.f7987d.r(), this.f7985b, this.f7990g));
        }

        @Override // Jb.C0961h.a
        public void g(Qb.f fVar, ArrayList arrayList) {
            p026bb.n.g(arrayList, "elements");
            if (fVar == null) {
                return;
            }
            t0 t0VarB = Bb.a.b(fVar, this.f7987d);
            if (t0VarB != null) {
                HashMap map = this.f7985b;
                Wb.i iVar = Wb.i.f18258a;
                List listC = p266sc.a.c(arrayList);
                S type = t0VarB.getType();
                p026bb.n.f(type, "getType(...)");
                map.put(fVar, iVar.b(listC, type));
                return;
            }
            if (C0961h.this.w(this.f7988e) && p026bb.n.c(fVar.f(), "value")) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof C1561a) {
                        arrayList2.add(obj);
                    }
                }
                List list = this.f7989f;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    list.add((p265sb.c) ((C1561a) it.next()).b());
                }
            }
        }

        @Override // Jb.C0961h.a
        public void h(Qb.f fVar, Wb.g gVar) {
            p026bb.n.g(gVar, "value");
            if (fVar != null) {
                this.f7985b.put(fVar, gVar);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0961h(p251rb.H h10, M m10, p112hc.n nVar, v vVar) {
        super(nVar, vVar);
        p026bb.n.g(h10, "module");
        p026bb.n.g(m10, "notFoundClasses");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(vVar, "kotlinClassFinder");
        this.f7967d = h10;
        this.f7968e = m10;
        this.f7969f = new C2365g(h10, m10);
        this.f7970g = Nb.c.f11736i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Wb.g O(Qb.f fVar, Object obj) {
        Wb.g gVarE = Wb.i.f18258a.e(obj, this.f7967d);
        if (gVarE != null) {
            return gVarE;
        }
        return Wb.l.f18261b.a("Unsupported annotation argument: " + fVar);
    }

    private final InterfaceC2931e R(Qb.b bVar) {
        return AbstractC2950y.d(this.f7967d, bVar, this.f7968e);
    }

    @Override // Jb.AbstractC0958e, p070ec.InterfaceC2366h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public p265sb.c l(Lb.b bVar, Nb.d dVar) {
        p026bb.n.g(bVar, "proto");
        p026bb.n.g(dVar, "nameResolver");
        return this.f7969f.a(bVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Jb.AbstractC0957d
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Wb.g I(String str, Object obj) {
        p026bb.n.g(str, "desc");
        p026bb.n.g(obj, "initializer");
        if (p308vc.q.T("ZBCS", str, false, 2, null)) {
            int iIntValue = ((Integer) obj).intValue();
            int iHashCode = str.hashCode();
            if (iHashCode == 66) {
                if (str.equals("B")) {
                    obj = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(str);
            }
            if (iHashCode == 67) {
                if (str.equals("C")) {
                    obj = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(str);
            }
            if (iHashCode == 83) {
                if (str.equals("S")) {
                    obj = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(str);
            }
            if (iHashCode == 90 && str.equals("Z")) {
                obj = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(str);
        }
        return Wb.i.f18258a.e(obj, this.f7967d);
    }

    public void S(Nb.c cVar) {
        p026bb.n.g(cVar, "<set-?>");
        this.f7970g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Jb.AbstractC0957d
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Wb.g M(Wb.g gVar) {
        p026bb.n.g(gVar, "constant");
        if (gVar instanceof C1564d) {
            return new Wb.A(((Number) ((C1564d) gVar).b()).byteValue());
        }
        if (gVar instanceof Wb.w) {
            return new Wb.D(((Number) ((Wb.w) gVar).b()).shortValue());
        }
        if (gVar instanceof Wb.n) {
            return new Wb.B(((Number) ((Wb.n) gVar).b()).intValue());
        }
        return gVar instanceof Wb.t ? new Wb.C(((Number) ((Wb.t) gVar).b()).longValue()) : gVar;
    }

    @Override // Jb.AbstractC0958e
    public Nb.c v() {
        return this.f7970g;
    }

    @Override // Jb.AbstractC0958e
    protected x.a x(Qb.b bVar, h0 h0Var, List list) {
        p026bb.n.g(bVar, "annotationClassId");
        p026bb.n.g(h0Var, "source");
        p026bb.n.g(list, "result");
        return new b(R(bVar), bVar, list, h0Var);
    }
}
