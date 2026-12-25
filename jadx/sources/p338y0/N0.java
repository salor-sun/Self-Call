package p338y0;

import I0.h;
import K0.r;
import Z.g;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.o0;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0 f45554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3224m f45555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f45556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f45557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f45558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f45559f;

    public /* synthetic */ N0(M0 m10, C3224m c3224m, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(m10, c3224m, j10);
    }

    public static /* synthetic */ N0 b(N0 n10, M0 m10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            m10 = n10.f45554a;
        }
        if ((i10 & 2) != 0) {
            j10 = n10.f45556c;
        }
        return n10.a(m10, j10);
    }

    public static /* synthetic */ int o(N0 n10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return n10.n(i10, z10);
    }

    public final N0 a(M0 m10, long j10) {
        return new N0(m10, this.f45555b, j10, null);
    }

    public final h c(int i10) {
        return this.f45555b.f(i10);
    }

    public final g d(int i10) {
        return this.f45555b.g(i10);
    }

    public final g e(int i10) {
        return this.f45555b.h(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N0)) {
            return false;
        }
        N0 n10 = (N0) obj;
        return n.c(this.f45554a, n10.f45554a) && n.c(this.f45555b, n10.f45555b) && r.e(this.f45556c, n10.f45556c) && this.f45557d == n10.f45557d && this.f45558e == n10.f45558e && n.c(this.f45559f, n10.f45559f);
    }

    public final boolean f() {
        return this.f45555b.i() || ((float) ((int) (this.f45556c & 4294967295L))) < this.f45555b.k();
    }

    public final boolean g() {
        return ((float) ((int) (this.f45556c >> 32))) < this.f45555b.B();
    }

    public final float h() {
        return this.f45557d;
    }

    public int hashCode() {
        return (((((((((this.f45554a.hashCode() * 31) + this.f45555b.hashCode()) * 31) + r.f(this.f45556c)) * 31) + Float.hashCode(this.f45557d)) * 31) + Float.hashCode(this.f45558e)) * 31) + this.f45559f.hashCode();
    }

    public final boolean i() {
        return g() || f();
    }

    public final float j() {
        return this.f45558e;
    }

    public final M0 k() {
        return this.f45554a;
    }

    public final float l(int i10) {
        return this.f45555b.n(i10);
    }

    public final int m() {
        return this.f45555b.o();
    }

    public final int n(int i10, boolean z10) {
        return this.f45555b.p(i10, z10);
    }

    public final int p(int i10) {
        return this.f45555b.q(i10);
    }

    public final int q(float f10) {
        return this.f45555b.r(f10);
    }

    public final float r(int i10) {
        return this.f45555b.s(i10);
    }

    public final float s(int i10) {
        return this.f45555b.t(i10);
    }

    public final int t(int i10) {
        return this.f45555b.u(i10);
    }

    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.f45554a + ", multiParagraph=" + this.f45555b + ", size=" + ((Object) r.g(this.f45556c)) + ", firstBaseline=" + this.f45557d + ", lastBaseline=" + this.f45558e + ", placeholderRects=" + this.f45559f + ')';
    }

    public final float u(int i10) {
        return this.f45555b.v(i10);
    }

    public final C3224m v() {
        return this.f45555b;
    }

    public final h w(int i10) {
        return this.f45555b.w(i10);
    }

    public final o0 x(int i10, int i11) {
        return this.f45555b.y(i10, i11);
    }

    public final List y() {
        return this.f45559f;
    }

    public final long z() {
        return this.f45556c;
    }

    private N0(M0 m10, C3224m c3224m, long j10) {
        this.f45554a = m10;
        this.f45555b = c3224m;
        this.f45556c = j10;
        this.f45557d = c3224m.j();
        this.f45558e = c3224m.m();
        this.f45559f = c3224m.A();
    }
}
