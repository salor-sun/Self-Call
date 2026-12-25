package N1;

/* JADX INFO: renamed from: N1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1165k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1165k f11334d = new b().d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11337c;

    /* JADX INFO: renamed from: N1.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f11340c;

        public C1165k d() {
            if (this.f11338a || !(this.f11339b || this.f11340c)) {
                return new C1165k(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        public b e(boolean z10) {
            this.f11338a = z10;
            return this;
        }

        public b f(boolean z10) {
            this.f11339b = z10;
            return this;
        }

        public b g(boolean z10) {
            this.f11340c = z10;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1165k.class == obj.getClass()) {
            C1165k c1165k = (C1165k) obj;
            if (this.f11335a == c1165k.f11335a && this.f11336b == c1165k.f11336b && this.f11337c == c1165k.f11337c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f11335a ? 1 : 0) << 2) + ((this.f11336b ? 1 : 0) << 1) + (this.f11337c ? 1 : 0);
    }

    private C1165k(b bVar) {
        this.f11335a = bVar.f11338a;
        this.f11336b = bVar.f11339b;
        this.f11337c = bVar.f11340c;
    }
}
