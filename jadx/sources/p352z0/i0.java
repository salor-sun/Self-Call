package p352z0;

import A0.a;
import A0.d;
import A0.h;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f45840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextUtils.TruncateAt f45841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f45843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I f45844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f45845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Layout f45846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f45847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f45848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f45849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f45850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f45851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f45852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Paint.FontMetricsInt f45853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f45854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final h[] f45855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f45856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private G f45857r;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public i0(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, I i18) {
        boolean z12;
        int i19;
        boolean z13;
        TextDirectionHeuristic textDirectionHeuristic;
        TextPaint textPaint2;
        Layout layoutA;
        this.f45840a = textPaint;
        this.f45841b = truncateAt;
        this.f45842c = z10;
        this.f45843d = z11;
        this.f45844e = i18;
        this.f45856q = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicK = j0.k(i11);
        Layout.Alignment alignmentA = g0.f45836a.a(i10);
        boolean z14 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsE = i18.e();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            if (metricsE == null || i18.i() > f10 || z14) {
                z12 = true;
                this.f45852m = false;
                i19 = i12;
                z13 = false;
                textDirectionHeuristic = textDirectionHeuristicK;
                textPaint2 = textPaint;
                layoutA = d0.f45809a.a(charSequence, textPaint2, iCeil, 0, charSequence.length(), textDirectionHeuristic, alignmentA, i19, truncateAt, (int) Math.ceil(d10), f11, f12, i17, z10, z11, i13, i14, i15, i16, iArr, iArr2);
            } else {
                z12 = true;
                this.f45852m = true;
                layoutA = C3251e.f45812a.a(charSequence, textPaint, iCeil, metricsE, alignmentA, z10, z11, truncateAt, iCeil);
                textPaint2 = textPaint;
                i19 = i12;
                textDirectionHeuristic = textDirectionHeuristicK;
                z13 = false;
            }
            this.f45846g = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i19);
            this.f45847h = iMin;
            int i20 = iMin - 1;
            this.f45845f = (iMin >= i19 && (layoutA.getEllipsisCount(i20) > 0 || layoutA.getLineEnd(i20) != charSequence.length())) ? z12 : z13;
            long jL = j0.l(this);
            h[] hVarArrJ = j0.j(this);
            this.f45855p = hVarArrJ;
            long jI = hVarArrJ != null ? j0.i(hVarArrJ) : j0.f45859b;
            this.f45848i = Math.max(k0.c(jL), k0.c(jI));
            this.f45849j = Math.max(k0.b(jL), k0.b(jI));
            Paint.FontMetricsInt fontMetricsIntH = j0.h(this, textPaint2, textDirectionHeuristic, hVarArrJ);
            this.f45854o = fontMetricsIntH != null ? fontMetricsIntH.bottom - ((int) r(i20)) : z13;
            this.f45853n = fontMetricsIntH;
            this.f45850k = d.b(layoutA, i20, null, 2, null);
            this.f45851l = d.d(layoutA, i20, null, 2, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static /* synthetic */ float B(i0 i0Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return i0Var.A(i10, z10);
    }

    private final float f(int i10) {
        if (i10 == this.f45847h - 1) {
            return this.f45850k + this.f45851l;
        }
        return 0.0f;
    }

    private final G i() {
        G g10 = this.f45857r;
        if (g10 != null) {
            n.d(g10);
            return g10;
        }
        G g11 = new G(this.f45846g);
        this.f45857r = g11;
        return g11;
    }

    public static /* synthetic */ float z(i0 i0Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return i0Var.y(i10, z10);
    }

    public final float A(int i10, boolean z10) {
        return i().c(i10, false, z10) + f(p(i10));
    }

    public final void C(int i10, int i11, Path path) {
        this.f45846g.getSelectionPath(i10, i11, path);
        if (this.f45848i == 0 || path.isEmpty()) {
            return;
        }
        path.offset(0.0f, this.f45848i);
    }

    public final CharSequence D() {
        return this.f45846g.getText();
    }

    public final boolean E() {
        if (this.f45852m) {
            C3251e c3251e = C3251e.f45812a;
            Layout layout = this.f45846g;
            n.e(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return c3251e.b((BoringLayout) layout);
        }
        d0 d0Var = d0.f45809a;
        Layout layout2 = this.f45846g;
        n.e(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return d0Var.c((StaticLayout) layout2, this.f45843d);
    }

    public final boolean F(int i10) {
        return this.f45846g.isRtlCharAt(i10);
    }

    public final void G(Canvas canvas) {
        if (canvas.getClipBounds(this.f45856q)) {
            int i10 = this.f45848i;
            if (i10 != 0) {
                canvas.translate(0.0f, i10);
            }
            h0 h0Var = j0.f45858a;
            h0Var.a(canvas);
            this.f45846g.draw(h0Var);
            int i11 = this.f45848i;
            if (i11 != 0) {
                canvas.translate(0.0f, (-1) * i11);
            }
        }
    }

    public final void a(int i10, int i11, float[] fArr, int i12) {
        float fD;
        float fE;
        int length = D().length();
        if (!(i10 >= 0)) {
            D0.a.a("startOffset must be > 0");
        }
        if (!(i10 < length)) {
            D0.a.a("startOffset must be less than text length");
        }
        if (!(i11 > i10)) {
            D0.a.a("endOffset must be greater than startOffset");
        }
        if (!(i11 <= length)) {
            D0.a.a("endOffset must be smaller or equal to text length");
        }
        if (!(fArr.length - i12 >= (i11 - i10) * 4)) {
            D0.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int iP = p(i10);
        int iP2 = p(i11 - 1);
        D d10 = new D(this);
        if (iP > iP2) {
            return;
        }
        int i13 = iP;
        int i14 = i12;
        while (true) {
            int iU = u(i13);
            int iO = o(i13);
            int iMin = Math.min(i11, iO);
            float fV = v(i13);
            float fK = k(i13);
            boolean z10 = x(i13) == 1;
            for (int iMax = Math.max(i10, iU); iMax < iMin; iMax++) {
                boolean zF = F(iMax);
                if (z10 && !zF) {
                    fD = d10.b(iMax);
                    fE = d10.c(iMax + 1);
                } else if (z10 && zF) {
                    fE = d10.d(iMax);
                    fD = d10.e(iMax + 1);
                } else if (z10 || !zF) {
                    fD = d10.d(iMax);
                    fE = d10.e(iMax + 1);
                } else {
                    fE = d10.b(iMax);
                    fD = d10.c(iMax + 1);
                }
                fArr[i14] = fD;
                fArr[i14 + 1] = fV;
                fArr[i14 + 2] = fE;
                fArr[i14 + 3] = fK;
                i14 += 4;
            }
            if (i13 == iP2) {
                return;
            } else {
                i13++;
            }
        }
    }

    public final RectF b(int i10) {
        float fA;
        float fA2;
        float fY;
        float fY2;
        int iP = p(i10);
        float fV = v(iP);
        float fK = k(iP);
        boolean z10 = x(iP) == 1;
        boolean zIsRtlCharAt = this.f45846g.isRtlCharAt(i10);
        if (!z10 || zIsRtlCharAt) {
            if (z10 && zIsRtlCharAt) {
                fY = A(i10, false);
                fY2 = A(i10 + 1, true);
            } else if (zIsRtlCharAt) {
                fY = y(i10, false);
                fY2 = y(i10 + 1, true);
            } else {
                fA = A(i10, false);
                fA2 = A(i10 + 1, true);
            }
            float f10 = fY;
            fA = fY2;
            fA2 = f10;
        } else {
            fA = y(i10, false);
            fA2 = y(i10 + 1, true);
        }
        return new RectF(fA, fV, fA2, fK);
    }

    public final boolean c() {
        return this.f45845f;
    }

    public final boolean d() {
        return this.f45843d;
    }

    public final int e() {
        return (this.f45845f ? this.f45846g.getLineBottom(this.f45847h - 1) : this.f45846g.getHeight()) + this.f45848i + this.f45849j + this.f45854o;
    }

    public final boolean g() {
        return this.f45842c;
    }

    public final Layout h() {
        return this.f45846g;
    }

    public final float j(int i10) {
        return this.f45848i + ((i10 != this.f45847h + (-1) || this.f45853n == null) ? this.f45846g.getLineBaseline(i10) : v(i10) - this.f45853n.ascent);
    }

    public final float k(int i10) {
        if (i10 != this.f45847h - 1 || this.f45853n == null) {
            return this.f45848i + this.f45846g.getLineBottom(i10) + (i10 == this.f45847h + (-1) ? this.f45849j : 0);
        }
        return this.f45846g.getLineBottom(i10 - 1) + this.f45853n.bottom;
    }

    public final int l() {
        return this.f45847h;
    }

    public final int m(int i10) {
        return this.f45846g.getEllipsisCount(i10);
    }

    public final int n(int i10) {
        return this.f45846g.getEllipsisStart(i10);
    }

    public final int o(int i10) {
        return (j0.m(this.f45846g, i10) && this.f45841b == TextUtils.TruncateAt.END) ? this.f45846g.getText().length() : this.f45846g.getLineEnd(i10);
    }

    public final int p(int i10) {
        return this.f45846g.getLineForOffset(i10);
    }

    public final int q(int i10) {
        return this.f45846g.getLineForVertical(i10 - this.f45848i);
    }

    public final float r(int i10) {
        return k(i10) - v(i10);
    }

    public final float s(int i10) {
        return this.f45846g.getLineLeft(i10) + (i10 == this.f45847h + (-1) ? this.f45850k : 0.0f);
    }

    public final float t(int i10) {
        return this.f45846g.getLineRight(i10) + (i10 == this.f45847h + (-1) ? this.f45851l : 0.0f);
    }

    public final int u(int i10) {
        return this.f45846g.getLineStart(i10);
    }

    public final float v(int i10) {
        return this.f45846g.getLineTop(i10) + (i10 == 0 ? 0 : this.f45848i);
    }

    public final int w(int i10) {
        return (j0.m(this.f45846g, i10) && this.f45841b == TextUtils.TruncateAt.END) ? this.f45846g.getLineStart(i10) + this.f45846g.getEllipsisStart(i10) : i().d(i10);
    }

    public final int x(int i10) {
        return this.f45846g.getParagraphDirection(i10);
    }

    public final float y(int i10, boolean z10) {
        return i().c(i10, true, z10) + f(p(i10));
    }

    public /* synthetic */ i0(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, I i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        CharSequence charSequence2;
        TextPaint textPaint2;
        I i20;
        int i21 = (i19 & 8) != 0 ? 0 : i10;
        TextUtils.TruncateAt truncateAt2 = (i19 & 16) != 0 ? null : truncateAt;
        int i22 = (i19 & 32) != 0 ? 2 : i11;
        float f13 = (i19 & 64) != 0 ? 1.0f : f11;
        float f14 = (i19 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? 0.0f : f12;
        boolean z12 = (i19 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? false : z10;
        boolean z13 = (i19 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? true : z11;
        int i23 = (i19 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? Integer.MAX_VALUE : i12;
        int i24 = (i19 & 2048) != 0 ? 0 : i13;
        int i25 = (i19 & 4096) != 0 ? 0 : i14;
        int i26 = (i19 & 8192) != 0 ? 0 : i15;
        int i27 = (i19 & 16384) != 0 ? 0 : i16;
        int i28 = (32768 & i19) != 0 ? 0 : i17;
        int[] iArr3 = (65536 & i19) != 0 ? null : iArr;
        int[] iArr4 = (131072 & i19) != 0 ? null : iArr2;
        if ((i19 & 262144) != 0) {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i20 = new I(charSequence2, textPaint2, i22);
        } else {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i20 = i18;
        }
        this(charSequence2, f10, textPaint2, i21, truncateAt2, i22, f13, f14, z12, z13, i23, i24, i25, i26, i27, i28, iArr3, iArr4, i20);
    }
}
