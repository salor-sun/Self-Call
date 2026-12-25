package p077f5;

import Hc.D;
import Hc.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Exception {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f35507s = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Integer f35508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t f35509r;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(D d10) {
            n.g(d10, "response");
            D dY = d10.Y();
            Integer numValueOf = dY != null ? Integer.valueOf(dY.z()) : null;
            D dY2 = d10.Y();
            return new d(numValueOf, dY2 != null ? dY2.S() : null);
        }

        private a() {
        }
    }

    public d(Integer num, t tVar) {
        this.f35508q = num;
        this.f35509r = tVar;
    }
}
