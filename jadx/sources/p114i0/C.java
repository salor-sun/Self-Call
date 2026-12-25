package p114i0;

import Na.AbstractC1199u;
import Z.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f37368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f37369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f37370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f37371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f37372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f37373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f37374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f37375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f37376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f37377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f37378m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f37379n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C f37380o;

    public /* synthetic */ C(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15);
    }

    public static /* synthetic */ C c(C c10, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15, int i11, Object obj) {
        long j16;
        long j17 = (i11 & 1) != 0 ? c10.f37366a : j10;
        long j18 = (i11 & 2) != 0 ? c10.f37367b : j11;
        long j19 = (i11 & 4) != 0 ? c10.f37368c : j12;
        boolean z12 = (i11 & 8) != 0 ? c10.f37369d : z10;
        long j20 = (i11 & 16) != 0 ? c10.f37371f : j13;
        long j21 = (i11 & 32) != 0 ? c10.f37372g : j14;
        boolean z13 = (i11 & 64) != 0 ? c10.f37373h : z11;
        int i12 = (i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? c10.f37374i : i10;
        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
            j16 = c10.f37375j;
            j17 = j17;
        } else {
            j16 = j15;
        }
        return c10.b(j17, j18, j19, z12, j20, j21, z13, i12, list, j16);
    }

    public final void a() {
        C c10 = this.f37380o;
        if (c10 == null) {
            this.f37378m = true;
            this.f37379n = true;
        } else if (c10 != null) {
            c10.a();
        }
    }

    public final C b(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15) {
        C cD = d(j10, j11, j12, z10, this.f37370e, j13, j14, z11, i10, list, j15);
        C c10 = this.f37380o;
        if (c10 == null) {
            c10 = this;
        }
        cD.f37380o = c10;
        return cD;
    }

    public final C d(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, List list, long j15) {
        C c10 = new C(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, list, j15, this.f37377l, null);
        C c11 = this.f37380o;
        if (c11 == null) {
            c11 = this;
        }
        c10.f37380o = c11;
        return c10;
    }

    public final List e() {
        List list = this.f37376k;
        return list == null ? AbstractC1199u.l() : list;
    }

    public final long f() {
        return this.f37366a;
    }

    public final long g() {
        return this.f37377l;
    }

    public final long h() {
        return this.f37368c;
    }

    public final boolean i() {
        return this.f37369d;
    }

    public final float j() {
        return this.f37370e;
    }

    public final long k() {
        return this.f37372g;
    }

    public final boolean l() {
        return this.f37373h;
    }

    public final int m() {
        return this.f37374i;
    }

    public final long n() {
        return this.f37367b;
    }

    public final boolean o() {
        C c10 = this.f37380o;
        if (c10 != null) {
            return c10.o();
        }
        return this.f37378m || this.f37379n;
    }

    public String toString() {
        return "PointerInputChange(id=" + ((Object) B.d(this.f37366a)) + ", uptimeMillis=" + this.f37367b + ", position=" + ((Object) e.s(this.f37368c)) + ", pressed=" + this.f37369d + ", pressure=" + this.f37370e + ", previousUptimeMillis=" + this.f37371f + ", previousPosition=" + ((Object) e.s(this.f37372g)) + ", previousPressed=" + this.f37373h + ", isConsumed=" + o() + ", type=" + ((Object) L.i(this.f37374i)) + ", historical=" + e() + ",scrollDelta=" + ((Object) e.s(this.f37375j)) + ')';
    }

    public /* synthetic */ C(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, list, j15, j16);
    }

    private C(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this.f37366a = j10;
        this.f37367b = j11;
        this.f37368c = j12;
        this.f37369d = z10;
        this.f37370e = f10;
        this.f37371f = j13;
        this.f37372g = j14;
        this.f37373h = z11;
        this.f37374i = i10;
        this.f37375j = j15;
        this.f37377l = e.f19049b.c();
        this.f37378m = z12;
        this.f37379n = z12;
    }

    public /* synthetic */ C(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, (i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? L.f37405a.d() : i10, (i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? e.f19049b.c() : j15, null);
    }

    private C(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15, null);
        this.f37376k = list;
        this.f37377l = j16;
    }
}
