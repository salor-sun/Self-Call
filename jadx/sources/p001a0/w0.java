package p001a0;

import Z.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19787d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w0 f19788e = new w0(0, 0, 0.0f, 7, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f19791c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final w0 a() {
            return w0.f19788e;
        }

        private a() {
        }
    }

    public /* synthetic */ w0(long j10, long j11, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, f10);
    }

    public final float b() {
        return this.f19791c;
    }

    public final long c() {
        return this.f19789a;
    }

    public final long d() {
        return this.f19790b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Z.m(this.f19789a, w0Var.f19789a) && e.j(this.f19790b, w0Var.f19790b) && this.f19791c == w0Var.f19791c;
    }

    public int hashCode() {
        return (((Z.s(this.f19789a) * 31) + e.o(this.f19790b)) * 31) + Float.hashCode(this.f19791c);
    }

    public String toString() {
        return "Shadow(color=" + ((Object) Z.t(this.f19789a)) + ", offset=" + ((Object) e.s(this.f19790b)) + ", blurRadius=" + this.f19791c + ')';
    }

    private w0(long j10, long j11, float f10) {
        this.f19789a = j10;
        this.f19790b = j11;
        this.f19791c = f10;
    }

    public /* synthetic */ w0(long j10, long j11, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? AbstractC1629b0.c(4278190080L) : j10, (i10 & 2) != 0 ? e.f19049b.c() : j11, (i10 & 4) != 0 ? 0.0f : f10, null);
    }
}
