package M;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9257b;

    public a(Object obj, Object obj2) {
        this.f9256a = obj;
        this.f9257b = obj2;
    }

    public final boolean a() {
        return this.f9257b != N.c.f11065a;
    }

    public final boolean b() {
        return this.f9256a != N.c.f11065a;
    }

    public final Object c() {
        return this.f9257b;
    }

    public final Object d() {
        return this.f9256a;
    }

    public final a e(Object obj) {
        return new a(this.f9256a, obj);
    }

    public final a f(Object obj) {
        return new a(obj, this.f9257b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        N.c cVar = N.c.f11065a;
        this(cVar, cVar);
    }

    public a(Object obj) {
        this(obj, N.c.f11065a);
    }
}
