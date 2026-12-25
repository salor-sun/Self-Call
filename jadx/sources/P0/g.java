package P0;

/* JADX INFO: loaded from: classes.dex */
class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f12590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12591b;

    g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f12590a = new Object[i10];
    }

    @Override // P0.f
    public boolean a(Object obj) {
        int i10 = this.f12591b;
        Object[] objArr = this.f12590a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f12591b = i10 + 1;
        return true;
    }

    @Override // P0.f
    public Object b() {
        int i10 = this.f12591b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f12590a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f12591b = i10 - 1;
        return obj;
    }

    @Override // P0.f
    public void c(Object[] objArr, int i10) {
        if (i10 > objArr.length) {
            i10 = objArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            int i12 = this.f12591b;
            Object[] objArr2 = this.f12590a;
            if (i12 < objArr2.length) {
                objArr2[i12] = obj;
                this.f12591b = i12 + 1;
            }
        }
    }
}
