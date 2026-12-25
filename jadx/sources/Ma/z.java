package Ma;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10946r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f10947q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ z(long j10) {
        this.f10947q = j10;
    }

    public static final /* synthetic */ z a(long j10) {
        return new z(j10);
    }

    public static boolean g(long j10, Object obj) {
        return (obj instanceof z) && j10 == ((z) obj).m();
    }

    public static final boolean h(long j10, long j11) {
        return j10 == j11;
    }

    public static int j(long j10) {
        return Long.hashCode(j10);
    }

    public static String l(long j10) {
        return F.d(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return F.b(m(), ((z) obj).m());
    }

    public boolean equals(Object obj) {
        return g(this.f10947q, obj);
    }

    public int hashCode() {
        return j(this.f10947q);
    }

    public final /* synthetic */ long m() {
        return this.f10947q;
    }

    public String toString() {
        return l(this.f10947q);
    }

    public static long f(long j10) {
        return j10;
    }
}
