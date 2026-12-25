package Ab;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class M implements K {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p112hc.f f561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p112hc.h f562d;

    public M(Map map) {
        p026bb.n.g(map, "states");
        this.f560b = map;
        p112hc.f fVar = new p112hc.f("Java nullability annotation states");
        this.f561c = fVar;
        p112hc.h hVarE = fVar.e(new L(this));
        p026bb.n.f(hVarE, "createMemoizedFunctionWithNullableValues(...)");
        this.f562d = hVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(M m10, Qb.c cVar) {
        p026bb.n.d(cVar);
        return Qb.e.a(cVar, m10.f560b);
    }

    @Override // Ab.K
    public Object a(Qb.c cVar) {
        p026bb.n.g(cVar, "fqName");
        return this.f562d.c(cVar);
    }
}
