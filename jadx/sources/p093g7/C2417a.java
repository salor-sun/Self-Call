package p093g7;

/* JADX INFO: renamed from: g7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2417a extends AbstractC2421e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f35899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f35900f;

    /* JADX INFO: renamed from: g7.a$b */
    static final class b extends AbstractC2421e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f35901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f35902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f35903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f35904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f35905e;

        b() {
        }

        @Override // p093g7.AbstractC2421e.a
        AbstractC2421e a() {
            String str = "";
            if (this.f35901a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f35902b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f35903c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f35904d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f35905e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C2417a(this.f35901a.longValue(), this.f35902b.intValue(), this.f35903c.intValue(), this.f35904d.longValue(), this.f35905e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p093g7.AbstractC2421e.a
        AbstractC2421e.a b(int i10) {
            this.f35903c = Integer.valueOf(i10);
            return this;
        }

        @Override // p093g7.AbstractC2421e.a
        AbstractC2421e.a c(long j10) {
            this.f35904d = Long.valueOf(j10);
            return this;
        }

        @Override // p093g7.AbstractC2421e.a
        AbstractC2421e.a d(int i10) {
            this.f35902b = Integer.valueOf(i10);
            return this;
        }

        @Override // p093g7.AbstractC2421e.a
        AbstractC2421e.a e(int i10) {
            this.f35905e = Integer.valueOf(i10);
            return this;
        }

        @Override // p093g7.AbstractC2421e.a
        AbstractC2421e.a f(long j10) {
            this.f35901a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p093g7.AbstractC2421e
    int b() {
        return this.f35898d;
    }

    @Override // p093g7.AbstractC2421e
    long c() {
        return this.f35899e;
    }

    @Override // p093g7.AbstractC2421e
    int d() {
        return this.f35897c;
    }

    @Override // p093g7.AbstractC2421e
    int e() {
        return this.f35900f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2421e) {
            AbstractC2421e abstractC2421e = (AbstractC2421e) obj;
            if (this.f35896b == abstractC2421e.f() && this.f35897c == abstractC2421e.d() && this.f35898d == abstractC2421e.b() && this.f35899e == abstractC2421e.c() && this.f35900f == abstractC2421e.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p093g7.AbstractC2421e
    long f() {
        return this.f35896b;
    }

    public int hashCode() {
        long j10 = this.f35896b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f35897c) * 1000003) ^ this.f35898d) * 1000003;
        long j11 = this.f35899e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f35900f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f35896b + ", loadBatchSize=" + this.f35897c + ", criticalSectionEnterTimeoutMs=" + this.f35898d + ", eventCleanUpAge=" + this.f35899e + ", maxBlobByteSizePerRow=" + this.f35900f + "}";
    }

    private C2417a(long j10, int i10, int i11, long j11, int i12) {
        this.f35896b = j10;
        this.f35897c = i10;
        this.f35898d = i11;
        this.f35899e = j11;
        this.f35900f = i12;
    }
}
