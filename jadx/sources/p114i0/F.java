package p114i0;

import Z.e;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f37390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f37391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f37392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f37393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f37394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f37395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f37396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f37397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f37398k;

    public /* synthetic */ F(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, z10, f10, i10, z11, list, j14, j15);
    }

    public final boolean a() {
        return this.f37395h;
    }

    public final boolean b() {
        return this.f37392e;
    }

    public final List c() {
        return this.f37396i;
    }

    public final long d() {
        return this.f37388a;
    }

    public final long e() {
        return this.f37398k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return B.b(this.f37388a, f10.f37388a) && this.f37389b == f10.f37389b && e.j(this.f37390c, f10.f37390c) && e.j(this.f37391d, f10.f37391d) && this.f37392e == f10.f37392e && Float.compare(this.f37393f, f10.f37393f) == 0 && L.g(this.f37394g, f10.f37394g) && this.f37395h == f10.f37395h && n.c(this.f37396i, f10.f37396i) && e.j(this.f37397j, f10.f37397j) && e.j(this.f37398k, f10.f37398k);
    }

    public final long f() {
        return this.f37391d;
    }

    public final long g() {
        return this.f37390c;
    }

    public final float h() {
        return this.f37393f;
    }

    public int hashCode() {
        return (((((((((((((((((((B.c(this.f37388a) * 31) + Long.hashCode(this.f37389b)) * 31) + e.o(this.f37390c)) * 31) + e.o(this.f37391d)) * 31) + Boolean.hashCode(this.f37392e)) * 31) + Float.hashCode(this.f37393f)) * 31) + L.h(this.f37394g)) * 31) + Boolean.hashCode(this.f37395h)) * 31) + this.f37396i.hashCode()) * 31) + e.o(this.f37397j)) * 31) + e.o(this.f37398k);
    }

    public final long i() {
        return this.f37397j;
    }

    public final int j() {
        return this.f37394g;
    }

    public final long k() {
        return this.f37389b;
    }

    public String toString() {
        return "PointerInputEventData(id=" + ((Object) B.d(this.f37388a)) + ", uptime=" + this.f37389b + ", positionOnScreen=" + ((Object) e.s(this.f37390c)) + ", position=" + ((Object) e.s(this.f37391d)) + ", down=" + this.f37392e + ", pressure=" + this.f37393f + ", type=" + ((Object) L.i(this.f37394g)) + ", activeHover=" + this.f37395h + ", historical=" + this.f37396i + ", scrollDelta=" + ((Object) e.s(this.f37397j)) + ", originalEventPosition=" + ((Object) e.s(this.f37398k)) + ')';
    }

    private F(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15) {
        this.f37388a = j10;
        this.f37389b = j11;
        this.f37390c = j12;
        this.f37391d = j13;
        this.f37392e = z10;
        this.f37393f = f10;
        this.f37394g = i10;
        this.f37395h = z11;
        this.f37396i = list;
        this.f37397j = j14;
        this.f37398k = j15;
    }
}
