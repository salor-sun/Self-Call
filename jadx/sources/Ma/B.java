package Ma;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class B implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10904r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final short f10905q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ B(short s10) {
        this.f10905q = s10;
    }

    public static final /* synthetic */ B a(short s10) {
        return new B(s10);
    }

    public static boolean g(short s10, Object obj) {
        return (obj instanceof B) && s10 == ((B) obj).l();
    }

    public static int h(short s10) {
        return Short.hashCode(s10);
    }

    public static String j(short s10) {
        return String.valueOf(s10 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return p026bb.n.h(l() & 65535, ((B) obj).l() & 65535);
    }

    public boolean equals(Object obj) {
        return g(this.f10905q, obj);
    }

    public int hashCode() {
        return h(this.f10905q);
    }

    public final /* synthetic */ short l() {
        return this.f10905q;
    }

    public String toString() {
        return j(this.f10905q);
    }

    public static short f(short s10) {
        return s10;
    }
}
