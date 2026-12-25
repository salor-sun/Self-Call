package p111hb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends d implements c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f37326u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final f f37327v = new f(1, 0);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a() {
            return f.f37327v;
        }

        private a() {
        }
    }

    public f(int i10, int i11) {
        super(i10, i11, 1);
    }

    public boolean e(int i10) {
        return n() <= i10 && i10 <= o();
    }

    @Override // p111hb.d
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return n() == fVar.n() && o() == fVar.o();
    }

    @Override // p111hb.d
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (n() * 31) + o();
    }

    @Override // p111hb.d
    public boolean isEmpty() {
        return n() > o();
    }

    public Integer s() {
        return Integer.valueOf(o());
    }

    @Override // p111hb.d
    public String toString() {
        return n() + ".." + o();
    }

    public Integer x() {
        return Integer.valueOf(n());
    }
}
