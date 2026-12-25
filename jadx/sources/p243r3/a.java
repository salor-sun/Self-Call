package p243r3;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: r3.a$a, reason: collision with other inner class name */
    public static final class C0562a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f42302a;

        private /* synthetic */ C0562a(int i10) {
            this.f42302a = i10;
        }

        public static final /* synthetic */ C0562a a(int i10) {
            return new C0562a(i10);
        }

        public static int b(int i10) {
            if (i10 > 0) {
                return i10;
            }
            throw new IllegalArgumentException("px must be > 0.");
        }

        public static boolean c(int i10, Object obj) {
            return (obj instanceof C0562a) && i10 == ((C0562a) obj).f();
        }

        public static int d(int i10) {
            return Integer.hashCode(i10);
        }

        public static String e(int i10) {
            return "Pixels(px=" + i10 + ')';
        }

        public boolean equals(Object obj) {
            return c(this.f42302a, obj);
        }

        public final /* synthetic */ int f() {
            return this.f42302a;
        }

        public int hashCode() {
            return d(this.f42302a);
        }

        public String toString() {
            return e(this.f42302a);
        }
    }

    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f42303a = new b();

        private b() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -2093724603;
        }

        public String toString() {
            return "Undefined";
        }
    }
}
