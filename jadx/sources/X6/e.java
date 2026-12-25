package X6;

/* JADX INFO: loaded from: classes2.dex */
final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f18508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X6.a f18509b;

    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k.b f18510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private X6.a f18511b;

        b() {
        }

        @Override // X6.k.a
        public k a() {
            return new e(this.f18510a, this.f18511b);
        }

        @Override // X6.k.a
        public k.a b(X6.a aVar) {
            this.f18511b = aVar;
            return this;
        }

        @Override // X6.k.a
        public k.a c(k.b bVar) {
            this.f18510a = bVar;
            return this;
        }
    }

    @Override // X6.k
    public X6.a b() {
        return this.f18509b;
    }

    @Override // X6.k
    public k.b c() {
        return this.f18508a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            k.b bVar = this.f18508a;
            if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
                X6.a aVar = this.f18509b;
                if (aVar != null ? aVar.equals(kVar.b()) : kVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f18508a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        X6.a aVar = this.f18509b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f18508a + ", androidClientInfo=" + this.f18509b + "}";
    }

    private e(k.b bVar, X6.a aVar) {
        this.f18508a = bVar;
        this.f18509b = aVar;
    }
}
