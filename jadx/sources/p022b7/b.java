package p022b7;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f27089b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f27090a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f27091a = null;

        a() {
        }

        public b a() {
            return new b(this.f27091a);
        }

        public a b(e eVar) {
            this.f27091a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f27090a = eVar;
    }

    public static a b() {
        return new a();
    }

    public e a() {
        return this.f27090a;
    }
}
