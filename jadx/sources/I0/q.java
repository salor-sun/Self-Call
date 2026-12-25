package I0;

import K0.v;
import K0.w;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7340c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final q f7341d = new q(0, 0, 3, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f7342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7343b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a() {
            return q.f7341d;
        }

        private a() {
        }
    }

    public /* synthetic */ q(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public final long b() {
        return this.f7342a;
    }

    public final long c() {
        return this.f7343b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return v.e(this.f7342a, qVar.f7342a) && v.e(this.f7343b, qVar.f7343b);
    }

    public int hashCode() {
        return (v.i(this.f7342a) * 31) + v.i(this.f7343b);
    }

    public String toString() {
        return "TextIndent(firstLine=" + ((Object) v.j(this.f7342a)) + ", restLine=" + ((Object) v.j(this.f7343b)) + ')';
    }

    private q(long j10, long j11) {
        this.f7342a = j10;
        this.f7343b = j11;
    }

    public /* synthetic */ q(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? w.d(0) : j10, (i10 & 2) != 0 ? w.d(0) : j11, null);
    }
}
