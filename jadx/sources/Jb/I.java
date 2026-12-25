package Jb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p126ic.N0;

/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f7920k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final I f7921l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final I f7922m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final I f7923n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final I f7924o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final I f7925p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final I f7926q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final I f7927r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final I f7928s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final I f7929t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final I f7935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f7936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final I f7937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final I f7938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f7939j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7940a;

        static {
            int[] iArr = new int[N0.values().length];
            try {
                iArr[N0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N0.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7940a = iArr;
        }
    }

    static {
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        I i10 = new I(z10, z11, z12, z13, z14, null, false, null, null, z15, 1023, null);
        f7921l = i10;
        I i11 = new I(false, false, z15, false, false, null, false, null, null, true, 511, null);
        f7922m = i11;
        f7923n = new I(false, true, false, false, false, null, false, null, null, false, 1021, null);
        f7924o = new I(z10, z11, z12, z13, z14, i10, false, null, null, z15, 988, null);
        f7925p = new I(false, false, z15, false, false, i11, false, null, null, true, 476, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z16 = false;
        I i12 = null;
        I i13 = null;
        f7926q = new I(z10, true, z12, z13, z14, i10, z16, i12, i13, z15, 988, defaultConstructorMarker);
        boolean z17 = false;
        boolean z18 = true;
        f7927r = new I(z10, z17, z12, z18, z14, i10, z16, i12, i13, z15, 983, defaultConstructorMarker);
        f7928s = new I(z10, z17, z12, z18, z14, i10, z16, i12, i13, z15, 919, defaultConstructorMarker);
        f7929t = new I(z10, z17, true, false, z14, i10, z16, i12, i13, z15, 984, defaultConstructorMarker);
    }

    public I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, I i10, boolean z15, I i11, I i12, boolean z16) {
        this.f7930a = z10;
        this.f7931b = z11;
        this.f7932c = z12;
        this.f7933d = z13;
        this.f7934e = z14;
        this.f7935f = i10;
        this.f7936g = z15;
        this.f7937h = i11;
        this.f7938i = i12;
        this.f7939j = z16;
    }

    public final boolean a() {
        return this.f7936g;
    }

    public final boolean b() {
        return this.f7939j;
    }

    public final boolean c() {
        return this.f7931b;
    }

    public final boolean d() {
        return this.f7930a;
    }

    public final boolean e() {
        return this.f7932c;
    }

    public final I f(N0 n10, boolean z10) {
        p026bb.n.g(n10, "effectiveVariance");
        if (!z10 || !this.f7932c) {
            int i10 = b.f7940a[n10.ordinal()];
            if (i10 == 1) {
                I i11 = this.f7937h;
                if (i11 != null) {
                    return i11;
                }
            } else if (i10 != 2) {
                I i12 = this.f7935f;
                if (i12 != null) {
                    return i12;
                }
            } else {
                I i13 = this.f7938i;
                if (i13 != null) {
                    return i13;
                }
            }
        }
        return this;
    }

    public final I g() {
        return new I(this.f7930a, true, this.f7932c, this.f7933d, this.f7934e, this.f7935f, this.f7936g, this.f7937h, this.f7938i, false, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, I i10, boolean z15, I i11, I i12, boolean z16, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        z10 = (i13 & 1) != 0 ? true : z10;
        z11 = (i13 & 2) != 0 ? true : z11;
        z12 = (i13 & 4) != 0 ? false : z12;
        z13 = (i13 & 8) != 0 ? false : z13;
        z14 = (i13 & 16) != 0 ? false : z14;
        i10 = (i13 & 32) != 0 ? null : i10;
        this(z10, z11, z12, z13, z14, i10, (i13 & 64) != 0 ? true : z15, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? i10 : i11, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? i10 : i12, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? false : z16);
    }
}
