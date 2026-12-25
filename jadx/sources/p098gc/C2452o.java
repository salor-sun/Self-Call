package p098gc;

import Qb.f;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: gc.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2452o implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2450m.c f36046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C2450m f36047r;

    public C2452o(C2450m.c cVar, C2450m c2450m) {
        this.f36046q = cVar;
        this.f36047r = c2450m;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return C2450m.c.f(this.f36046q, this.f36047r, (f) obj);
    }
}
