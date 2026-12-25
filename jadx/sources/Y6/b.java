package Y6;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f18921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f18922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f18925f;

    /* JADX INFO: renamed from: Y6.b$b, reason: collision with other inner class name */
    static final class C0277b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f18928c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f18929d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f18930e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f18931f;

        C0277b() {
        }

        @Override // Y6.i.a
        public i d() {
            String str = "";
            if (this.f18926a == null) {
                str = " transportName";
            }
            if (this.f18928c == null) {
                str = str + " encodedPayload";
            }
            if (this.f18929d == null) {
                str = str + " eventMillis";
            }
            if (this.f18930e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f18931f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f18926a, this.f18927b, this.f18928c, this.f18929d.longValue(), this.f18930e.longValue(), this.f18931f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // Y6.i.a
        protected Map e() {
            Map map = this.f18931f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // Y6.i.a
        protected i.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f18931f = map;
            return this;
        }

        @Override // Y6.i.a
        public i.a g(Integer num) {
            this.f18927b = num;
            return this;
        }

        @Override // Y6.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f18928c = hVar;
            return this;
        }

        @Override // Y6.i.a
        public i.a i(long j10) {
            this.f18929d = Long.valueOf(j10);
            return this;
        }

        @Override // Y6.i.a
        public i.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f18926a = str;
            return this;
        }

        @Override // Y6.i.a
        public i.a k(long j10) {
            this.f18930e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // Y6.i
    protected Map c() {
        return this.f18925f;
    }

    @Override // Y6.i
    public Integer d() {
        return this.f18921b;
    }

    @Override // Y6.i
    public h e() {
        return this.f18922c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f18920a.equals(iVar.j()) && ((num = this.f18921b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f18922c.equals(iVar.e()) && this.f18923d == iVar.f() && this.f18924e == iVar.k() && this.f18925f.equals(iVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // Y6.i
    public long f() {
        return this.f18923d;
    }

    public int hashCode() {
        int iHashCode = (this.f18920a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f18921b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f18922c.hashCode()) * 1000003;
        long j10 = this.f18923d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f18924e;
        return ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f18925f.hashCode();
    }

    @Override // Y6.i
    public String j() {
        return this.f18920a;
    }

    @Override // Y6.i
    public long k() {
        return this.f18924e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f18920a + ", code=" + this.f18921b + ", encodedPayload=" + this.f18922c + ", eventMillis=" + this.f18923d + ", uptimeMillis=" + this.f18924e + ", autoMetadata=" + this.f18925f + "}";
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map map) {
        this.f18920a = str;
        this.f18921b = num;
        this.f18922c = hVar;
        this.f18923d = j10;
        this.f18924e = j11;
        this.f18925f = map;
    }
}
