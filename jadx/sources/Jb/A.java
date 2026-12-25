package Jb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7914b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7915a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final A a(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "desc");
            return new A(str + '#' + str2, null);
        }

        public final A b(Pb.d dVar) {
            p026bb.n.g(dVar, "signature");
            if (dVar instanceof Pb.d.b) {
                Pb.d.b bVar = (Pb.d.b) dVar;
                return d(bVar.e(), bVar.d());
            }
            if (!(dVar instanceof Pb.d.a)) {
                throw new Ma.n();
            }
            Pb.d.a aVar = (Pb.d.a) dVar;
            return a(aVar.e(), aVar.d());
        }

        public final A c(Nb.d dVar, Ob.a.c cVar) {
            p026bb.n.g(dVar, "nameResolver");
            p026bb.n.g(cVar, "signature");
            return d(dVar.getString(cVar.x()), dVar.getString(cVar.w()));
        }

        public final A d(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "desc");
            return new A(str + str2, null);
        }

        public final A e(A a10, int i10) {
            p026bb.n.g(a10, "signature");
            return new A(a10.a() + '@' + i10, null);
        }

        private a() {
        }
    }

    public /* synthetic */ A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String a() {
        return this.f7915a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && p026bb.n.c(this.f7915a, ((A) obj).f7915a);
    }

    public int hashCode() {
        return this.f7915a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f7915a + ')';
    }

    private A(String str) {
        this.f7915a = str;
    }
}
