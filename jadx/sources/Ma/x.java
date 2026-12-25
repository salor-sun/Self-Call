package Ma;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10942r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte f10943q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ x(byte b10) {
        this.f10943q = b10;
    }

    public static final /* synthetic */ x a(byte b10) {
        return new x(b10);
    }

    public static boolean g(byte b10, Object obj) {
        return (obj instanceof x) && b10 == ((x) obj).l();
    }

    public static int h(byte b10) {
        return Byte.hashCode(b10);
    }

    public static String j(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return p026bb.n.h(l() & 255, ((x) obj).l() & 255);
    }

    public boolean equals(Object obj) {
        return g(this.f10943q, obj);
    }

    public int hashCode() {
        return h(this.f10943q);
    }

    public final /* synthetic */ byte l() {
        return this.f10943q;
    }

    public String toString() {
        return j(this.f10943q);
    }

    public static byte f(byte b10) {
        return b10;
    }
}
