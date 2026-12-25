package F3;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5271a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f5272b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f5273c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f5274d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f5275e = new e();

    class a extends j {
        a() {
        }

        @Override // F3.j
        public boolean a() {
            return true;
        }

        @Override // F3.j
        public boolean b() {
            return true;
        }

        @Override // F3.j
        public boolean c(D3.a aVar) {
            return aVar == D3.a.REMOTE;
        }

        @Override // F3.j
        public boolean d(boolean z10, D3.a aVar, D3.c cVar) {
            return (aVar == D3.a.RESOURCE_DISK_CACHE || aVar == D3.a.MEMORY_CACHE) ? false : true;
        }
    }

    class b extends j {
        b() {
        }

        @Override // F3.j
        public boolean a() {
            return false;
        }

        @Override // F3.j
        public boolean b() {
            return false;
        }

        @Override // F3.j
        public boolean c(D3.a aVar) {
            return false;
        }

        @Override // F3.j
        public boolean d(boolean z10, D3.a aVar, D3.c cVar) {
            return false;
        }
    }

    class c extends j {
        c() {
        }

        @Override // F3.j
        public boolean a() {
            return true;
        }

        @Override // F3.j
        public boolean b() {
            return false;
        }

        @Override // F3.j
        public boolean c(D3.a aVar) {
            return (aVar == D3.a.DATA_DISK_CACHE || aVar == D3.a.MEMORY_CACHE) ? false : true;
        }

        @Override // F3.j
        public boolean d(boolean z10, D3.a aVar, D3.c cVar) {
            return false;
        }
    }

    class d extends j {
        d() {
        }

        @Override // F3.j
        public boolean a() {
            return false;
        }

        @Override // F3.j
        public boolean b() {
            return true;
        }

        @Override // F3.j
        public boolean c(D3.a aVar) {
            return false;
        }

        @Override // F3.j
        public boolean d(boolean z10, D3.a aVar, D3.c cVar) {
            return (aVar == D3.a.RESOURCE_DISK_CACHE || aVar == D3.a.MEMORY_CACHE) ? false : true;
        }
    }

    class e extends j {
        e() {
        }

        @Override // F3.j
        public boolean a() {
            return true;
        }

        @Override // F3.j
        public boolean b() {
            return true;
        }

        @Override // F3.j
        public boolean c(D3.a aVar) {
            return aVar == D3.a.REMOTE;
        }

        @Override // F3.j
        public boolean d(boolean z10, D3.a aVar, D3.c cVar) {
            return ((z10 && aVar == D3.a.DATA_DISK_CACHE) || aVar == D3.a.LOCAL) && cVar == D3.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(D3.a aVar);

    public abstract boolean d(boolean z10, D3.a aVar, D3.c cVar);
}
