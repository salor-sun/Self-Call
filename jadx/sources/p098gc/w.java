package p098gc;

import Lb.o;
import Lb.s;
import Ma.D;
import Na.AbstractC1199u;
import Na.O;
import Na.X;
import Qb.f;
import Sb.p;
import Sb.r;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.E;
import p026bb.n;
import p026bb.x;
import p027bc.d;
import p027bc.l;
import p070ec.C2374p;
import p070ec.K;
import p070ec.L;
import p111hb.g;
import p112hc.h;
import p112hc.i;
import p112hc.j;
import p112hc.m;
import p125ib.k;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.Z;
import p251rb.g0;
import p251rb.l0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ k[] f36057f = {E.j(new x(w.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0)), E.j(new x(w.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2374p f36058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f36059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f36060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f36061e;

    private interface a {
        Collection a(f fVar, p363zb.b bVar);

        Set b();

        Collection c(f fVar, p363zb.b bVar);

        Set d();

        Set e();

        l0 f(f fVar);

        void g(Collection collection, d dVar, Function1 function1, p363zb.b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements a {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final /* synthetic */ k[] f36062o = {E.j(new x(b.class, "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;", 0)), E.j(new x(b.class, "declaredProperties", "getDeclaredProperties()Ljava/util/List;", 0)), E.j(new x(b.class, "allTypeAliases", "getAllTypeAliases()Ljava/util/List;", 0)), E.j(new x(b.class, "allFunctions", "getAllFunctions()Ljava/util/List;", 0)), E.j(new x(b.class, "allProperties", "getAllProperties()Ljava/util/List;", 0)), E.j(new x(b.class, "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;", 0)), E.j(new x(b.class, "functionsByName", "getFunctionsByName()Ljava/util/Map;", 0)), E.j(new x(b.class, "propertiesByName", "getPropertiesByName()Ljava/util/Map;", 0)), E.j(new x(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), E.j(new x(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f36063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f36064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f36065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i f36066d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i f36067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final i f36068f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final i f36069g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final i f36070h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final i f36071i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final i f36072j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final i f36073k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final i f36074l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final i f36075m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ w f36076n;

        public b(w wVar, List list, List list2, List list3) {
            n.g(list, "functionList");
            n.g(list2, "propertyList");
            n.g(list3, "typeAliasList");
            this.f36076n = wVar;
            this.f36063a = list;
            this.f36064b = list2;
            this.f36065c = wVar.s().c().g().c() ? list3 : AbstractC1199u.l();
            this.f36066d = wVar.s().h().c(new x(this));
            this.f36067e = wVar.s().h().c(new y(this));
            this.f36068f = wVar.s().h().c(new z(this));
            this.f36069g = wVar.s().h().c(new A(this));
            this.f36070h = wVar.s().h().c(new B(this));
            this.f36071i = wVar.s().h().c(new C(this));
            this.f36072j = wVar.s().h().c(new D(this));
            this.f36073k = wVar.s().h().c(new E(this));
            this.f36074l = wVar.s().h().c(new F(this, wVar));
            this.f36075m = wVar.s().h().c(new G(this, wVar));
        }

        private final List A() {
            List list = this.f36065c;
            w wVar = this.f36076n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                l0 l0VarZ = wVar.s().f().z((s) ((p) it.next()));
                if (l0VarZ != null) {
                    arrayList.add(l0VarZ);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(b bVar) {
            return bVar.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(b bVar) {
            return bVar.z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set D(b bVar, w wVar) {
            List list = bVar.f36063a;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f36076n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(L.b(wVar2.s().g(), ((Lb.j) ((p) it.next())).h0()));
            }
            return X.j(linkedHashSet, wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map E(b bVar) {
            List listF = bVar.F();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listF) {
                f name = ((g0) obj).getName();
                n.f(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        private final List F() {
            return (List) m.a(this.f36069g, this, f36062o[3]);
        }

        private final List G() {
            return (List) m.a(this.f36070h, this, f36062o[4]);
        }

        private final List H() {
            return (List) m.a(this.f36068f, this, f36062o[2]);
        }

        private final List I() {
            return (List) m.a(this.f36066d, this, f36062o[0]);
        }

        private final List J() {
            return (List) m.a(this.f36067e, this, f36062o[1]);
        }

        private final Map K() {
            return (Map) m.a(this.f36072j, this, f36062o[6]);
        }

        private final Map L() {
            return (Map) m.a(this.f36073k, this, f36062o[7]);
        }

        private final Map M() {
            return (Map) m.a(this.f36071i, this, f36062o[5]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map N(b bVar) {
            List listG = bVar.G();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listG) {
                f name = ((Z) obj).getName();
                n.f(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map O(b bVar) {
            List listH = bVar.H();
            LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(AbstractC1199u.w(listH, 10)), 16));
            for (Object obj : listH) {
                f name = ((l0) obj).getName();
                n.f(name, "getName(...)");
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set P(b bVar, w wVar) {
            List list = bVar.f36064b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f36076n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(L.b(wVar2.s().g(), ((o) ((p) it.next())).g0()));
            }
            return X.j(linkedHashSet, wVar.x());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List r(b bVar) {
            return AbstractC1199u.F0(bVar.I(), bVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List s(b bVar) {
            return AbstractC1199u.F0(bVar.J(), bVar.v());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List t(b bVar) {
            return bVar.A();
        }

        private final List u() {
            Set setW = this.f36076n.w();
            ArrayList arrayList = new ArrayList();
            Iterator it = setW.iterator();
            while (it.hasNext()) {
                AbstractC1199u.B(arrayList, x((f) it.next()));
            }
            return arrayList;
        }

        private final List v() {
            Set setX = this.f36076n.x();
            ArrayList arrayList = new ArrayList();
            Iterator it = setX.iterator();
            while (it.hasNext()) {
                AbstractC1199u.B(arrayList, y((f) it.next()));
            }
            return arrayList;
        }

        private final List w() {
            List list = this.f36063a;
            w wVar = this.f36076n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                g0 g0VarS = wVar.s().f().s((Lb.j) ((p) it.next()));
                if (!wVar.A(g0VarS)) {
                    g0VarS = null;
                }
                if (g0VarS != null) {
                    arrayList.add(g0VarS);
                }
            }
            return arrayList;
        }

        private final List x(f fVar) {
            List listI = I();
            w wVar = this.f36076n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (n.c(((InterfaceC2939m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.n(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List y(f fVar) {
            List listJ = J();
            w wVar = this.f36076n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (n.c(((InterfaceC2939m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.o(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List z() {
            List list = this.f36064b;
            w wVar = this.f36076n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Z zU = wVar.s().f().u((o) ((p) it.next()));
                if (zU != null) {
                    arrayList.add(zU);
                }
            }
            return arrayList;
        }

        @Override // gc.w.a
        public Collection a(f fVar, p363zb.b bVar) {
            n.g(fVar, "name");
            n.g(bVar, "location");
            if (!b().contains(fVar)) {
                return AbstractC1199u.l();
            }
            Collection collection = (Collection) K().get(fVar);
            return collection == null ? AbstractC1199u.l() : collection;
        }

        @Override // gc.w.a
        public Set b() {
            return (Set) m.a(this.f36074l, this, f36062o[8]);
        }

        @Override // gc.w.a
        public Collection c(f fVar, p363zb.b bVar) {
            n.g(fVar, "name");
            n.g(bVar, "location");
            if (!d().contains(fVar)) {
                return AbstractC1199u.l();
            }
            Collection collection = (Collection) L().get(fVar);
            return collection == null ? AbstractC1199u.l() : collection;
        }

        @Override // gc.w.a
        public Set d() {
            return (Set) m.a(this.f36075m, this, f36062o[9]);
        }

        @Override // gc.w.a
        public Set e() {
            List list = this.f36065c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar = this.f36076n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(L.b(wVar.s().g(), ((s) ((p) it.next())).a0()));
            }
            return linkedHashSet;
        }

        @Override // gc.w.a
        public l0 f(f fVar) {
            n.g(fVar, "name");
            return (l0) M().get(fVar);
        }

        @Override // gc.w.a
        public void g(Collection collection, d dVar, Function1 function1, p363zb.b bVar) {
            n.g(collection, "result");
            n.g(dVar, "kindFilter");
            n.g(function1, "nameFilter");
            n.g(bVar, "location");
            if (dVar.a(d.f27366c.i())) {
                for (Object obj : G()) {
                    f name = ((Z) obj).getName();
                    n.f(name, "getName(...)");
                    if (((Boolean) function1.c(name)).booleanValue()) {
                        collection.add(obj);
                    }
                }
            }
            if (dVar.a(d.f27366c.d())) {
                for (Object obj2 : F()) {
                    f name2 = ((g0) obj2).getName();
                    n.f(name2, "getName(...)");
                    if (((Boolean) function1.c(name2)).booleanValue()) {
                        collection.add(obj2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ k[] f36077j = {E.j(new x(c.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), E.j(new x(c.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f36078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f36079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f36080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p112hc.g f36081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p112hc.g f36082e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final h f36083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final i f36084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final i f36085h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ w f36086i;

        public static final class a implements p012ab.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ r f36087q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ ByteArrayInputStream f36088r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ w f36089s;

            public a(r rVar, ByteArrayInputStream byteArrayInputStream, w wVar) {
                this.f36087q = rVar;
                this.f36088r = byteArrayInputStream;
                this.f36089s = wVar;
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p invoke() {
                return (p) this.f36087q.b(this.f36088r, this.f36089s.s().c().k());
            }
        }

        public c(w wVar, List list, List list2, List list3) throws IOException {
            Map mapI;
            n.g(list, "functionList");
            n.g(list2, "propertyList");
            n.g(list3, "typeAliasList");
            this.f36086i = wVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                f fVarB = L.b(wVar.s().g(), ((Lb.j) ((p) obj)).h0());
                Object arrayList = linkedHashMap.get(fVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(fVarB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f36078a = r(linkedHashMap);
            w wVar2 = this.f36086i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : list2) {
                f fVarB2 = L.b(wVar2.s().g(), ((o) ((p) obj2)).g0());
                Object arrayList2 = linkedHashMap2.get(fVarB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(fVarB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f36079b = r(linkedHashMap2);
            if (this.f36086i.s().c().g().c()) {
                w wVar3 = this.f36086i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : list3) {
                    f fVarB3 = L.b(wVar3.s().g(), ((s) ((p) obj3)).a0());
                    Object arrayList3 = linkedHashMap3.get(fVarB3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(fVarB3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapI = r(linkedHashMap3);
            } else {
                mapI = O.i();
            }
            this.f36080c = mapI;
            this.f36081d = this.f36086i.s().h().i(new H(this));
            this.f36082e = this.f36086i.s().h().i(new I(this));
            this.f36083f = this.f36086i.s().h().e(new J(this));
            this.f36084g = this.f36086i.s().h().c(new K(this, this.f36086i));
            this.f36085h = this.f36086i.s().h().c(new L(this, this.f36086i));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        private final Collection m(f fVar) {
            List<Lb.j> listL;
            Map map = this.f36078a;
            r rVar = Lb.j.f8891N;
            n.f(rVar, "PARSER");
            w wVar = this.f36086i;
            byte[] bArr = (byte[]) map.get(fVar);
            if (bArr != null) {
                listL = p294uc.l.R(p294uc.l.n(new a(rVar, new ByteArrayInputStream(bArr), this.f36086i)));
                if (listL == null) {
                    listL = AbstractC1199u.l();
                }
            } else {
                listL = AbstractC1199u.l();
            }
            ArrayList arrayList = new ArrayList(listL.size());
            for (Lb.j jVar : listL) {
                K kF = wVar.s().f();
                n.d(jVar);
                g0 g0VarS = kF.s(jVar);
                if (!wVar.A(g0VarS)) {
                    g0VarS = null;
                }
                if (g0VarS != null) {
                    arrayList.add(g0VarS);
                }
            }
            wVar.n(fVar, arrayList);
            return p266sc.a.c(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        private final Collection n(f fVar) {
            List<o> listL;
            Map map = this.f36079b;
            r rVar = o.f8975N;
            n.f(rVar, "PARSER");
            w wVar = this.f36086i;
            byte[] bArr = (byte[]) map.get(fVar);
            if (bArr != null) {
                listL = p294uc.l.R(p294uc.l.n(new a(rVar, new ByteArrayInputStream(bArr), this.f36086i)));
                if (listL == null) {
                    listL = AbstractC1199u.l();
                }
            } else {
                listL = AbstractC1199u.l();
            }
            ArrayList arrayList = new ArrayList(listL.size());
            for (o oVar : listL) {
                K kF = wVar.s().f();
                n.d(oVar);
                Z zU = kF.u(oVar);
                if (zU != null) {
                    arrayList.add(zU);
                }
            }
            wVar.o(fVar, arrayList);
            return p266sc.a.c(arrayList);
        }

        private final l0 o(f fVar) {
            s sVarR0;
            byte[] bArr = (byte[]) this.f36080c.get(fVar);
            if (bArr == null || (sVarR0 = s.r0(new ByteArrayInputStream(bArr), this.f36086i.s().c().k())) == null) {
                return null;
            }
            return this.f36086i.s().f().z(sVarR0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set p(c cVar, w wVar) {
            return X.j(cVar.f36078a.keySet(), wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection q(c cVar, f fVar) {
            n.g(fVar, "it");
            return cVar.m(fVar);
        }

        private final Map r(Map map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(O.e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((Sb.a) it.next()).b(byteArrayOutputStream);
                    arrayList.add(D.f10906a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection s(c cVar, f fVar) {
            n.g(fVar, "it");
            return cVar.n(fVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l0 t(c cVar, f fVar) {
            n.g(fVar, "it");
            return cVar.o(fVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set u(c cVar, w wVar) {
            return X.j(cVar.f36079b.keySet(), wVar.x());
        }

        @Override // gc.w.a
        public Collection a(f fVar, p363zb.b bVar) {
            n.g(fVar, "name");
            n.g(bVar, "location");
            return !b().contains(fVar) ? AbstractC1199u.l() : (Collection) this.f36081d.c(fVar);
        }

        @Override // gc.w.a
        public Set b() {
            return (Set) m.a(this.f36084g, this, f36077j[0]);
        }

        @Override // gc.w.a
        public Collection c(f fVar, p363zb.b bVar) {
            n.g(fVar, "name");
            n.g(bVar, "location");
            return !d().contains(fVar) ? AbstractC1199u.l() : (Collection) this.f36082e.c(fVar);
        }

        @Override // gc.w.a
        public Set d() {
            return (Set) m.a(this.f36085h, this, f36077j[1]);
        }

        @Override // gc.w.a
        public Set e() {
            return this.f36080c.keySet();
        }

        @Override // gc.w.a
        public l0 f(f fVar) {
            n.g(fVar, "name");
            return (l0) this.f36083f.c(fVar);
        }

        @Override // gc.w.a
        public void g(Collection collection, d dVar, Function1 function1, p363zb.b bVar) {
            n.g(collection, "result");
            n.g(dVar, "kindFilter");
            n.g(function1, "nameFilter");
            n.g(bVar, "location");
            if (dVar.a(d.f27366c.i())) {
                Set<f> setD = d();
                ArrayList arrayList = new ArrayList();
                for (f fVar : setD) {
                    if (((Boolean) function1.c(fVar)).booleanValue()) {
                        arrayList.addAll(c(fVar, bVar));
                    }
                }
                Ub.l lVar = Ub.l.f17501q;
                n.f(lVar, "INSTANCE");
                AbstractC1199u.A(arrayList, lVar);
                collection.addAll(arrayList);
            }
            if (dVar.a(d.f27366c.d())) {
                Set<f> setB = b();
                ArrayList arrayList2 = new ArrayList();
                for (f fVar2 : setB) {
                    if (((Boolean) function1.c(fVar2)).booleanValue()) {
                        arrayList2.addAll(a(fVar2, bVar));
                    }
                }
                Ub.l lVar2 = Ub.l.f17501q;
                n.f(lVar2, "INSTANCE");
                AbstractC1199u.A(arrayList2, lVar2);
                collection.addAll(arrayList2);
            }
        }
    }

    protected w(C2374p c2374p, List list, List list2, List list3, p012ab.a aVar) {
        n.g(c2374p, "c");
        n.g(list, "functionList");
        n.g(list2, "propertyList");
        n.g(list3, "typeAliasList");
        n.g(aVar, "classNames");
        this.f36058b = c2374p;
        this.f36059c = q(list, list2, list3);
        this.f36060d = c2374p.h().c(new u(aVar));
        this.f36061e = c2374p.h().h(new v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(p012ab.a aVar) {
        return AbstractC1199u.Y0((Iterable) aVar.invoke());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set l(w wVar) {
        Set setV = wVar.v();
        if (setV == null) {
            return null;
        }
        return X.j(X.j(wVar.t(), wVar.f36059c.e()), setV);
    }

    private final a q(List list, List list2, List list3) {
        return this.f36058b.c().g().a() ? new b(this, list, list2, list3) : new c(this, list, list2, list3);
    }

    private final InterfaceC2931e r(f fVar) {
        return this.f36058b.c().b(p(fVar));
    }

    private final Set u() {
        return (Set) m.b(this.f36061e, this, f36057f[1]);
    }

    private final l0 y(f fVar) {
        return this.f36059c.f(fVar);
    }

    protected boolean A(g0 g0Var) {
        n.g(g0Var, "function");
        return true;
    }

    @Override // p027bc.l, p027bc.k
    public Collection a(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return this.f36059c.a(fVar, bVar);
    }

    @Override // p027bc.l, p027bc.k
    public Set b() {
        return this.f36059c.b();
    }

    @Override // p027bc.l, p027bc.k
    public Collection c(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        return this.f36059c.c(fVar, bVar);
    }

    @Override // p027bc.l, p027bc.k
    public Set d() {
        return this.f36059c.d();
    }

    @Override // p027bc.l, p027bc.n
    public InterfaceC2934h f(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        if (z(fVar)) {
            return r(fVar);
        }
        if (this.f36059c.e().contains(fVar)) {
            return y(fVar);
        }
        return null;
    }

    @Override // p027bc.l, p027bc.k
    public Set g() {
        return u();
    }

    protected abstract void j(Collection collection, Function1 function1);

    protected final Collection m(d dVar, Function1 function1, p363zb.b bVar) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        n.g(bVar, "location");
        ArrayList arrayList = new ArrayList(0);
        d.a aVar = d.f27366c;
        if (dVar.a(aVar.g())) {
            j(arrayList, function1);
        }
        this.f36059c.g(arrayList, dVar, function1, bVar);
        if (dVar.a(aVar.c())) {
            for (f fVar : t()) {
                if (((Boolean) function1.c(fVar)).booleanValue()) {
                    p266sc.a.a(arrayList, r(fVar));
                }
            }
        }
        if (dVar.a(d.f27366c.h())) {
            for (f fVar2 : this.f36059c.e()) {
                if (((Boolean) function1.c(fVar2)).booleanValue()) {
                    p266sc.a.a(arrayList, this.f36059c.f(fVar2));
                }
            }
        }
        return p266sc.a.c(arrayList);
    }

    protected void n(f fVar, List list) {
        n.g(fVar, "name");
        n.g(list, "functions");
    }

    protected void o(f fVar, List list) {
        n.g(fVar, "name");
        n.g(list, "descriptors");
    }

    protected abstract Qb.b p(f fVar);

    protected final C2374p s() {
        return this.f36058b;
    }

    public final Set t() {
        return (Set) m.a(this.f36060d, this, f36057f[0]);
    }

    protected abstract Set v();

    protected abstract Set w();

    protected abstract Set x();

    protected boolean z(f fVar) {
        n.g(fVar, "name");
        return t().contains(fVar);
    }
}
