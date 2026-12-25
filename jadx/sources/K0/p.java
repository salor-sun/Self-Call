package K0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f8091e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p f8092f = new p(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8096d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p a() {
            return p.f8092f;
        }

        private a() {
        }
    }

    public p(int i10, int i11, int i12, int i13) {
        this.f8093a = i10;
        this.f8094b = i11;
        this.f8095c = i12;
        this.f8096d = i13;
    }

    public static /* synthetic */ p c(p pVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = pVar.f8093a;
        }
        if ((i14 & 2) != 0) {
            i11 = pVar.f8094b;
        }
        if ((i14 & 4) != 0) {
            i12 = pVar.f8095c;
        }
        if ((i14 & 8) != 0) {
            i13 = pVar.f8096d;
        }
        return pVar.b(i10, i11, i12, i13);
    }

    public final p b(int i10, int i11, int i12, int i13) {
        return new p(i10, i11, i12, i13);
    }

    public final int d() {
        return this.f8096d;
    }

    public final int e() {
        return this.f8096d - this.f8094b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f8093a == pVar.f8093a && this.f8094b == pVar.f8094b && this.f8095c == pVar.f8095c && this.f8096d == pVar.f8096d;
    }

    public final int f() {
        return this.f8093a;
    }

    public final int g() {
        return this.f8095c;
    }

    public final int h() {
        return this.f8094b;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f8093a) * 31) + Integer.hashCode(this.f8094b)) * 31) + Integer.hashCode(this.f8095c)) * 31) + Integer.hashCode(this.f8096d);
    }

    public final long i() {
        return n.d((((long) this.f8094b) & 4294967295L) | (((long) this.f8093a) << 32));
    }

    public final int j() {
        return this.f8095c - this.f8093a;
    }

    public final boolean k() {
        return this.f8093a >= this.f8095c || this.f8094b >= this.f8096d;
    }

    public final p l(int i10, int i11) {
        return new p(this.f8093a + i10, this.f8094b + i11, this.f8095c + i10, this.f8096d + i11);
    }

    public String toString() {
        return "IntRect.fromLTRB(" + this.f8093a + ", " + this.f8094b + ", " + this.f8095c + ", " + this.f8096d + ')';
    }
}
