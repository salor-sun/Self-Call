package p338y0;

import D0.a;
import F0.c;
import F0.e;
import F0.i;
import H0.d;
import I0.h;
import I0.j;
import I0.s;
import K0.b;
import Na.AbstractC1199u;
import Z.g;
import Z.k;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.E;
import p001a0.M;
import p001a0.P;
import p001a0.S;
import p001a0.o0;
import p001a0.w0;
import p026bb.AbstractC1945c;
import p026bb.n;
import p352z0.i0;

/* JADX INFO: renamed from: y0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3200a implements InterfaceC3239u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f45575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f45578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i0 f45579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CharSequence f45580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f45581g;

    /* JADX INFO: renamed from: y0.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0616a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45582a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45582a = iArr;
        }
    }

    public /* synthetic */ C3200a(e eVar, int i10, int i11, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, i10, i11, j10);
    }

    private final boolean B(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void C(S s10) {
        Canvas canvasC = E.c(s10);
        if (i()) {
            canvasC.save();
            canvasC.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.f45579e.G(canvasC);
        if (i()) {
            canvasC.restore();
        }
    }

    private final i0 v(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence) {
        return new i0(charSequence, getWidth(), A(), i10, truncateAt, this.f45575a.i(), 1.0f, 0.0f, c.b(this.f45575a.h()), true, i12, i14, i15, i16, i13, i11, null, null, this.f45575a.g(), 196736, null);
    }

    static /* synthetic */ i0 w(C3200a c3200a, int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence, int i17, Object obj) {
        return c3200a.v(i10, i11, truncateAt, i12, i13, i14, i15, i16, (i17 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? c3200a.f45580f : charSequence);
    }

    private final d[] z(i0 i0Var) {
        if (!(i0Var.D() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceD = i0Var.D();
        n.e(charSequenceD, "null cannot be cast to non-null type android.text.Spanned");
        if (!B((Spanned) charSequenceD, d.class)) {
            return null;
        }
        CharSequence charSequenceD2 = i0Var.D();
        n.e(charSequenceD2, "null cannot be cast to non-null type android.text.Spanned");
        return (d[]) ((Spanned) charSequenceD2).getSpans(0, i0Var.D().length(), d.class);
    }

    public final i A() {
        return this.f45575a.j();
    }

    @Override // p338y0.InterfaceC3239u
    public h a(int i10) {
        return this.f45579e.x(this.f45579e.p(i10)) == 1 ? h.Ltr : h.Rtl;
    }

    @Override // p338y0.InterfaceC3239u
    public float b(int i10) {
        return this.f45579e.v(i10);
    }

    @Override // p338y0.InterfaceC3239u
    public g c(int i10) {
        if (!(i10 >= 0 && i10 <= this.f45580f.length())) {
            a.a("offset(" + i10 + ") is out of bounds [0," + this.f45580f.length() + ']');
        }
        float fZ = i0.z(this.f45579e, i10, false, 2, null);
        int iP = this.f45579e.p(i10);
        return new g(fZ, this.f45579e.v(iP), fZ, this.f45579e.k(iP));
    }

    @Override // p338y0.InterfaceC3239u
    public float d() {
        return y(0);
    }

    @Override // p338y0.InterfaceC3239u
    public int e(int i10) {
        return this.f45579e.u(i10);
    }

    @Override // p338y0.InterfaceC3239u
    public int f(int i10, boolean z10) {
        return z10 ? this.f45579e.w(i10) : this.f45579e.o(i10);
    }

    @Override // p338y0.InterfaceC3239u
    public int g() {
        return this.f45579e.l();
    }

    @Override // p338y0.InterfaceC3239u
    public float getHeight() {
        return this.f45579e.e();
    }

    @Override // p338y0.InterfaceC3239u
    public float getWidth() {
        return b.l(this.f45578d);
    }

    @Override // p338y0.InterfaceC3239u
    public float h(int i10) {
        return this.f45579e.t(i10);
    }

    @Override // p338y0.InterfaceC3239u
    public boolean i() {
        return this.f45579e.c();
    }

    @Override // p338y0.InterfaceC3239u
    public int j(float f10) {
        return this.f45579e.q((int) f10);
    }

    @Override // p338y0.InterfaceC3239u
    public o0 k(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f45580f.length())) {
            a.a("start(" + i10 + ") or end(" + i11 + ") is out of range [0.." + this.f45580f.length() + "], or start > end!");
        }
        Path path = new Path();
        this.f45579e.C(i10, i11, path);
        return M.c(path);
    }

    @Override // p338y0.InterfaceC3239u
    public float l(int i10) {
        return this.f45579e.s(i10);
    }

    @Override // p338y0.InterfaceC3239u
    public void m(S s10, long j10, w0 w0Var, j jVar, p029c0.g gVar, int i10) {
        int iC = A().c();
        i iVarA = A();
        iVarA.h(j10);
        iVarA.j(w0Var);
        iVarA.k(jVar);
        iVarA.i(gVar);
        iVarA.e(i10);
        C(s10);
        A().e(iC);
    }

    @Override // p338y0.InterfaceC3239u
    public void n(long j10, float[] fArr, int i10) {
        this.f45579e.a(P0.j(j10), P0.i(j10), fArr, i10);
    }

    @Override // p338y0.InterfaceC3239u
    public float o() {
        return y(g() - 1);
    }

    @Override // p338y0.InterfaceC3239u
    public int p(int i10) {
        return this.f45579e.p(i10);
    }

    @Override // p338y0.InterfaceC3239u
    public h q(int i10) {
        return this.f45579e.F(i10) ? h.Rtl : h.Ltr;
    }

    @Override // p338y0.InterfaceC3239u
    public void r(S s10, P p10, float f10, w0 w0Var, j jVar, p029c0.g gVar, int i10) {
        int iC = A().c();
        i iVarA = A();
        float width = getWidth();
        iVarA.f(p10, k.d((((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), f10);
        iVarA.j(w0Var);
        iVarA.k(jVar);
        iVarA.i(gVar);
        iVarA.e(i10);
        C(s10);
        A().e(iC);
    }

    @Override // p338y0.InterfaceC3239u
    public float s(int i10) {
        return this.f45579e.k(i10);
    }

    @Override // p338y0.InterfaceC3239u
    public g t(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f45580f.length()) {
            z10 = true;
        }
        if (!z10) {
            a.a("offset(" + i10 + ") is out of bounds [0," + this.f45580f.length() + ')');
        }
        RectF rectFB = this.f45579e.b(i10);
        return new g(rectFB.left, rectFB.top, rectFB.right, rectFB.bottom);
    }

    @Override // p338y0.InterfaceC3239u
    public List u() {
        return this.f45581g;
    }

    public float x(int i10, boolean z10) {
        return z10 ? i0.z(this.f45579e, i10, false, 2, null) : i0.B(this.f45579e, i10, false, 2, null);
    }

    public float y(int i10) {
        return this.f45579e.j(i10);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:53:0x0188  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cf A[LOOP:0: B:57:0x01c9->B:59:0x01cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0215  */
    /* JADX WARN: Code duplicated, block: B:67:0x022b  */
    /* JADX WARN: Code duplicated, block: B:68:0x022d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0240  */
    /* JADX WARN: Code duplicated, block: B:77:0x0249  */
    /* JADX WARN: Code duplicated, block: B:78:0x024b  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01fe, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v5, types: [y0.a] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    private C3200a(e eVar, int i10, int i11, long j10) {
        TextUtils.TruncateAt truncateAt;
        i0 i0VarW;
        int i12;
        int i13;
        int i14;
        ?? r13;
        ?? r10;
        d[] dVarArrZ;
        CharSequence charSequence;
        Spanned spanned;
        ArrayList arrayList;
        int i15;
        List listL;
        int spanEnd;
        int iP;
        ?? r11;
        ?? r12;
        ?? r14;
        g gVar;
        float fX;
        float fJ;
        int iB;
        float fV;
        float fB;
        float fJ2;
        Iterator itA;
        C3200a c3200a;
        int i16;
        this.f45575a = eVar;
        this.f45576b = i10;
        this.f45577c = i11;
        this.f45578d = j10;
        if (!(b.m(j10) == 0 && b.n(j10) == 0)) {
            a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (!(i10 >= 1)) {
            a.a("maxLines should be greater than 0");
        }
        R0 r0H = eVar.h();
        s.a aVar = s.f7354a;
        CharSequence charSequenceI = AbstractC3202b.k(r0H, s.g(i11, aVar.b())) ? AbstractC3202b.i(eVar.f()) : eVar.f();
        this.f45580f = charSequenceI;
        int iL = AbstractC3202b.l(r0H.z());
        boolean zK = I0.i.k(r0H.z(), I0.i.f7309b.c());
        int iN = AbstractC3202b.n(r0H.v().c());
        int iM = AbstractC3202b.m(I0.e.g(r0H.r()));
        int iO = AbstractC3202b.o(I0.e.h(r0H.r()));
        int iP2 = AbstractC3202b.p(I0.e.i(r0H.r()));
        if (s.g(i11, aVar.b())) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            if (!s.g(i11, aVar.c())) {
                if (s.g(i11, aVar.d())) {
                    truncateAt = TextUtils.TruncateAt.START;
                } else {
                    truncateAt = null;
                }
                TextUtils.TruncateAt truncateAt2 = truncateAt;
                CharSequence charSequence2 = charSequenceI;
                i0VarW = w(this, iL, zK, truncateAt2, i10, iN, iM, iO, iP2, null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, null);
                if (Build.VERSION.SDK_INT < 35 || A().getLetterSpacing() == 0.0f || (!(s.g(i11, aVar.d()) || s.g(i11, aVar.c())) || i0VarW.m(0) <= 0)) {
                    i12 = i10;
                    i13 = 1;
                } else {
                    int iN2 = i0VarW.n(0);
                    i13 = 1;
                    i12 = i10;
                    i0VarW = v(iL, zK, truncateAt2, i12, iN, iM, iO, iP2, TextUtils.concat(charSequence2.subSequence(0, iN2), "…", charSequence2.subSequence(i0VarW.m(0) + iN2, charSequence2.length())));
                }
                if (s.g(i11, aVar.b()) || i0VarW.e() <= b.k(j10) || i12 <= i13) {
                    C3200a c3200a2 = this;
                    i14 = 2;
                    r13 = i13;
                    c3200a2.f45579e = i0VarW;
                    r10 = c3200a2;
                } else {
                    int iJ = AbstractC3202b.j(i0VarW, b.k(j10));
                    if (iJ < 0 || iJ == i12) {
                        c3200a = this;
                        i14 = 2;
                        i16 = i13;
                    } else {
                        int iE = p111hb.g.e(iJ, i13);
                        i14 = 2;
                        i16 = i13;
                        C3200a c3200a3 = this;
                        i0VarW = w(c3200a3, iL, zK, truncateAt2, iE, iN, iM, iO, iP2, null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, null);
                        c3200a = c3200a3;
                    }
                    c3200a.f45579e = i0VarW;
                    r10 = c3200a;
                    r13 = i16;
                }
                r10.A().f(r0H.g(), k.d((((long) Float.floatToRawIntBits(r10.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r10.getWidth())) << 32)), r0H.d());
                dVarArrZ = r10.z(r10.f45579e);
                if (dVarArrZ != null) {
                    itA = AbstractC1945c.a(dVarArrZ);
                    while (itA.hasNext()) {
                        ((d) itA.next()).c(k.d((((long) Float.floatToRawIntBits(r10.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r10.getWidth())) << 32)));
                    }
                }
                charSequence = r10.f45580f;
                if (charSequence instanceof Spanned) {
                    spanned = (Spanned) charSequence;
                    Object[] spans = spanned.getSpans(0, charSequence.length(), A0.j.class);
                    arrayList = new ArrayList(spans.length);
                    for (Object obj : spans) {
                        A0.j jVar = (A0.j) obj;
                        int spanStart = spanned.getSpanStart(jVar);
                        spanEnd = spanned.getSpanEnd(jVar);
                        iP = r10.f45579e.p(spanStart);
                        if (iP >= r10.f45576b) {
                            r11 = r13;
                        } else {
                            r11 = 0;
                        }
                        if (r10.f45579e.m(iP) > 0 || spanEnd <= r10.f45579e.n(iP)) {
                            r12 = 0;
                        } else {
                            r12 = r13;
                        }
                        if (spanEnd > r10.f45579e.o(iP)) {
                            r14 = r13;
                        } else {
                            r14 = 0;
                        }
                        if (r12 != 0 && r14 == 0 && r11 == 0) {
                            int i17 = C0616a.f45582a[r10.q(spanStart).ordinal()];
                            if (i17 == r13) {
                                fX = r10.x(spanStart, r13);
                            } else {
                                if (i17 != i14) {
                                    throw new Ma.n();
                                }
                                fX = r10.x(spanStart, r13) - jVar.d();
                            }
                            float fD = jVar.d() + fX;
                            i0 i0Var = r10.f45579e;
                            switch (jVar.c()) {
                                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                                    fJ = i0Var.j(iP);
                                    iB = jVar.b();
                                    fV = fJ - iB;
                                    gVar = new g(fX, fV, fD, jVar.b() + fV);
                                    break;
                                case 1:
                                    fV = i0Var.v(iP);
                                    gVar = new g(fX, fV, fD, jVar.b() + fV);
                                    break;
                                case 2:
                                    fJ = i0Var.k(iP);
                                    iB = jVar.b();
                                    fV = fJ - iB;
                                    gVar = new g(fX, fV, fD, jVar.b() + fV);
                                    break;
                                case 3:
                                    fV = ((i0Var.v(iP) + i0Var.k(iP)) - jVar.b()) / i14;
                                    gVar = new g(fX, fV, fD, jVar.b() + fV);
                                    break;
                                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                                    fB = jVar.a().ascent;
                                    fJ2 = i0Var.j(iP);
                                    fV = fB + fJ2;
                                    gVar = new g(fX, fV, fD, jVar.b() + fV);
                                    break;
                                case 5:
                                    fV = (jVar.a().descent + i0Var.j(iP)) - jVar.b();
                                    gVar = new g(fX, fV, fD, jVar.b() + fV);
                                    break;
                                case 6:
                                    Paint.FontMetricsInt fontMetricsIntA = jVar.a();
                                    fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - jVar.b()) / i14;
                                    fJ2 = i0Var.j(iP);
                                    fV = fB + fJ2;
                                    gVar = new g(fX, fV, fD, jVar.b() + fV);
                                    break;
                                default:
                                    throw new IllegalStateException("unexpected verticalAlignment");
                            }
                        } else {
                            gVar = null;
                        }
                        arrayList.add(gVar);
                    }
                    listL = arrayList;
                } else {
                    listL = AbstractC1199u.l();
                }
                r10.f45581g = listL;
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        TextUtils.TruncateAt truncateAt3 = truncateAt;
        CharSequence charSequence3 = charSequenceI;
        i0VarW = w(this, iL, zK, truncateAt3, i10, iN, iM, iO, iP2, null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, null);
        if (Build.VERSION.SDK_INT < 35) {
            i12 = i10;
            i13 = 1;
        } else {
            i12 = i10;
            i13 = 1;
        }
        if (s.g(i11, aVar.b())) {
            C3200a c3200a4 = this;
            i14 = 2;
            r13 = i13;
            c3200a4.f45579e = i0VarW;
            r10 = c3200a4;
        } else {
            C3200a c3200a5 = this;
            i14 = 2;
            r13 = i13;
            c3200a5.f45579e = i0VarW;
            r10 = c3200a5;
        }
        r10.A().f(r0H.g(), k.d((((long) Float.floatToRawIntBits(r10.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r10.getWidth())) << 32)), r0H.d());
        dVarArrZ = r10.z(r10.f45579e);
        if (dVarArrZ != null) {
            itA = AbstractC1945c.a(dVarArrZ);
            while (itA.hasNext()) {
                ((d) itA.next()).c(k.d((((long) Float.floatToRawIntBits(r10.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(r10.getWidth())) << 32)));
            }
        }
        charSequence = r10.f45580f;
        if (charSequence instanceof Spanned) {
            listL = AbstractC1199u.l();
        } else {
            spanned = (Spanned) charSequence;
            Object[] spans2 = spanned.getSpans(0, charSequence.length(), A0.j.class);
            arrayList = new ArrayList(spans2.length);
            while (i15 < r4) {
                A0.j jVar2 = (A0.j) obj;
                int spanStart2 = spanned.getSpanStart(jVar2);
                spanEnd = spanned.getSpanEnd(jVar2);
                iP = r10.f45579e.p(spanStart2);
                if (iP >= r10.f45576b) {
                    r11 = r13;
                } else {
                    r11 = 0;
                }
                if (r10.f45579e.m(iP) > 0) {
                    r12 = 0;
                } else {
                    r12 = 0;
                }
                if (spanEnd > r10.f45579e.o(iP)) {
                    r14 = r13;
                } else {
                    r14 = 0;
                }
                if (r12 != 0) {
                    gVar = null;
                } else {
                    gVar = null;
                }
                arrayList.add(gVar);
            }
            listL = arrayList;
        }
        r10.f45581g = listL;
    }
}
