package p126ic;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends E0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37779e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E0 f37780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E0 f37781d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final E0 a(E0 e10, E0 e11) {
            n.g(e10, "first");
            n.g(e11, "second");
            if (e10.f()) {
                return e11;
            }
            return e11.f() ? e10 : new D(e10, e11, null);
        }

        private a() {
        }
    }

    public /* synthetic */ D(E0 e10, E0 e11, DefaultConstructorMarker defaultConstructorMarker) {
        this(e10, e11);
    }

    public static final E0 i(E0 e10, E0 e11) {
        return f37779e.a(e10, e11);
    }

    @Override // p126ic.E0
    public boolean a() {
        return this.f37780c.a() || this.f37781d.a();
    }

    @Override // p126ic.E0
    public boolean b() {
        return this.f37780c.b() || this.f37781d.b();
    }

    @Override // p126ic.E0
    public h d(h hVar) {
        n.g(hVar, "annotations");
        return this.f37781d.d(this.f37780c.d(hVar));
    }

    @Override // p126ic.E0
    public B0 e(S s10) {
        n.g(s10, "key");
        B0 b0E = this.f37780c.e(s10);
        return b0E == null ? this.f37781d.e(s10) : b0E;
    }

    @Override // p126ic.E0
    public boolean f() {
        return false;
    }

    @Override // p126ic.E0
    public S g(S s10, N0 n10) {
        n.g(s10, "topLevelType");
        n.g(n10, "position");
        return this.f37781d.g(this.f37780c.g(s10, n10), n10);
    }

    private D(E0 e10, E0 e11) {
        this.f37780c = e10;
        this.f37781d = e11;
    }
}
