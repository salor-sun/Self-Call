package Ma;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f10915u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final h f10916v = i.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f10917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f10918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f10919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f10920t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(int i10, int i11, int i12) {
        this.f10917q = i10;
        this.f10918r = i11;
        this.f10919s = i12;
        this.f10920t = f(i10, i11, i12);
    }

    private final int f(int i10, int i11, int i12) {
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        p026bb.n.g(hVar, "other");
        return this.f10920t - hVar.f10920t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        h hVar = obj instanceof h ? (h) obj : null;
        return hVar != null && this.f10920t == hVar.f10920t;
    }

    public int hashCode() {
        return this.f10920t;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f10917q);
        sb2.append('.');
        sb2.append(this.f10918r);
        sb2.append('.');
        sb2.append(this.f10919s);
        return sb2.toString();
    }

    public h(int i10, int i11) {
        this(i10, i11, 0);
    }
}
