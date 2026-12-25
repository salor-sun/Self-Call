package p031c2;

import D1.C0720b;
import D1.C0739v;
import D1.X;
import D1.a0;
import G1.AbstractC0879a;
import G1.AbstractC0886h;
import G1.AbstractC0899v;
import G1.Y;
import L1.J;
import N1.V;
import Z1.D;
import Z1.n0;
import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import androidx.media3.exoplayer.N0;
import androidx.media3.exoplayer.O0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import p009a8.m;
import p023b8.AbstractC1930m;
import p023b8.AbstractC1937u;
import p023b8.K;

/* JADX INFO: loaded from: classes.dex */
public class n extends D implements O0.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final K f27689l = K.b(new Comparator() { // from class: c2.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return n.v((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f27690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f27691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A.b f27692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f27693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Thread f27694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f27695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C0720b f27696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f27697k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends i implements Comparable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final int f27698A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final int f27699B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final boolean f27700C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private final boolean f27701D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private final int f27702E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private final int f27703F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private final boolean f27704G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private final int f27705H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final int f27706I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private final int f27707J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private final int f27708K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private final boolean f27709L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private final boolean f27710M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private final boolean f27711N;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f27712u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f27713v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f27714w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final e f27715x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f27716y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final int f27717z;

        public b(int i10, X x10, int i11, e eVar, int i12, boolean z10, m mVar, int i13) {
            int i14;
            int iH;
            int iH2;
            super(i10, x10, i11);
            this.f27715x = eVar;
            int i15 = eVar.f27758y0 ? 24 : 16;
            this.f27700C = eVar.f27754u0 && (i13 & i15) != 0;
            this.f27714w = n.U(this.f27795t.f3346d);
            this.f27716y = O0.l(i12, false);
            int i16 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i16 >= eVar.f3136p.size()) {
                    iH = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    iH = n.H(this.f27795t, (String) eVar.f3136p.get(i16), false);
                    if (iH > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f27698A = i16;
            this.f27717z = iH;
            this.f27699B = n.L(this.f27795t.f3348f, eVar.f3137q);
            C0739v c0739v = this.f27795t;
            int i17 = c0739v.f3348f;
            this.f27701D = i17 == 0 || (i17 & 1) != 0;
            this.f27704G = (c0739v.f3347e & 1) != 0;
            this.f27711N = n.P(c0739v);
            C0739v c0739v2 = this.f27795t;
            int i18 = c0739v2.f3332G;
            this.f27705H = i18;
            this.f27706I = c0739v2.f3333H;
            int i19 = c0739v2.f3352j;
            this.f27707J = i19;
            this.f27713v = (i19 == -1 || i19 <= eVar.f3139s) && (i18 == -1 || i18 <= eVar.f3138r) && mVar.apply(c0739v2);
            String[] strArrT0 = Y.t0();
            int i20 = 0;
            while (true) {
                if (i20 >= strArrT0.length) {
                    iH2 = 0;
                    i20 = Integer.MAX_VALUE;
                    break;
                } else {
                    iH2 = n.H(this.f27795t, strArrT0[i20], false);
                    if (iH2 > 0) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            this.f27702E = i20;
            this.f27703F = iH2;
            for (int i21 = 0; i21 < eVar.f3140t.size(); i21++) {
                String str = this.f27795t.f3357o;
                if (str != null && str.equals(eVar.f3140t.get(i21))) {
                    i14 = i21;
                    break;
                }
            }
            this.f27708K = i14;
            this.f27709L = O0.k(i12) == 128;
            this.f27710M = O0.E(i12) == 64;
            this.f27712u = l(i12, z10, i15);
        }

        public static int g(List list, List list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static AbstractC1937u j(int i10, X x10, e eVar, int[] iArr, boolean z10, m mVar, int i11) {
            AbstractC1937u.a aVarS = AbstractC1937u.s();
            for (int i12 = 0; i12 < x10.f3037a; i12++) {
                aVarS.a(new b(i10, x10, i12, eVar, iArr[i12], z10, mVar, i11));
            }
            return aVarS.k();
        }

        private int l(int i10, boolean z10, int i11) {
            if (!O0.l(i10, this.f27715x.f27743A0)) {
                return 0;
            }
            if (!this.f27713v && !this.f27715x.f27753t0) {
                return 0;
            }
            e eVar = this.f27715x;
            if (eVar.f3141u.f3151a == 2 && !n.V(eVar, i10, this.f27795t)) {
                return 0;
            }
            if (!O0.l(i10, false) || !this.f27713v || this.f27795t.f3352j == -1) {
                return 1;
            }
            e eVar2 = this.f27715x;
            if (eVar2.f3118C || eVar2.f3117B) {
                return 1;
            }
            return ((!eVar2.f27745C0 && z10) || eVar2.f3141u.f3151a == 2 || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // c2.n.i
        public int a() {
            return this.f27712u;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            K kE = (this.f27713v && this.f27716y) ? n.f27689l : n.f27689l.e();
            AbstractC1930m abstractC1930mF = AbstractC1930m.j().g(this.f27716y, bVar.f27716y).f(Integer.valueOf(this.f27698A), Integer.valueOf(bVar.f27698A), K.c().e()).d(this.f27717z, bVar.f27717z).d(this.f27699B, bVar.f27699B).g(this.f27704G, bVar.f27704G).g(this.f27701D, bVar.f27701D).f(Integer.valueOf(this.f27702E), Integer.valueOf(bVar.f27702E), K.c().e()).d(this.f27703F, bVar.f27703F).g(this.f27713v, bVar.f27713v).f(Integer.valueOf(this.f27708K), Integer.valueOf(bVar.f27708K), K.c().e());
            if (this.f27715x.f3117B) {
                abstractC1930mF = abstractC1930mF.f(Integer.valueOf(this.f27707J), Integer.valueOf(bVar.f27707J), n.f27689l.e());
            }
            AbstractC1930m abstractC1930mF2 = abstractC1930mF.g(this.f27709L, bVar.f27709L).g(this.f27710M, bVar.f27710M).g(this.f27711N, bVar.f27711N).f(Integer.valueOf(this.f27705H), Integer.valueOf(bVar.f27705H), kE).f(Integer.valueOf(this.f27706I), Integer.valueOf(bVar.f27706I), kE);
            if (Objects.equals(this.f27714w, bVar.f27714w)) {
                abstractC1930mF2 = abstractC1930mF2.f(Integer.valueOf(this.f27707J), Integer.valueOf(bVar.f27707J), kE);
            }
            return abstractC1930mF2.i();
        }

        @Override // c2.n.i
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean f(b bVar) {
            int i10;
            String str;
            int i11;
            if (!this.f27715x.f27756w0 && ((i11 = this.f27795t.f3332G) == -1 || i11 != bVar.f27795t.f3332G)) {
                return false;
            }
            if (!this.f27700C && ((str = this.f27795t.f3357o) == null || !TextUtils.equals(str, bVar.f27795t.f3357o))) {
                return false;
            }
            e eVar = this.f27715x;
            if (!eVar.f27755v0 && ((i10 = this.f27795t.f3333H) == -1 || i10 != bVar.f27795t.f3333H)) {
                return false;
            }
            if (eVar.f27757x0) {
                return true;
            }
            return this.f27709L == bVar.f27709L && this.f27710M == bVar.f27710M;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends i implements Comparable {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f27718u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f27719v;

        public c(int i10, X x10, int i11, e eVar, int i12) {
            super(i10, x10, i11);
            this.f27718u = O0.l(i12, eVar.f27743A0) ? 1 : 0;
            this.f27719v = this.f27795t.g();
        }

        public static int g(List list, List list2) {
            return ((c) list.get(0)).compareTo((c) list2.get(0));
        }

        public static AbstractC1937u j(int i10, X x10, e eVar, int[] iArr) {
            AbstractC1937u.a aVarS = AbstractC1937u.s();
            for (int i11 = 0; i11 < x10.f3037a; i11++) {
                aVarS.a(new c(i10, x10, i11, eVar, iArr[i11]));
            }
            return aVarS.k();
        }

        @Override // c2.n.i
        public int a() {
            return this.f27718u;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f27719v, cVar.f27719v);
        }

        @Override // c2.n.i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean f(c cVar) {
            return false;
        }
    }

    private static final class d implements Comparable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f27720q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f27721r;

        public d(C0739v c0739v, int i10) {
            this.f27720q = (c0739v.f3347e & 1) != 0;
            this.f27721r = O0.l(i10, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return AbstractC1930m.j().g(this.f27721r, dVar.f27721r).g(this.f27720q, dVar.f27720q).i();
        }
    }

    public static final class e extends a0 {

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        public static final e f27722G0;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        public static final e f27723H0;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        private static final String f27724I0;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        private static final String f27725J0;

        /* JADX INFO: renamed from: K0, reason: collision with root package name */
        private static final String f27726K0;

        /* JADX INFO: renamed from: L0, reason: collision with root package name */
        private static final String f27727L0;

        /* JADX INFO: renamed from: M0, reason: collision with root package name */
        private static final String f27728M0;

        /* JADX INFO: renamed from: N0, reason: collision with root package name */
        private static final String f27729N0;

        /* JADX INFO: renamed from: O0, reason: collision with root package name */
        private static final String f27730O0;

        /* JADX INFO: renamed from: P0, reason: collision with root package name */
        private static final String f27731P0;

        /* JADX INFO: renamed from: Q0, reason: collision with root package name */
        private static final String f27732Q0;

        /* JADX INFO: renamed from: R0, reason: collision with root package name */
        private static final String f27733R0;

        /* JADX INFO: renamed from: S0, reason: collision with root package name */
        private static final String f27734S0;

        /* JADX INFO: renamed from: T0, reason: collision with root package name */
        private static final String f27735T0;

        /* JADX INFO: renamed from: U0, reason: collision with root package name */
        private static final String f27736U0;

        /* JADX INFO: renamed from: V0, reason: collision with root package name */
        private static final String f27737V0;

        /* JADX INFO: renamed from: W0, reason: collision with root package name */
        private static final String f27738W0;

        /* JADX INFO: renamed from: X0, reason: collision with root package name */
        private static final String f27739X0;

        /* JADX INFO: renamed from: Y0, reason: collision with root package name */
        private static final String f27740Y0;

        /* JADX INFO: renamed from: Z0, reason: collision with root package name */
        private static final String f27741Z0;

        /* JADX INFO: renamed from: a1, reason: collision with root package name */
        private static final String f27742a1;

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public final boolean f27743A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public final boolean f27744B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        public final boolean f27745C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        public final boolean f27746D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        private final SparseArray f27747E0;

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        private final SparseBooleanArray f27748F0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final boolean f27749p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final boolean f27750q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public final boolean f27751r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final boolean f27752s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final boolean f27753t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final boolean f27754u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final boolean f27755v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final boolean f27756w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final boolean f27757x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final boolean f27758y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public final boolean f27759z0;

        public static final class a extends a0.c {

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private boolean f27760F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            private boolean f27761G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            private boolean f27762H;

            /* JADX INFO: renamed from: I, reason: collision with root package name */
            private boolean f27763I;

            /* JADX INFO: renamed from: J, reason: collision with root package name */
            private boolean f27764J;

            /* JADX INFO: renamed from: K, reason: collision with root package name */
            private boolean f27765K;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            private boolean f27766L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            private boolean f27767M;

            /* JADX INFO: renamed from: N, reason: collision with root package name */
            private boolean f27768N;

            /* JADX INFO: renamed from: O, reason: collision with root package name */
            private boolean f27769O;

            /* JADX INFO: renamed from: P, reason: collision with root package name */
            private boolean f27770P;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            private boolean f27771Q;

            /* JADX INFO: renamed from: R, reason: collision with root package name */
            private boolean f27772R;

            /* JADX INFO: renamed from: S, reason: collision with root package name */
            private boolean f27773S;

            /* JADX INFO: renamed from: T, reason: collision with root package name */
            private boolean f27774T;

            /* JADX INFO: renamed from: U, reason: collision with root package name */
            private final SparseArray f27775U;

            /* JADX INFO: renamed from: V, reason: collision with root package name */
            private final SparseBooleanArray f27776V;

            private static SparseArray i0(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    sparseArray2.put(sparseArray.keyAt(i10), new HashMap((Map) sparseArray.valueAt(i10)));
                }
                return sparseArray2;
            }

            private void j0() {
                this.f27760F = true;
                this.f27761G = false;
                this.f27762H = true;
                this.f27763I = false;
                this.f27764J = true;
                this.f27765K = false;
                this.f27766L = false;
                this.f27767M = false;
                this.f27768N = false;
                this.f27769O = true;
                this.f27770P = true;
                this.f27771Q = true;
                this.f27772R = false;
                this.f27773S = true;
                this.f27774T = false;
            }

            @Override // D1.a0.c
            /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
            public a F(D1.Y y10) {
                super.F(y10);
                return this;
            }

            @Override // D1.a0.c
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public e G() {
                return new e(this);
            }

            @Override // D1.a0.c
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public a H() {
                super.H();
                return this;
            }

            protected a k0(a0 a0Var) {
                super.L(a0Var);
                return this;
            }

            @Override // D1.a0.c
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public a M(Set set) {
                super.M(set);
                return this;
            }

            @Override // D1.a0.c
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public a N(int i10, boolean z10) {
                super.N(i10, z10);
                return this;
            }

            public a() {
                this.f27775U = new SparseArray();
                this.f27776V = new SparseBooleanArray();
                j0();
            }

            private a(e eVar) {
                super(eVar);
                this.f27760F = eVar.f27749p0;
                this.f27761G = eVar.f27750q0;
                this.f27762H = eVar.f27751r0;
                this.f27763I = eVar.f27752s0;
                this.f27764J = eVar.f27753t0;
                this.f27765K = eVar.f27754u0;
                this.f27766L = eVar.f27755v0;
                this.f27767M = eVar.f27756w0;
                this.f27768N = eVar.f27757x0;
                this.f27769O = eVar.f27758y0;
                this.f27770P = eVar.f27759z0;
                this.f27771Q = eVar.f27743A0;
                this.f27772R = eVar.f27744B0;
                this.f27773S = eVar.f27745C0;
                this.f27774T = eVar.f27746D0;
                this.f27775U = i0(eVar.f27747E0);
                this.f27776V = eVar.f27748F0.clone();
            }
        }

        static {
            e eVarG = new a().G();
            f27722G0 = eVarG;
            f27723H0 = eVarG;
            f27724I0 = Y.G0(1000);
            f27725J0 = Y.G0(1001);
            f27726K0 = Y.G0(1002);
            f27727L0 = Y.G0(1003);
            f27728M0 = Y.G0(1004);
            f27729N0 = Y.G0(1005);
            f27730O0 = Y.G0(1006);
            f27731P0 = Y.G0(1007);
            f27732Q0 = Y.G0(1008);
            f27733R0 = Y.G0(1009);
            f27734S0 = Y.G0(1010);
            f27735T0 = Y.G0(1011);
            f27736U0 = Y.G0(1012);
            f27737V0 = Y.G0(1013);
            f27738W0 = Y.G0(1014);
            f27739X0 = Y.G0(1015);
            f27740Y0 = Y.G0(1016);
            f27741Z0 = Y.G0(1017);
            f27742a1 = Y.G0(1018);
        }

        private static boolean N(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean O(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !P((Map) sparseArray.valueAt(i10), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean P(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                n0 n0Var = (n0) entry.getKey();
                if (!map2.containsKey(n0Var) || !Objects.equals(entry.getValue(), map2.get(n0Var))) {
                    return false;
                }
            }
            return true;
        }

        private static int[] R(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                iArr[i10] = sparseBooleanArray.keyAt(i10);
            }
            return iArr;
        }

        private static void V(Bundle bundle, SparseArray sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                for (Map.Entry entry : ((Map) sparseArray.valueAt(i10)).entrySet()) {
                    android.support.v4.media.session.b.a(entry.getValue());
                    arrayList2.add((n0) entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(f27734S0, p066e8.f.o(arrayList));
                bundle.putParcelableArrayList(f27735T0, AbstractC0886h.h(arrayList2, new p009a8.e() { // from class: c2.o
                    @Override // p009a8.e
                    public final Object apply(Object obj) {
                        return ((n0) obj).e();
                    }
                }));
                bundle.putSparseParcelableArray(f27736U0, AbstractC0886h.j(sparseArray2, new p009a8.e() { // from class: c2.p
                    @Override // p009a8.e
                    public final Object apply(Object obj) {
                        b.a(obj);
                        throw null;
                    }
                }));
            }
        }

        @Override // D1.a0
        public Bundle K() {
            Bundle bundleK = super.K();
            bundleK.putBoolean(f27724I0, this.f27749p0);
            bundleK.putBoolean(f27725J0, this.f27750q0);
            bundleK.putBoolean(f27726K0, this.f27751r0);
            bundleK.putBoolean(f27738W0, this.f27752s0);
            bundleK.putBoolean(f27727L0, this.f27753t0);
            bundleK.putBoolean(f27728M0, this.f27754u0);
            bundleK.putBoolean(f27729N0, this.f27755v0);
            bundleK.putBoolean(f27730O0, this.f27756w0);
            bundleK.putBoolean(f27739X0, this.f27757x0);
            bundleK.putBoolean(f27742a1, this.f27758y0);
            bundleK.putBoolean(f27740Y0, this.f27759z0);
            bundleK.putBoolean(f27731P0, this.f27743A0);
            bundleK.putBoolean(f27732Q0, this.f27744B0);
            bundleK.putBoolean(f27733R0, this.f27745C0);
            bundleK.putBoolean(f27741Z0, this.f27746D0);
            V(bundleK, this.f27747E0);
            bundleK.putIntArray(f27737V0, R(this.f27748F0));
            return bundleK;
        }

        @Override // D1.a0
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public a I() {
            return new a();
        }

        public boolean S(int i10) {
            return this.f27748F0.get(i10);
        }

        public f T(int i10, n0 n0Var) {
            Map map = (Map) this.f27747E0.get(i10);
            if (map != null) {
                android.support.v4.media.session.b.a(map.get(n0Var));
            }
            return null;
        }

        public boolean U(int i10, n0 n0Var) {
            Map map = (Map) this.f27747E0.get(i10);
            return map != null && map.containsKey(n0Var);
        }

        @Override // D1.a0
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (super.equals(eVar) && this.f27749p0 == eVar.f27749p0 && this.f27750q0 == eVar.f27750q0 && this.f27751r0 == eVar.f27751r0 && this.f27752s0 == eVar.f27752s0 && this.f27753t0 == eVar.f27753t0 && this.f27754u0 == eVar.f27754u0 && this.f27755v0 == eVar.f27755v0 && this.f27756w0 == eVar.f27756w0 && this.f27757x0 == eVar.f27757x0 && this.f27758y0 == eVar.f27758y0 && this.f27759z0 == eVar.f27759z0 && this.f27743A0 == eVar.f27743A0 && this.f27744B0 == eVar.f27744B0 && this.f27745C0 == eVar.f27745C0 && this.f27746D0 == eVar.f27746D0 && N(this.f27748F0, eVar.f27748F0) && O(this.f27747E0, eVar.f27747E0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // D1.a0
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f27749p0 ? 1 : 0)) * 31) + (this.f27750q0 ? 1 : 0)) * 31) + (this.f27751r0 ? 1 : 0)) * 31) + (this.f27752s0 ? 1 : 0)) * 31) + (this.f27753t0 ? 1 : 0)) * 31) + (this.f27754u0 ? 1 : 0)) * 31) + (this.f27755v0 ? 1 : 0)) * 31) + (this.f27756w0 ? 1 : 0)) * 31) + (this.f27757x0 ? 1 : 0)) * 31) + (this.f27758y0 ? 1 : 0)) * 31) + (this.f27759z0 ? 1 : 0)) * 31) + (this.f27743A0 ? 1 : 0)) * 31) + (this.f27744B0 ? 1 : 0)) * 31) + (this.f27745C0 ? 1 : 0)) * 31) + (this.f27746D0 ? 1 : 0);
        }

        private e(a aVar) {
            super(aVar);
            this.f27749p0 = aVar.f27760F;
            this.f27750q0 = aVar.f27761G;
            this.f27751r0 = aVar.f27762H;
            this.f27752s0 = aVar.f27763I;
            this.f27753t0 = aVar.f27764J;
            this.f27754u0 = aVar.f27765K;
            this.f27755v0 = aVar.f27766L;
            this.f27756w0 = aVar.f27767M;
            this.f27757x0 = aVar.f27768N;
            this.f27758y0 = aVar.f27769O;
            this.f27759z0 = aVar.f27770P;
            this.f27743A0 = aVar.f27771Q;
            this.f27744B0 = aVar.f27772R;
            this.f27745C0 = aVar.f27773S;
            this.f27746D0 = aVar.f27774T;
            this.f27747E0 = aVar.f27775U;
            this.f27748F0 = aVar.f27776V;
        }
    }

    public static final class f {
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Spatializer f27777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f27779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Spatializer$OnSpatializerStateChangedListener f27780d;

        class a implements Spatializer$OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f27781a;

            a(n nVar) {
                this.f27781a = nVar;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
                this.f27781a.S();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
                this.f27781a.S();
            }
        }

        public g(Context context, n nVar, Boolean bool) {
            AudioManager audioManagerC = context == null ? null : E1.m.c(context);
            if (audioManagerC == null || (bool != null && bool.booleanValue())) {
                this.f27777a = null;
                this.f27778b = false;
                this.f27779c = null;
                this.f27780d = null;
                return;
            }
            Spatializer spatializer = audioManagerC.getSpatializer();
            this.f27777a = spatializer;
            this.f27778b = spatializer.getImmersiveAudioLevel() != 0;
            a aVar = new a(nVar);
            this.f27780d = aVar;
            Handler handler = new Handler((Looper) AbstractC0879a.i(Looper.myLooper()));
            this.f27779c = handler;
            Objects.requireNonNull(handler);
            spatializer.addOnSpatializerStateChangedListener(new V(handler), aVar);
        }

        public boolean a(C0720b c0720b, C0739v c0739v) {
            int i10;
            if (Objects.equals(c0739v.f3357o, "audio/eac3-joc")) {
                i10 = c0739v.f3332G;
                if (i10 == 16) {
                    i10 = 12;
                }
            } else if (Objects.equals(c0739v.f3357o, "audio/iamf")) {
                i10 = c0739v.f3332G;
                if (i10 == -1) {
                    i10 = 6;
                }
            } else if (Objects.equals(c0739v.f3357o, "audio/ac4")) {
                i10 = c0739v.f3332G;
                if (i10 == 18 || i10 == 21) {
                    i10 = 24;
                }
            } else {
                i10 = c0739v.f3332G;
            }
            int iP = Y.P(i10);
            if (iP == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iP);
            int i11 = c0739v.f3333H;
            if (i11 != -1) {
                channelMask.setSampleRate(i11);
            }
            return u.a(AbstractC0879a.e(this.f27777a)).canBeSpatialized(c0720b.b().f3202a, channelMask.build());
        }

        public boolean b() {
            return u.a(AbstractC0879a.e(this.f27777a)).isAvailable();
        }

        public boolean c() {
            return u.a(AbstractC0879a.e(this.f27777a)).isEnabled();
        }

        public boolean d() {
            return this.f27778b;
        }

        public void e() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
            Spatializer spatializer = this.f27777a;
            if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.f27780d) == null || this.f27779c == null) {
                return;
            }
            spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            this.f27779c.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class h extends i implements Comparable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final int f27783A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final int f27784B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final boolean f27785C;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f27786u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f27787v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f27788w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f27789x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final int f27790y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final int f27791z;

        public h(int i10, X x10, int i11, e eVar, int i12, String str, String str2) {
            int iH;
            super(i10, x10, i11);
            int i13 = 0;
            this.f27787v = O0.l(i12, false);
            int i14 = this.f27795t.f3347e & (~eVar.f3145y);
            this.f27788w = (i14 & 1) != 0;
            this.f27789x = (i14 & 2) != 0;
            AbstractC1937u abstractC1937uG = str2 != null ? AbstractC1937u.G(str2) : eVar.f3142v.isEmpty() ? AbstractC1937u.G("") : eVar.f3142v;
            int i15 = 0;
            while (true) {
                if (i15 >= abstractC1937uG.size()) {
                    i15 = Integer.MAX_VALUE;
                    iH = 0;
                    break;
                } else {
                    iH = n.H(this.f27795t, (String) abstractC1937uG.get(i15), eVar.f3146z);
                    if (iH > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f27790y = i15;
            this.f27791z = iH;
            int iL = n.L(this.f27795t.f3348f, str2 != null ? 1088 : eVar.f3143w);
            this.f27783A = iL;
            this.f27785C = (1088 & this.f27795t.f3348f) != 0;
            int iH2 = n.H(this.f27795t, str, n.U(str) == null);
            this.f27784B = iH2;
            boolean z10 = iH > 0 || (eVar.f3142v.isEmpty() && iL > 0) || this.f27788w || (this.f27789x && iH2 > 0);
            if (O0.l(i12, eVar.f27743A0) && z10) {
                i13 = 1;
            }
            this.f27786u = i13;
        }

        public static int g(List list, List list2) {
            return ((h) list.get(0)).compareTo((h) list2.get(0));
        }

        public static AbstractC1937u j(int i10, X x10, e eVar, int[] iArr, String str, String str2) {
            AbstractC1937u.a aVarS = AbstractC1937u.s();
            for (int i11 = 0; i11 < x10.f3037a; i11++) {
                aVarS.a(new h(i10, x10, i11, eVar, iArr[i11], str, str2));
            }
            return aVarS.k();
        }

        @Override // c2.n.i
        public int a() {
            return this.f27786u;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            AbstractC1930m abstractC1930mD = AbstractC1930m.j().g(this.f27787v, hVar.f27787v).f(Integer.valueOf(this.f27790y), Integer.valueOf(hVar.f27790y), K.c().e()).d(this.f27791z, hVar.f27791z).d(this.f27783A, hVar.f27783A).g(this.f27788w, hVar.f27788w).f(Boolean.valueOf(this.f27789x), Boolean.valueOf(hVar.f27789x), this.f27791z == 0 ? K.c() : K.c().e()).d(this.f27784B, hVar.f27784B);
            if (this.f27783A == 0) {
                abstractC1930mD = abstractC1930mD.h(this.f27785C, hVar.f27785C);
            }
            return abstractC1930mD.i();
        }

        @Override // c2.n.i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean f(h hVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class i {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f27792q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final X f27793r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f27794s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final C0739v f27795t;

        public interface a {
            List a(int i10, X x10, int[] iArr);
        }

        public i(int i10, X x10, int i11) {
            this.f27792q = i10;
            this.f27793r = x10;
            this.f27794s = i11;
            this.f27795t = x10.c(i11);
        }

        public abstract int a();

        public abstract boolean f(i iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class j extends i {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final int f27796A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final int f27797B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final int f27798C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private final int f27799D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private final int f27800E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private final boolean f27801F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private final int f27802G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private final boolean f27803H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final int f27804I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private final boolean f27805J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private final boolean f27806K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private final int f27807L;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f27808u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final e f27809v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f27810w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f27811x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f27812y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final int f27813z;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public j(int i10, X x10, int i11, e eVar, int i12, String str, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            int i14;
            int iH;
            C0739v c0739v;
            int i15;
            int i16;
            int i17;
            C0739v c0739v2;
            int i18;
            int i19;
            int i20;
            super(i10, x10, i11);
            this.f27809v = eVar;
            int i21 = eVar.f27751r0 ? 24 : 16;
            this.f27803H = eVar.f27750q0 && (i13 & i21) != 0;
            if (!z10 || (((i18 = (c0739v2 = this.f27795t).f3364v) != -1 && i18 > eVar.f3121a) || ((i19 = c0739v2.f3365w) != -1 && i19 > eVar.f3122b))) {
                z11 = false;
            } else {
                float f10 = c0739v2.f3368z;
                if ((f10 == -1.0f || f10 <= eVar.f3123c) && ((i20 = c0739v2.f3352j) == -1 || i20 <= eVar.f3124d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f27808u = z11;
            if (!z10 || (((i15 = (c0739v = this.f27795t).f3364v) != -1 && i15 < eVar.f3125e) || ((i16 = c0739v.f3365w) != -1 && i16 < eVar.f3126f))) {
                z12 = false;
            } else {
                float f11 = c0739v.f3368z;
                if ((f11 == -1.0f || f11 >= eVar.f3127g) && ((i17 = c0739v.f3352j) == -1 || i17 >= eVar.f3128h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f27810w = z12;
            this.f27811x = O0.l(i12, false);
            C0739v c0739v3 = this.f27795t;
            float f12 = c0739v3.f3368z;
            this.f27812y = f12 != -1.0f && f12 >= 10.0f;
            this.f27813z = c0739v3.f3352j;
            this.f27796A = c0739v3.g();
            int i22 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i22 >= eVar.f3134n.size()) {
                    i22 = Integer.MAX_VALUE;
                    iH = 0;
                    break;
                } else {
                    iH = n.H(this.f27795t, (String) eVar.f3134n.get(i22), false);
                    if (iH > 0) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            this.f27798C = i22;
            this.f27799D = iH;
            this.f27800E = n.L(this.f27795t.f3348f, eVar.f3135o);
            int i23 = this.f27795t.f3348f;
            this.f27801F = i23 == 0 || (i23 & 1) != 0;
            this.f27802G = n.H(this.f27795t, str, n.U(str) == null);
            for (int i24 = 0; i24 < eVar.f3133m.size(); i24++) {
                String str2 = this.f27795t.f3357o;
                if (str2 != null && str2.equals(eVar.f3133m.get(i24))) {
                    i14 = i24;
                    break;
                }
            }
            this.f27797B = i14;
            this.f27805J = O0.k(i12) == 128;
            this.f27806K = O0.E(i12) == 64;
            this.f27807L = n.M(this.f27795t.f3357o);
            this.f27804I = o(i12, i21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int j(j jVar, j jVar2) {
            AbstractC1930m abstractC1930mG = AbstractC1930m.j().g(jVar.f27811x, jVar2.f27811x).f(Integer.valueOf(jVar.f27798C), Integer.valueOf(jVar2.f27798C), K.c().e()).d(jVar.f27799D, jVar2.f27799D).d(jVar.f27800E, jVar2.f27800E).g(jVar.f27801F, jVar2.f27801F).d(jVar.f27802G, jVar2.f27802G).g(jVar.f27812y, jVar2.f27812y).g(jVar.f27808u, jVar2.f27808u).g(jVar.f27810w, jVar2.f27810w).f(Integer.valueOf(jVar.f27797B), Integer.valueOf(jVar2.f27797B), K.c().e()).g(jVar.f27805J, jVar2.f27805J).g(jVar.f27806K, jVar2.f27806K);
            if (jVar.f27805J && jVar.f27806K) {
                abstractC1930mG = abstractC1930mG.d(jVar.f27807L, jVar2.f27807L);
            }
            return abstractC1930mG.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int l(j jVar, j jVar2) {
            K kE = (jVar.f27808u && jVar.f27811x) ? n.f27689l : n.f27689l.e();
            AbstractC1930m abstractC1930mJ = AbstractC1930m.j();
            if (jVar.f27809v.f3117B) {
                abstractC1930mJ = abstractC1930mJ.f(Integer.valueOf(jVar.f27813z), Integer.valueOf(jVar2.f27813z), n.f27689l.e());
            }
            return abstractC1930mJ.f(Integer.valueOf(jVar.f27796A), Integer.valueOf(jVar2.f27796A), kE).f(Integer.valueOf(jVar.f27813z), Integer.valueOf(jVar2.f27813z), kE).i();
        }

        public static int m(List list, List list2) {
            return AbstractC1930m.j().f((j) Collections.max(list, new Comparator() { // from class: c2.y
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: c2.y
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: c2.y
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.j((n.j) obj, (n.j) obj2);
                }
            }).d(list.size(), list2.size()).f((j) Collections.max(list, new Comparator() { // from class: c2.z
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.l((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: c2.z
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.l((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: c2.z
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.l((n.j) obj, (n.j) obj2);
                }
            }).i();
        }

        public static AbstractC1937u n(int i10, X x10, e eVar, int[] iArr, String str, int i11, Point point) {
            int I10 = n.I(x10, point != null ? point.x : eVar.f3129i, point != null ? point.y : eVar.f3130j, eVar.f3132l);
            AbstractC1937u.a aVarS = AbstractC1937u.s();
            for (int i12 = 0; i12 < x10.f3037a; i12++) {
                int iG = x10.c(i12).g();
                aVarS.a(new j(i10, x10, i12, eVar, iArr[i12], str, i11, I10 == Integer.MAX_VALUE || (iG != -1 && iG <= I10)));
            }
            return aVarS.k();
        }

        private int o(int i10, int i11) {
            if ((this.f27795t.f3348f & 16384) != 0 || !O0.l(i10, this.f27809v.f27743A0)) {
                return 0;
            }
            if (!this.f27808u && !this.f27809v.f27749p0) {
                return 0;
            }
            if (!O0.l(i10, false) || !this.f27810w || !this.f27808u || this.f27795t.f3352j == -1) {
                return 1;
            }
            e eVar = this.f27809v;
            return (eVar.f3118C || eVar.f3117B || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // c2.n.i
        public int a() {
            return this.f27804I;
        }

        @Override // c2.n.i
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public boolean f(j jVar) {
            if (!this.f27803H && !Objects.equals(this.f27795t.f3357o, jVar.f27795t.f3357o)) {
                return false;
            }
            if (this.f27809v.f27752s0) {
                return true;
            }
            return this.f27805J == jVar.f27805J && this.f27806K == jVar.f27806K;
        }
    }

    public n(Context context) {
        this(context, new C1958a.b());
    }

    private static void E(D.a aVar, e eVar, A.a[] aVarArr) {
        int iD = aVar.d();
        for (int i10 = 0; i10 < iD; i10++) {
            n0 n0VarF = aVar.f(i10);
            if (eVar.U(i10, n0VarF)) {
                eVar.T(i10, n0VarF);
                aVarArr[i10] = null;
            }
        }
    }

    private static void F(D.a aVar, a0 a0Var, A.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < iD; i10++) {
            G(aVar.f(i10), a0Var, map);
        }
        G(aVar.h(), a0Var, map);
        for (int i11 = 0; i11 < iD; i11++) {
            D1.Y y10 = (D1.Y) map.get(Integer.valueOf(aVar.e(i11)));
            if (y10 != null) {
                aVarArr[i11] = (y10.f3045b.isEmpty() || aVar.f(i11).d(y10.f3044a) == -1) ? null : new A.a(y10.f3044a, p066e8.f.o(y10.f3045b));
            }
        }
    }

    private static void G(n0 n0Var, a0 a0Var, Map map) {
        D1.Y y10;
        for (int i10 = 0; i10 < n0Var.f19435a; i10++) {
            D1.Y y11 = (D1.Y) a0Var.f3119D.get(n0Var.b(i10));
            if (y11 != null && ((y10 = (D1.Y) map.get(Integer.valueOf(y11.b()))) == null || (y10.f3045b.isEmpty() && !y11.f3045b.isEmpty()))) {
                map.put(Integer.valueOf(y11.b()), y11);
            }
        }
    }

    protected static int H(C0739v c0739v, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(c0739v.f3346d)) {
            return 4;
        }
        String strU = U(str);
        String strU2 = U(c0739v.f3346d);
        if (strU2 == null || strU == null) {
            return (z10 && strU2 == null) ? 1 : 0;
        }
        if (strU2.startsWith(strU) || strU.startsWith(strU2)) {
            return 3;
        }
        return Y.u1(strU2, "-")[0].equals(Y.u1(strU, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int I(X x10, int i10, int i11, boolean z10) {
        int i12;
        int i13 = Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < x10.f3037a; i14++) {
                C0739v c0739vC = x10.c(i14);
                int i15 = c0739vC.f3364v;
                if (i15 > 0 && (i12 = c0739vC.f3365w) > 0) {
                    Point pointD = F.d(z10, i10, i11, i15, i12);
                    int i16 = c0739vC.f3364v;
                    int i17 = c0739vC.f3365w;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointD.x * 0.98f)) && i17 >= ((int) (pointD.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    private static String K(Context context) {
        CaptioningManager captioningManager;
        Locale locale;
        if (context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            return null;
        }
        return Y.i0(locale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int L(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int M(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N(C0739v c0739v, e eVar) {
        int i10;
        g gVar;
        g gVar2;
        if (!eVar.f27759z0) {
            return true;
        }
        Boolean bool = this.f27697k;
        if ((bool != null && bool.booleanValue()) || (i10 = c0739v.f3332G) == -1 || i10 <= 2) {
            return true;
        }
        if (!O(c0739v) || (Build.VERSION.SDK_INT >= 32 && (gVar2 = this.f27695i) != null && gVar2.d())) {
            return Build.VERSION.SDK_INT >= 32 && (gVar = this.f27695i) != null && gVar.d() && this.f27695i.b() && this.f27695i.c() && this.f27695i.a(this.f27696j, c0739v);
        }
        return true;
    }

    private static boolean O(C0739v c0739v) {
        String str = c0739v.f3357o;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean P(C0739v c0739v) {
        String str = c0739v.f3357o;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac4":
            case "audio/iamf":
                return true;
            default:
                return false;
        }
    }

    private static void Q(e eVar, D.a aVar, int[][][] iArr, J[] jArr, A[] aArr) {
        int i10 = -1;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < aVar.d(); i12++) {
            int iE = aVar.e(i12);
            A a10 = aArr[i12];
            if (iE != 1 && a10 != null) {
                return;
            }
            if (iE == 1 && a10 != null && a10.length() == 1) {
                if (V(eVar, iArr[i12][aVar.f(i12).d(a10.l())][a10.f(0)], a10.p())) {
                    i11++;
                    i10 = i12;
                }
            }
        }
        if (i11 == 1) {
            int i13 = eVar.f3141u.f3152b ? 1 : 2;
            J j10 = jArr[i10];
            if (j10 != null && j10.f8473b) {
                z10 = true;
            }
            jArr[i10] = new J(i13, z10);
        }
    }

    private static void R(D.a aVar, int[][][] iArr, J[] jArr, A[] aArr) {
        boolean z10;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            if (i12 >= aVar.d()) {
                z10 = true;
                break;
            }
            int iE = aVar.e(i12);
            A a10 = aArr[i12];
            if ((iE == 1 || iE == 2) && a10 != null && W(iArr[i12], aVar.f(i12), a10)) {
                if (iE == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
            i12++;
        }
        if (z10 && ((i11 == -1 || i10 == -1) ? false : true)) {
            J j10 = new J(0, true);
            jArr[i11] = j10;
            jArr[i10] = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        boolean z10;
        g gVar;
        synchronized (this.f27690d) {
            try {
                z10 = this.f27693g.f27759z0 && Build.VERSION.SDK_INT >= 32 && (gVar = this.f27695i) != null && gVar.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            f();
        }
    }

    private void T(N0 n10) {
        boolean z10;
        synchronized (this.f27690d) {
            z10 = this.f27693g.f27746D0;
        }
        if (z10) {
            g(n10);
        }
    }

    protected static String U(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean V(e eVar, int i10, C0739v c0739v) {
        if (O0.x(i10) == 0) {
            return false;
        }
        if (eVar.f3141u.f3153c && (O0.x(i10) & 2048) == 0) {
            return false;
        }
        if (eVar.f3141u.f3152b) {
            boolean z10 = (c0739v.f3335J == 0 && c0739v.f3336K == 0) ? false : true;
            boolean z11 = (O0.x(i10) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0;
            if (z10 && !z11) {
                return false;
            }
        }
        return true;
    }

    private static boolean W(int[][] iArr, n0 n0Var, A a10) {
        if (a10 == null) {
            return false;
        }
        int iD = n0Var.d(a10.l());
        for (int i10 = 0; i10 < a10.length(); i10++) {
            if (O0.q(iArr[iD][a10.f(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private Pair c0(int i10, D.a aVar, int[][][] iArr, i.a aVar2, Comparator comparator) {
        int i11;
        RandomAccess randomAccessG;
        D.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iD = aVar3.d();
        int i12 = 0;
        while (i12 < iD) {
            if (i10 == aVar3.e(i12)) {
                n0 n0VarF = aVar3.f(i12);
                for (int i13 = 0; i13 < n0VarF.f19435a; i13++) {
                    X xB = n0VarF.b(i13);
                    List listA = aVar2.a(i12, xB, iArr[i12][i13]);
                    boolean[] zArr = new boolean[xB.f3037a];
                    int i14 = 0;
                    while (i14 < xB.f3037a) {
                        i iVar = (i) listA.get(i14);
                        int iA = iVar.a();
                        if (zArr[i14] || iA == 0) {
                            i11 = iD;
                        } else {
                            if (iA == 1) {
                                randomAccessG = AbstractC1937u.G(iVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(iVar);
                                int i15 = i14 + 1;
                                while (i15 < xB.f3037a) {
                                    i iVar2 = (i) listA.get(i15);
                                    int i16 = iD;
                                    if (iVar2.a() == 2 && iVar.f(iVar2)) {
                                        arrayList2.add(iVar2);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    iD = i16;
                                }
                                randomAccessG = arrayList2;
                            }
                            i11 = iD;
                            arrayList.add(randomAccessG);
                        }
                        i14++;
                        iD = i11;
                    }
                }
            }
            i12++;
            aVar3 = aVar;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((i) list.get(i17)).f27794s;
        }
        i iVar3 = (i) list.get(0);
        return Pair.create(new A.a(iVar3.f27793r, iArr2), Integer.valueOf(iVar3.f27792q));
    }

    private void e0(e eVar) {
        boolean zEquals;
        AbstractC0879a.e(eVar);
        synchronized (this.f27690d) {
            zEquals = this.f27693g.equals(eVar);
            this.f27693g = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.f27759z0 && this.f27691e == null) {
            AbstractC0899v.i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        f();
    }

    public static /* synthetic */ List r(final n nVar, final e eVar, boolean z10, int[] iArr, int i10, X x10, int[] iArr2) {
        nVar.getClass();
        return b.j(i10, x10, eVar, iArr2, z10, new m() { // from class: c2.m
            @Override // p009a8.m
            public final boolean apply(Object obj) {
                return this.f27687q.N((C0739v) obj, eVar);
            }
        }, iArr[i10]);
    }

    public static /* synthetic */ int v(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    @Override // p031c2.G
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public e c() {
        e eVar;
        synchronized (this.f27690d) {
            eVar = this.f27693g;
        }
        return eVar;
    }

    protected A.a[] X(D.a aVar, int[][][] iArr, int[] iArr2, e eVar) {
        String str;
        int iD = aVar.d();
        A.a[] aVarArr = new A.a[iD];
        Pair pairY = Y(aVar, iArr, iArr2, eVar);
        if (pairY != null) {
            aVarArr[((Integer) pairY.second).intValue()] = (A.a) pairY.first;
        }
        if (pairY == null) {
            str = null;
        } else {
            Object obj = pairY.first;
            str = ((A.a) obj).f27620a.c(((A.a) obj).f27621b[0]).f3346d;
        }
        Pair pairD0 = d0(aVar, iArr, iArr2, eVar, str);
        String str2 = str;
        Pair pairZ = (eVar.f3116A || pairD0 == null) ? Z(aVar, iArr, eVar) : null;
        if (pairZ != null) {
            aVarArr[((Integer) pairZ.second).intValue()] = (A.a) pairZ.first;
        } else if (pairD0 != null) {
            aVarArr[((Integer) pairD0.second).intValue()] = (A.a) pairD0.first;
        }
        Pair pairB0 = b0(aVar, iArr, eVar, str2);
        if (pairB0 != null) {
            aVarArr[((Integer) pairB0.second).intValue()] = (A.a) pairB0.first;
        }
        for (int i10 = 0; i10 < iD; i10++) {
            int iE = aVar.e(i10);
            if (iE != 2 && iE != 1 && iE != 3 && iE != 4) {
                aVarArr[i10] = a0(iE, aVar.f(i10), iArr[i10], eVar);
            }
        }
        return aVarArr;
    }

    protected Pair Y(D.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) {
        final boolean z10 = false;
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            if (2 == aVar.e(i10) && aVar.f(i10).f19435a > 0) {
                z10 = true;
                break;
            }
        }
        return c0(1, aVar, iArr, new i.a() { // from class: c2.i
            @Override // c2.n.i.a
            public final List a(int i11, X x10, int[] iArr3) {
                return n.r(this.f27680a, eVar, z10, iArr2, i11, x10, iArr3);
            }
        }, new Comparator() { // from class: c2.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.b.g((List) obj, (List) obj2);
            }
        });
    }

    protected Pair Z(D.a aVar, int[][][] iArr, final e eVar) {
        if (eVar.f3141u.f3151a == 2) {
            return null;
        }
        return c0(4, aVar, iArr, new i.a() { // from class: c2.e
            @Override // c2.n.i.a
            public final List a(int i10, X x10, int[] iArr2) {
                return n.c.j(i10, x10, eVar, iArr2);
            }
        }, new Comparator() { // from class: c2.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.c.g((List) obj, (List) obj2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.O0.a
    public void a(N0 n10) {
        T(n10);
    }

    protected A.a a0(int i10, n0 n0Var, int[][] iArr, e eVar) {
        if (eVar.f3141u.f3151a == 2) {
            return null;
        }
        int i11 = 0;
        X x10 = null;
        d dVar = null;
        for (int i12 = 0; i12 < n0Var.f19435a; i12++) {
            X xB = n0Var.b(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < xB.f3037a; i13++) {
                if (O0.l(iArr2[i13], eVar.f27743A0)) {
                    d dVar2 = new d(xB.c(i13), iArr2[i13]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        x10 = xB;
                        i11 = i13;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (x10 == null) {
            return null;
        }
        return new A.a(x10, i11);
    }

    protected Pair b0(D.a aVar, int[][][] iArr, final e eVar, final String str) {
        if (eVar.f3141u.f3151a == 2) {
            return null;
        }
        final String strK = eVar.f3144x ? K(this.f27691e) : null;
        return c0(3, aVar, iArr, new i.a() { // from class: c2.k
            @Override // c2.n.i.a
            public final List a(int i10, X x10, int[] iArr2) {
                return n.h.j(i10, x10, eVar, iArr2, str, strK);
            }
        }, new Comparator() { // from class: c2.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.h.g((List) obj, (List) obj2);
            }
        });
    }

    protected Pair d0(D.a aVar, int[][][] iArr, final int[] iArr2, final e eVar, final String str) {
        Context context;
        final Point pointZ = null;
        if (eVar.f3141u.f3151a == 2) {
            return null;
        }
        if (eVar.f3131k && (context = this.f27691e) != null) {
            pointZ = Y.Z(context);
        }
        return c0(2, aVar, iArr, new i.a() { // from class: c2.g
            @Override // c2.n.i.a
            public final List a(int i10, X x10, int[] iArr3) {
                return n.j.n(i10, x10, eVar, iArr3, str, iArr2[i10], pointZ);
            }
        }, new Comparator() { // from class: c2.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.j.m((List) obj, (List) obj2);
            }
        });
    }

    @Override // p031c2.G
    public boolean h() {
        return true;
    }

    @Override // p031c2.G
    public void j() {
        g gVar;
        synchronized (this.f27690d) {
            try {
                Thread thread = this.f27694h;
                if (thread != null) {
                    AbstractC0879a.h(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (gVar = this.f27695i) != null) {
            gVar.e();
            this.f27695i = null;
        }
        super.j();
    }

    @Override // p031c2.G
    public void l(C0720b c0720b) {
        if (this.f27696j.equals(c0720b)) {
            return;
        }
        this.f27696j = c0720b;
        S();
    }

    @Override // p031c2.G
    public void m(a0 a0Var) {
        if (a0Var instanceof e) {
            e0((e) a0Var);
        }
        e0(new e.a().k0(a0Var).G());
    }

    @Override // p031c2.D
    protected final Pair q(D.a aVar, int[][][] iArr, int[] iArr2, D.b bVar, D1.V v10) {
        e eVar;
        Context context;
        synchronized (this.f27690d) {
            this.f27694h = Thread.currentThread();
            eVar = this.f27693g;
        }
        if (this.f27697k == null && (context = this.f27691e) != null) {
            this.f27697k = Boolean.valueOf(Y.O0(context));
        }
        if (eVar.f27759z0 && Build.VERSION.SDK_INT >= 32 && this.f27695i == null) {
            this.f27695i = new g(this.f27691e, this, this.f27697k);
        }
        int iD = aVar.d();
        A.a[] aVarArrX = X(aVar, iArr, iArr2, eVar);
        F(aVar, eVar, aVarArrX);
        E(aVar, eVar, aVarArrX);
        for (int i10 = 0; i10 < iD; i10++) {
            int iE = aVar.e(i10);
            if (eVar.S(i10) || eVar.f3120E.contains(Integer.valueOf(iE))) {
                aVarArrX[i10] = null;
            }
        }
        A[] aArrA = this.f27692f.a(aVarArrX, b(), bVar, v10);
        J[] jArr = new J[iD];
        for (int i11 = 0; i11 < iD; i11++) {
            jArr[i11] = (eVar.S(i11) || eVar.f3120E.contains(Integer.valueOf(aVar.e(i11))) || (aVar.e(i11) != -2 && aArrA[i11] == null)) ? null : J.f8471c;
        }
        if (eVar.f27744B0) {
            R(aVar, iArr, jArr, aArrA);
        }
        if (eVar.f3141u.f3151a != 0) {
            Q(eVar, aVar, iArr, jArr, aArrA);
        }
        return Pair.create(jArr, aArrA);
    }

    public n(Context context, A.b bVar) {
        this(context, e.f27722G0, bVar);
    }

    public n(Context context, a0 a0Var, A.b bVar) {
        this(a0Var, bVar, context);
    }

    private n(a0 a0Var, A.b bVar, Context context) {
        this.f27690d = new Object();
        this.f27691e = context != null ? context.getApplicationContext() : null;
        this.f27692f = bVar;
        if (a0Var instanceof e) {
            this.f27693g = (e) a0Var;
        } else {
            this.f27693g = e.f27722G0.I().k0(a0Var).G();
        }
        this.f27696j = C0720b.f3188h;
        if (this.f27693g.f27759z0 && context == null) {
            AbstractC0899v.i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Override // p031c2.G
    public O0.a d() {
        return this;
    }
}
