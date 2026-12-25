package p125ib;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37749c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f37750d = new p(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f37751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f37752b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p a(n nVar) {
            n.g(nVar, "type");
            return new p(q.IN, nVar);
        }

        public final p b(n nVar) {
            n.g(nVar, "type");
            return new p(q.OUT, nVar);
        }

        public final p c() {
            return p.f37750d;
        }

        public final p d(n nVar) {
            n.g(nVar, "type");
            return new p(q.INVARIANT, nVar);
        }

        private a() {
        }
    }

    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37753a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37753a = iArr;
        }
    }

    public p(q qVar, n nVar) {
        String str;
        this.f37751a = qVar;
        this.f37752b = nVar;
        if ((qVar == null) == (nVar == null)) {
            return;
        }
        if (qVar == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + qVar + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final q a() {
        return this.f37751a;
    }

    public final n b() {
        return this.f37752b;
    }

    public final n c() {
        return this.f37752b;
    }

    public final q d() {
        return this.f37751a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f37751a == pVar.f37751a && n.c(this.f37752b, pVar.f37752b);
    }

    public int hashCode() {
        q qVar = this.f37751a;
        int iHashCode = (qVar == null ? 0 : qVar.hashCode()) * 31;
        n nVar = this.f37752b;
        return iHashCode + (nVar != null ? nVar.hashCode() : 0);
    }

    public String toString() {
        q qVar = this.f37751a;
        int i10 = qVar == null ? -1 : b.f37753a[qVar.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        if (i10 == 1) {
            return String.valueOf(this.f37752b);
        }
        if (i10 == 2) {
            return "in " + this.f37752b;
        }
        if (i10 != 3) {
            throw new Ma.n();
        }
        return "out " + this.f37752b;
    }
}
