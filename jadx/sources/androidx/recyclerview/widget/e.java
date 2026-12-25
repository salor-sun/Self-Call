package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final ThreadLocal f25900u = new ThreadLocal();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static Comparator f25901v = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f25903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f25904s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f25902q = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f25905t = new ArrayList();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f25913d;
            if ((recyclerView == null) != (cVar2.f25913d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f25910a;
            if (z10 != cVar2.f25910a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f25911b - cVar.f25911b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f25912c - cVar2.f25912c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    static class b implements RecyclerView.p.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f25908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25909d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f25909d;
            int i13 = i12 * 2;
            int[] iArr = this.f25908c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f25908c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f25908c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f25908c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f25909d++;
        }

        void b() {
            int[] iArr = this.f25908c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f25909d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f25909d = 0;
            int[] iArr = this.f25908c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.p pVar = recyclerView.f25542D;
            if (recyclerView.f25540C == null || pVar == null || !pVar.y0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.f25600u.p()) {
                    pVar.u(recyclerView.f25540C.d(), this);
                }
            } else if (!recyclerView.p0()) {
                pVar.t(this.f25906a, this.f25907b, recyclerView.f25609y0, this);
            }
            int i10 = this.f25909d;
            if (i10 > pVar.f25692m) {
                pVar.f25692m = i10;
                pVar.f25693n = z10;
                recyclerView.f25596s.P();
            }
        }

        boolean d(int i10) {
            if (this.f25908c != null) {
                int i11 = this.f25909d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f25908c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f25906a = i10;
            this.f25907b = i11;
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f25910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f25913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f25914e;

        c() {
        }

        public void a() {
            this.f25910a = false;
            this.f25911b = 0;
            this.f25912c = 0;
            this.f25913d = null;
            this.f25914e = 0;
        }
    }

    e() {
    }

    private void b() {
        c cVar;
        int size = this.f25902q.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = (RecyclerView) this.f25902q.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f25607x0.c(recyclerView, false);
                i10 += recyclerView.f25607x0.f25909d;
            }
        }
        this.f25905t.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f25902q.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f25607x0;
                int iAbs = Math.abs(bVar.f25906a) + Math.abs(bVar.f25907b);
                for (int i14 = 0; i14 < bVar.f25909d * 2; i14 += 2) {
                    if (i12 >= this.f25905t.size()) {
                        cVar = new c();
                        this.f25905t.add(cVar);
                    } else {
                        cVar = (c) this.f25905t.get(i12);
                    }
                    int[] iArr = bVar.f25908c;
                    int i15 = iArr[i14 + 1];
                    cVar.f25910a = i15 <= iAbs;
                    cVar.f25911b = iAbs;
                    cVar.f25912c = i15;
                    cVar.f25913d = recyclerView2;
                    cVar.f25914e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f25905t, f25901v);
    }

    private void c(c cVar, long j10) {
        RecyclerView.E eI = i(cVar.f25913d, cVar.f25914e, cVar.f25910a ? Long.MAX_VALUE : j10);
        if (eI == null || eI.f25638b == null || !eI.s() || eI.t()) {
            return;
        }
        h((RecyclerView) eI.f25638b.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f25905t.size(); i10++) {
            c cVar = (c) this.f25905t.get(i10);
            if (cVar.f25913d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int iJ = recyclerView.f25602v.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            RecyclerView.E eI0 = RecyclerView.i0(recyclerView.f25602v.i(i11));
            if (eI0.f25639c == i10 && !eI0.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f25573U && recyclerView.f25602v.j() != 0) {
            recyclerView.a1();
        }
        b bVar = recyclerView.f25607x0;
        bVar.c(recyclerView, true);
        if (bVar.f25909d != 0) {
            try {
                p016b1.j.a("RV Nested Prefetch");
                recyclerView.f25609y0.f(recyclerView.f25540C);
                for (int i10 = 0; i10 < bVar.f25909d * 2; i10 += 2) {
                    i(recyclerView, bVar.f25908c[i10], j10);
                }
                p016b1.j.b();
            } catch (Throwable th) {
                p016b1.j.b();
                throw th;
            }
        }
    }

    private RecyclerView.E i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.f25596s;
        try {
            recyclerView.K0();
            RecyclerView.E eN = vVar.N(i10, false, j10);
            if (eN != null) {
                if (!eN.s() || eN.t()) {
                    vVar.a(eN, false);
                } else {
                    vVar.G(eN.f25637a);
                }
            }
            return eN;
        } finally {
            recyclerView.M0(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f25902q.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f25903r == 0) {
            this.f25903r = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f25607x0.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f25902q.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            p016b1.j.a("RV Prefetch");
            if (!this.f25902q.isEmpty()) {
                int size = this.f25902q.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = (RecyclerView) this.f25902q.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f25904s);
                }
            }
        } finally {
            this.f25903r = 0L;
            p016b1.j.b();
        }
    }
}
