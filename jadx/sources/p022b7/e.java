package p022b7;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f27111c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27113b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f27114a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f27115b = 0;

        a() {
        }

        public e a() {
            return new e(this.f27114a, this.f27115b);
        }

        public a b(long j10) {
            this.f27114a = j10;
            return this;
        }

        public a c(long j10) {
            this.f27115b = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f27112a = j10;
        this.f27113b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f27112a;
    }

    public long b() {
        return this.f27113b;
    }
}
