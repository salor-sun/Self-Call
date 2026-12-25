package T4;

import K4.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0242a f16699c = new C0242a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f16700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16701b;

    /* JADX INFO: renamed from: T4.a$a, reason: collision with other inner class name */
    public static final class C0242a {
        public /* synthetic */ C0242a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0242a() {
        }
    }

    public a(d dVar) {
        n.g(dVar, "animationInformation");
        this.f16700a = dVar;
        this.f16701b = -1L;
    }

    @Override // T4.b
    public long a(long j10) {
        long jD = d();
        long jL = 0;
        if (jD == 0) {
            return -1L;
        }
        if (!e() && j10 / jD >= this.f16700a.b()) {
            return -1L;
        }
        long j11 = j10 % jD;
        int iA = this.f16700a.a();
        for (int i10 = 0; i10 < iA && jL <= j11; i10++) {
            jL += (long) this.f16700a.l(i10);
        }
        return j10 + (jL - j11);
    }

    @Override // T4.b
    public int b(long j10, long j11) {
        long jD = d();
        if (jD == 0) {
            return c(0L);
        }
        if (e() || j10 / jD < this.f16700a.b()) {
            return c(j10 % jD);
        }
        return -1;
    }

    public final int c(long j10) {
        int i10 = 0;
        long jL = 0;
        while (true) {
            jL += (long) this.f16700a.l(i10);
            int i11 = i10 + 1;
            if (j10 < jL) {
                return i10;
            }
            i10 = i11;
        }
    }

    public long d() {
        long j10 = this.f16701b;
        if (j10 != -1) {
            return j10;
        }
        this.f16701b = 0L;
        int iA = this.f16700a.a();
        for (int i10 = 0; i10 < iA; i10++) {
            this.f16701b += (long) this.f16700a.l(i10);
        }
        return this.f16701b;
    }

    public boolean e() {
        return this.f16700a.b() == 0;
    }
}
