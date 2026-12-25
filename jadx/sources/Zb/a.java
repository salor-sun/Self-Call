package Zb;

import Db.k;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p251rb.InterfaceC2931e;
import p293ub.K;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f19670b;

    public a(List list) {
        n.g(list, "inner");
        this.f19670b = list;
    }

    @Override // Zb.f
    public void a(InterfaceC2931e interfaceC2931e, List list, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(list, "result");
        n.g(kVar, "c");
        Iterator it = this.f19670b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(interfaceC2931e, list, kVar);
        }
    }

    @Override // Zb.f
    public void b(InterfaceC2931e interfaceC2931e, Qb.f fVar, Collection collection, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(fVar, "name");
        n.g(collection, "result");
        n.g(kVar, "c");
        Iterator it = this.f19670b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).b(interfaceC2931e, fVar, collection, kVar);
        }
    }

    @Override // Zb.f
    public List c(InterfaceC2931e interfaceC2931e, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(kVar, "c");
        List list = this.f19670b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(arrayList, ((f) it.next()).c(interfaceC2931e, kVar));
        }
        return arrayList;
    }

    @Override // Zb.f
    public List d(InterfaceC2931e interfaceC2931e, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(kVar, "c");
        List list = this.f19670b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(arrayList, ((f) it.next()).d(interfaceC2931e, kVar));
        }
        return arrayList;
    }

    @Override // Zb.f
    public void e(InterfaceC2931e interfaceC2931e, Qb.f fVar, Collection collection, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(fVar, "name");
        n.g(collection, "result");
        n.g(kVar, "c");
        Iterator it = this.f19670b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).e(interfaceC2931e, fVar, collection, kVar);
        }
    }

    @Override // Zb.f
    public List f(InterfaceC2931e interfaceC2931e, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(kVar, "c");
        List list = this.f19670b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(arrayList, ((f) it.next()).f(interfaceC2931e, kVar));
        }
        return arrayList;
    }

    @Override // Zb.f
    public void g(InterfaceC2931e interfaceC2931e, Qb.f fVar, List list, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(fVar, "name");
        n.g(list, "result");
        n.g(kVar, "c");
        Iterator it = this.f19670b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).g(interfaceC2931e, fVar, list, kVar);
        }
    }

    @Override // Zb.f
    public K h(InterfaceC2931e interfaceC2931e, K k10, k kVar) {
        n.g(interfaceC2931e, "thisDescriptor");
        n.g(k10, "propertyDescriptor");
        n.g(kVar, "c");
        Iterator it = this.f19670b.iterator();
        while (it.hasNext()) {
            k10 = ((f) it.next()).h(interfaceC2931e, k10, kVar);
        }
        return k10;
    }
}
