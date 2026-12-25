package p079f7;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f35514c;

    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f35515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f35516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f35517c;

        b() {
        }

        @Override // f7.f.b.a
        public f.b a() {
            String str = "";
            if (this.f35515a == null) {
                str = " delta";
            }
            if (this.f35516b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f35517c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f35515a.longValue(), this.f35516b.longValue(), this.f35517c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f7.f.b.a
        public f.b.a b(long j10) {
            this.f35515a = Long.valueOf(j10);
            return this;
        }

        @Override // f7.f.b.a
        public f.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f35517c = set;
            return this;
        }

        @Override // f7.f.b.a
        public f.b.a d(long j10) {
            this.f35516b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // f7.f.b
    long b() {
        return this.f35512a;
    }

    @Override // f7.f.b
    Set c() {
        return this.f35514c;
    }

    @Override // f7.f.b
    long d() {
        return this.f35513b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f35512a == bVar.b() && this.f35513b == bVar.d() && this.f35514c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f35512a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f35513b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f35514c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f35512a + ", maxAllowedDelay=" + this.f35513b + ", flags=" + this.f35514c + "}";
    }

    private c(long j10, long j11, Set set) {
        this.f35512a = j10;
        this.f35513b = j11;
        this.f35514c = set;
    }
}
