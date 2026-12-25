package p022b7;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f27116c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27118b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f27119a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f27120b = 0;

        a() {
        }

        public f a() {
            return new f(this.f27119a, this.f27120b);
        }

        public a b(long j10) {
            this.f27120b = j10;
            return this;
        }

        public a c(long j10) {
            this.f27119a = j10;
            return this;
        }
    }

    f(long j10, long j11) {
        this.f27117a = j10;
        this.f27118b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f27118b;
    }

    public long b() {
        return this.f27117a;
    }
}
