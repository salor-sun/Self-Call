package p198o0;

import Ma.n;

/* JADX INFO: renamed from: o0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2708p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2706n f40320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2706n f40321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2706n f40322c;

    /* JADX INFO: renamed from: o0.p$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40323a;

        static {
            int[] iArr = new int[A.values().length];
            try {
                iArr[A.LookaheadMeasurement.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A.LookaheadPlacement.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A.Measurement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[A.Placement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40323a = iArr;
        }
    }

    public C2708p(boolean z10) {
        this.f40320a = new C2706n(z10);
        this.f40321b = new C2706n(z10);
        this.f40322c = new C2706n(z10);
    }

    public final void d(I i10, A a10) {
        int i11 = a.f40323a[a10.ordinal()];
        if (i11 == 1) {
            this.f40320a.a(i10);
            this.f40322c.a(i10);
            return;
        }
        if (i11 == 2) {
            this.f40321b.a(i10);
            this.f40322c.a(i10);
            return;
        }
        if (i11 == 3) {
            if (i10.h0() != null) {
                this.f40322c.a(i10);
                return;
            } else {
                this.f40320a.a(i10);
                return;
            }
        }
        if (i11 != 4) {
            throw new n();
        }
        if (i10.h0() != null) {
            this.f40322c.a(i10);
        } else {
            this.f40321b.a(i10);
        }
    }

    public final boolean e(I i10) {
        return this.f40320a.b(i10) || this.f40321b.b(i10) || this.f40322c.b(i10);
    }

    public final boolean f(I i10, boolean z10) {
        boolean z11 = i10.h0() == null;
        boolean z12 = this.f40320a.b(i10) || this.f40321b.b(i10);
        if (z10) {
            return !z11 && z12;
        }
        return (z11 && z12) || this.f40322c.b(i10);
    }

    public final boolean g() {
        return (this.f40322c.c() || this.f40320a.c()) ? false : true;
    }

    public final boolean h() {
        return this.f40320a.c() && this.f40322c.c() && this.f40321b.c();
    }

    public final boolean i() {
        return !h();
    }

    public final boolean j(I i10) {
        return this.f40322c.e(i10) || this.f40320a.e(i10) || this.f40321b.e(i10);
    }
}
