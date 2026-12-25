package p126ic;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f37784a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E0 f37785b = new a();

    public static final class a extends E0 {
        a() {
        }

        @Override // p126ic.E0
        public /* bridge */ /* synthetic */ B0 e(S s10) {
            return (B0) i(s10);
        }

        @Override // p126ic.E0
        public boolean f() {
            return true;
        }

        public Void i(S s10) {
            n.g(s10, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c extends E0 {
        c() {
        }

        @Override // p126ic.E0
        public boolean a() {
            return false;
        }

        @Override // p126ic.E0
        public boolean b() {
            return false;
        }

        @Override // p126ic.E0
        public h d(h hVar) {
            n.g(hVar, "annotations");
            return E0.this.d(hVar);
        }

        @Override // p126ic.E0
        public B0 e(S s10) {
            n.g(s10, "key");
            return E0.this.e(s10);
        }

        @Override // p126ic.E0
        public boolean f() {
            return E0.this.f();
        }

        @Override // p126ic.E0
        public S g(S s10, N0 n10) {
            n.g(s10, "topLevelType");
            n.g(n10, "position");
            return E0.this.g(s10, n10);
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public final G0 c() {
        G0 g0G = G0.g(this);
        n.f(g0G, "create(...)");
        return g0G;
    }

    public h d(h hVar) {
        n.g(hVar, "annotations");
        return hVar;
    }

    public abstract B0 e(S s10);

    public boolean f() {
        return false;
    }

    public S g(S s10, N0 n10) {
        n.g(s10, "topLevelType");
        n.g(n10, "position");
        return s10;
    }

    public final E0 h() {
        return new c();
    }
}
