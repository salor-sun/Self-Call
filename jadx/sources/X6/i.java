package X6;

/* JADX INFO: loaded from: classes2.dex */
final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f18541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f18542b;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f18543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.b f18544b;

        b() {
        }

        @Override // X6.o.a
        public o a() {
            return new i(this.f18543a, this.f18544b);
        }

        @Override // X6.o.a
        public o.a b(o.b bVar) {
            this.f18544b = bVar;
            return this;
        }

        @Override // X6.o.a
        public o.a c(o.c cVar) {
            this.f18543a = cVar;
            return this;
        }
    }

    @Override // X6.o
    public o.b b() {
        return this.f18542b;
    }

    @Override // X6.o
    public o.c c() {
        return this.f18541a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.c cVar = this.f18541a;
            if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
                o.b bVar = this.f18542b;
                if (bVar != null ? bVar.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f18541a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f18542b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f18541a + ", mobileSubtype=" + this.f18542b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f18541a = cVar;
        this.f18542b = bVar;
    }
}
