package p114i0;

import Z.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: i0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2508d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f37451c;

    public /* synthetic */ C2508d(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    public final long a() {
        return this.f37451c;
    }

    public final long b() {
        return this.f37450b;
    }

    public final long c() {
        return this.f37449a;
    }

    public String toString() {
        return "HistoricalChange(uptimeMillis=" + this.f37449a + ", position=" + ((Object) e.s(this.f37450b)) + ')';
    }

    public /* synthetic */ C2508d(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    private C2508d(long j10, long j11) {
        this.f37449a = j10;
        this.f37450b = j11;
        this.f37451c = e.f19049b.c();
    }

    private C2508d(long j10, long j11, long j12) {
        this(j10, j11, (DefaultConstructorMarker) null);
        this.f37451c = j12;
    }
}
