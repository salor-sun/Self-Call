package F3;

/* JADX INFO: loaded from: classes.dex */
class p implements v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f5344q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f5345r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final v f5346s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a f5347t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final D3.f f5348u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5349v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5350w;

    interface a {
        void c(D3.f fVar, p pVar);
    }

    p(v vVar, boolean z10, boolean z11, D3.f fVar, a aVar) {
        this.f5346s = (v) Z3.k.d(vVar);
        this.f5344q = z10;
        this.f5345r = z11;
        this.f5348u = fVar;
        this.f5347t = (a) Z3.k.d(aVar);
    }

    @Override // F3.v
    public int a() {
        return this.f5346s.a();
    }

    @Override // F3.v
    public Class b() {
        return this.f5346s.b();
    }

    synchronized void c() {
        if (this.f5350w) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f5349v++;
    }

    v d() {
        return this.f5346s;
    }

    boolean e() {
        return this.f5344q;
    }

    void f() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f5349v;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f5349v = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f5347t.c(this.f5348u, this);
        }
    }

    @Override // F3.v
    public Object get() {
        return this.f5346s.get();
    }

    @Override // F3.v
    public synchronized void recycle() {
        if (this.f5349v > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f5350w) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f5350w = true;
        if (this.f5345r) {
            this.f5346s.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f5344q + ", listener=" + this.f5347t + ", key=" + this.f5348u + ", acquired=" + this.f5349v + ", isRecycled=" + this.f5350w + ", resource=" + this.f5346s + '}';
    }
}
