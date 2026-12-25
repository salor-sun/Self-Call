package Ma;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10944r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f10945q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ y(int i10) {
        this.f10945q = i10;
    }

    public static final /* synthetic */ y a(int i10) {
        return new y(i10);
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof y) && i10 == ((y) obj).l();
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    public static String j(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return F.a(l(), ((y) obj).l());
    }

    public boolean equals(Object obj) {
        return g(this.f10945q, obj);
    }

    public int hashCode() {
        return h(this.f10945q);
    }

    public final /* synthetic */ int l() {
        return this.f10945q;
    }

    public String toString() {
        return j(this.f10945q);
    }

    public static int f(int i10) {
        return i10;
    }
}
