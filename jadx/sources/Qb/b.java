package Qb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f13822d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f13823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f13824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13825c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ b b(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.a(str, z10);
        }

        public final b a(String str, boolean z10) {
            String strH;
            String str2;
            n.g(str, "string");
            int iF0 = q.f0(str, '`', 0, false, 6, null);
            if (iF0 == -1) {
                iF0 = str.length();
            }
            int iM0 = q.m0(str, "/", iF0, false, 4, null);
            if (iM0 == -1) {
                strH = q.H(str, "`", "", false, 4, null);
                str2 = "";
            } else {
                String strSubstring = str.substring(0, iM0);
                n.f(strSubstring, "substring(...)");
                String strG = q.G(strSubstring, '/', '.', false, 4, null);
                String strSubstring2 = str.substring(iM0 + 1);
                n.f(strSubstring2, "substring(...)");
                strH = q.H(strSubstring2, "`", "", false, 4, null);
                str2 = strG;
            }
            return new b(new c(str2), new c(strH), z10);
        }

        public final b c(c cVar) {
            n.g(cVar, "topLevelFqName");
            return new b(cVar.d(), cVar.f());
        }

        private a() {
        }
    }

    public b(c cVar, c cVar2, boolean z10) {
        n.g(cVar, "packageFqName");
        n.g(cVar2, "relativeClassName");
        this.f13823a = cVar;
        this.f13824b = cVar2;
        this.f13825c = z10;
        cVar2.c();
    }

    private static final String c(c cVar) {
        String strA = cVar.a();
        if (!q.S(strA, '/', false, 2, null)) {
            return strA;
        }
        return '`' + strA + '`';
    }

    public static final b k(c cVar) {
        return f13822d.c(cVar);
    }

    public final c a() {
        if (this.f13823a.c()) {
            return this.f13824b;
        }
        return new c(this.f13823a.a() + '.' + this.f13824b.a());
    }

    public final String b() {
        if (this.f13823a.c()) {
            return c(this.f13824b);
        }
        return q.G(this.f13823a.a(), '.', '/', false, 4, null) + "/" + c(this.f13824b);
    }

    public final b d(f fVar) {
        n.g(fVar, "name");
        return new b(this.f13823a, this.f13824b.b(fVar), this.f13825c);
    }

    public final b e() {
        c cVarD = this.f13824b.d();
        if (cVarD.c()) {
            return null;
        }
        return new b(this.f13823a, cVarD, this.f13825c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.c(this.f13823a, bVar.f13823a) && n.c(this.f13824b, bVar.f13824b) && this.f13825c == bVar.f13825c;
    }

    public final c f() {
        return this.f13823a;
    }

    public final c g() {
        return this.f13824b;
    }

    public final f h() {
        return this.f13824b.f();
    }

    public int hashCode() {
        return (((this.f13823a.hashCode() * 31) + this.f13824b.hashCode()) * 31) + Boolean.hashCode(this.f13825c);
    }

    public final boolean i() {
        return this.f13825c;
    }

    public final boolean j() {
        return !this.f13824b.d().c();
    }

    public String toString() {
        if (!this.f13823a.c()) {
            return b();
        }
        return '/' + b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(c cVar, f fVar) {
        this(cVar, c.f13826c.a(fVar), false);
        n.g(cVar, "packageFqName");
        n.g(fVar, "topLevelName");
    }
}
