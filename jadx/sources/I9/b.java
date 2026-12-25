package I9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7603c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f7604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7605b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(d dVar, boolean z10) {
        n.g(dVar, "status");
        this.f7604a = dVar;
        this.f7605b = z10;
    }

    public final boolean a() {
        return this.f7605b;
    }

    public final d b() {
        return this.f7604a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f7604a == bVar.f7604a && this.f7605b == bVar.f7605b;
    }

    public int hashCode() {
        return (this.f7604a.hashCode() * 31) + Boolean.hashCode(this.f7605b);
    }

    public String toString() {
        return "PermissionsResponse(status=" + this.f7604a + ", canAskAgain=" + this.f7605b + ")";
    }
}
