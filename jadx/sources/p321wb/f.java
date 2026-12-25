package p321wb;

import Jb.x;
import Kb.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f45077c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f45078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Kb.a f45079b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(Class cls) {
            n.g(cls, "klass");
            b bVar = new b();
            c.f45075a.b(cls, bVar);
            Kb.a aVarN = bVar.n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (aVarN == null) {
                return null;
            }
            return new f(cls, aVarN, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ f(Class cls, Kb.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, aVar);
    }

    @Override // Jb.x
    public String a() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f45078a.getName();
        n.f(name, "getName(...)");
        sb2.append(q.G(name, '.', '/', false, 4, null));
        sb2.append(".class");
        return sb2.toString();
    }

    @Override // Jb.x
    public void b(x.c cVar, byte[] bArr) {
        n.g(cVar, "visitor");
        c.f45075a.b(this.f45078a, cVar);
    }

    @Override // Jb.x
    public void c(x.d dVar, byte[] bArr) {
        n.g(dVar, "visitor");
        c.f45075a.i(this.f45078a, dVar);
    }

    @Override // Jb.x
    public Kb.a d() {
        return this.f45079b;
    }

    public final Class e() {
        return this.f45078a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && n.c(this.f45078a, ((f) obj).f45078a);
    }

    public int hashCode() {
        return this.f45078a.hashCode();
    }

    @Override // Jb.x
    public Qb.b o() {
        return AbstractC3126f.e(this.f45078a);
    }

    public String toString() {
        return f.class.getName() + ": " + this.f45078a;
    }

    private f(Class cls, Kb.a aVar) {
        this.f45078a = cls;
        this.f45079b = aVar;
    }
}
