package X6;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f18528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f18529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f18531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f18532g;

    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f18533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f18534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f18535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f18536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f18537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f18538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f18539g;

        b() {
        }

        @Override // X6.m.a
        public m a() {
            String str = "";
            if (this.f18533a == null) {
                str = " requestTimeMs";
            }
            if (this.f18534b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f18533a.longValue(), this.f18534b.longValue(), this.f18535c, this.f18536d, this.f18537e, this.f18538f, this.f18539g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // X6.m.a
        public m.a b(k kVar) {
            this.f18535c = kVar;
            return this;
        }

        @Override // X6.m.a
        public m.a c(List list) {
            this.f18538f = list;
            return this;
        }

        @Override // X6.m.a
        m.a d(Integer num) {
            this.f18536d = num;
            return this;
        }

        @Override // X6.m.a
        m.a e(String str) {
            this.f18537e = str;
            return this;
        }

        @Override // X6.m.a
        public m.a f(p pVar) {
            this.f18539g = pVar;
            return this;
        }

        @Override // X6.m.a
        public m.a g(long j10) {
            this.f18533a = Long.valueOf(j10);
            return this;
        }

        @Override // X6.m.a
        public m.a h(long j10) {
            this.f18534b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // X6.m
    public k b() {
        return this.f18528c;
    }

    @Override // X6.m
    public List c() {
        return this.f18531f;
    }

    @Override // X6.m
    public Integer d() {
        return this.f18529d;
    }

    @Override // X6.m
    public String e() {
        return this.f18530e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List list;
        p pVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f18526a == mVar.g() && this.f18527b == mVar.h() && ((kVar = this.f18528c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f18529d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f18530e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f18531f) != null ? list.equals(mVar.c()) : mVar.c() == null) && ((pVar = this.f18532g) != null ? pVar.equals(mVar.f()) : mVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // X6.m
    public p f() {
        return this.f18532g;
    }

    @Override // X6.m
    public long g() {
        return this.f18526a;
    }

    @Override // X6.m
    public long h() {
        return this.f18527b;
    }

    public int hashCode() {
        long j10 = this.f18526a;
        long j11 = this.f18527b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        k kVar = this.f18528c;
        int iHashCode = (i10 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f18529d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f18530e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f18531f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f18532g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f18526a + ", requestUptimeMs=" + this.f18527b + ", clientInfo=" + this.f18528c + ", logSource=" + this.f18529d + ", logSourceName=" + this.f18530e + ", logEvents=" + this.f18531f + ", qosTier=" + this.f18532g + "}";
    }

    private g(long j10, long j11, k kVar, Integer num, String str, List list, p pVar) {
        this.f18526a = j10;
        this.f18527b = j11;
        this.f18528c = kVar;
        this.f18529d = num;
        this.f18530e = str;
        this.f18531f = list;
        this.f18532g = pVar;
    }
}
