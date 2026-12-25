package G;

import kotlin.Lazy;

/* JADX INFO: renamed from: G.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0848p0 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lazy f5975a;

    public C0848p0(p012ab.a aVar) {
        this.f5975a = Ma.j.b(aVar);
    }

    private final Object b() {
        return this.f5975a.getValue();
    }

    @Override // G.h2
    public Object a(R0 r10) {
        return b();
    }
}
