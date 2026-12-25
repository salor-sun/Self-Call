package p027bc;

import Na.AbstractC1199u;
import Ub.m;
import Ub.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p026bb.E;
import p026bb.n;
import p026bb.x;
import p112hc.i;
import p125ib.k;
import p126ic.S;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2951z;
import p251rb.Z;
import p251rb.g0;
import p266sc.j;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ k[] f27395d = {E.j(new x(f.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2931e f27396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f27397c;

    public static final class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f27398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f27399b;

        a(ArrayList arrayList, f fVar) {
            this.f27398a = arrayList;
            this.f27399b = fVar;
        }

        @Override // Ub.n
        public void a(InterfaceC2928b interfaceC2928b) {
            n.g(interfaceC2928b, "fakeOverride");
            o.K(interfaceC2928b, null);
            this.f27398a.add(interfaceC2928b);
        }

        @Override // Ub.m
        protected void e(InterfaceC2928b interfaceC2928b, InterfaceC2928b interfaceC2928b2) {
            n.g(interfaceC2928b, "fromSuper");
            n.g(interfaceC2928b2, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f27399b.m() + ": " + interfaceC2928b + " vs " + interfaceC2928b2).toString());
        }
    }

    public f(p112hc.n nVar, InterfaceC2931e interfaceC2931e) {
        n.g(nVar, "storageManager");
        n.g(interfaceC2931e, "containingClass");
        this.f27396b = interfaceC2931e;
        this.f27397c = nVar.c(new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(f fVar) {
        List listJ = fVar.j();
        return AbstractC1199u.F0(listJ, fVar.k(listJ));
    }

    private final List k(List list) {
        Collection collectionL;
        ArrayList arrayList = new ArrayList(3);
        Collection collectionM = this.f27396b.n().m();
        n.f(collectionM, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionM.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(arrayList2, n.a.a(((S) it.next()).q(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof InterfaceC2928b) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            Qb.f name = ((InterfaceC2928b) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            n.f(key, "component1(...)");
            Qb.f fVar = (Qb.f) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((InterfaceC2928b) obj3) instanceof InterfaceC2951z);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                o oVar = o.f17503f;
                if (zBooleanValue) {
                    collectionL = new ArrayList();
                    for (Object obj4 : list) {
                        if (n.c(((InterfaceC2951z) obj4).getName(), fVar)) {
                            collectionL.add(obj4);
                        }
                    }
                } else {
                    collectionL = AbstractC1199u.l();
                }
                oVar.v(fVar, list3, collectionL, this.f27396b, new a(arrayList, this));
            }
        }
        return p266sc.a.c(arrayList);
    }

    private final List l() {
        return (List) p112hc.m.a(this.f27397c, this, f27395d[0]);
    }

    @Override // p027bc.l, p027bc.k
    public Collection a(Qb.f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        List listL = l();
        if (listL.isEmpty()) {
            return AbstractC1199u.l();
        }
        j jVar = new j();
        for (Object obj : listL) {
            if ((obj instanceof g0) && n.c(((g0) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // p027bc.l, p027bc.k
    public Collection c(Qb.f fVar, b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        List listL = l();
        if (listL.isEmpty()) {
            return AbstractC1199u.l();
        }
        j jVar = new j();
        for (Object obj : listL) {
            if ((obj instanceof Z) && n.c(((Z) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // p027bc.l, p027bc.n
    public Collection e(d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        return !dVar.a(d.f27379p.m()) ? AbstractC1199u.l() : l();
    }

    protected abstract List j();

    protected final InterfaceC2931e m() {
        return this.f27396b;
    }
}
