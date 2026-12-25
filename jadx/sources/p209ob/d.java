package p209ob;

import Na.AbstractC1199u;
import Qb.b;
import Qb.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f40787a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f40788b;

    static {
        Set set = l.f40816v;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(o.c((l) it.next()));
        }
        List listG0 = AbstractC1199u.G0(AbstractC1199u.G0(AbstractC1199u.G0(arrayList, o.a.f40937h.m()), o.a.f40941j.m()), o.a.f40959s.m());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.a aVar = b.f13822d;
        Iterator it2 = listG0.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(aVar.c((c) it2.next()));
        }
        f40788b = linkedHashSet;
    }

    private d() {
    }

    public final Set a() {
        return f40788b;
    }

    public final Set b() {
        return f40788b;
    }
}
