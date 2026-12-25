package p022b7;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f27092c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f27094b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f27095a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f27096b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f27095a, this.f27096b);
        }

        public a b(long j10) {
            this.f27095a = j10;
            return this;
        }

        public a c(b bVar) {
            this.f27096b = bVar;
            return this;
        }
    }

    public enum b implements p136j8.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f27105q;

        b(int i10) {
            this.f27105q = i10;
        }

        @Override // p136j8.c
        public int b() {
            return this.f27105q;
        }
    }

    c(long j10, b bVar) {
        this.f27093a = j10;
        this.f27094b = bVar;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f27093a;
    }

    public b b() {
        return this.f27094b;
    }
}
