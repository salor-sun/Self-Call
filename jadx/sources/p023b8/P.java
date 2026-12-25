package p023b8;

/* JADX INFO: loaded from: classes2.dex */
final class P extends AbstractC1939w {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Object[] f27164x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final P f27165y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final transient Object[] f27166s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final transient int f27167t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final transient Object[] f27168u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient int f27169v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f27170w;

    static {
        Object[] objArr = new Object[0];
        f27164x = objArr;
        f27165y = new P(objArr, 0, objArr, 0, 0);
    }

    P(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f27166s = objArr;
        this.f27167t = i10;
        this.f27168u = objArr2;
        this.f27169v = i11;
        this.f27170w = i12;
    }

    @Override // p023b8.AbstractC1939w
    AbstractC1937u B() {
        return AbstractC1937u.r(this.f27166s, this.f27170w);
    }

    @Override // p023b8.AbstractC1939w
    boolean C() {
        return true;
    }

    @Override // p023b8.AbstractC1935s
    int b(Object[] objArr, int i10) {
        System.arraycopy(this.f27166s, 0, objArr, i10, this.f27170w);
        return i10 + this.f27170w;
    }

    @Override // p023b8.AbstractC1935s, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f27168u;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iC = AbstractC1934q.c(obj);
        while (true) {
            int i10 = iC & this.f27169v;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i10 + 1;
        }
    }

    @Override // p023b8.AbstractC1935s
    Object[] f() {
        return this.f27166s;
    }

    @Override // p023b8.AbstractC1939w, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f27167t;
    }

    @Override // p023b8.AbstractC1935s
    int j() {
        return this.f27170w;
    }

    @Override // p023b8.AbstractC1935s
    int n() {
        return 0;
    }

    @Override // p023b8.AbstractC1935s
    boolean o() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: p */
    public Y iterator() {
        return a().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f27170w;
    }
}
