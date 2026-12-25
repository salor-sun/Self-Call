package Pc;

import Wc.C1576k;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f12938d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1576k f12939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1576k f12940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1576k f12941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1576k f12942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1576k f12943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1576k f12944j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1576k f12945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1576k f12946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12947c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        C1576k.a aVar = C1576k.f18363t;
        f12939e = aVar.g(":");
        f12940f = aVar.g(":status");
        f12941g = aVar.g(":method");
        f12942h = aVar.g(":path");
        f12943i = aVar.g(":scheme");
        f12944j = aVar.g(":authority");
    }

    public c(C1576k c1576k, C1576k c1576k2) {
        p026bb.n.g(c1576k, "name");
        p026bb.n.g(c1576k2, "value");
        this.f12945a = c1576k;
        this.f12946b = c1576k2;
        this.f12947c = c1576k.J() + 32 + c1576k2.J();
    }

    public final C1576k a() {
        return this.f12945a;
    }

    public final C1576k b() {
        return this.f12946b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return p026bb.n.c(this.f12945a, cVar.f12945a) && p026bb.n.c(this.f12946b, cVar.f12946b);
    }

    public int hashCode() {
        return (this.f12945a.hashCode() * 31) + this.f12946b.hashCode();
    }

    public String toString() {
        return this.f12945a.P() + ": " + this.f12946b.P();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2) {
        p026bb.n.g(str, "name");
        p026bb.n.g(str2, "value");
        C1576k.a aVar = C1576k.f18363t;
        this(aVar.g(str), aVar.g(str2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(C1576k c1576k, String str) {
        this(c1576k, C1576k.f18363t.g(str));
        p026bb.n.g(c1576k, "name");
        p026bb.n.g(str, "value");
    }
}
