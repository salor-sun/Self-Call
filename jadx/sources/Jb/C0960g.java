package Jb;

import java.util.Map;

/* JADX INFO: renamed from: Jb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0960g extends AbstractC0958e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f7965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f7966c;

    public C0960g(Map map, Map map2, Map map3) {
        p026bb.n.g(map, "memberAnnotations");
        p026bb.n.g(map2, "propertyConstants");
        p026bb.n.g(map3, "annotationParametersDefaultValues");
        this.f7964a = map;
        this.f7965b = map2;
        this.f7966c = map3;
    }

    @Override // Jb.AbstractC0958e.a
    public Map a() {
        return this.f7964a;
    }

    public final Map b() {
        return this.f7966c;
    }

    public final Map c() {
        return this.f7965b;
    }
}
