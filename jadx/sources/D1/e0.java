package D1;

import G1.AbstractC0879a;
import G1.AbstractC0886h;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f3209b = new e0(AbstractC1937u.F());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3210c = G1.Y.G0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1937u f3211a;

    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f3212f = G1.Y.G0(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f3213g = G1.Y.G0(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f3214h = G1.Y.G0(3);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f3215i = G1.Y.G0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final X f3217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f3219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f3220e;

        public a(X x10, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = x10.f3037a;
            this.f3216a = i10;
            boolean z11 = false;
            AbstractC0879a.a(i10 == iArr.length && i10 == zArr.length);
            this.f3217b = x10;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f3218c = z11;
            this.f3219d = (int[]) iArr.clone();
            this.f3220e = (boolean[]) zArr.clone();
        }

        public static a b(Bundle bundle) {
            X xB = X.b((Bundle) AbstractC0879a.e(bundle.getBundle(f3212f)));
            return new a(xB, bundle.getBoolean(f3215i, false), (int[]) p009a8.g.a(bundle.getIntArray(f3213g), new int[xB.f3037a]), (boolean[]) p009a8.g.a(bundle.getBooleanArray(f3214h), new boolean[xB.f3037a]));
        }

        public a a(String str) {
            return new a(this.f3217b.a(str), this.f3218c, this.f3219d, this.f3220e);
        }

        public X c() {
            return this.f3217b;
        }

        public C0739v d(int i10) {
            return this.f3217b.c(i10);
        }

        public int e() {
            return this.f3217b.f3039c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f3218c == aVar.f3218c && this.f3217b.equals(aVar.f3217b) && Arrays.equals(this.f3219d, aVar.f3219d) && Arrays.equals(this.f3220e, aVar.f3220e)) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return this.f3218c;
        }

        public boolean g() {
            return p066e8.a.a(this.f3220e, true);
        }

        public boolean h(int i10) {
            return this.f3220e[i10];
        }

        public int hashCode() {
            return (((((this.f3217b.hashCode() * 31) + (this.f3218c ? 1 : 0)) * 31) + Arrays.hashCode(this.f3219d)) * 31) + Arrays.hashCode(this.f3220e);
        }

        public boolean i(int i10) {
            return j(i10, false);
        }

        public boolean j(int i10, boolean z10) {
            int i11 = this.f3219d[i10];
            if (i11 != 4) {
                return z10 && i11 == 3;
            }
            return true;
        }

        public Bundle k() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f3212f, this.f3217b.h());
            bundle.putIntArray(f3213g, this.f3219d);
            bundle.putBooleanArray(f3214h, this.f3220e);
            bundle.putBoolean(f3215i, this.f3218c);
            return bundle;
        }
    }

    public e0(List list) {
        this.f3211a = AbstractC1937u.z(list);
    }

    public static e0 a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f3210c);
        return new e0(parcelableArrayList == null ? AbstractC1937u.F() : AbstractC0886h.d(new p009a8.e() { // from class: D1.d0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e0.a.b((Bundle) obj);
            }
        }, parcelableArrayList));
    }

    public AbstractC1937u b() {
        return this.f3211a;
    }

    public boolean c(int i10) {
        for (int i11 = 0; i11 < this.f3211a.size(); i11++) {
            a aVar = (a) this.f3211a.get(i11);
            if (aVar.g() && aVar.e() == i10) {
                return true;
            }
        }
        return false;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f3210c, AbstractC0886h.h(this.f3211a, new p009a8.e() { // from class: D1.c0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return ((e0.a) obj).k();
            }
        }));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        return this.f3211a.equals(((e0) obj).f3211a);
    }

    public int hashCode() {
        return this.f3211a.hashCode();
    }
}
