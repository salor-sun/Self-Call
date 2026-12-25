package androidx.compose.ui.layout;

import G.F1;
import G.InterfaceC0871x0;
import G.InterfaceC0877z0;
import G.Q1;
import G.W1;
import Q.AbstractC1231l;
import Q.F;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1765p0;
import androidx.core.view.D0;
import androidx.core.view.H;
import java.util.List;
import p170m0.C;
import p225q.AbstractC2869n;
import p225q.L;
import p225q.O;
import p225q.Z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends C1765p0.b implements Runnable, H, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AndroidComposeView f21964q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f21965r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f21966s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private D0 f21967t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Z f21968u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC0871x0 f21969v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final L f21970w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final F f21971x;

    public f(AndroidComposeView androidComposeView) {
        super(1);
        this.f21964q = androidComposeView;
        O o10 = new O(9);
        z.a aVar = z.f22078a;
        o10.x(aVar.a(), new C("caption bar"));
        o10.x(aVar.b(), new C("display cutout"));
        o10.x(aVar.c(), new C("ime"));
        o10.x(aVar.d(), new C("mandatory system gestures"));
        o10.x(aVar.e(), new C("navigation bars"));
        o10.x(aVar.f(), new C("status bars"));
        o10.x(aVar.g(), new C("system gestures"));
        o10.x(aVar.h(), new C("tappable element"));
        o10.x(aVar.i(), new C("waterfall"));
        this.f21968u = o10;
        this.f21969v = F1.a(0);
        this.f21970w = new L(4);
        this.f21971x = Q1.c();
    }

    private final void f(C c10) {
        c10.i(false);
        c10.n(p170m0.B.a());
        c10.o(p170m0.B.a());
    }

    private final void g(C c10, C1765p0 c1765p0) {
        c10.l(c1765p0.c());
        c10.h(c1765p0.a());
        c10.k(c1765p0.b());
    }

    private final void h(D0 d10) {
        long j10;
        boolean z10;
        long j11;
        char c10;
        char c11;
        char c12;
        char c13;
        int i10;
        boolean z11;
        boolean z12;
        long jA;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        int i11;
        long j12;
        int i12;
        AbstractC2869n abstractC2869n = B.f21940a;
        int[] iArr5 = abstractC2869n.f41779b;
        Object[] objArr = abstractC2869n.f41780c;
        long[] jArr5 = abstractC2869n.f41778a;
        int i13 = 2;
        int length = jArr5.length - 2;
        long j13 = -9187201950435737472L;
        int i14 = 8;
        if (length >= 0) {
            int i15 = 0;
            z11 = false;
            z12 = false;
            z10 = true;
            j11 = 255;
            while (true) {
                long j14 = jArr5[i15];
                c10 = 7;
                c11 = 16;
                if ((((~j14) << 7) & j14 & j13) != j13) {
                    int i16 = 8 - ((~(i15 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j14 & 255) < 128) {
                            int i18 = (i15 << 3) + i17;
                            int i19 = iArr5[i18];
                            z zVar = (z) objArr[i18];
                            X0.b bVarF = d10.f(i19);
                            j12 = j13;
                            i12 = i13;
                            i11 = i14;
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            long jA2 = p170m0.A.a((((long) bVarF.f18410b) << 32) | (((long) bVarF.f18409a) << 48) | (((long) bVarF.f18411c) << 16) | ((long) bVarF.f18412d));
                            Object objE = this.f21968u.e(zVar);
                            p026bb.n.d(objE);
                            C c14 = (C) objE;
                            if (!p170m0.A.b(jA2, c14.a())) {
                                c14.j(jA2);
                                z11 = true;
                                if (!p170m0.A.b(jA2, p170m0.B.b())) {
                                    z12 = true;
                                }
                            }
                        } else {
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            i11 = i14;
                            j12 = j13;
                            i12 = i13;
                        }
                        j14 >>= i11;
                        i17++;
                        i13 = i12;
                        i14 = i11;
                        j13 = j12;
                        iArr5 = iArr4;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j10 = j13;
                    c12 = ' ';
                    c13 = '0';
                    i10 = i13;
                    if (i16 != i14) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j10 = j13;
                    c12 = ' ';
                    c13 = '0';
                    i10 = i13;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                i13 = i10;
                j13 = j10;
                iArr5 = iArr3;
                jArr5 = jArr3;
                i14 = 8;
            }
        } else {
            j10 = -9187201950435737472L;
            z10 = true;
            j11 = 255;
            c10 = 7;
            c11 = 16;
            c12 = ' ';
            c13 = '0';
            i10 = 2;
            z11 = false;
            z12 = false;
        }
        p225q.F f10 = B.f21942c;
        int[] iArr6 = f10.f41779b;
        Object[] objArr2 = f10.f41780c;
        long[] jArr6 = f10.f41778a;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int i20 = 0;
            while (true) {
                long j15 = jArr6[i20];
                if ((((~j15) << c10) & j15 & j10) != j10) {
                    int i21 = 8 - ((~(i20 - length2)) >>> 31);
                    int i22 = 0;
                    while (i22 < i21) {
                        if ((j15 & j11) < 128) {
                            int i23 = (i20 << 3) + i22;
                            int i24 = iArr6[i23];
                            Object objE2 = this.f21968u.e((z) objArr2[i23]);
                            p026bb.n.d(objE2);
                            C c15 = (C) objE2;
                            if (i24 != D0.n.c()) {
                                X0.b bVarG = d10.g(i24);
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                                long jA3 = p170m0.A.a((((long) bVarG.f18410b) << c12) | (((long) bVarG.f18409a) << c13) | (((long) bVarG.f18411c) << c11) | ((long) bVarG.f18412d));
                                if (!p170m0.A.b(c15.b(), jA3)) {
                                    c15.m(jA3);
                                    z11 = z10;
                                    if (!p170m0.A.b(jA3, p170m0.B.b())) {
                                        z12 = z11;
                                    }
                                }
                            } else {
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                            }
                            c15.p(d10.q(i24));
                        } else {
                            jArr2 = jArr6;
                            iArr2 = iArr6;
                        }
                        j15 >>= 8;
                        i22++;
                        jArr6 = jArr2;
                        iArr6 = iArr2;
                    }
                    jArr = jArr6;
                    iArr = iArr6;
                    if (i21 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    iArr = iArr6;
                }
                if (i20 == length2) {
                    break;
                }
                i20++;
                jArr6 = jArr;
                iArr6 = iArr;
            }
        }
        androidx.core.view.r rVarE = d10.e();
        if (rVarE == null) {
            jA = p170m0.B.b();
        } else {
            X0.b bVarF2 = rVarE.f();
            jA = p170m0.A.a((((long) bVarF2.f18409a) << c13) | (((long) bVarF2.f18410b) << c12) | (((long) bVarF2.f18411c) << c11) | ((long) bVarF2.f18412d));
        }
        Z z13 = this.f21968u;
        z.a aVar = z.f22078a;
        Object objE3 = z13.e(aVar.i());
        p026bb.n.d(objE3);
        C c16 = (C) objE3;
        if (!p170m0.A.b(c16.a(), jA)) {
            c16.j(jA);
            c16.m(jA);
            z11 = z10;
            if (!p170m0.A.b(jA, p170m0.B.b())) {
                z12 = z11;
            }
        }
        long jB = rVarE == null ? p170m0.B.b() : p170m0.A.a((((long) rVarE.e()) << c12) | (((long) rVarE.c()) << c13) | (((long) rVarE.d()) << c11) | ((long) rVarE.b()));
        Object objE4 = this.f21968u.e(aVar.b());
        p026bb.n.d(objE4);
        C c17 = (C) objE4;
        if (!p170m0.A.b(jB, c17.a())) {
            c17.j(jB);
            c17.m(jB);
            z11 = z10;
            if (!p170m0.A.b(jB, p170m0.B.b())) {
                z12 = z11;
            }
        }
        if (rVarE != null) {
            List listA = rVarE.a();
            if (listA.size() < this.f21970w.d()) {
                this.f21970w.s(listA.size(), this.f21970w.d());
                this.f21971x.P(listA.size(), this.f21971x.size());
                z11 = z10;
            } else {
                int size = listA.size() - this.f21970w.d();
                int i25 = 0;
                while (i25 < size) {
                    L l10 = this.f21970w;
                    l10.k(W1.d(listA.get(l10.d()), null, i10, null));
                    this.f21971x.add(q.a("display cutout rect " + this.f21970w.d()));
                    i25++;
                    z11 = z10;
                }
            }
            int size2 = listA.size();
            for (int i26 = 0; i26 < size2; i26++) {
                Rect rect = (Rect) listA.get(i26);
                InterfaceC0877z0 interfaceC0877z0 = (InterfaceC0877z0) this.f21970w.c(i26);
                if (!p026bb.n.c(interfaceC0877z0.getValue(), rect)) {
                    interfaceC0877z0.setValue(rect);
                    z11 = z10;
                }
            }
            if (!listA.isEmpty()) {
                z12 = z10;
            }
        } else if (this.f21970w.d() > 0) {
            this.f21970w.n();
            this.f21971x.clear();
            z11 = z10;
        }
        if ((z12 || this.f21969v.d() != 0) && z11) {
            InterfaceC0871x0 interfaceC0871x0 = this.f21969v;
            interfaceC0871x0.f(interfaceC0871x0.d() + 1);
            AbstractC1231l.f13229e.m();
        }
    }

    @Override // androidx.core.view.H
    public D0 a(View view, D0 d10) {
        if (this.f21965r) {
            this.f21967t = d10;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return d10;
            }
        } else if (this.f21966s == 0) {
            h(d10);
        }
        return d10;
    }

    public final F b() {
        return this.f21971x;
    }

    public final L c() {
        return this.f21970w;
    }

    public final InterfaceC0871x0 d() {
        return this.f21969v;
    }

    public final Z e() {
        return this.f21968u;
    }

    @Override // androidx.core.view.C1765p0.b
    public void onEnd(C1765p0 c1765p0) {
        this.f21965r = false;
        int iD = c1765p0.d();
        this.f21966s &= ~iD;
        this.f21967t = null;
        z zVar = (z) B.f21942c.b(iD);
        if (zVar != null) {
            Object objE = this.f21968u.e(zVar);
            p026bb.n.d(objE);
            C c10 = (C) objE;
            c10.l(0.0f);
            c10.h(1.0f);
            c10.k(0L);
            c10.l(0.0f);
            f(c10);
            InterfaceC0871x0 interfaceC0871x0 = this.f21969v;
            interfaceC0871x0.f(interfaceC0871x0.d() + 1);
            AbstractC1231l.f13229e.m();
        }
        super.onEnd(c1765p0);
    }

    @Override // androidx.core.view.C1765p0.b
    public void onPrepare(C1765p0 c1765p0) {
        this.f21965r = true;
        super.onPrepare(c1765p0);
    }

    @Override // androidx.core.view.C1765p0.b
    public D0 onProgress(D0 d10, List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1765p0 c1765p0 = (C1765p0) list.get(i10);
            z zVar = (z) B.f21942c.b(c1765p0.d());
            if (zVar != null) {
                Object objE = this.f21968u.e(zVar);
                p026bb.n.d(objE);
                C c10 = (C) objE;
                if (c10.g()) {
                    g(c10, c1765p0);
                }
            }
        }
        h(d10);
        return d10;
    }

    @Override // androidx.core.view.C1765p0.b
    public C1765p0.a onStart(C1765p0 c1765p0, C1765p0.a aVar) {
        D0 d10 = this.f21967t;
        this.f21965r = false;
        this.f21967t = null;
        if (c1765p0.b() > 0 && d10 != null) {
            int iD = c1765p0.d();
            this.f21966s |= iD;
            z zVar = (z) B.f21942c.b(iD);
            if (zVar != null) {
                Object objE = this.f21968u.e(zVar);
                p026bb.n.d(objE);
                C c10 = (C) objE;
                X0.b bVarF = d10.f(iD);
                long jA = p170m0.A.a(((long) bVarF.f18412d) | (((long) bVarF.f18409a) << 48) | (((long) bVarF.f18410b) << 32) | (((long) bVarF.f18411c) << 16));
                long jA2 = c10.a();
                if (!p170m0.A.b(jA, jA2)) {
                    c10.n(jA2);
                    c10.o(jA);
                    c10.i(true);
                    g(c10, c1765p0);
                    InterfaceC0871x0 interfaceC0871x0 = this.f21969v;
                    interfaceC0871x0.f(interfaceC0871x0.d() + 1);
                    AbstractC1231l.f13229e.m();
                }
            }
        }
        return super.onStart(c1765p0, aVar);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        AbstractC1735a0.A0(view, this);
        AbstractC1735a0.H0(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        AbstractC1735a0.A0(view, null);
        AbstractC1735a0.H0(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f21965r) {
            this.f21966s = 0;
            this.f21965r = false;
            D0 d10 = this.f21967t;
            if (d10 != null) {
                h(d10);
                this.f21967t = null;
            }
        }
    }
}
