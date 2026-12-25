package F3;

/* JADX INFO: loaded from: classes.dex */
final class u implements v, a4.a.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final p073f1.e f5366u = p005a4.a.d(20, new a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p005a4.c f5367q = p005a4.c.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private v f5368r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f5369s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5370t;

    class a implements a4.a.d {
        a() {
        }

        @Override // a4.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u create() {
            return new u();
        }
    }

    u() {
    }

    private void c(v vVar) {
        this.f5370t = false;
        this.f5369s = true;
        this.f5368r = vVar;
    }

    static u d(v vVar) {
        u uVar = (u) Z3.k.d((u) f5366u.b());
        uVar.c(vVar);
        return uVar;
    }

    private void e() {
        this.f5368r = null;
        f5366u.a(this);
    }

    @Override // F3.v
    public int a() {
        return this.f5368r.a();
    }

    @Override // F3.v
    public Class b() {
        return this.f5368r.b();
    }

    @Override // a4.a.f
    public p005a4.c f() {
        return this.f5367q;
    }

    synchronized void g() {
        this.f5367q.c();
        if (!this.f5369s) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f5369s = false;
        if (this.f5370t) {
            recycle();
        }
    }

    @Override // F3.v
    public Object get() {
        return this.f5368r.get();
    }

    @Override // F3.v
    public synchronized void recycle() {
        this.f5367q.c();
        this.f5370t = true;
        if (!this.f5369s) {
            this.f5368r.recycle();
            e();
        }
    }
}
