package p173m3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f39302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f39303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f39304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f39305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f39306f;

    public q(int i10, long j10, long j11, n nVar, r rVar, Object obj) {
        this.f39301a = i10;
        this.f39302b = j10;
        this.f39303c = j11;
        this.f39304d = nVar;
        this.f39305e = rVar;
        this.f39306f = obj;
    }

    public static /* synthetic */ q b(q qVar, int i10, long j10, long j11, n nVar, r rVar, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = qVar.f39301a;
        }
        if ((i11 & 2) != 0) {
            j10 = qVar.f39302b;
        }
        if ((i11 & 4) != 0) {
            j11 = qVar.f39303c;
        }
        if ((i11 & 8) != 0) {
            nVar = qVar.f39304d;
        }
        if ((i11 & 16) != 0) {
            rVar = qVar.f39305e;
        }
        if ((i11 & 32) != 0) {
            obj = qVar.f39306f;
        }
        Object obj3 = obj;
        n nVar2 = nVar;
        long j12 = j11;
        return qVar.a(i10, j10, j12, nVar2, rVar, obj3);
    }

    public final q a(int i10, long j10, long j11, n nVar, r rVar, Object obj) {
        return new q(i10, j10, j11, nVar, rVar, obj);
    }

    public final r c() {
        return this.f39305e;
    }

    public final int d() {
        return this.f39301a;
    }

    public final n e() {
        return this.f39304d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f39301a == qVar.f39301a && this.f39302b == qVar.f39302b && this.f39303c == qVar.f39303c && n.c(this.f39304d, qVar.f39304d) && n.c(this.f39305e, qVar.f39305e) && n.c(this.f39306f, qVar.f39306f);
    }

    public final long f() {
        return this.f39302b;
    }

    public final long g() {
        return this.f39303c;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f39301a * 31) + Long.hashCode(this.f39302b)) * 31) + Long.hashCode(this.f39303c)) * 31) + this.f39304d.hashCode()) * 31;
        r rVar = this.f39305e;
        int iHashCode2 = (iHashCode + (rVar == null ? 0 : rVar.hashCode())) * 31;
        Object obj = this.f39306f;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "NetworkResponse(code=" + this.f39301a + ", requestMillis=" + this.f39302b + ", responseMillis=" + this.f39303c + ", headers=" + this.f39304d + ", body=" + this.f39305e + ", delegate=" + this.f39306f + ')';
    }

    public /* synthetic */ q(int i10, long j10, long j11, n nVar, r rVar, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 200 : i10, (i11 & 2) != 0 ? 0L : j10, (i11 & 4) != 0 ? 0L : j11, (i11 & 8) != 0 ? n.f39295c : nVar, (i11 & 16) != 0 ? null : rVar, (i11 & 32) != 0 ? null : obj);
    }
}
