package X6;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f18513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f18515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f18518g;

    static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f18519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f18521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f18522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f18523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f18524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o f18525g;

        b() {
        }

        @Override // X6.l.a
        public l a() {
            String str = "";
            if (this.f18519a == null) {
                str = " eventTimeMs";
            }
            if (this.f18521c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f18524f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f18519a.longValue(), this.f18520b, this.f18521c.longValue(), this.f18522d, this.f18523e, this.f18524f.longValue(), this.f18525g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // X6.l.a
        public l.a b(Integer num) {
            this.f18520b = num;
            return this;
        }

        @Override // X6.l.a
        public l.a c(long j10) {
            this.f18519a = Long.valueOf(j10);
            return this;
        }

        @Override // X6.l.a
        public l.a d(long j10) {
            this.f18521c = Long.valueOf(j10);
            return this;
        }

        @Override // X6.l.a
        public l.a e(o oVar) {
            this.f18525g = oVar;
            return this;
        }

        @Override // X6.l.a
        l.a f(byte[] bArr) {
            this.f18522d = bArr;
            return this;
        }

        @Override // X6.l.a
        l.a g(String str) {
            this.f18523e = str;
            return this;
        }

        @Override // X6.l.a
        public l.a h(long j10) {
            this.f18524f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // X6.l
    public Integer b() {
        return this.f18513b;
    }

    @Override // X6.l
    public long c() {
        return this.f18512a;
    }

    @Override // X6.l
    public long d() {
        return this.f18514c;
    }

    @Override // X6.l
    public o e() {
        return this.f18518g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        o oVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f18512a == lVar.c() && ((num = this.f18513b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f18514c == lVar.d()) {
                if (Arrays.equals(this.f18515d, lVar instanceof f ? ((f) lVar).f18515d : lVar.f()) && ((str = this.f18516e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f18517f == lVar.h() && ((oVar = this.f18518g) != null ? oVar.equals(lVar.e()) : lVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X6.l
    public byte[] f() {
        return this.f18515d;
    }

    @Override // X6.l
    public String g() {
        return this.f18516e;
    }

    @Override // X6.l
    public long h() {
        return this.f18517f;
    }

    public int hashCode() {
        long j10 = this.f18512a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f18513b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f18514c;
        int iHashCode2 = (((((i10 ^ iHashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f18515d)) * 1000003;
        String str = this.f18516e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f18517f;
        int i11 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        o oVar = this.f18518g;
        return i11 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f18512a + ", eventCode=" + this.f18513b + ", eventUptimeMs=" + this.f18514c + ", sourceExtension=" + Arrays.toString(this.f18515d) + ", sourceExtensionJsonProto3=" + this.f18516e + ", timezoneOffsetSeconds=" + this.f18517f + ", networkConnectionInfo=" + this.f18518g + "}";
    }

    private f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, o oVar) {
        this.f18512a = j10;
        this.f18513b = num;
        this.f18514c = j11;
        this.f18515d = bArr;
        this.f18516e = str;
        this.f18517f = j12;
        this.f18518g = oVar;
    }
}
