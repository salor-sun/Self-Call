package p337y;

import K0.t;
import Na.AbstractC1193n;

/* JADX INFO: renamed from: y.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3181b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3181b f45431a = new C3181b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f45432b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f45433c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f45434d = new j();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k f45435e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f45436f = new C0615b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final e f45437g = new h();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final e f45438h = new g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final e f45439i = new f();

    /* JADX INFO: renamed from: y.b$a */
    public static final class a implements k {
        a() {
        }

        @Override // p337y.C3181b.k
        public void b(K0.d dVar, int i10, int[] iArr, int[] iArr2) {
            C3181b.f45431a.f(i10, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Bottom";
        }
    }

    /* JADX INFO: renamed from: y.b$b, reason: collision with other inner class name */
    public static final class C0615b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f45440a = K0.h.j(0);

        C0615b() {
        }

        @Override // p337y.C3181b.d, p337y.C3181b.k
        public float a() {
            return this.f45440a;
        }

        @Override // p337y.C3181b.k
        public void b(K0.d dVar, int i10, int[] iArr, int[] iArr2) {
            C3181b.f45431a.d(i10, iArr, iArr2, false);
        }

        @Override // p337y.C3181b.d
        public void c(K0.d dVar, int i10, int[] iArr, t tVar, int[] iArr2) {
            if (tVar == t.Ltr) {
                C3181b.f45431a.d(i10, iArr, iArr2, false);
            } else {
                C3181b.f45431a.d(i10, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#Center";
        }
    }

    /* JADX INFO: renamed from: y.b$c */
    public static final class c implements d {
        c() {
        }

        @Override // p337y.C3181b.d
        public void c(K0.d dVar, int i10, int[] iArr, t tVar, int[] iArr2) {
            if (tVar == t.Ltr) {
                C3181b.f45431a.f(i10, iArr, iArr2, false);
            } else {
                C3181b.f45431a.e(iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#End";
        }
    }

    /* JADX INFO: renamed from: y.b$d */
    public interface d {
        default float a() {
            return K0.h.j(0);
        }

        void c(K0.d dVar, int i10, int[] iArr, t tVar, int[] iArr2);
    }

    /* JADX INFO: renamed from: y.b$e */
    public interface e extends d, k {
    }

    /* JADX INFO: renamed from: y.b$f */
    public static final class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f45441a = K0.h.j(0);

        f() {
        }

        @Override // p337y.C3181b.d, p337y.C3181b.k
        public float a() {
            return this.f45441a;
        }

        @Override // p337y.C3181b.k
        public void b(K0.d dVar, int i10, int[] iArr, int[] iArr2) {
            C3181b.f45431a.g(i10, iArr, iArr2, false);
        }

        @Override // p337y.C3181b.d
        public void c(K0.d dVar, int i10, int[] iArr, t tVar, int[] iArr2) {
            if (tVar == t.Ltr) {
                C3181b.f45431a.g(i10, iArr, iArr2, false);
            } else {
                C3181b.f45431a.g(i10, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#SpaceAround";
        }
    }

    /* JADX INFO: renamed from: y.b$g */
    public static final class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f45442a = K0.h.j(0);

        g() {
        }

        @Override // p337y.C3181b.d, p337y.C3181b.k
        public float a() {
            return this.f45442a;
        }

        @Override // p337y.C3181b.k
        public void b(K0.d dVar, int i10, int[] iArr, int[] iArr2) {
            C3181b.f45431a.h(i10, iArr, iArr2, false);
        }

        @Override // p337y.C3181b.d
        public void c(K0.d dVar, int i10, int[] iArr, t tVar, int[] iArr2) {
            if (tVar == t.Ltr) {
                C3181b.f45431a.h(i10, iArr, iArr2, false);
            } else {
                C3181b.f45431a.h(i10, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#SpaceBetween";
        }
    }

    /* JADX INFO: renamed from: y.b$h */
    public static final class h implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f45443a = K0.h.j(0);

        h() {
        }

        @Override // p337y.C3181b.d, p337y.C3181b.k
        public float a() {
            return this.f45443a;
        }

        @Override // p337y.C3181b.k
        public void b(K0.d dVar, int i10, int[] iArr, int[] iArr2) {
            C3181b.f45431a.i(i10, iArr, iArr2, false);
        }

        @Override // p337y.C3181b.d
        public void c(K0.d dVar, int i10, int[] iArr, t tVar, int[] iArr2) {
            if (tVar == t.Ltr) {
                C3181b.f45431a.i(i10, iArr, iArr2, false);
            } else {
                C3181b.f45431a.i(i10, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#SpaceEvenly";
        }
    }

    /* JADX INFO: renamed from: y.b$i */
    public static final class i implements d {
        i() {
        }

        @Override // p337y.C3181b.d
        public void c(K0.d dVar, int i10, int[] iArr, t tVar, int[] iArr2) {
            if (tVar == t.Ltr) {
                C3181b.f45431a.e(iArr, iArr2, false);
            } else {
                C3181b.f45431a.f(i10, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#Start";
        }
    }

    /* JADX INFO: renamed from: y.b$j */
    public static final class j implements k {
        j() {
        }

        @Override // p337y.C3181b.k
        public void b(K0.d dVar, int i10, int[] iArr, int[] iArr2) {
            C3181b.f45431a.e(iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Top";
        }
    }

    /* JADX INFO: renamed from: y.b$k */
    public interface k {
        default float a() {
            return K0.h.j(0);
        }

        void b(K0.d dVar, int i10, int[] iArr, int[] iArr2);
    }

    private C3181b() {
    }

    public final e a() {
        return f45436f;
    }

    public final d b() {
        return f45432b;
    }

    public final k c() {
        return f45434d;
    }

    public final void d(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float f10 = (i10 - i12) / 2;
        if (!z10) {
            int length = iArr.length;
            int i14 = 0;
            while (i11 < length) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15;
                i11++;
                i14++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i16 = iArr[length2];
            iArr2[length2] = Math.round(f10);
            f10 += i16;
        }
    }

    public final void e(int[] iArr, int[] iArr2, boolean z10) {
        int i10 = 0;
        if (!z10) {
            int length = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i10 < length) {
                int i13 = iArr[i10];
                iArr2[i11] = i12;
                i12 += i13;
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i14 = iArr[length2];
            iArr2[length2] = i10;
            i10 += i14;
        }
    }

    public final void f(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        int i14 = i10 - i12;
        if (!z10) {
            int length = iArr.length;
            int i15 = 0;
            while (i11 < length) {
                int i16 = iArr[i11];
                iArr2[i15] = i14;
                i14 += i16;
                i11++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i17 = iArr[length2];
            iArr2[length2] = i14;
            i14 += i17;
        }
    }

    public final void g(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = !(iArr.length == 0) ? (i10 - i12) / iArr.length : 0.0f;
        float f10 = length / 2;
        if (z10) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + length;
            i11++;
            i15++;
        }
    }

    public final void h(int i10, int[] iArr, int[] iArr2, boolean z10) {
        if (iArr.length == 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float fMax = (i10 - i12) / Math.max(AbstractC1193n.V(iArr), 1);
        float f10 = (z10 && iArr.length == 1) ? fMax : 0.0f;
        if (z10) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i14 = iArr[length];
                iArr2[length] = Math.round(f10);
                f10 += i14 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i15 = 0;
        while (i11 < length2) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + fMax;
            i11++;
            i15++;
        }
    }

    public final void i(int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = (i10 - i12) / (iArr.length + 1);
        if (z10) {
            float f10 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f11 = length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f11);
            f11 += i16 + length;
            i11++;
            i15++;
        }
    }
}
