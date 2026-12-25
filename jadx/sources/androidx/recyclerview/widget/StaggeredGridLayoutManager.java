package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.z.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private BitSet f25741B;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f25746G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f25747H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private e f25748I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f25749J;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int[] f25754O;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f25757t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f25758u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    i f25759v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f25760w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f25761x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.recyclerview.widget.f f25762y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25756s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f25763z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f25740A = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f25742C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f25743D = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    d f25744E = new d();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f25745F = 2;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Rect f25750K = new Rect();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final b f25751L = new b();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f25752M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f25753N = true;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Runnable f25755P = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.W1();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f25767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f25768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f25769e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f25770f;

        b() {
            c();
        }

        void a() {
            this.f25766b = this.f25767c ? StaggeredGridLayoutManager.this.f25758u.i() : StaggeredGridLayoutManager.this.f25758u.m();
        }

        void b(int i10) {
            if (this.f25767c) {
                this.f25766b = StaggeredGridLayoutManager.this.f25758u.i() - i10;
            } else {
                this.f25766b = StaggeredGridLayoutManager.this.f25758u.m() + i10;
            }
        }

        void c() {
            this.f25765a = -1;
            this.f25766b = Integer.MIN_VALUE;
            this.f25767c = false;
            this.f25768d = false;
            this.f25769e = false;
            int[] iArr = this.f25770f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f25770f;
            if (iArr == null || iArr.length < length) {
                this.f25770f = new int[StaggeredGridLayoutManager.this.f25757t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f25770f[i10] = fVarArr[i10].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f25772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f25773f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean e() {
            return this.f25773f;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f25780q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f25781r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f25782s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int[] f25783t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f25784u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int[] f25785v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        List f25786w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f25787x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f25788y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f25789z;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        void a() {
            this.f25783t = null;
            this.f25782s = 0;
            this.f25780q = -1;
            this.f25781r = -1;
        }

        void b() {
            this.f25783t = null;
            this.f25782s = 0;
            this.f25784u = 0;
            this.f25785v = null;
            this.f25786w = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f25780q);
            parcel.writeInt(this.f25781r);
            parcel.writeInt(this.f25782s);
            if (this.f25782s > 0) {
                parcel.writeIntArray(this.f25783t);
            }
            parcel.writeInt(this.f25784u);
            if (this.f25784u > 0) {
                parcel.writeIntArray(this.f25785v);
            }
            parcel.writeInt(this.f25787x ? 1 : 0);
            parcel.writeInt(this.f25788y ? 1 : 0);
            parcel.writeInt(this.f25789z ? 1 : 0);
            parcel.writeList(this.f25786w);
        }

        e(Parcel parcel) {
            this.f25780q = parcel.readInt();
            this.f25781r = parcel.readInt();
            int i10 = parcel.readInt();
            this.f25782s = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f25783t = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f25784u = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f25785v = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f25787x = parcel.readInt() == 1;
            this.f25788y = parcel.readInt() == 1;
            this.f25789z = parcel.readInt() == 1;
            this.f25786w = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f25782s = eVar.f25782s;
            this.f25780q = eVar.f25780q;
            this.f25781r = eVar.f25781r;
            this.f25783t = eVar.f25783t;
            this.f25784u = eVar.f25784u;
            this.f25785v = eVar.f25785v;
            this.f25787x = eVar.f25787x;
            this.f25788y = eVar.f25788y;
            this.f25789z = eVar.f25789z;
            this.f25786w = eVar.f25786w;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList f25790a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25791b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25792c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25793d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f25794e;

        f(int i10) {
            this.f25794e = i10;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f25772e = this;
            this.f25790a.add(view);
            this.f25792c = Integer.MIN_VALUE;
            if (this.f25790a.size() == 1) {
                this.f25791b = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f25793d += StaggeredGridLayoutManager.this.f25758u.e(view);
            }
        }

        void b(boolean z10, int i10) {
            int iL = z10 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iL >= StaggeredGridLayoutManager.this.f25758u.i()) {
                if (z10 || iL <= StaggeredGridLayoutManager.this.f25758u.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iL += i10;
                    }
                    this.f25792c = iL;
                    this.f25791b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList arrayList = this.f25790a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f25792c = StaggeredGridLayoutManager.this.f25758u.d(view);
            if (cVarN.f25773f && (aVarF = StaggeredGridLayoutManager.this.f25744E.f(cVarN.a())) != null && aVarF.f25777r == 1) {
                this.f25792c += aVarF.a(this.f25794e);
            }
        }

        void d() {
            d.a aVarF;
            View view = (View) this.f25790a.get(0);
            c cVarN = n(view);
            this.f25791b = StaggeredGridLayoutManager.this.f25758u.g(view);
            if (cVarN.f25773f && (aVarF = StaggeredGridLayoutManager.this.f25744E.f(cVarN.a())) != null && aVarF.f25777r == -1) {
                this.f25791b -= aVarF.a(this.f25794e);
            }
        }

        void e() {
            this.f25790a.clear();
            q();
            this.f25793d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f25763z ? i(this.f25790a.size() - 1, -1, true) : i(0, this.f25790a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f25763z ? i(0, this.f25790a.size(), true) : i(this.f25790a.size() - 1, -1, true);
        }

        int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iM = StaggeredGridLayoutManager.this.f25758u.m();
            int i12 = StaggeredGridLayoutManager.this.f25758u.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = (View) this.f25790a.get(i10);
                int iG = StaggeredGridLayoutManager.this.f25758u.g(view);
                int iD = StaggeredGridLayoutManager.this.f25758u.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iG >= i12 : iG > i12;
                if (!z12 ? iD > iM : iD >= iM) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iG >= iM && iD <= i12) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                        if (iG < iM || iD > i12) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f25793d;
        }

        int k() {
            int i10 = this.f25792c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f25792c;
        }

        int l(int i10) {
            int i11 = this.f25792c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f25790a.size() == 0) {
                return i10;
            }
            c();
            return this.f25792c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f25790a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f25790a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f25763z && staggeredGridLayoutManager.l0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f25763z && staggeredGridLayoutManager2.l0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f25790a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = (View) this.f25790a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f25763z && staggeredGridLayoutManager3.l0(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f25763z && staggeredGridLayoutManager4.l0(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f25791b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f25791b;
        }

        int p(int i10) {
            int i11 = this.f25791b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f25790a.size() == 0) {
                return i10;
            }
            d();
            return this.f25791b;
        }

        void q() {
            this.f25791b = Integer.MIN_VALUE;
            this.f25792c = Integer.MIN_VALUE;
        }

        void r(int i10) {
            int i11 = this.f25791b;
            if (i11 != Integer.MIN_VALUE) {
                this.f25791b = i11 + i10;
            }
            int i12 = this.f25792c;
            if (i12 != Integer.MIN_VALUE) {
                this.f25792c = i12 + i10;
            }
        }

        void s() {
            int size = this.f25790a.size();
            View view = (View) this.f25790a.remove(size - 1);
            c cVarN = n(view);
            cVarN.f25772e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f25793d -= StaggeredGridLayoutManager.this.f25758u.e(view);
            }
            if (size == 1) {
                this.f25791b = Integer.MIN_VALUE;
            }
            this.f25792c = Integer.MIN_VALUE;
        }

        void t() {
            View view = (View) this.f25790a.remove(0);
            c cVarN = n(view);
            cVarN.f25772e = null;
            if (this.f25790a.size() == 0) {
                this.f25792c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f25793d -= StaggeredGridLayoutManager.this.f25758u.e(view);
            }
            this.f25791b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f25772e = this;
            this.f25790a.add(0, view);
            this.f25791b = Integer.MIN_VALUE;
            if (this.f25790a.size() == 1) {
                this.f25792c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f25793d += StaggeredGridLayoutManager.this.f25758u.e(view);
            }
        }

        void v(int i10) {
            this.f25791b = i10;
            this.f25792c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.p.d dVarM0 = RecyclerView.p.m0(context, attributeSet, i10, i11);
        L2(dVarM0.f25700a);
        N2(dVarM0.f25701b);
        M2(dVarM0.f25702c);
        this.f25762y = new androidx.recyclerview.widget.f();
        e2();
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    private void A2(RecyclerView.v vVar, RecyclerView.A a10, boolean z10) {
        boolean z11;
        e eVar;
        b bVar = this.f25751L;
        if (!(this.f25748I == null && this.f25742C == -1) && a10.b() == 0) {
            o1(vVar);
            bVar.c();
            return;
        }
        boolean z12 = (bVar.f25769e && this.f25742C == -1 && this.f25748I == null) ? false : true;
        if (z12) {
            bVar.c();
            if (this.f25748I != null) {
                R1(bVar);
            } else {
                I2();
                bVar.f25767c = this.f25740A;
            }
            R2(a10, bVar);
            bVar.f25769e = true;
        }
        if (this.f25748I == null && this.f25742C == -1 && (bVar.f25767c != this.f25746G || x2() != this.f25747H)) {
            this.f25744E.b();
            bVar.f25768d = true;
        }
        if (O() > 0 && ((eVar = this.f25748I) == null || eVar.f25782s < 1)) {
            if (bVar.f25768d) {
                for (int i10 = 0; i10 < this.f25756s; i10++) {
                    this.f25757t[i10].e();
                    int i11 = bVar.f25766b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f25757t[i10].v(i11);
                    }
                }
            } else if (z12 || this.f25751L.f25770f == null) {
                for (int i12 = 0; i12 < this.f25756s; i12++) {
                    this.f25757t[i12].b(this.f25740A, bVar.f25766b);
                }
                this.f25751L.d(this.f25757t);
            } else {
                for (int i13 = 0; i13 < this.f25756s; i13++) {
                    f fVar = this.f25757t[i13];
                    fVar.e();
                    fVar.v(this.f25751L.f25770f[i13]);
                }
            }
        }
        B(vVar);
        this.f25762y.f25915a = false;
        this.f25752M = false;
        T2(this.f25759v.n());
        S2(bVar.f25765a, a10);
        if (bVar.f25767c) {
            K2(-1);
            f2(vVar, this.f25762y, a10);
            K2(1);
            androidx.recyclerview.widget.f fVar2 = this.f25762y;
            fVar2.f25917c = bVar.f25765a + fVar2.f25918d;
            f2(vVar, fVar2, a10);
        } else {
            K2(1);
            f2(vVar, this.f25762y, a10);
            K2(-1);
            androidx.recyclerview.widget.f fVar3 = this.f25762y;
            fVar3.f25917c = bVar.f25765a + fVar3.f25918d;
            f2(vVar, fVar3, a10);
        }
        H2();
        if (O() > 0) {
            if (this.f25740A) {
                l2(vVar, a10, true);
                m2(vVar, a10, false);
            } else {
                m2(vVar, a10, true);
                l2(vVar, a10, false);
            }
        }
        if (z10 && !a10.e() && this.f25745F != 0 && O() > 0 && (this.f25752M || v2() != null)) {
            s1(this.f25755P);
            z11 = W1();
        }
        if (a10.e()) {
            this.f25751L.c();
        }
        this.f25746G = bVar.f25767c;
        this.f25747H = x2();
        if (z11) {
            this.f25751L.c();
            A2(vVar, a10, false);
        }
    }

    private boolean B2(int i10) {
        if (this.f25760w == 0) {
            return (i10 == -1) != this.f25740A;
        }
        return ((i10 == -1) == this.f25740A) == x2();
    }

    private void D2(View view) {
        for (int i10 = this.f25756s - 1; i10 >= 0; i10--) {
            this.f25757t[i10].u(view);
        }
    }

    private void E2(RecyclerView.v vVar, androidx.recyclerview.widget.f fVar) {
        int iMin;
        if (!fVar.f25915a || fVar.f25923i) {
            return;
        }
        if (fVar.f25916b == 0) {
            if (fVar.f25919e == -1) {
                F2(vVar, fVar.f25921g);
                return;
            } else {
                G2(vVar, fVar.f25920f);
                return;
            }
        }
        if (fVar.f25919e == -1) {
            int i10 = fVar.f25920f;
            int iQ2 = i10 - q2(i10);
            F2(vVar, iQ2 < 0 ? fVar.f25921g : fVar.f25921g - Math.min(iQ2, fVar.f25916b));
        } else {
            int iR2 = r2(fVar.f25921g) - fVar.f25921g;
            if (iR2 < 0) {
                iMin = fVar.f25920f;
            } else {
                iMin = Math.min(iR2, fVar.f25916b) + fVar.f25920f;
            }
            G2(vVar, iMin);
        }
    }

    private void F2(RecyclerView.v vVar, int i10) {
        for (int iO = O() - 1; iO >= 0; iO--) {
            View viewN = N(iO);
            if (this.f25758u.g(viewN) < i10 || this.f25758u.q(viewN) < i10) {
                return;
            }
            c cVar = (c) viewN.getLayoutParams();
            if (cVar.f25773f) {
                for (int i11 = 0; i11 < this.f25756s; i11++) {
                    if (this.f25757t[i11].f25790a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f25756s; i12++) {
                    this.f25757t[i12].s();
                }
            } else if (cVar.f25772e.f25790a.size() == 1) {
                return;
            } else {
                cVar.f25772e.s();
            }
            q1(viewN, vVar);
        }
    }

    private void G2(RecyclerView.v vVar, int i10) {
        while (O() > 0) {
            View viewN = N(0);
            if (this.f25758u.d(viewN) > i10 || this.f25758u.p(viewN) > i10) {
                return;
            }
            c cVar = (c) viewN.getLayoutParams();
            if (cVar.f25773f) {
                for (int i11 = 0; i11 < this.f25756s; i11++) {
                    if (this.f25757t[i11].f25790a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f25756s; i12++) {
                    this.f25757t[i12].t();
                }
            } else if (cVar.f25772e.f25790a.size() == 1) {
                return;
            } else {
                cVar.f25772e.t();
            }
            q1(viewN, vVar);
        }
    }

    private void H2() {
        if (this.f25759v.k() == 1073741824) {
            return;
        }
        int iO = O();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iO; i10++) {
            View viewN = N(i10);
            float fE = this.f25759v.e(viewN);
            if (fE >= fMax) {
                if (((c) viewN.getLayoutParams()).e()) {
                    fE = (fE * 1.0f) / this.f25756s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i11 = this.f25761x;
        int iRound = Math.round(fMax * this.f25756s);
        if (this.f25759v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f25759v.n());
        }
        T2(iRound);
        if (this.f25761x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iO; i12++) {
            View viewN2 = N(i12);
            c cVar = (c) viewN2.getLayoutParams();
            if (!cVar.f25773f) {
                if (x2() && this.f25760w == 1) {
                    int i13 = this.f25756s;
                    int i14 = cVar.f25772e.f25794e;
                    viewN2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f25761x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f25772e.f25794e;
                    int i16 = this.f25761x * i15;
                    int i17 = i15 * i11;
                    if (this.f25760w == 1) {
                        viewN2.offsetLeftAndRight(i16 - i17);
                    } else {
                        viewN2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    private void I2() {
        if (this.f25760w == 1 || !x2()) {
            this.f25740A = this.f25763z;
        } else {
            this.f25740A = !this.f25763z;
        }
    }

    private void K2(int i10) {
        androidx.recyclerview.widget.f fVar = this.f25762y;
        fVar.f25919e = i10;
        fVar.f25918d = this.f25740A != (i10 == -1) ? -1 : 1;
    }

    private void O2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f25756s; i12++) {
            if (!this.f25757t[i12].f25790a.isEmpty()) {
                U2(this.f25757t[i12], i10, i11);
            }
        }
    }

    private boolean P2(RecyclerView.A a10, b bVar) {
        bVar.f25765a = this.f25746G ? k2(a10.b()) : g2(a10.b());
        bVar.f25766b = Integer.MIN_VALUE;
        return true;
    }

    private void Q1(View view) {
        for (int i10 = this.f25756s - 1; i10 >= 0; i10--) {
            this.f25757t[i10].a(view);
        }
    }

    private void R1(b bVar) {
        e eVar = this.f25748I;
        int i10 = eVar.f25782s;
        if (i10 > 0) {
            if (i10 == this.f25756s) {
                for (int i11 = 0; i11 < this.f25756s; i11++) {
                    this.f25757t[i11].e();
                    e eVar2 = this.f25748I;
                    int i12 = eVar2.f25783t[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += eVar2.f25788y ? this.f25758u.i() : this.f25758u.m();
                    }
                    this.f25757t[i11].v(i12);
                }
            } else {
                eVar.b();
                e eVar3 = this.f25748I;
                eVar3.f25780q = eVar3.f25781r;
            }
        }
        e eVar4 = this.f25748I;
        this.f25747H = eVar4.f25789z;
        M2(eVar4.f25787x);
        I2();
        e eVar5 = this.f25748I;
        int i13 = eVar5.f25780q;
        if (i13 != -1) {
            this.f25742C = i13;
            bVar.f25767c = eVar5.f25788y;
        } else {
            bVar.f25767c = this.f25740A;
        }
        if (eVar5.f25784u > 1) {
            d dVar = this.f25744E;
            dVar.f25774a = eVar5.f25785v;
            dVar.f25775b = eVar5.f25786w;
        }
    }

    private void S2(int i10, RecyclerView.A a10) {
        int iN;
        int iN2;
        int iC;
        androidx.recyclerview.widget.f fVar = this.f25762y;
        boolean z10 = false;
        fVar.f25916b = 0;
        fVar.f25917c = i10;
        if (!B0() || (iC = a10.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.f25740A == (iC < i10)) {
                iN = this.f25758u.n();
                iN2 = 0;
            } else {
                iN2 = this.f25758u.n();
                iN = 0;
            }
        }
        if (R()) {
            this.f25762y.f25920f = this.f25758u.m() - iN2;
            this.f25762y.f25921g = this.f25758u.i() + iN;
        } else {
            this.f25762y.f25921g = this.f25758u.h() + iN;
            this.f25762y.f25920f = -iN2;
        }
        androidx.recyclerview.widget.f fVar2 = this.f25762y;
        fVar2.f25922h = false;
        fVar2.f25915a = true;
        if (this.f25758u.k() == 0 && this.f25758u.h() == 0) {
            z10 = true;
        }
        fVar2.f25923i = z10;
    }

    private void U1(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.f25919e == 1) {
            if (cVar.f25773f) {
                Q1(view);
                return;
            } else {
                cVar.f25772e.a(view);
                return;
            }
        }
        if (cVar.f25773f) {
            D2(view);
        } else {
            cVar.f25772e.u(view);
        }
    }

    private void U2(f fVar, int i10, int i11) {
        int iJ = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + iJ <= i11) {
                this.f25741B.set(fVar.f25794e, false);
            }
        } else if (fVar.k() - iJ >= i11) {
            this.f25741B.set(fVar.f25794e, false);
        }
    }

    private int V1(int i10) {
        if (O() == 0) {
            return this.f25740A ? 1 : -1;
        }
        return (i10 < n2()) != this.f25740A ? -1 : 1;
    }

    private int V2(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private boolean X1(f fVar) {
        boolean z10;
        if (!this.f25740A) {
            if (fVar.o() > this.f25758u.m()) {
                z10 = fVar.n((View) fVar.f25790a.get(0)).f25773f;
                return !z10;
            }
            return false;
        }
        if (fVar.k() < this.f25758u.i()) {
            ArrayList arrayList = fVar.f25790a;
            z10 = fVar.n((View) arrayList.get(arrayList.size() - 1)).f25773f;
            return !z10;
        }
        return false;
    }

    private int Y1(RecyclerView.A a10) {
        if (O() == 0) {
            return 0;
        }
        return l.a(a10, this.f25758u, i2(!this.f25753N), h2(!this.f25753N), this, this.f25753N);
    }

    private int Z1(RecyclerView.A a10) {
        if (O() == 0) {
            return 0;
        }
        return l.b(a10, this.f25758u, i2(!this.f25753N), h2(!this.f25753N), this, this.f25753N, this.f25740A);
    }

    private int a2(RecyclerView.A a10) {
        if (O() == 0) {
            return 0;
        }
        return l.c(a10, this.f25758u, i2(!this.f25753N), h2(!this.f25753N), this, this.f25753N);
    }

    private int b2(int i10) {
        if (i10 == 1) {
            return (this.f25760w != 1 && x2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f25760w != 1 && x2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f25760w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f25760w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f25760w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f25760w == 0 ? 1 : Integer.MIN_VALUE;
    }

    private d.a c2(int i10) {
        d.a aVar = new d.a();
        aVar.f25778s = new int[this.f25756s];
        for (int i11 = 0; i11 < this.f25756s; i11++) {
            aVar.f25778s[i11] = i10 - this.f25757t[i11].l(i10);
        }
        return aVar;
    }

    private d.a d2(int i10) {
        d.a aVar = new d.a();
        aVar.f25778s = new int[this.f25756s];
        for (int i11 = 0; i11 < this.f25756s; i11++) {
            aVar.f25778s[i11] = this.f25757t[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void e2() {
        this.f25758u = i.b(this, this.f25760w);
        this.f25759v = i.b(this, 1 - this.f25760w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int f2(RecyclerView.v vVar, androidx.recyclerview.widget.f fVar, RecyclerView.A a10) {
        int i10;
        int iP2;
        f fVarT2;
        int iS2;
        int iE;
        int iM;
        int iE2;
        ?? r10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r11 = 0;
        staggeredGridLayoutManager.f25741B.set(0, staggeredGridLayoutManager.f25756s, true);
        if (staggeredGridLayoutManager.f25762y.f25923i) {
            i10 = fVar.f25919e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i10 = fVar.f25919e == 1 ? fVar.f25921g + fVar.f25916b : fVar.f25920f - fVar.f25916b;
        }
        int i11 = i10;
        staggeredGridLayoutManager.O2(fVar.f25919e, i11);
        int i12 = staggeredGridLayoutManager.f25740A ? staggeredGridLayoutManager.f25758u.i() : staggeredGridLayoutManager.f25758u.m();
        boolean z10 = false;
        ?? r12 = staggeredGridLayoutManager;
        while (fVar.a(a10) && (r12.f25762y.f25923i || !r12.f25741B.isEmpty())) {
            View viewB = fVar.b(vVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = r12.f25744E.g(iA);
            ?? r13 = iG == -1 ? 1 : r11;
            if (r13 != 0) {
                fVarT2 = cVar.f25773f ? r12.f25757t[r11] : r12.t2(fVar);
                r12.f25744E.n(iA, fVarT2);
            } else {
                fVarT2 = r12.f25757t[iG];
            }
            f fVar2 = fVarT2;
            cVar.f25772e = fVar2;
            if (fVar.f25919e == 1) {
                r12.i(viewB);
            } else {
                r12.j(viewB, r11);
            }
            r12.z2(viewB, cVar, r11);
            if (fVar.f25919e == 1) {
                iE = cVar.f25773f ? r12.p2(i12) : fVar2.l(i12);
                iS2 = r12.f25758u.e(viewB) + iE;
                if (r13 != 0 && cVar.f25773f) {
                    d.a aVarC2 = r12.c2(iE);
                    aVarC2.f25777r = -1;
                    aVarC2.f25776q = iA;
                    r12.f25744E.a(aVarC2);
                }
            } else {
                iS2 = cVar.f25773f ? r12.s2(i12) : fVar2.p(i12);
                iE = iS2 - r12.f25758u.e(viewB);
                if (r13 != 0 && cVar.f25773f) {
                    d.a aVarD2 = r12.d2(iS2);
                    aVarD2.f25777r = 1;
                    aVarD2.f25776q = iA;
                    r12.f25744E.a(aVarD2);
                }
            }
            if (cVar.f25773f && fVar.f25918d == -1) {
                if (r13 != 0) {
                    r12.f25752M = true;
                } else {
                    if (!(fVar.f25919e == 1 ? r12.S1() : r12.T1())) {
                        d.a aVarF = r12.f25744E.f(iA);
                        if (aVarF != null) {
                            aVarF.f25779t = true;
                        }
                        r12.f25752M = true;
                    }
                }
            }
            r12.U1(viewB, cVar, fVar);
            if (r12.x2() && r12.f25760w == 1) {
                iE2 = cVar.f25773f ? r12.f25759v.i() : r12.f25759v.i() - (((r12.f25756s - 1) - fVar2.f25794e) * r12.f25761x);
                iM = iE2 - r12.f25759v.e(viewB);
            } else {
                iM = cVar.f25773f ? r12.f25759v.m() : (fVar2.f25794e * r12.f25761x) + r12.f25759v.m();
                iE2 = r12.f25759v.e(viewB) + iM;
            }
            int i13 = iE2;
            int i14 = iM;
            if (r12.f25760w == 1) {
                r12.D0(viewB, i14, iE, i13, iS2);
                r10 = this;
            } else {
                r12.D0(viewB, iE, i14, iS2, i13);
                r10 = r12;
            }
            if (cVar.f25773f) {
                r10.O2(r10.f25762y.f25919e, i11);
            } else {
                r10.U2(fVar2, r10.f25762y.f25919e, i11);
            }
            r10.E2(vVar, r10.f25762y);
            if (r10.f25762y.f25922h && viewB.hasFocusable()) {
                if (cVar.f25773f) {
                    r10.f25741B.clear();
                } else {
                    r10.f25741B.set(fVar2.f25794e, false);
                }
            }
            z10 = true;
            r11 = 0;
            r12 = r10;
        }
        if (!z10) {
            r12.E2(vVar, r12.f25762y);
        }
        if (r12.f25762y.f25919e == -1) {
            iP2 = r12.f25758u.m() - r12.s2(r12.f25758u.m());
        } else {
            iP2 = r12.p2(r12.f25758u.i()) - r12.f25758u.i();
        }
        if (iP2 > 0) {
            return Math.min(fVar.f25916b, iP2);
        }
        return 0;
    }

    private int g2(int i10) {
        int iO = O();
        for (int i11 = 0; i11 < iO; i11++) {
            int iL0 = l0(N(i11));
            if (iL0 >= 0 && iL0 < i10) {
                return iL0;
            }
        }
        return 0;
    }

    private int k2(int i10) {
        for (int iO = O() - 1; iO >= 0; iO--) {
            int iL0 = l0(N(iO));
            if (iL0 >= 0 && iL0 < i10) {
                return iL0;
            }
        }
        return 0;
    }

    private void l2(RecyclerView.v vVar, RecyclerView.A a10, boolean z10) {
        int i10;
        int iP2 = p2(Integer.MIN_VALUE);
        if (iP2 != Integer.MIN_VALUE && (i10 = this.f25758u.i() - iP2) > 0) {
            int i11 = i10 - (-J2(-i10, vVar, a10));
            if (!z10 || i11 <= 0) {
                return;
            }
            this.f25758u.r(i11);
        }
    }

    private void m2(RecyclerView.v vVar, RecyclerView.A a10, boolean z10) {
        int iM;
        int iS2 = s2(Integer.MAX_VALUE);
        if (iS2 != Integer.MAX_VALUE && (iM = iS2 - this.f25758u.m()) > 0) {
            int iJ2 = iM - J2(iM, vVar, a10);
            if (!z10 || iJ2 <= 0) {
                return;
            }
            this.f25758u.r(-iJ2);
        }
    }

    private int p2(int i10) {
        int iL = this.f25757t[0].l(i10);
        for (int i11 = 1; i11 < this.f25756s; i11++) {
            int iL2 = this.f25757t[i11].l(i10);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int q2(int i10) {
        int iP = this.f25757t[0].p(i10);
        for (int i11 = 1; i11 < this.f25756s; i11++) {
            int iP2 = this.f25757t[i11].p(i10);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int r2(int i10) {
        int iL = this.f25757t[0].l(i10);
        for (int i11 = 1; i11 < this.f25756s; i11++) {
            int iL2 = this.f25757t[i11].l(i10);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int s2(int i10) {
        int iP = this.f25757t[0].p(i10);
        for (int i11 = 1; i11 < this.f25756s; i11++) {
            int iP2 = this.f25757t[i11].p(i10);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f t2(androidx.recyclerview.widget.f fVar) {
        int i10;
        int i11;
        int i12;
        if (B2(fVar.f25919e)) {
            i11 = this.f25756s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f25756s;
            i11 = 0;
            i12 = 1;
        }
        f fVar2 = null;
        if (fVar.f25919e == 1) {
            int iM = this.f25758u.m();
            int i13 = Integer.MAX_VALUE;
            while (i11 != i10) {
                f fVar3 = this.f25757t[i11];
                int iL = fVar3.l(iM);
                if (iL < i13) {
                    fVar2 = fVar3;
                    i13 = iL;
                }
                i11 += i12;
            }
            return fVar2;
        }
        int i14 = this.f25758u.i();
        int i15 = Integer.MIN_VALUE;
        while (i11 != i10) {
            f fVar4 = this.f25757t[i11];
            int iP = fVar4.p(i14);
            if (iP > i15) {
                fVar2 = fVar4;
                i15 = iP;
            }
            i11 += i12;
        }
        return fVar2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void u2(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iO2;
        int iO3 = this.f25740A ? o2() : n2();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.f25744E.h(i14);
            if (i12 != 1) {
                this.f25744E.j(i10, i11);
            } else if (i12 != 2) {
                this.f25744E.k(i10, i11);
            } else if (i12 == 8) {
                this.f25744E.k(i10, 1);
                this.f25744E.j(i11, 1);
            }
            if (i13 <= iO3) {
                return;
            }
            if (this.f25740A) {
                iO2 = n2();
            } else {
                iO2 = o2();
            }
            if (i14 <= iO2) {
                x1();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.f25744E.h(i14);
        if (i12 != 1) {
            this.f25744E.j(i10, i11);
        } else if (i12 != 2) {
            this.f25744E.k(i10, i11);
        } else if (i12 == 8) {
            this.f25744E.k(i10, 1);
            this.f25744E.j(i11, 1);
        }
        if (i13 <= iO3) {
            return;
        }
        if (this.f25740A) {
            iO2 = n2();
        } else {
            iO2 = o2();
        }
        if (i14 <= iO2) {
            x1();
        }
    }

    private void y2(View view, int i10, int i11, boolean z10) {
        o(view, this.f25750K);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f25750K;
        int iV2 = V2(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f25750K;
        int iV3 = V2(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10 ? L1(view, iV2, iV3, cVar) : J1(view, iV2, iV3, cVar)) {
            view.measure(iV2, iV3);
        }
    }

    private void z2(View view, c cVar, boolean z10) {
        if (cVar.f25773f) {
            if (this.f25760w == 1) {
                y2(view, this.f25749J, RecyclerView.p.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
                return;
            } else {
                y2(view, RecyclerView.p.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f25749J, z10);
                return;
            }
        }
        if (this.f25760w == 1) {
            y2(view, RecyclerView.p.P(this.f25761x, t0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.p.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
        } else {
            y2(view, RecyclerView.p.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.p.P(this.f25761x, c0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.A a10) {
        return a2(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        return J2(i10, vVar, a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        e eVar = this.f25748I;
        if (eVar != null && eVar.f25780q != i10) {
            eVar.a();
        }
        this.f25742C = i10;
        this.f25743D = Integer.MIN_VALUE;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        return J2(i10, vVar, a10);
    }

    void C2(int i10, RecyclerView.A a10) {
        int iN2;
        int i11;
        if (i10 > 0) {
            iN2 = o2();
            i11 = 1;
        } else {
            iN2 = n2();
            i11 = -1;
        }
        this.f25762y.f25915a = true;
        S2(iN2, a10);
        K2(i11);
        androidx.recyclerview.widget.f fVar = this.f25762y;
        fVar.f25917c = iN2 + fVar.f25918d;
        fVar.f25916b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G0(int i10) {
        super.G0(i10);
        for (int i11 = 0; i11 < this.f25756s; i11++) {
            this.f25757t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(Rect rect, int i10, int i11) {
        int iS;
        int iS2;
        int iI0 = i0() + j0();
        int iK0 = k0() + h0();
        if (this.f25760w == 1) {
            iS2 = RecyclerView.p.s(i11, rect.height() + iK0, f0());
            iS = RecyclerView.p.s(i10, (this.f25761x * this.f25756s) + iI0, g0());
        } else {
            iS = RecyclerView.p.s(i10, rect.width() + iI0, g0());
            iS2 = RecyclerView.p.s(i11, (this.f25761x * this.f25756s) + iK0, f0());
        }
        F1(iS, iS2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void H0(int i10) {
        super.H0(i10);
        for (int i11 = 0; i11 < this.f25756s; i11++) {
            this.f25757t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return this.f25760w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void I0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.f25744E.b();
        for (int i10 = 0; i10 < this.f25756s; i10++) {
            this.f25757t[i10].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q J(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    int J2(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        C2(i10, a10);
        int iF2 = f2(vVar, this.f25762y, a10);
        if (this.f25762y.f25916b >= iF2) {
            i10 = i10 < 0 ? -iF2 : iF2;
        }
        this.f25758u.r(-i10);
        this.f25746G = this.f25740A;
        androidx.recyclerview.widget.f fVar = this.f25762y;
        fVar.f25916b = 0;
        E2(vVar, fVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public void L2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        l(null);
        if (i10 == this.f25760w) {
            return;
        }
        this.f25760w = i10;
        i iVar = this.f25758u;
        this.f25758u = this.f25759v;
        this.f25759v = iVar;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.M0(recyclerView, vVar);
        s1(this.f25755P);
        for (int i10 = 0; i10 < this.f25756s; i10++) {
            this.f25757t[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M1(RecyclerView recyclerView, RecyclerView.A a10, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        N1(gVar);
    }

    public void M2(boolean z10) {
        l(null);
        e eVar = this.f25748I;
        if (eVar != null && eVar.f25787x != z10) {
            eVar.f25787x = z10;
        }
        this.f25763z = z10;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View N0(View view, int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        View viewG;
        View viewM;
        if (O() == 0 || (viewG = G(view)) == null) {
            return null;
        }
        I2();
        int iB2 = b2(i10);
        if (iB2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewG.getLayoutParams();
        boolean z10 = cVar.f25773f;
        f fVar = cVar.f25772e;
        int iO2 = iB2 == 1 ? o2() : n2();
        S2(iO2, a10);
        K2(iB2);
        androidx.recyclerview.widget.f fVar2 = this.f25762y;
        fVar2.f25917c = fVar2.f25918d + iO2;
        fVar2.f25916b = (int) (this.f25758u.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.f25762y;
        fVar3.f25922h = true;
        fVar3.f25915a = false;
        f2(vVar, fVar3, a10);
        this.f25746G = this.f25740A;
        if (!z10 && (viewM = fVar.m(iO2, iB2)) != null && viewM != viewG) {
            return viewM;
        }
        if (B2(iB2)) {
            for (int i11 = this.f25756s - 1; i11 >= 0; i11--) {
                View viewM2 = this.f25757t[i11].m(iO2, iB2);
                if (viewM2 != null && viewM2 != viewG) {
                    return viewM2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f25756s; i12++) {
                View viewM3 = this.f25757t[i12].m(iO2, iB2);
                if (viewM3 != null && viewM3 != viewG) {
                    return viewM3;
                }
            }
        }
        boolean z11 = (this.f25763z ^ true) == (iB2 == -1);
        if (!z10) {
            View viewH = H(z11 ? fVar.f() : fVar.g());
            if (viewH != null && viewH != viewG) {
                return viewH;
            }
        }
        if (B2(iB2)) {
            for (int i13 = this.f25756s - 1; i13 >= 0; i13--) {
                if (i13 != fVar.f25794e) {
                    View viewH2 = H(z11 ? this.f25757t[i13].f() : this.f25757t[i13].g());
                    if (viewH2 != null && viewH2 != viewG) {
                        return viewH2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f25756s; i14++) {
                View viewH3 = H(z11 ? this.f25757t[i14].f() : this.f25757t[i14].g());
                if (viewH3 != null && viewH3 != viewG) {
                    return viewH3;
                }
            }
        }
        return null;
    }

    public void N2(int i10) {
        l(null);
        if (i10 != this.f25756s) {
            w2();
            this.f25756s = i10;
            this.f25741B = new BitSet(this.f25756s);
            this.f25757t = new f[this.f25756s];
            for (int i11 = 0; i11 < this.f25756s; i11++) {
                this.f25757t[i11] = new f(i11);
            }
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            View viewI2 = i2(false);
            View viewH2 = h2(false);
            if (viewI2 == null || viewH2 == null) {
                return;
            }
            int iL0 = l0(viewI2);
            int iL1 = l0(viewH2);
            if (iL0 < iL1) {
                accessibilityEvent.setFromIndex(iL0);
                accessibilityEvent.setToIndex(iL1);
            } else {
                accessibilityEvent.setFromIndex(iL1);
                accessibilityEvent.setToIndex(iL0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f25748I == null;
    }

    boolean Q2(RecyclerView.A a10, b bVar) {
        int i10;
        if (!a10.e() && (i10 = this.f25742C) != -1) {
            if (i10 >= 0 && i10 < a10.b()) {
                e eVar = this.f25748I;
                if (eVar == null || eVar.f25780q == -1 || eVar.f25782s < 1) {
                    View viewH = H(this.f25742C);
                    if (viewH != null) {
                        bVar.f25765a = this.f25740A ? o2() : n2();
                        if (this.f25743D != Integer.MIN_VALUE) {
                            if (bVar.f25767c) {
                                bVar.f25766b = (this.f25758u.i() - this.f25743D) - this.f25758u.d(viewH);
                            } else {
                                bVar.f25766b = (this.f25758u.m() + this.f25743D) - this.f25758u.g(viewH);
                            }
                            return true;
                        }
                        if (this.f25758u.e(viewH) > this.f25758u.n()) {
                            bVar.f25766b = bVar.f25767c ? this.f25758u.i() : this.f25758u.m();
                            return true;
                        }
                        int iG = this.f25758u.g(viewH) - this.f25758u.m();
                        if (iG < 0) {
                            bVar.f25766b = -iG;
                            return true;
                        }
                        int i11 = this.f25758u.i() - this.f25758u.d(viewH);
                        if (i11 < 0) {
                            bVar.f25766b = i11;
                            return true;
                        }
                        bVar.f25766b = Integer.MIN_VALUE;
                    } else {
                        int i12 = this.f25742C;
                        bVar.f25765a = i12;
                        int i13 = this.f25743D;
                        if (i13 == Integer.MIN_VALUE) {
                            bVar.f25767c = V1(i12) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f25768d = true;
                    }
                } else {
                    bVar.f25766b = Integer.MIN_VALUE;
                    bVar.f25765a = this.f25742C;
                }
                return true;
            }
            this.f25742C = -1;
            this.f25743D = Integer.MIN_VALUE;
        }
        return false;
    }

    void R2(RecyclerView.A a10, b bVar) {
        if (Q2(a10, bVar) || P2(a10, bVar)) {
            return;
        }
        bVar.a();
        bVar.f25765a = 0;
    }

    boolean S1() {
        int iL = this.f25757t[0].l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f25756s; i10++) {
            if (this.f25757t[i10].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    boolean T1() {
        int iP = this.f25757t[0].p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f25756s; i10++) {
            if (this.f25757t[i10].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    void T2(int i10) {
        this.f25761x = i10 / this.f25756s;
        this.f25749J = View.MeasureSpec.makeMeasureSpec(i10, this.f25759v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        u2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void W0(RecyclerView recyclerView) {
        this.f25744E.b();
        x1();
    }

    boolean W1() {
        int iN2;
        int iO2;
        if (O() == 0 || this.f25745F == 0 || !v0()) {
            return false;
        }
        if (this.f25740A) {
            iN2 = o2();
            iO2 = n2();
        } else {
            iN2 = n2();
            iO2 = o2();
        }
        if (iN2 == 0 && v2() != null) {
            this.f25744E.b();
            y1();
            x1();
            return true;
        }
        if (!this.f25752M) {
            return false;
        }
        int i10 = this.f25740A ? -1 : 1;
        int i11 = iO2 + 1;
        d.a aVarE = this.f25744E.e(iN2, i11, i10, true);
        if (aVarE == null) {
            this.f25752M = false;
            this.f25744E.d(i11);
            return false;
        }
        d.a aVarE2 = this.f25744E.e(iN2, aVarE.f25776q, i10 * (-1), true);
        if (aVarE2 == null) {
            this.f25744E.d(aVarE.f25776q);
        } else {
            this.f25744E.d(aVarE2.f25776q + 1);
        }
        y1();
        x1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        u2(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        u2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        u2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.v vVar, RecyclerView.A a10) {
        A2(vVar, a10, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF c(int i10) {
        int iV1 = V1(i10);
        PointF pointF = new PointF();
        if (iV1 == 0) {
            return null;
        }
        if (this.f25760w == 0) {
            pointF.x = iV1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iV1;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.A a10) {
        super.c1(a10);
        this.f25742C = -1;
        this.f25743D = Integer.MIN_VALUE;
        this.f25748I = null;
        this.f25751L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f25748I = eVar;
            if (this.f25742C != -1) {
                eVar.a();
                this.f25748I.b();
            }
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable h1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.f25748I != null) {
            return new e(this.f25748I);
        }
        e eVar = new e();
        eVar.f25787x = this.f25763z;
        eVar.f25788y = this.f25746G;
        eVar.f25789z = this.f25747H;
        d dVar = this.f25744E;
        if (dVar == null || (iArr = dVar.f25774a) == null) {
            eVar.f25784u = 0;
        } else {
            eVar.f25785v = iArr;
            eVar.f25784u = iArr.length;
            eVar.f25786w = dVar.f25775b;
        }
        if (O() <= 0) {
            eVar.f25780q = -1;
            eVar.f25781r = -1;
            eVar.f25782s = 0;
            return eVar;
        }
        eVar.f25780q = this.f25746G ? o2() : n2();
        eVar.f25781r = j2();
        int i10 = this.f25756s;
        eVar.f25782s = i10;
        eVar.f25783t = new int[i10];
        for (int i11 = 0; i11 < this.f25756s; i11++) {
            if (this.f25746G) {
                iP = this.f25757t[i11].l(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f25758u.i();
                    iP -= iM;
                }
            } else {
                iP = this.f25757t[i11].p(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f25758u.m();
                    iP -= iM;
                }
            }
            eVar.f25783t[i11] = iP;
        }
        return eVar;
    }

    View h2(boolean z10) {
        int iM = this.f25758u.m();
        int i10 = this.f25758u.i();
        View view = null;
        for (int iO = O() - 1; iO >= 0; iO--) {
            View viewN = N(iO);
            int iG = this.f25758u.g(viewN);
            int iD = this.f25758u.d(viewN);
            if (iD > iM && iG < i10) {
                if (iD <= i10 || !z10) {
                    return viewN;
                }
                if (view == null) {
                    view = viewN;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void i1(int i10) {
        if (i10 == 0) {
            W1();
        }
    }

    View i2(boolean z10) {
        int iM = this.f25758u.m();
        int i10 = this.f25758u.i();
        int iO = O();
        View view = null;
        for (int i11 = 0; i11 < iO; i11++) {
            View viewN = N(i11);
            int iG = this.f25758u.g(viewN);
            if (this.f25758u.d(viewN) > iM && iG < i10) {
                if (iG >= iM || !z10) {
                    return viewN;
                }
                if (view == null) {
                    view = viewN;
                }
            }
        }
        return view;
    }

    int j2() {
        View viewH2 = this.f25740A ? h2(true) : i2(true);
        if (viewH2 == null) {
            return -1;
        }
        return l0(viewH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void l(String str) {
        if (this.f25748I == null) {
            super.l(str);
        }
    }

    int n2() {
        if (O() == 0) {
            return 0;
        }
        return l0(N(0));
    }

    int o2() {
        int iO = O();
        if (iO == 0) {
            return 0;
        }
        return l0(N(iO - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return this.f25760w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return this.f25760w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean r(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void t(int i10, int i11, RecyclerView.A a10, RecyclerView.p.c cVar) {
        int iL;
        int iP;
        if (this.f25760w != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        C2(i10, a10);
        int[] iArr = this.f25754O;
        if (iArr == null || iArr.length < this.f25756s) {
            this.f25754O = new int[this.f25756s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f25756s; i13++) {
            androidx.recyclerview.widget.f fVar = this.f25762y;
            if (fVar.f25918d == -1) {
                iL = fVar.f25920f;
                iP = this.f25757t[i13].p(iL);
            } else {
                iL = this.f25757t[i13].l(fVar.f25921g);
                iP = this.f25762y.f25921g;
            }
            int i14 = iL - iP;
            if (i14 >= 0) {
                this.f25754O[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f25754O, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f25762y.a(a10); i15++) {
            cVar.a(this.f25762y.f25917c, this.f25754O[i15]);
            androidx.recyclerview.widget.f fVar2 = this.f25762y;
            fVar2.f25917c += fVar2.f25918d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.A a10) {
        return Y1(a10);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    View v2() {
        int i10;
        View viewN;
        int iG;
        int iG2;
        boolean z10;
        boolean z11;
        int iD;
        int iD2;
        int iO = O();
        int i11 = iO - 1;
        BitSet bitSet = new BitSet(this.f25756s);
        bitSet.set(0, this.f25756s, true);
        byte b10 = (this.f25760w == 1 && x2()) ? (byte) 1 : (byte) -1;
        if (this.f25740A) {
            iO = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iO ? 1 : -1;
        while (i11 != iO) {
            View viewN2 = N(i11);
            c cVar = (c) viewN2.getLayoutParams();
            if (!bitSet.get(cVar.f25772e.f25794e)) {
                if (!cVar.f25773f && (i10 = i11 + i12) != iO) {
                    viewN = N(i10);
                    if (this.f25740A) {
                        iD = this.f25758u.d(viewN2);
                        iD2 = this.f25758u.d(viewN);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f25772e.f25794e - ((c) viewN.getLayoutParams()).f25772e.f25794e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f25758u.g(viewN2);
                        iG2 = this.f25758u.g(viewN);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f25772e.f25794e - ((c) viewN.getLayoutParams()).f25772e.f25794e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!X1(cVar.f25772e)) {
                bitSet.clear(cVar.f25772e.f25794e);
                if (!cVar.f25773f) {
                    viewN = N(i10);
                    if (this.f25740A) {
                        iD = this.f25758u.d(viewN2);
                        iD2 = this.f25758u.d(viewN);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f25772e.f25794e - ((c) viewN.getLayoutParams()).f25772e.f25794e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f25758u.g(viewN2);
                        iG2 = this.f25758u.g(viewN);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f25772e.f25794e - ((c) viewN.getLayoutParams()).f25772e.f25794e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return viewN2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.A a10) {
        return Z1(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return this.f25745F != 0;
    }

    public void w2() {
        this.f25744E.b();
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.A a10) {
        return a2(a10);
    }

    boolean x2() {
        return d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.A a10) {
        return Y1(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.A a10) {
        return Z1(a10);
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f25774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f25775b;

        d() {
        }

        private int i(int i10) {
            if (this.f25775b == null) {
                return -1;
            }
            a aVarF = f(i10);
            if (aVarF != null) {
                this.f25775b.remove(aVarF);
            }
            int size = this.f25775b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (((a) this.f25775b.get(i11)).f25776q >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = (a) this.f25775b.get(i11);
            this.f25775b.remove(i11);
            return aVar.f25776q;
        }

        private void l(int i10, int i11) {
            List list = this.f25775b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f25775b.get(size);
                int i12 = aVar.f25776q;
                if (i12 >= i10) {
                    aVar.f25776q = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List list = this.f25775b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f25775b.get(size);
                int i13 = aVar.f25776q;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f25775b.remove(size);
                    } else {
                        aVar.f25776q = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f25775b == null) {
                this.f25775b = new ArrayList();
            }
            int size = this.f25775b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = (a) this.f25775b.get(i10);
                if (aVar2.f25776q == aVar.f25776q) {
                    this.f25775b.remove(i10);
                }
                if (aVar2.f25776q >= aVar.f25776q) {
                    this.f25775b.add(i10, aVar);
                    return;
                }
            }
            this.f25775b.add(aVar);
        }

        void b() {
            int[] iArr = this.f25774a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f25775b = null;
        }

        void c(int i10) {
            int[] iArr = this.f25774a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f25774a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f25774a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f25774a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List list = this.f25775b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.f25775b.get(size)).f25776q >= i10) {
                        this.f25775b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List list = this.f25775b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = (a) this.f25775b.get(i13);
                int i14 = aVar.f25776q;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f25777r == i12 || (z10 && aVar.f25779t))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List list = this.f25775b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f25775b.get(size);
                if (aVar.f25776q == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f25774a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f25774a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f25774a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f25774a.length;
            }
            int iMin = Math.min(i11 + 1, this.f25774a.length);
            Arrays.fill(this.f25774a, i10, iMin, -1);
            return iMin;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f25774a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f25774a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f25774a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f25774a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f25774a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f25774a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f25774a[i10] = fVar.f25794e;
        }

        int o(int i10) {
            int length = this.f25774a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0342a();

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f25776q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f25777r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            int[] f25778s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            boolean f25779t;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            class C0342a implements Parcelable.Creator {
                C0342a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f25776q = parcel.readInt();
                this.f25777r = parcel.readInt();
                this.f25779t = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f25778s = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f25778s;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f25776q + ", mGapDir=" + this.f25777r + ", mHasUnwantedGapAfter=" + this.f25779t + ", mGapPerSpan=" + Arrays.toString(this.f25778s) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f25776q);
                parcel.writeInt(this.f25777r);
                parcel.writeInt(this.f25779t ? 1 : 0);
                int[] iArr = this.f25778s;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f25778s);
                }
            }

            a() {
            }
        }
    }
}
