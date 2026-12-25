package C0;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p338y0.C3206d;
import p338y0.InterfaceC3237t;
import p338y0.P0;
import p338y0.Q0;
import p338y0.z0;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2296d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final P.i f2297e = P.l.e(new Function2() { // from class: C0.E
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return G.c((P.m) obj, (G) obj2);
        }
    }, new Function1() { // from class: C0.F
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return G.d(obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3206d f2298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P0 f2300c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ G(String str, long j10, P0 p10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, p10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(P.m mVar, G g10) {
        return AbstractC1199u.g(z0.a1(g10.f2298a, z0.L0(), mVar), z0.a1(P0.b(g10.f2299b), z0.Y0(P0.f45564b), mVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d(Object obj) {
        p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        P.i iVarL0 = z0.L0();
        Boolean bool = Boolean.FALSE;
        P0 p10 = null;
        C3206d c3206d = ((!p026bb.n.c(obj2, bool) || (iVarL0 instanceof InterfaceC3237t)) && obj2 != null) ? (C3206d) iVarL0.a(obj2) : null;
        p026bb.n.d(c3206d);
        Object obj3 = list.get(1);
        P.i iVarY0 = z0.Y0(P0.f45564b);
        if ((!p026bb.n.c(obj3, bool) || (iVarY0 instanceof InterfaceC3237t)) && obj3 != null) {
            p10 = (P0) iVarY0.a(obj3);
        }
        p026bb.n.d(p10);
        return new G(c3206d, p10.n(), (P0) null, 4, (DefaultConstructorMarker) null);
    }

    public final C3206d e() {
        return this.f2298a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return P0.e(this.f2299b, g10.f2299b) && p026bb.n.c(this.f2300c, g10.f2300c) && p026bb.n.c(this.f2298a, g10.f2298a);
    }

    public final P0 f() {
        return this.f2300c;
    }

    public final long g() {
        return this.f2299b;
    }

    public final String h() {
        return this.f2298a.i();
    }

    public int hashCode() {
        int iHashCode = ((this.f2298a.hashCode() * 31) + P0.l(this.f2299b)) * 31;
        P0 p10 = this.f2300c;
        return iHashCode + (p10 != null ? P0.l(p10.n()) : 0);
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.f2298a) + "', selection=" + ((Object) P0.m(this.f2299b)) + ", composition=" + this.f2300c + ')';
    }

    public /* synthetic */ G(C3206d c3206d, long j10, P0 p10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3206d, j10, p10);
    }

    private G(C3206d c3206d, long j10, P0 p10) {
        this.f2298a = c3206d;
        this.f2299b = Q0.c(j10, 0, h().length());
        this.f2300c = p10 != null ? P0.b(Q0.c(p10.n(), 0, h().length())) : null;
    }

    public /* synthetic */ G(C3206d c3206d, long j10, P0 p10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3206d, (i10 & 2) != 0 ? P0.f45564b.a() : j10, (i10 & 4) != 0 ? null : p10, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ G(String str, long j10, P0 p10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? P0.f45564b.a() : j10, (i10 & 4) != 0 ? null : p10, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private G(String str, long j10, P0 p10) {
        this(new C3206d(str, null, 2, 0 == true ? 1 : 0), j10, p10, (DefaultConstructorMarker) null);
    }
}
