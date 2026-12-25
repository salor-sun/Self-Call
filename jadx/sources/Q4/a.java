package Q4;

import K4.d;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p020b5.a f13677a;

    public a(p020b5.a aVar) {
        n.g(aVar, "animatedDrawableBackend");
        this.f13677a = aVar;
    }

    @Override // K4.d
    public int a() {
        return this.f13677a.a();
    }

    @Override // K4.d
    public int b() {
        return this.f13677a.b();
    }

    @Override // K4.d
    public int g() {
        return this.f13677a.getHeight();
    }

    @Override // K4.d
    public int k() {
        return this.f13677a.d();
    }

    @Override // K4.d
    public int l(int i10) {
        return this.f13677a.g(i10);
    }

    @Override // K4.d
    public int n() {
        return this.f13677a.getWidth();
    }
}
