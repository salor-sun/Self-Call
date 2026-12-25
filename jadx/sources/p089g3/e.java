package p089g3;

import Wc.AbstractC1580o;
import Wc.C1576k;
import Wc.Q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p336xc.J;

/* JADX INFO: loaded from: classes.dex */
public final class e implements p089g3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f35801e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q f35803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1580o f35804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p089g3.c f35805d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private static final class b implements g3.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g3.c.b f35806a;

        public b(g3.c.b bVar) {
            this.f35806a = bVar;
        }

        @Override // g3.a.b
        public void a() {
            this.f35806a.a();
        }

        @Override // g3.a.b
        public Q c() {
            return this.f35806a.f(1);
        }

        @Override // g3.a.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public c b() {
            g3.c.d dVarC = this.f35806a.c();
            if (dVarC != null) {
                return new c(dVarC);
            }
            return null;
        }

        @Override // g3.a.b
        public Q getMetadata() {
            return this.f35806a.f(0);
        }
    }

    private static final class c implements g3.a.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final g3.c.d f35807q;

        public c(g3.c.d dVar) {
            this.f35807q = dVar;
        }

        @Override // g3.a.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b z0() {
            g3.c.b bVarA = this.f35807q.a();
            if (bVarA != null) {
                return new b(bVarA);
            }
            return null;
        }

        @Override // g3.a.c
        public Q c() {
            return this.f35807q.b(1);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.f35807q.close();
        }

        @Override // g3.a.c
        public Q getMetadata() {
            return this.f35807q.b(0);
        }
    }

    public e(long j10, Q q10, AbstractC1580o abstractC1580o, J j11) {
        this.f35802a = j10;
        this.f35803b = q10;
        this.f35804c = abstractC1580o;
        this.f35805d = new p089g3.c(getFileSystem(), c(), j11, d(), 3, 2);
    }

    private final String e(String str) {
        return C1576k.f18363t.g(str).I().q();
    }

    @Override // p089g3.a
    public g3.a.b a(String str) {
        g3.c.b bVarY = this.f35805d.Y(e(str));
        if (bVarY != null) {
            return new b(bVarY);
        }
        return null;
    }

    @Override // p089g3.a
    public g3.a.c b(String str) {
        g3.c.d dVarA0 = this.f35805d.a0(e(str));
        if (dVarA0 != null) {
            return new c(dVarA0);
        }
        return null;
    }

    public Q c() {
        return this.f35803b;
    }

    public long d() {
        return this.f35802a;
    }

    @Override // p089g3.a
    public AbstractC1580o getFileSystem() {
        return this.f35804c;
    }
}
