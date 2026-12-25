package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21844a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f21845b = D(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f21846c = D(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f21847d = D(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f21848e = D(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f21849f = D(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f21850g = D(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f21851h = D(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f21852i = D(7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f21853j = D(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f21854k = D(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f21855l = D(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f21856m = D(11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f21857n = D(12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f21858o = D(13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f21859p = D(14);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f21860q = D(15);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f21861r = D(16);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f21862s = D(17);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f21863t = D(18);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f21864u = D(19);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f21865v = D(20);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f21866w = D(21);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f21867x = D(22);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f21868y = D(23);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f21869z = D(24);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f21840A = D(25);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f21841B = D(26);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int f21842C = D(27);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int f21843D = D(28);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int A() {
            return c.f21852i;
        }

        public final int B() {
            return c.f21848e;
        }

        public final int C() {
            return c.f21856m;
        }

        public final int a() {
            return c.f21845b;
        }

        public final int b() {
            return c.f21842C;
        }

        public final int c() {
            return c.f21864u;
        }

        public final int d() {
            return c.f21863t;
        }

        public final int e() {
            return c.f21861r;
        }

        public final int f() {
            return c.f21867x;
        }

        public final int g() {
            return c.f21847d;
        }

        public final int h() {
            return c.f21855l;
        }

        public final int i() {
            return c.f21851h;
        }

        public final int j() {
            return c.f21853j;
        }

        public final int k() {
            return c.f21849f;
        }

        public final int l() {
            return c.f21868y;
        }

        public final int m() {
            return c.f21865v;
        }

        public final int n() {
            return c.f21840A;
        }

        public final int o() {
            return c.f21862s;
        }

        public final int p() {
            return c.f21843D;
        }

        public final int q() {
            return c.f21858o;
        }

        public final int r() {
            return c.f21869z;
        }

        public final int s() {
            return c.f21860q;
        }

        public final int t() {
            return c.f21857n;
        }

        public final int u() {
            return c.f21841B;
        }

        public final int v() {
            return c.f21859p;
        }

        public final int w() {
            return c.f21866w;
        }

        public final int x() {
            return c.f21846c;
        }

        public final int y() {
            return c.f21854k;
        }

        public final int z() {
            return c.f21850g;
        }

        private a() {
        }
    }

    public static int D(int i10) {
        return i10;
    }

    public static final boolean E(int i10, int i11) {
        return i10 == i11;
    }

    public static int F(int i10) {
        return Integer.hashCode(i10);
    }

    public static String G(int i10) {
        if (E(i10, f21845b)) {
            return "Clear";
        }
        if (E(i10, f21846c)) {
            return "Src";
        }
        if (E(i10, f21847d)) {
            return "Dst";
        }
        if (E(i10, f21848e)) {
            return "SrcOver";
        }
        if (E(i10, f21849f)) {
            return "DstOver";
        }
        if (E(i10, f21850g)) {
            return "SrcIn";
        }
        if (E(i10, f21851h)) {
            return "DstIn";
        }
        if (E(i10, f21852i)) {
            return "SrcOut";
        }
        if (E(i10, f21853j)) {
            return "DstOut";
        }
        if (E(i10, f21854k)) {
            return "SrcAtop";
        }
        if (E(i10, f21855l)) {
            return "DstAtop";
        }
        if (E(i10, f21856m)) {
            return "Xor";
        }
        if (E(i10, f21857n)) {
            return "Plus";
        }
        if (E(i10, f21858o)) {
            return "Modulate";
        }
        if (E(i10, f21859p)) {
            return "Screen";
        }
        if (E(i10, f21860q)) {
            return "Overlay";
        }
        if (E(i10, f21861r)) {
            return "Darken";
        }
        if (E(i10, f21862s)) {
            return "Lighten";
        }
        if (E(i10, f21863t)) {
            return "ColorDodge";
        }
        if (E(i10, f21864u)) {
            return "ColorBurn";
        }
        if (E(i10, f21865v)) {
            return "HardLight";
        }
        if (E(i10, f21866w)) {
            return "Softlight";
        }
        if (E(i10, f21867x)) {
            return "Difference";
        }
        if (E(i10, f21868y)) {
            return "Exclusion";
        }
        if (E(i10, f21869z)) {
            return "Multiply";
        }
        if (E(i10, f21840A)) {
            return "Hue";
        }
        if (E(i10, f21841B)) {
            return "Saturation";
        }
        if (E(i10, f21842C)) {
            return "Color";
        }
        return E(i10, f21843D) ? "Luminosity" : "Unknown";
    }
}
