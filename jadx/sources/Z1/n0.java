package Z1;

import G1.AbstractC0886h;
import G1.AbstractC0899v;
import android.os.Bundle;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n0 f19433d = new n0(new D1.X[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f19434e = G1.Y.G0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1937u f19436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19437c;

    public n0(D1.X... xArr) {
        this.f19436b = AbstractC1937u.B(xArr);
        this.f19435a = xArr.length;
        f();
    }

    private void f() {
        int i10 = 0;
        while (i10 < this.f19436b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f19436b.size(); i12++) {
                if (((D1.X) this.f19436b.get(i10)).equals(this.f19436b.get(i12))) {
                    AbstractC0899v.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public D1.X b(int i10) {
        return (D1.X) this.f19436b.get(i10);
    }

    public AbstractC1937u c() {
        return AbstractC1937u.z(p023b8.A.k(this.f19436b, new p009a8.e() { // from class: Z1.l0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return Integer.valueOf(((D1.X) obj).f3039c);
            }
        }));
    }

    public int d(D1.X x10) {
        int iIndexOf = this.f19436b.indexOf(x10);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f19434e, AbstractC0886h.h(this.f19436b, new p009a8.e() { // from class: Z1.m0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return ((D1.X) obj).h();
            }
        }));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            n0 n0Var = (n0) obj;
            if (this.f19435a == n0Var.f19435a && this.f19436b.equals(n0Var.f19436b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f19437c == 0) {
            this.f19437c = this.f19436b.hashCode();
        }
        return this.f19437c;
    }

    public String toString() {
        return this.f19436b.toString();
    }
}
