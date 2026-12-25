package Ac;

/* JADX INFO: loaded from: classes2.dex */
public interface C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f665a = a.f666a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f666a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final C f667b = new D();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final C f668c = new E();

        private a() {
        }

        public static /* synthetic */ C b(a aVar, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = 0;
            }
            if ((i10 & 2) != 0) {
                j11 = Long.MAX_VALUE;
            }
            return aVar.a(j10, j11);
        }

        public final C a(long j10, long j11) {
            return new F(j10, j11);
        }

        public final C c() {
            return f667b;
        }

        public final C d() {
            return f668c;
        }
    }

    InterfaceC0651c a(G g10);
}
