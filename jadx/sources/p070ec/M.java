package p070ec;

import Lb.c;
import Lb.n;
import Na.AbstractC1199u;
import Na.O;
import Nb.a;
import Nb.d;
import Qb.b;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p111hb.g;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public final class M implements InterfaceC2368j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f34669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f34670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f34671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f34672d;

    public M(n nVar, d dVar, a aVar, Function1 function1) {
        p026bb.n.g(nVar, "proto");
        p026bb.n.g(dVar, "nameResolver");
        p026bb.n.g(aVar, "metadataVersion");
        p026bb.n.g(function1, "classSource");
        this.f34669a = dVar;
        this.f34670b = aVar;
        this.f34671c = function1;
        List listJ = nVar.J();
        p026bb.n.f(listJ, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(AbstractC1199u.w(listJ, 10)), 16));
        for (Object obj : listJ) {
            linkedHashMap.put(L.a(this.f34669a, ((c) obj).I0()), obj);
        }
        this.f34672d = linkedHashMap;
    }

    @Override // p070ec.InterfaceC2368j
    public C2367i a(b bVar) {
        p026bb.n.g(bVar, "classId");
        c cVar = (c) this.f34672d.get(bVar);
        if (cVar == null) {
            return null;
        }
        return new C2367i(this.f34669a, cVar, this.f34670b, (h0) this.f34671c.c(bVar));
    }

    public final Collection b() {
        return this.f34672d.keySet();
    }
}
