package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.p implements RecyclerView.z.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f25484A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f25485B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f25486C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    d f25487D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final a f25488E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final b f25489F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f25490G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int[] f25491H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f25492s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f25493t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f25494u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f25495v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f25496w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f25497x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25498y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f25499z;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f25500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f25503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f25504e;

        a() {
            e();
        }

        void a() {
            this.f25502c = this.f25503d ? this.f25500a.i() : this.f25500a.m();
        }

        public void b(View view, int i10) {
            if (this.f25503d) {
                this.f25502c = this.f25500a.d(view) + this.f25500a.o();
            } else {
                this.f25502c = this.f25500a.g(view);
            }
            this.f25501b = i10;
        }

        public void c(View view, int i10) {
            int iO = this.f25500a.o();
            if (iO >= 0) {
                b(view, i10);
                return;
            }
            this.f25501b = i10;
            if (this.f25503d) {
                int i11 = (this.f25500a.i() - iO) - this.f25500a.d(view);
                this.f25502c = this.f25500a.i() - i11;
                if (i11 > 0) {
                    int iE = this.f25502c - this.f25500a.e(view);
                    int iM = this.f25500a.m();
                    int iMin = iE - (iM + Math.min(this.f25500a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f25502c += Math.min(i11, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f25500a.g(view);
            int iM2 = iG - this.f25500a.m();
            this.f25502c = iG;
            if (iM2 > 0) {
                int i12 = (this.f25500a.i() - Math.min(0, (this.f25500a.i() - iO) - this.f25500a.d(view))) - (iG + this.f25500a.e(view));
                if (i12 < 0) {
                    this.f25502c -= Math.min(iM2, -i12);
                }
            }
        }

        boolean d(View view, RecyclerView.A a10) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return !qVar.c() && qVar.a() >= 0 && qVar.a() < a10.b();
        }

        void e() {
            this.f25501b = -1;
            this.f25502c = Integer.MIN_VALUE;
            this.f25503d = false;
            this.f25504e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f25501b + ", mCoordinate=" + this.f25502c + ", mLayoutFromEnd=" + this.f25503d + ", mValid=" + this.f25504e + '}';
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f25506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25508d;

        protected b() {
        }

        void a() {
            this.f25505a = 0;
            this.f25506b = false;
            this.f25507c = false;
            this.f25508d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25512d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25513e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25514f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25515g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f25519k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f25521m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f25509a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f25516h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f25517i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f25518j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f25520l = null;

        c() {
        }

        private View e() {
            int size = this.f25520l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = ((RecyclerView.E) this.f25520l.get(i10)).f25637a;
                RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
                if (!qVar.c() && this.f25512d == qVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.f25512d = -1;
            } else {
                this.f25512d = ((RecyclerView.q) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.A a10) {
            int i10 = this.f25512d;
            return i10 >= 0 && i10 < a10.b();
        }

        View d(RecyclerView.v vVar) {
            if (this.f25520l != null) {
                return e();
            }
            View viewO = vVar.o(this.f25512d);
            this.f25512d += this.f25513e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f25520l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = ((RecyclerView.E) this.f25520l.get(i11)).f25637a;
                RecyclerView.q qVar = (RecyclerView.q) view3.getLayoutParams();
                if (view3 != view && !qVar.c() && (iA = (qVar.a() - this.f25512d) * this.f25513e) >= 0 && iA < i10) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iA;
                }
            }
            return view2;
        }
    }

    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f25522q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f25523r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f25524s;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        boolean a() {
            return this.f25522q >= 0;
        }

        void b() {
            this.f25522q = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f25522q);
            parcel.writeInt(this.f25523r);
            parcel.writeInt(this.f25524s ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f25522q = parcel.readInt();
            this.f25523r = parcel.readInt();
            this.f25524s = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f25522q = dVar.f25522q;
            this.f25523r = dVar.f25523r;
            this.f25524s = dVar.f25524s;
        }
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.f25492s = 1;
        this.f25496w = false;
        this.f25497x = false;
        this.f25498y = false;
        this.f25499z = true;
        this.f25484A = -1;
        this.f25485B = Integer.MIN_VALUE;
        this.f25487D = null;
        this.f25488E = new a();
        this.f25489F = new b();
        this.f25490G = 2;
        this.f25491H = new int[2];
        C2(i10);
        D2(z10);
    }

    private void A2() {
        if (this.f25492s == 1 || !q2()) {
            this.f25497x = this.f25496w;
        } else {
            this.f25497x = !this.f25496w;
        }
    }

    private boolean F2(RecyclerView.v vVar, RecyclerView.A a10, a aVar) {
        View viewJ2;
        boolean z10 = false;
        if (O() == 0) {
            return false;
        }
        View viewA0 = a0();
        if (viewA0 != null && aVar.d(viewA0, a10)) {
            aVar.c(viewA0, l0(viewA0));
            return true;
        }
        boolean z11 = this.f25495v;
        boolean z12 = this.f25498y;
        if (z11 != z12 || (viewJ2 = j2(vVar, a10, aVar.f25503d, z12)) == null) {
            return false;
        }
        aVar.b(viewJ2, l0(viewJ2));
        if (!a10.e() && P1()) {
            int iG = this.f25494u.g(viewJ2);
            int iD = this.f25494u.d(viewJ2);
            int iM = this.f25494u.m();
            int i10 = this.f25494u.i();
            boolean z13 = iD <= iM && iG < iM;
            if (iG >= i10 && iD > i10) {
                z10 = true;
            }
            if (z13 || z10) {
                if (aVar.f25503d) {
                    iM = i10;
                }
                aVar.f25502c = iM;
            }
        }
        return true;
    }

    private boolean G2(RecyclerView.A a10, a aVar) {
        int i10;
        if (!a10.e() && (i10 = this.f25484A) != -1) {
            if (i10 >= 0 && i10 < a10.b()) {
                aVar.f25501b = this.f25484A;
                d dVar = this.f25487D;
                if (dVar != null && dVar.a()) {
                    boolean z10 = this.f25487D.f25524s;
                    aVar.f25503d = z10;
                    if (z10) {
                        aVar.f25502c = this.f25494u.i() - this.f25487D.f25523r;
                    } else {
                        aVar.f25502c = this.f25494u.m() + this.f25487D.f25523r;
                    }
                    return true;
                }
                if (this.f25485B != Integer.MIN_VALUE) {
                    boolean z11 = this.f25497x;
                    aVar.f25503d = z11;
                    if (z11) {
                        aVar.f25502c = this.f25494u.i() - this.f25485B;
                    } else {
                        aVar.f25502c = this.f25494u.m() + this.f25485B;
                    }
                    return true;
                }
                View viewH = H(this.f25484A);
                if (viewH == null) {
                    if (O() > 0) {
                        aVar.f25503d = (this.f25484A < l0(N(0))) == this.f25497x;
                    }
                    aVar.a();
                } else {
                    if (this.f25494u.e(viewH) > this.f25494u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f25494u.g(viewH) - this.f25494u.m() < 0) {
                        aVar.f25502c = this.f25494u.m();
                        aVar.f25503d = false;
                        return true;
                    }
                    if (this.f25494u.i() - this.f25494u.d(viewH) < 0) {
                        aVar.f25502c = this.f25494u.i();
                        aVar.f25503d = true;
                        return true;
                    }
                    aVar.f25502c = aVar.f25503d ? this.f25494u.d(viewH) + this.f25494u.o() : this.f25494u.g(viewH);
                }
                return true;
            }
            this.f25484A = -1;
            this.f25485B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void H2(RecyclerView.v vVar, RecyclerView.A a10, a aVar) {
        if (G2(a10, aVar) || F2(vVar, a10, aVar)) {
            return;
        }
        aVar.a();
        aVar.f25501b = this.f25498y ? a10.b() - 1 : 0;
    }

    private void I2(int i10, int i11, boolean z10, RecyclerView.A a10) {
        int iM;
        this.f25493t.f25521m = z2();
        this.f25493t.f25514f = i10;
        int[] iArr = this.f25491H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(a10, iArr);
        int iMax = Math.max(0, this.f25491H[0]);
        int iMax2 = Math.max(0, this.f25491H[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f25493t;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f25516h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f25517i = iMax;
        if (z11) {
            cVar.f25516h = i12 + this.f25494u.j();
            View viewM2 = m2();
            c cVar2 = this.f25493t;
            cVar2.f25513e = this.f25497x ? -1 : 1;
            int iL0 = l0(viewM2);
            c cVar3 = this.f25493t;
            cVar2.f25512d = iL0 + cVar3.f25513e;
            cVar3.f25510b = this.f25494u.d(viewM2);
            iM = this.f25494u.d(viewM2) - this.f25494u.i();
        } else {
            View viewN2 = n2();
            this.f25493t.f25516h += this.f25494u.m();
            c cVar4 = this.f25493t;
            cVar4.f25513e = this.f25497x ? 1 : -1;
            int iL1 = l0(viewN2);
            c cVar5 = this.f25493t;
            cVar4.f25512d = iL1 + cVar5.f25513e;
            cVar5.f25510b = this.f25494u.g(viewN2);
            iM = (-this.f25494u.g(viewN2)) + this.f25494u.m();
        }
        c cVar6 = this.f25493t;
        cVar6.f25511c = i11;
        if (z10) {
            cVar6.f25511c = i11 - iM;
        }
        cVar6.f25515g = iM;
    }

    private void J2(int i10, int i11) {
        this.f25493t.f25511c = this.f25494u.i() - i11;
        c cVar = this.f25493t;
        cVar.f25513e = this.f25497x ? -1 : 1;
        cVar.f25512d = i10;
        cVar.f25514f = 1;
        cVar.f25510b = i11;
        cVar.f25515g = Integer.MIN_VALUE;
    }

    private void K2(a aVar) {
        J2(aVar.f25501b, aVar.f25502c);
    }

    private void L2(int i10, int i11) {
        this.f25493t.f25511c = i11 - this.f25494u.m();
        c cVar = this.f25493t;
        cVar.f25512d = i10;
        cVar.f25513e = this.f25497x ? 1 : -1;
        cVar.f25514f = -1;
        cVar.f25510b = i11;
        cVar.f25515g = Integer.MIN_VALUE;
    }

    private void M2(a aVar) {
        L2(aVar.f25501b, aVar.f25502c);
    }

    private int S1(RecyclerView.A a10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.a(a10, this.f25494u, b2(!this.f25499z, true), a2(!this.f25499z, true), this, this.f25499z);
    }

    private int T1(RecyclerView.A a10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.b(a10, this.f25494u, b2(!this.f25499z, true), a2(!this.f25499z, true), this, this.f25499z, this.f25497x);
    }

    private int U1(RecyclerView.A a10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.c(a10, this.f25494u, b2(!this.f25499z, true), a2(!this.f25499z, true), this, this.f25499z);
    }

    private View Z1() {
        return f2(0, O());
    }

    private View d2() {
        return f2(O() - 1, -1);
    }

    private View h2() {
        return this.f25497x ? Z1() : d2();
    }

    private View i2() {
        return this.f25497x ? d2() : Z1();
    }

    private int k2(int i10, RecyclerView.v vVar, RecyclerView.A a10, boolean z10) {
        int i11;
        int i12 = this.f25494u.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -B2(-i12, vVar, a10);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.f25494u.i() - i14) <= 0) {
            return i13;
        }
        this.f25494u.r(i11);
        return i11 + i13;
    }

    private int l2(int i10, RecyclerView.v vVar, RecyclerView.A a10, boolean z10) {
        int iM;
        int iM2 = i10 - this.f25494u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i11 = -B2(iM2, vVar, a10);
        int i12 = i10 + i11;
        if (!z10 || (iM = i12 - this.f25494u.m()) <= 0) {
            return i11;
        }
        this.f25494u.r(-iM);
        return i11 - iM;
    }

    private View m2() {
        return N(this.f25497x ? 0 : O() - 1);
    }

    private View n2() {
        return N(this.f25497x ? O() - 1 : 0);
    }

    private void t2(RecyclerView.v vVar, RecyclerView.A a10, int i10, int i11) {
        if (!a10.g() || O() == 0 || a10.e() || !P1()) {
            return;
        }
        List listK = vVar.k();
        int size = listK.size();
        int iL0 = l0(N(0));
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.E e10 = (RecyclerView.E) listK.get(i12);
            if (!e10.v()) {
                if ((e10.m() < iL0) != this.f25497x) {
                    iE += this.f25494u.e(e10.f25637a);
                } else {
                    iE2 += this.f25494u.e(e10.f25637a);
                }
            }
        }
        this.f25493t.f25520l = listK;
        if (iE > 0) {
            L2(l0(n2()), i10);
            c cVar = this.f25493t;
            cVar.f25516h = iE;
            cVar.f25511c = 0;
            cVar.a();
            Y1(vVar, this.f25493t, a10, false);
        }
        if (iE2 > 0) {
            J2(l0(m2()), i11);
            c cVar2 = this.f25493t;
            cVar2.f25516h = iE2;
            cVar2.f25511c = 0;
            cVar2.a();
            Y1(vVar, this.f25493t, a10, false);
        }
        this.f25493t.f25520l = null;
    }

    private void v2(RecyclerView.v vVar, c cVar) {
        if (!cVar.f25509a || cVar.f25521m) {
            return;
        }
        int i10 = cVar.f25515g;
        int i11 = cVar.f25517i;
        if (cVar.f25514f == -1) {
            x2(vVar, i10, i11);
        } else {
            y2(vVar, i10, i11);
        }
    }

    private void w2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                r1(i10, vVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                r1(i12, vVar);
            }
        }
    }

    private void x2(RecyclerView.v vVar, int i10, int i11) {
        int iO = O();
        if (i10 < 0) {
            return;
        }
        int iH = (this.f25494u.h() - i10) + i11;
        if (this.f25497x) {
            for (int i12 = 0; i12 < iO; i12++) {
                View viewN = N(i12);
                if (this.f25494u.g(viewN) < iH || this.f25494u.q(viewN) < iH) {
                    w2(vVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iO - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewN2 = N(i14);
            if (this.f25494u.g(viewN2) < iH || this.f25494u.q(viewN2) < iH) {
                w2(vVar, i13, i14);
                return;
            }
        }
    }

    private void y2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iO = O();
        if (!this.f25497x) {
            for (int i13 = 0; i13 < iO; i13++) {
                View viewN = N(i13);
                if (this.f25494u.d(viewN) > i12 || this.f25494u.p(viewN) > i12) {
                    w2(vVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iO - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewN2 = N(i15);
            if (this.f25494u.d(viewN2) > i12 || this.f25494u.p(viewN2) > i12) {
                w2(vVar, i14, i15);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.A a10) {
        return U1(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        if (this.f25492s == 1) {
            return 0;
        }
        return B2(i10, vVar, a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        this.f25484A = i10;
        this.f25485B = Integer.MIN_VALUE;
        d dVar = this.f25487D;
        if (dVar != null) {
            dVar.b();
        }
        x1();
    }

    int B2(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        X1();
        this.f25493t.f25509a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        I2(i11, iAbs, true, a10);
        c cVar = this.f25493t;
        int iY1 = cVar.f25515g + Y1(vVar, cVar, a10, false);
        if (iY1 < 0) {
            return 0;
        }
        if (iAbs > iY1) {
            i10 = i11 * iY1;
        }
        this.f25494u.r(-i10);
        this.f25493t.f25519k = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        if (this.f25492s == 0) {
            return 0;
        }
        return B2(i10, vVar, a10);
    }

    public void C2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        l(null);
        if (i10 != this.f25492s || this.f25494u == null) {
            i iVarB = i.b(this, i10);
            this.f25494u = iVarB;
            this.f25488E.f25500a = iVarB;
            this.f25492s = i10;
            x1();
        }
    }

    public void D2(boolean z10) {
        l(null);
        if (z10 == this.f25496w) {
            return;
        }
        this.f25496w = z10;
        x1();
    }

    public void E2(boolean z10) {
        l(null);
        if (this.f25498y == z10) {
            return;
        }
        this.f25498y = z10;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View H(int i10) {
        int iO = O();
        if (iO == 0) {
            return null;
        }
        int iL0 = i10 - l0(N(0));
        if (iL0 >= 0 && iL0 < iO) {
            View viewN = N(iL0);
            if (l0(viewN) == i10) {
                return viewN;
            }
        }
        return super.H(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return new RecyclerView.q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    boolean K1() {
        return (c0() == 1073741824 || t0() == 1073741824 || !u0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.M0(recyclerView, vVar);
        if (this.f25486C) {
            o1(vVar);
            vVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M1(RecyclerView recyclerView, RecyclerView.A a10, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        N1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View N0(View view, int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        int iV1;
        A2();
        if (O() == 0 || (iV1 = V1(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        X1();
        I2(iV1, (int) (this.f25494u.n() * 0.33333334f), false, a10);
        c cVar = this.f25493t;
        cVar.f25515g = Integer.MIN_VALUE;
        cVar.f25509a = false;
        Y1(vVar, cVar, a10, true);
        View viewI2 = iV1 == -1 ? i2() : h2();
        View viewN2 = iV1 == -1 ? n2() : m2();
        if (!viewN2.hasFocusable()) {
            return viewI2;
        }
        if (viewI2 == null) {
            return null;
        }
        return viewN2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(c2());
            accessibilityEvent.setToIndex(e2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f25487D == null && this.f25495v == this.f25498y;
    }

    protected void Q1(RecyclerView.A a10, int[] iArr) {
        int i10;
        int iO2 = o2(a10);
        if (this.f25493t.f25514f == -1) {
            i10 = 0;
        } else {
            i10 = iO2;
            iO2 = 0;
        }
        iArr[0] = iO2;
        iArr[1] = i10;
    }

    void R1(RecyclerView.A a10, c cVar, RecyclerView.p.c cVar2) {
        int i10 = cVar.f25512d;
        if (i10 < 0 || i10 >= a10.b()) {
            return;
        }
        cVar2.a(i10, Math.max(0, cVar.f25515g));
    }

    int V1(int i10) {
        if (i10 == 1) {
            return (this.f25492s != 1 && q2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f25492s != 1 && q2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f25492s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f25492s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f25492s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f25492s == 0 ? 1 : Integer.MIN_VALUE;
    }

    c W1() {
        return new c();
    }

    void X1() {
        if (this.f25493t == null) {
            this.f25493t = W1();
        }
    }

    int Y1(RecyclerView.v vVar, c cVar, RecyclerView.A a10, boolean z10) {
        int i10 = cVar.f25511c;
        int i11 = cVar.f25515g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f25515g = i11 + i10;
            }
            v2(vVar, cVar);
        }
        int i12 = cVar.f25511c + cVar.f25516h;
        b bVar = this.f25489F;
        while (true) {
            if ((!cVar.f25521m && i12 <= 0) || !cVar.c(a10)) {
                break;
            }
            bVar.a();
            s2(vVar, a10, cVar, bVar);
            if (!bVar.f25506b) {
                cVar.f25510b += bVar.f25505a * cVar.f25514f;
                if (!bVar.f25507c || cVar.f25520l != null || !a10.e()) {
                    int i13 = cVar.f25511c;
                    int i14 = bVar.f25505a;
                    cVar.f25511c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f25515g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f25505a;
                    cVar.f25515g = i16;
                    int i17 = cVar.f25511c;
                    if (i17 < 0) {
                        cVar.f25515g = i16 + i17;
                    }
                    v2(vVar, cVar);
                }
                if (z10 && bVar.f25508d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f25511c;
    }

    View a2(boolean z10, boolean z11) {
        return this.f25497x ? g2(0, O(), z10, z11) : g2(O() - 1, -1, z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.v vVar, RecyclerView.A a10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iK2;
        int i14;
        View viewH;
        int iG;
        int i15;
        int i16 = -1;
        if (!(this.f25487D == null && this.f25484A == -1) && a10.b() == 0) {
            o1(vVar);
            return;
        }
        d dVar = this.f25487D;
        if (dVar != null && dVar.a()) {
            this.f25484A = this.f25487D.f25522q;
        }
        X1();
        this.f25493t.f25509a = false;
        A2();
        View viewA0 = a0();
        a aVar = this.f25488E;
        if (!aVar.f25504e || this.f25484A != -1 || this.f25487D != null) {
            aVar.e();
            a aVar2 = this.f25488E;
            aVar2.f25503d = this.f25497x ^ this.f25498y;
            H2(vVar, a10, aVar2);
            this.f25488E.f25504e = true;
        } else if (viewA0 != null && (this.f25494u.g(viewA0) >= this.f25494u.i() || this.f25494u.d(viewA0) <= this.f25494u.m())) {
            this.f25488E.c(viewA0, l0(viewA0));
        }
        c cVar = this.f25493t;
        cVar.f25514f = cVar.f25519k >= 0 ? 1 : -1;
        int[] iArr = this.f25491H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(a10, iArr);
        int iMax = Math.max(0, this.f25491H[0]) + this.f25494u.m();
        int iMax2 = Math.max(0, this.f25491H[1]) + this.f25494u.j();
        if (a10.e() && (i14 = this.f25484A) != -1 && this.f25485B != Integer.MIN_VALUE && (viewH = H(i14)) != null) {
            if (this.f25497x) {
                i15 = this.f25494u.i() - this.f25494u.d(viewH);
                iG = this.f25485B;
            } else {
                iG = this.f25494u.g(viewH) - this.f25494u.m();
                i15 = this.f25485B;
            }
            int i17 = i15 - iG;
            if (i17 > 0) {
                iMax += i17;
            } else {
                iMax2 -= i17;
            }
        }
        a aVar3 = this.f25488E;
        if (!aVar3.f25503d ? !this.f25497x : this.f25497x) {
            i16 = 1;
        }
        u2(vVar, a10, aVar3, i16);
        B(vVar);
        this.f25493t.f25521m = z2();
        this.f25493t.f25518j = a10.e();
        this.f25493t.f25517i = 0;
        a aVar4 = this.f25488E;
        if (aVar4.f25503d) {
            M2(aVar4);
            c cVar2 = this.f25493t;
            cVar2.f25516h = iMax;
            Y1(vVar, cVar2, a10, false);
            c cVar3 = this.f25493t;
            i11 = cVar3.f25510b;
            int i18 = cVar3.f25512d;
            int i19 = cVar3.f25511c;
            if (i19 > 0) {
                iMax2 += i19;
            }
            K2(this.f25488E);
            c cVar4 = this.f25493t;
            cVar4.f25516h = iMax2;
            cVar4.f25512d += cVar4.f25513e;
            Y1(vVar, cVar4, a10, false);
            c cVar5 = this.f25493t;
            i10 = cVar5.f25510b;
            int i20 = cVar5.f25511c;
            if (i20 > 0) {
                L2(i18, i11);
                c cVar6 = this.f25493t;
                cVar6.f25516h = i20;
                Y1(vVar, cVar6, a10, false);
                i11 = this.f25493t.f25510b;
            }
        } else {
            K2(aVar4);
            c cVar7 = this.f25493t;
            cVar7.f25516h = iMax2;
            Y1(vVar, cVar7, a10, false);
            c cVar8 = this.f25493t;
            i10 = cVar8.f25510b;
            int i21 = cVar8.f25512d;
            int i22 = cVar8.f25511c;
            if (i22 > 0) {
                iMax += i22;
            }
            M2(this.f25488E);
            c cVar9 = this.f25493t;
            cVar9.f25516h = iMax;
            cVar9.f25512d += cVar9.f25513e;
            Y1(vVar, cVar9, a10, false);
            c cVar10 = this.f25493t;
            i11 = cVar10.f25510b;
            int i23 = cVar10.f25511c;
            if (i23 > 0) {
                J2(i21, i10);
                c cVar11 = this.f25493t;
                cVar11.f25516h = i23;
                Y1(vVar, cVar11, a10, false);
                i10 = this.f25493t.f25510b;
            }
        }
        if (O() > 0) {
            if (this.f25497x ^ this.f25498y) {
                int iK3 = k2(i10, vVar, a10, true);
                i12 = i11 + iK3;
                i13 = i10 + iK3;
                iK2 = l2(i12, vVar, a10, false);
            } else {
                int iL2 = l2(i11, vVar, a10, true);
                i12 = i11 + iL2;
                i13 = i10 + iL2;
                iK2 = k2(i13, vVar, a10, false);
            }
            i11 = i12 + iK2;
            i10 = i13 + iK2;
        }
        t2(vVar, a10, i11, i10);
        if (a10.e()) {
            this.f25488E.e();
        } else {
            this.f25494u.s();
        }
        this.f25495v = this.f25498y;
    }

    View b2(boolean z10, boolean z11) {
        return this.f25497x ? g2(O() - 1, -1, z10, z11) : g2(0, O(), z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF c(int i10) {
        if (O() == 0) {
            return null;
        }
        int i11 = (i10 < l0(N(0))) != this.f25497x ? -1 : 1;
        return this.f25492s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.A a10) {
        super.c1(a10);
        this.f25487D = null;
        this.f25484A = -1;
        this.f25485B = Integer.MIN_VALUE;
        this.f25488E.e();
    }

    public int c2() {
        View viewG2 = g2(0, O(), false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    public int e2() {
        View viewG2 = g2(O() - 1, -1, false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    View f2(int i10, int i11) {
        int i12;
        int i13;
        X1();
        if (i11 <= i10 && i11 >= i10) {
            return N(i10);
        }
        if (this.f25494u.g(N(i10)) < this.f25494u.m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f25492s == 0 ? this.f25684e.a(i10, i11, i12, i13) : this.f25685f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.f25487D = dVar;
            if (this.f25484A != -1) {
                dVar.b();
            }
            x1();
        }
    }

    View g2(int i10, int i11, boolean z10, boolean z11) {
        X1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f25492s == 0 ? this.f25684e.a(i10, i11, i12, i13) : this.f25685f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable h1() {
        if (this.f25487D != null) {
            return new d(this.f25487D);
        }
        d dVar = new d();
        if (O() <= 0) {
            dVar.b();
            return dVar;
        }
        X1();
        boolean z10 = this.f25495v ^ this.f25497x;
        dVar.f25524s = z10;
        if (z10) {
            View viewM2 = m2();
            dVar.f25523r = this.f25494u.i() - this.f25494u.d(viewM2);
            dVar.f25522q = l0(viewM2);
            return dVar;
        }
        View viewN2 = n2();
        dVar.f25522q = l0(viewN2);
        dVar.f25523r = this.f25494u.g(viewN2) - this.f25494u.m();
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View j2(RecyclerView.v vVar, RecyclerView.A a10, boolean z10, boolean z11) {
        int i10;
        int iO;
        int i11;
        X1();
        int iO2 = O();
        if (z11) {
            iO = O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iO2;
            iO = 0;
            i11 = 1;
        }
        int iB = a10.b();
        int iM = this.f25494u.m();
        int i12 = this.f25494u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iO != i10) {
            View viewN = N(iO);
            int iL0 = l0(viewN);
            int iG = this.f25494u.g(viewN);
            int iD = this.f25494u.d(viewN);
            if (iL0 >= 0 && iL0 < iB) {
                if (!((RecyclerView.q) viewN.getLayoutParams()).c()) {
                    boolean z12 = iD <= iM && iG < iM;
                    boolean z13 = iG >= i12 && iD > i12;
                    if (!z12 && !z13) {
                        return viewN;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewN;
                        } else if (view == null) {
                            view = viewN;
                        }
                    } else if (z12) {
                        view2 = viewN;
                    } else if (view == null) {
                        view = viewN;
                    }
                } else if (view3 == null) {
                    view3 = viewN;
                }
            }
            iO += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void l(String str) {
        if (this.f25487D == null) {
            super.l(str);
        }
    }

    protected int o2(RecyclerView.A a10) {
        if (a10.d()) {
            return this.f25494u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return this.f25492s == 0;
    }

    public int p2() {
        return this.f25492s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return this.f25492s == 1;
    }

    protected boolean q2() {
        return d0() == 1;
    }

    public boolean r2() {
        return this.f25499z;
    }

    void s2(RecyclerView.v vVar, RecyclerView.A a10, c cVar, b bVar) {
        int iF;
        int i10;
        int i11;
        int i12;
        int iI0;
        int iF2;
        int i13;
        int i14;
        View viewD = cVar.d(vVar);
        if (viewD == null) {
            bVar.f25506b = true;
            return;
        }
        RecyclerView.q qVar = (RecyclerView.q) viewD.getLayoutParams();
        if (cVar.f25520l == null) {
            if (this.f25497x == (cVar.f25514f == -1)) {
                i(viewD);
            } else {
                j(viewD, 0);
            }
        } else {
            if (this.f25497x == (cVar.f25514f == -1)) {
                g(viewD);
            } else {
                h(viewD, 0);
            }
        }
        E0(viewD, 0, 0);
        bVar.f25505a = this.f25494u.e(viewD);
        if (this.f25492s == 1) {
            if (q2()) {
                iF2 = s0() - j0();
                iI0 = iF2 - this.f25494u.f(viewD);
            } else {
                iI0 = i0();
                iF2 = this.f25494u.f(viewD) + iI0;
            }
            if (cVar.f25514f == -1) {
                i14 = cVar.f25510b;
                i13 = i14 - bVar.f25505a;
            } else {
                i13 = cVar.f25510b;
                i14 = bVar.f25505a + i13;
            }
            int i15 = iI0;
            i12 = i13;
            i11 = i15;
            iF = i14;
            i10 = iF2;
        } else {
            int iK0 = k0();
            iF = this.f25494u.f(viewD) + iK0;
            if (cVar.f25514f == -1) {
                int i16 = cVar.f25510b;
                i11 = i16 - bVar.f25505a;
                i10 = i16;
            } else {
                int i17 = cVar.f25510b;
                i10 = bVar.f25505a + i17;
                i11 = i17;
            }
            i12 = iK0;
        }
        D0(viewD, i11, i12, i10, iF);
        if (qVar.c() || qVar.b()) {
            bVar.f25507c = true;
        }
        bVar.f25508d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void t(int i10, int i11, RecyclerView.A a10, RecyclerView.p.c cVar) {
        if (this.f25492s != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        X1();
        I2(i10 > 0 ? 1 : -1, Math.abs(i10), true, a10);
        R1(a10, this.f25493t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void u(int i10, RecyclerView.p.c cVar) {
        boolean z10;
        int i11;
        d dVar = this.f25487D;
        if (dVar == null || !dVar.a()) {
            A2();
            z10 = this.f25497x;
            i11 = this.f25484A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            d dVar2 = this.f25487D;
            z10 = dVar2.f25524s;
            i11 = dVar2.f25522q;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f25490G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    void u2(RecyclerView.v vVar, RecyclerView.A a10, a aVar, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.A a10) {
        return S1(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.A a10) {
        return T1(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.A a10) {
        return U1(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.A a10) {
        return S1(a10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.A a10) {
        return T1(a10);
    }

    boolean z2() {
        return this.f25494u.k() == 0 && this.f25494u.h() == 0;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f25492s = 1;
        this.f25496w = false;
        this.f25497x = false;
        this.f25498y = false;
        this.f25499z = true;
        this.f25484A = -1;
        this.f25485B = Integer.MIN_VALUE;
        this.f25487D = null;
        this.f25488E = new a();
        this.f25489F = new b();
        this.f25490G = 2;
        this.f25491H = new int[2];
        RecyclerView.p.d dVarM0 = RecyclerView.p.m0(context, attributeSet, i10, i11);
        C2(dVarM0.f25700a);
        D2(dVarM0.f25702c);
        E2(dVarM0.f25703d);
    }
}
