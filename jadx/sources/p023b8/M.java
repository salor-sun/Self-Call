package p023b8;

/* JADX INFO: loaded from: classes2.dex */
final class M extends r {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final M f27141z = new M();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final transient Object f27142u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f27143v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f27144w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final transient int f27145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final transient M f27146y;

    private M() {
        this.f27142u = null;
        this.f27143v = new Object[0];
        this.f27144w = 0;
        this.f27145x = 0;
        this.f27146y = this;
    }

    @Override // p023b8.AbstractC1938v
    AbstractC1939w d() {
        return new O.a(this, this.f27143v, this.f27144w, this.f27145x);
    }

    @Override // p023b8.AbstractC1938v
    AbstractC1939w e() {
        return new O.b(this, new O.c(this.f27143v, this.f27144w, this.f27145x));
    }

    @Override // p023b8.AbstractC1938v, java.util.Map
    public Object get(Object obj) {
        Object objQ = O.q(this.f27142u, this.f27143v, this.f27145x, this.f27144w, obj);
        if (objQ == null) {
            return null;
        }
        return objQ;
    }

    @Override // p023b8.AbstractC1938v
    boolean i() {
        return false;
    }

    @Override // p023b8.r
    public r p() {
        return this.f27146y;
    }

    @Override // java.util.Map
    public int size() {
        return this.f27145x;
    }

    M(Object[] objArr, int i10) {
        this.f27143v = objArr;
        this.f27145x = i10;
        this.f27144w = 0;
        int iS = i10 >= 2 ? AbstractC1939w.s(i10) : 0;
        this.f27142u = O.p(objArr, i10, iS, 0);
        this.f27146y = new M(O.p(objArr, i10, iS, 1), objArr, i10, this);
    }

    private M(Object obj, Object[] objArr, int i10, M m10) {
        this.f27142u = obj;
        this.f27143v = objArr;
        this.f27144w = 1;
        this.f27145x = i10;
        this.f27146y = m10;
    }
}
