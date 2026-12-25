package p105h5;

import p132j4.l;
import p188n4.a;

/* JADX INFO: loaded from: classes.dex */
public class u implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f37157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f37158b;

    public u(x xVar, z zVar) {
        this.f37157a = xVar;
        this.f37158b = zVar;
    }

    @Override // p105h5.x
    public void b(Object obj) {
        this.f37157a.b(obj);
    }

    @Override // p105h5.x
    public int c(l lVar) {
        return this.f37157a.c(lVar);
    }

    @Override // p105h5.x
    public a f(Object obj, a aVar) {
        this.f37158b.c(obj);
        return this.f37157a.f(obj, aVar);
    }

    @Override // p105h5.x
    public boolean g(l lVar) {
        return this.f37157a.g(lVar);
    }

    @Override // p105h5.x
    public a get(Object obj) {
        a aVar = this.f37157a.get(obj);
        if (aVar == null) {
            this.f37158b.b(obj);
            return aVar;
        }
        this.f37158b.a(obj);
        return aVar;
    }
}
