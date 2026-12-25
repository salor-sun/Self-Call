package p061e3;

import Ma.v;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p075f3.InterfaceC2406m;
import p103h3.j;
import p125ib.d;
import p131j3.c;
import p229q3.o;
import p313w3.AbstractC3092c;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f34424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f34425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f34426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f34427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f34428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f34429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f34430g;

    public /* synthetic */ h(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(h hVar) {
        List list = hVar.f34428e;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1199u.B(arrayList, (List) ((p012ab.a) list.get(i10)).invoke());
        }
        hVar.f34428e = AbstractC1199u.l();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(h hVar) {
        List list = hVar.f34427d;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1199u.B(arrayList, (List) ((p012ab.a) list.get(i10)).invoke());
        }
        hVar.f34427d = AbstractC1199u.l();
        return arrayList;
    }

    public final List e() {
        return (List) this.f34430g.getValue();
    }

    public final List f() {
        return (List) this.f34429f.getValue();
    }

    public final List g() {
        return this.f34424a;
    }

    public final List h() {
        return this.f34426c;
    }

    public final List i() {
        return this.f34425b;
    }

    public final String j(Object obj, o oVar) {
        List list = this.f34426c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) list.get(i10);
            c cVar = (c) pair.getFirst();
            if (((d) pair.getSecond()).y(obj)) {
                n.e(cVar, "null cannot be cast to non-null type coil3.key.Keyer<kotlin.Any>");
                String strA = cVar.a(obj, oVar);
                if (strA != null) {
                    return strA;
                }
            }
        }
        return null;
    }

    public final Object k(Object obj, o oVar) {
        List list = this.f34425b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) list.get(i10);
            p145k3.c cVar = (p145k3.c) pair.getFirst();
            if (((d) pair.getSecond()).y(obj)) {
                n.e(cVar, "null cannot be cast to non-null type coil3.map.Mapper<kotlin.Any, *>");
                Object objA = cVar.a(obj, oVar);
                if (objA != null) {
                    obj = objA;
                }
            }
        }
        return obj;
    }

    public final a l() {
        return new a(this);
    }

    public final Pair m(p103h3.o oVar, o oVar2, r rVar, int i10) {
        int size = e().size();
        while (i10 < size) {
            InterfaceC2406m interfaceC2406mA = ((InterfaceC2406m.a) e().get(i10)).a(oVar, oVar2, rVar);
            if (interfaceC2406mA != null) {
                return v.a(interfaceC2406mA, Integer.valueOf(i10));
            }
            i10++;
        }
        return null;
    }

    public final Pair n(Object obj, o oVar, r rVar, int i10) {
        int size = f().size();
        while (i10 < size) {
            Pair pair = (Pair) f().get(i10);
            j.a aVar = (j.a) pair.getFirst();
            if (((d) pair.getSecond()).y(obj)) {
                n.e(aVar, "null cannot be cast to non-null type coil3.fetch.Fetcher.Factory<kotlin.Any>");
                j jVarA = aVar.a(obj, oVar, rVar);
                if (jVarA != null) {
                    return v.a(jVarA, Integer.valueOf(i10));
                }
            }
            i10++;
        }
        return null;
    }

    private h(List list, List list2, List list3, List list4, List list5) {
        this.f34424a = list;
        this.f34425b = list2;
        this.f34426c = list3;
        this.f34427d = list4;
        this.f34428e = list5;
        this.f34429f = Ma.j.b(new p012ab.a() { // from class: e3.b
            @Override // p012ab.a
            public final Object invoke() {
                return h.d(this.f34417q);
            }
        });
        this.f34430g = Ma.j.b(new p012ab.a() { // from class: e3.c
            @Override // p012ab.a
            public final Object invoke() {
                return h.c(this.f34418q);
            }
        });
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f34431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f34432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f34433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f34434d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f34435e;

        public a() {
            this.f34431a = new ArrayList();
            this.f34432b = new ArrayList();
            this.f34433c = new ArrayList();
            this.f34434d = new ArrayList();
            this.f34435e = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e(Pair pair) {
            return AbstractC1199u.e(pair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(InterfaceC2406m.a aVar) {
            return AbstractC1199u.e(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List l(InterfaceC2406m.a aVar) {
            return AbstractC1199u.e(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List m(j.a aVar, d dVar) {
            return AbstractC1199u.e(v.a(aVar, dVar));
        }

        public final a g(final InterfaceC2406m.a aVar) {
            this.f34435e.add(new p012ab.a() { // from class: e3.d
                @Override // p012ab.a
                public final Object invoke() {
                    return h.a.l(aVar);
                }
            });
            return this;
        }

        public final a h(final j.a aVar, final d dVar) {
            this.f34434d.add(new p012ab.a() { // from class: e3.g
                @Override // p012ab.a
                public final Object invoke() {
                    return h.a.m(aVar, dVar);
                }
            });
            return this;
        }

        public final a i(p117i3.c cVar) {
            this.f34431a.add(cVar);
            return this;
        }

        public final a j(c cVar, d dVar) {
            this.f34433c.add(v.a(cVar, dVar));
            return this;
        }

        public final a k(p145k3.c cVar, d dVar) {
            this.f34432b.add(v.a(cVar, dVar));
            return this;
        }

        public final a n(p012ab.a aVar) {
            this.f34435e.add(aVar);
            return this;
        }

        public final a o(p012ab.a aVar) {
            this.f34434d.add(aVar);
            return this;
        }

        public final h p() {
            return new h(AbstractC3092c.c(this.f34431a), AbstractC3092c.c(this.f34432b), AbstractC3092c.c(this.f34433c), AbstractC3092c.c(this.f34434d), AbstractC3092c.c(this.f34435e), null);
        }

        public final List q() {
            return this.f34435e;
        }

        public final List r() {
            return this.f34434d;
        }

        public a(h hVar) {
            this.f34431a = AbstractC1199u.W0(hVar.g());
            this.f34432b = AbstractC1199u.W0(hVar.i());
            this.f34433c = AbstractC1199u.W0(hVar.h());
            List<Pair> listF = hVar.f();
            ArrayList arrayList = new ArrayList();
            for (final Pair pair : listF) {
                arrayList.add(new p012ab.a() { // from class: e3.e
                    @Override // p012ab.a
                    public final Object invoke() {
                        return h.a.e(pair);
                    }
                });
            }
            this.f34434d = arrayList;
            List<InterfaceC2406m.a> listE = hVar.e();
            ArrayList arrayList2 = new ArrayList();
            for (final InterfaceC2406m.a aVar : listE) {
                arrayList2.add(new p012ab.a() { // from class: e3.f
                    @Override // p012ab.a
                    public final Object invoke() {
                        return h.a.f(aVar);
                    }
                });
            }
            this.f34435e = arrayList2;
        }
    }

    public h() {
        this(AbstractC1199u.l(), AbstractC1199u.l(), AbstractC1199u.l(), AbstractC1199u.l(), AbstractC1199u.l());
    }
}
