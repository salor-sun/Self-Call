package p243r3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f42313c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f42314d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p243r3.a f42315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p243r3.a f42316b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        r3.a.b bVar = r3.a.b.f42303a;
        f42314d = new f(bVar, bVar);
    }

    public f(p243r3.a aVar, p243r3.a aVar2) {
        this.f42315a = aVar;
        this.f42316b = aVar2;
    }

    public final p243r3.a a() {
        return this.f42316b;
    }

    public final p243r3.a b() {
        return this.f42315a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return n.c(this.f42315a, fVar.f42315a) && n.c(this.f42316b, fVar.f42316b);
    }

    public int hashCode() {
        return (this.f42315a.hashCode() * 31) + this.f42316b.hashCode();
    }

    public String toString() {
        return "Size(width=" + this.f42315a + ", height=" + this.f42316b + ')';
    }
}
