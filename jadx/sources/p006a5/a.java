package p006a5;

import Na.AbstractC1193n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p258s4.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f19903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f19904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f19905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f19906f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f19909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f19910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte[] f19911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f19912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f19913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[][] f19914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f19915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f19916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f19917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f19918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f19919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f19920t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0286a f19902b = new C0286a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f19907g = f.a("GIF87a");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f19908h = f.a("GIF89a");

    /* JADX INFO: renamed from: a5.a$a, reason: collision with other inner class name */
    public static final class C0286a {
        public /* synthetic */ C0286a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int k(byte[] bArr) {
            if (bArr.length < 4) {
                return -1;
            }
            return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final c l(byte[] bArr, int i10) {
            if (!c.h(bArr, 0, i10)) {
                throw new IllegalStateException("Check failed.");
            }
            if (c.g(bArr, 0)) {
                return b.f19928g;
            }
            if (c.f(bArr, 0)) {
                return b.f19929h;
            }
            if (!c.c(bArr, 0, i10)) {
                return c.f19939d;
            }
            if (c.b(bArr, 0)) {
                return b.f19932k;
            }
            return c.d(bArr, 0) ? b.f19931j : b.f19930i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean m(byte[] bArr, int i10) {
            if (i10 >= 12 && k(bArr) >= 8 && f.b(bArr, a.f19919s, 4)) {
                return f.b(bArr, a.f19920t, 8);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean n(byte[] bArr, int i10) {
            return i10 >= 4 && f.c(bArr, a.f19918r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean o(byte[] bArr, int i10) {
            if (i10 < a.f19909i.length) {
                return false;
            }
            return f.c(bArr, a.f19909i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean p(byte[] bArr, int i10) {
            if (i10 >= a.f19917q) {
                return f.c(bArr, a.f19915o) || f.c(bArr, a.f19916p);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean q(byte[] bArr, int i10) {
            if (i10 < 6) {
                return false;
            }
            return f.c(bArr, a.f19907g) || f.c(bArr, a.f19908h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean r(byte[] bArr, int i10) {
            if (i10 < 12 || bArr[3] < 8 || !f.b(bArr, a.f19913m, 4)) {
                return false;
            }
            for (byte[] bArr2 : a.f19914n) {
                if (f.b(bArr, bArr2, 8)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean s(byte[] bArr, int i10) {
            if (i10 < a.f19911k.length) {
                return false;
            }
            return f.c(bArr, a.f19911k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean t(byte[] bArr, int i10) {
            return i10 >= a.f19903c.length && f.c(bArr, a.f19903c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean u(byte[] bArr, int i10) {
            return i10 >= a.f19905e.length && f.c(bArr, a.f19905e);
        }

        private C0286a() {
        }
    }

    static {
        byte[] bArr = {-1, -40, -1};
        f19903c = bArr;
        f19904d = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f19905e = bArr2;
        f19906f = bArr2.length;
        byte[] bArrA = f.a("BM");
        f19909i = bArrA;
        f19910j = bArrA.length;
        byte[] bArr3 = {0, 0, 1, 0};
        f19911k = bArr3;
        f19912l = bArr3.length;
        f19913m = f.a("ftyp");
        f19914n = new byte[][]{f.a("heic"), f.a("heix"), f.a("hevc"), f.a("hevx"), f.a("mif1"), f.a("msf1")};
        byte[] bArr4 = {73, 73, 42, 0};
        f19915o = bArr4;
        f19916p = new byte[]{77, 77, 0, 42};
        f19917q = bArr4.length;
        f19918r = new byte[]{3, 0, 8, 0};
        f19919s = f.a("ftyp");
        f19920t = f.a("avif");
    }

    public a() {
        Object objR0 = AbstractC1193n.r0(new Integer[]{21, 20, Integer.valueOf(f19904d), Integer.valueOf(f19906f), 6, Integer.valueOf(f19910j), Integer.valueOf(f19912l), 12, 4, 12});
        if (objR0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f19921a = ((Number) objR0).intValue();
    }

    @Override // a5.c.b
    public c a(byte[] bArr, int i10) {
        n.g(bArr, "headerBytes");
        if (c.h(bArr, 0, i10)) {
            return f19902b.l(bArr, i10);
        }
        C0286a c0286a = f19902b;
        if (c0286a.t(bArr, i10)) {
            return b.f19923b;
        }
        if (c0286a.u(bArr, i10)) {
            return b.f19924c;
        }
        if (c0286a.q(bArr, i10)) {
            return b.f19925d;
        }
        if (c0286a.o(bArr, i10)) {
            return b.f19926e;
        }
        if (c0286a.s(bArr, i10)) {
            return b.f19927f;
        }
        if (c0286a.m(bArr, i10)) {
            return b.f19936o;
        }
        if (c0286a.r(bArr, i10)) {
            return b.f19933l;
        }
        if (c0286a.n(bArr, i10)) {
            return b.f19935n;
        }
        return c0286a.p(bArr, i10) ? b.f19934m : c.f19939d;
    }

    @Override // a5.c.b
    public int b() {
        return this.f19921a;
    }
}
