package Qb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0201a f13814f = new C0201a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f13815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f13816h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f13817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f13818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f13819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f13820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f13821e;

    /* JADX INFO: renamed from: Qb.a$a, reason: collision with other inner class name */
    public static final class C0201a {
        public /* synthetic */ C0201a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0201a() {
        }
    }

    static {
        f fVar = h.f13855m;
        f13815g = fVar;
        f13816h = c.f13826c.a(fVar);
    }

    private a(c cVar, c cVar2, f fVar, b bVar, c cVar3) {
        this.f13817a = cVar;
        this.f13818b = cVar2;
        this.f13819c = fVar;
        this.f13820d = bVar;
        this.f13821e = cVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.c(this.f13817a, aVar.f13817a) && n.c(this.f13818b, aVar.f13818b) && n.c(this.f13819c, aVar.f13819c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f13817a.hashCode()) * 31;
        c cVar = this.f13818b;
        return ((iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.f13819c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(q.G(this.f13817a.a(), '.', '/', false, 4, null));
        sb2.append("/");
        c cVar = this.f13818b;
        if (cVar != null) {
            sb2.append(cVar);
            sb2.append(".");
        }
        sb2.append(this.f13819c);
        return sb2.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(c cVar, f fVar) {
        this(cVar, null, fVar, null, null);
        n.g(cVar, "packageName");
        n.g(fVar, "callableName");
    }
}
