package D1;

import G1.AbstractC0879a;
import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f3285a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f3286a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3287b;

        public b a(int i10) {
            AbstractC0879a.g(!this.f3287b);
            this.f3286a.append(i10, true);
            return this;
        }

        public b b(r rVar) {
            for (int i10 = 0; i10 < rVar.d(); i10++) {
                a(rVar.c(i10));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i10 : iArr) {
                a(i10);
            }
            return this;
        }

        public b d(int i10, boolean z10) {
            return z10 ? a(i10) : this;
        }

        public r e() {
            AbstractC0879a.g(!this.f3287b);
            this.f3287b = true;
            return new r(this.f3286a);
        }

        public b f(int i10) {
            AbstractC0879a.g(!this.f3287b);
            this.f3286a.delete(i10);
            return this;
        }
    }

    public boolean a(int i10) {
        return this.f3285a.get(i10);
    }

    public boolean b(int... iArr) {
        for (int i10 : iArr) {
            if (a(i10)) {
                return true;
            }
        }
        return false;
    }

    public int c(int i10) {
        AbstractC0879a.c(i10, 0, d());
        return this.f3285a.keyAt(i10);
    }

    public int d() {
        return this.f3285a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return this.f3285a.equals(((r) obj).f3285a);
        }
        return false;
    }

    public int hashCode() {
        return this.f3285a.hashCode();
    }

    private r(SparseBooleanArray sparseBooleanArray) {
        this.f3285a = sparseBooleanArray;
    }
}
