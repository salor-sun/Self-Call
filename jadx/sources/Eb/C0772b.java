package Eb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Eb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0772b implements InterfaceC0773c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Hb.g f4714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f4715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f4716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f4717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f4718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f4719f;

    public C0772b(Hb.g gVar, Function1 function1) {
        p026bb.n.g(gVar, "jClass");
        p026bb.n.g(function1, "memberFilter");
        this.f4714a = gVar;
        this.f4715b = function1;
        C0771a c0771a = new C0771a(this);
        this.f4716c = c0771a;
        p294uc.i iVarY = p294uc.l.y(AbstractC1199u.Z(gVar.E()), c0771a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : iVarY) {
            Qb.f name = ((Hb.r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f4717d = linkedHashMap;
        p294uc.i iVarY2 = p294uc.l.y(AbstractC1199u.Z(this.f4714a.z()), this.f4715b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : iVarY2) {
            linkedHashMap2.put(((Hb.n) obj2).getName(), obj2);
        }
        this.f4718e = linkedHashMap2;
        Collection collectionQ = this.f4714a.q();
        Function1 function2 = this.f4715b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionQ) {
            if (((Boolean) function2.c(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((Hb.w) obj4).getName(), obj4);
        }
        this.f4719f = linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(C0772b c0772b, Hb.r rVar) {
        p026bb.n.g(rVar, "m");
        return ((Boolean) c0772b.f4715b.c(rVar)).booleanValue() && !Hb.p.c(rVar);
    }

    @Override // Eb.InterfaceC0773c
    public Set a() {
        p294uc.i iVarY = p294uc.l.y(AbstractC1199u.Z(this.f4714a.E()), this.f4716c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = iVarY.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((Hb.r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // Eb.InterfaceC0773c
    public Hb.n b(Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        return (Hb.n) this.f4718e.get(fVar);
    }

    @Override // Eb.InterfaceC0773c
    public Collection c(Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        List list = (List) this.f4717d.get(fVar);
        return list != null ? list : AbstractC1199u.l();
    }

    @Override // Eb.InterfaceC0773c
    public Set d() {
        return this.f4719f.keySet();
    }

    @Override // Eb.InterfaceC0773c
    public Set e() {
        p294uc.i iVarY = p294uc.l.y(AbstractC1199u.Z(this.f4714a.z()), this.f4715b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = iVarY.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((Hb.n) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // Eb.InterfaceC0773c
    public Hb.w f(Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        return (Hb.w) this.f4719f.get(fVar);
    }
}
