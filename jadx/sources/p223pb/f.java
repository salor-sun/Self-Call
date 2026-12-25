package p223pb;

import p026bb.n;
import p209ob.o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Qb.c f41508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f41510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Qb.b f41511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f41512e;

    public static final class a extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f41513f = new a();

        private a() {
            super(o.f40839A, "Function", false, null, true);
        }
    }

    public static final class b extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f41514f = new b();

        private b() {
            super(o.f40872x, "KFunction", true, null, false);
        }
    }

    public static final class c extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f41515f = new c();

        private c() {
            super(o.f40872x, "KSuspendFunction", true, null, false);
        }
    }

    public static final class d extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f41516f = new d();

        private d() {
            super(o.f40867s, "SuspendFunction", false, null, true);
        }
    }

    public f(Qb.c cVar, String str, boolean z10, Qb.b bVar, boolean z11) {
        n.g(cVar, "packageFqName");
        n.g(str, "classNamePrefix");
        this.f41508a = cVar;
        this.f41509b = str;
        this.f41510c = z10;
        this.f41511d = bVar;
        this.f41512e = z11;
    }

    public final String a() {
        return this.f41509b;
    }

    public final Qb.c b() {
        return this.f41508a;
    }

    public final Qb.f c(int i10) {
        Qb.f fVarL = Qb.f.l(this.f41509b + i10);
        n.f(fVarL, "identifier(...)");
        return fVarL;
    }

    public String toString() {
        return this.f41508a + '.' + this.f41509b + 'N';
    }
}
