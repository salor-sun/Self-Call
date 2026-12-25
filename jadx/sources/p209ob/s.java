package p209ob;

import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Qb.b;
import Qb.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import p026bb.n;
import p126ic.J0;
import p126ic.S;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.N;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f40993a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f40994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f40995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap f40996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f40997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f40998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f40999g;

    static {
        r[] rVarArrValues = r.values();
        ArrayList arrayList = new ArrayList(rVarArrValues.length);
        for (r rVar : rVarArrValues) {
            arrayList.add(rVar.h());
        }
        f40994b = AbstractC1199u.Y0(arrayList);
        q[] qVarArrValues = q.values();
        ArrayList arrayList2 = new ArrayList(qVarArrValues.length);
        for (q qVar : qVarArrValues) {
            arrayList2.add(qVar.f());
        }
        f40995c = AbstractC1199u.Y0(arrayList2);
        f40996d = new HashMap();
        f40997e = new HashMap();
        f40998f = O.k(v.a(q.f40976s, f.l("ubyteArrayOf")), v.a(q.f40977t, f.l("ushortArrayOf")), v.a(q.f40978u, f.l("uintArrayOf")), v.a(q.f40979v, f.l("ulongArrayOf")));
        r[] rVarArrValues2 = r.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (r rVar2 : rVarArrValues2) {
            linkedHashSet.add(rVar2.f().h());
        }
        f40999g = linkedHashSet;
        for (r rVar3 : r.values()) {
            f40996d.put(rVar3.f(), rVar3.g());
            f40997e.put(rVar3.g(), rVar3.f());
        }
    }

    private s() {
    }

    public static final boolean d(S s10) {
        InterfaceC2934h interfaceC2934hR;
        n.g(s10, "type");
        if (J0.w(s10) || (interfaceC2934hR = s10.U0().r()) == null) {
            return false;
        }
        return f40993a.c(interfaceC2934hR);
    }

    public final b a(b bVar) {
        n.g(bVar, "arrayClassId");
        return (b) f40996d.get(bVar);
    }

    public final boolean b(f fVar) {
        n.g(fVar, "name");
        return f40999g.contains(fVar);
    }

    public final boolean c(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "descriptor");
        InterfaceC2939m interfaceC2939mB = interfaceC2939m.b();
        return (interfaceC2939mB instanceof N) && n.c(((N) interfaceC2939mB).f(), o.f40839A) && f40994b.contains(interfaceC2939m.getName());
    }
}
