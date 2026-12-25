package A8;

import android.view.VelocityTracker;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f224f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C f225g = new C(-1.0d, 0.0d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C f226h = new C(1.0d, 0.0d);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final C f227i = new C(0.0d, -1.0d);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final C f228j = new C(0.0d, 1.0d);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C f229k = new C(1.0d, -1.0d);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final C f230l = new C(1.0d, 1.0d);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final C f231m = new C(-1.0d, -1.0d);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final C f232n = new C(-1.0d, 1.0d);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final C f233o = new C(0.0d, 0.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f238e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C a(int i10) {
            switch (i10) {
                case 1:
                    return C.f226h;
                case 2:
                    return C.f225g;
                case 3:
                case 7:
                default:
                    return C.f233o;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return C.f227i;
                case 5:
                    return C.f229k;
                case 6:
                    return C.f231m;
                case 8:
                    return C.f228j;
                case 9:
                    return C.f230l;
                case 10:
                    return C.f232n;
            }
        }

        public final C b(VelocityTracker velocityTracker) {
            p026bb.n.g(velocityTracker, "tracker");
            velocityTracker.computeCurrentVelocity(1000);
            return new C(velocityTracker.getXVelocity(), velocityTracker.getYVelocity());
        }

        private a() {
        }
    }

    public C(double d10, double d11) {
        this.f234a = d10;
        this.f235b = d11;
        double dHypot = Math.hypot(d10, d11);
        this.f238e = dHypot;
        boolean z10 = dHypot > 0.1d;
        this.f236c = z10 ? d10 / dHypot : 0.0d;
        this.f237d = z10 ? d11 / dHypot : 0.0d;
    }

    private final double j(C c10) {
        return (this.f236c * c10.f236c) + (this.f237d * c10.f237d);
    }

    public final double k() {
        return this.f238e;
    }

    public final boolean l(C c10, double d10) {
        p026bb.n.g(c10, "vector");
        return j(c10) > d10;
    }
}
