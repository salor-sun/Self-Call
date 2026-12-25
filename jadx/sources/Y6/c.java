package Y6;

/* JADX INFO: loaded from: classes2.dex */
final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f18932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W6.c f18934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final W6.e f18935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final W6.b f18936e;

    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f18937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private W6.c f18939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private W6.e f18940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private W6.b f18941e;

        b() {
        }

        @Override // Y6.n.a
        public n a() {
            String str = "";
            if (this.f18937a == null) {
                str = " transportContext";
            }
            if (this.f18938b == null) {
                str = str + " transportName";
            }
            if (this.f18939c == null) {
                str = str + " event";
            }
            if (this.f18940d == null) {
                str = str + " transformer";
            }
            if (this.f18941e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f18937a, this.f18938b, this.f18939c, this.f18940d, this.f18941e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // Y6.n.a
        n.a b(W6.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f18941e = bVar;
            return this;
        }

        @Override // Y6.n.a
        n.a c(W6.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f18939c = cVar;
            return this;
        }

        @Override // Y6.n.a
        n.a d(W6.e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f18940d = eVar;
            return this;
        }

        @Override // Y6.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f18937a = oVar;
            return this;
        }

        @Override // Y6.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f18938b = str;
            return this;
        }
    }

    @Override // Y6.n
    public W6.b b() {
        return this.f18936e;
    }

    @Override // Y6.n
    W6.c c() {
        return this.f18934c;
    }

    @Override // Y6.n
    W6.e e() {
        return this.f18935d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f18932a.equals(nVar.f()) && this.f18933b.equals(nVar.g()) && this.f18934c.equals(nVar.c()) && this.f18935d.equals(nVar.e()) && this.f18936e.equals(nVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // Y6.n
    public o f() {
        return this.f18932a;
    }

    @Override // Y6.n
    public String g() {
        return this.f18933b;
    }

    public int hashCode() {
        return ((((((((this.f18932a.hashCode() ^ 1000003) * 1000003) ^ this.f18933b.hashCode()) * 1000003) ^ this.f18934c.hashCode()) * 1000003) ^ this.f18935d.hashCode()) * 1000003) ^ this.f18936e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f18932a + ", transportName=" + this.f18933b + ", event=" + this.f18934c + ", transformer=" + this.f18935d + ", encoding=" + this.f18936e + "}";
    }

    private c(o oVar, String str, W6.c cVar, W6.e eVar, W6.b bVar) {
        this.f18932a = oVar;
        this.f18933b = str;
        this.f18934c = cVar;
        this.f18935d = eVar;
        this.f18936e = bVar;
    }
}
