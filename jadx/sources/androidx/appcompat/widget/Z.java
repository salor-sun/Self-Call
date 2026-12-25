package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21091a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21092b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21093c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21094d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21095e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21096f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21097g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21098h = false;

    Z() {
    }

    public int a() {
        return this.f21097g ? this.f21091a : this.f21092b;
    }

    public int b() {
        return this.f21091a;
    }

    public int c() {
        return this.f21092b;
    }

    public int d() {
        return this.f21097g ? this.f21092b : this.f21091a;
    }

    public void e(int i10, int i11) {
        this.f21098h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f21095e = i10;
            this.f21091a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f21096f = i11;
            this.f21092b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f21097g) {
            return;
        }
        this.f21097g = z10;
        if (!this.f21098h) {
            this.f21091a = this.f21095e;
            this.f21092b = this.f21096f;
            return;
        }
        if (z10) {
            int i10 = this.f21094d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f21095e;
            }
            this.f21091a = i10;
            int i11 = this.f21093c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f21096f;
            }
            this.f21092b = i11;
            return;
        }
        int i12 = this.f21093c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f21095e;
        }
        this.f21091a = i12;
        int i13 = this.f21094d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f21096f;
        }
        this.f21092b = i13;
    }

    public void g(int i10, int i11) {
        this.f21093c = i10;
        this.f21094d = i11;
        this.f21098h = true;
        if (this.f21097g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f21091a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f21092b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f21091a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f21092b = i11;
        }
    }
}
