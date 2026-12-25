package G;

/* JADX INFO: renamed from: G.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0830j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0804a1 f5851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f5853c;

    public C0830j0(C0804a1 c0804a1, int i10, Object obj) {
        this.f5851a = c0804a1;
        this.f5852b = i10;
        this.f5853c = obj;
    }

    public final Object a() {
        return this.f5853c;
    }

    public final int b() {
        return this.f5852b;
    }

    public final C0804a1 c() {
        return this.f5851a;
    }

    public final boolean d() {
        return this.f5851a.x(this.f5853c);
    }

    public final void e(Object obj) {
        this.f5853c = obj;
    }

    public final void f(int i10) {
        this.f5852b = i10;
    }
}
