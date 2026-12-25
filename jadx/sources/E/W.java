package E;

import Na.AbstractC1199u;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W f4073a = new W();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p253s.L f4074b = new p253s.L(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f4075c = K0.h.j(125);

    private W() {
    }

    public static /* synthetic */ H c(W w10, Set set, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 10.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 10.0f;
        }
        return w10.b(set, f10, f11);
    }

    public final float a() {
        return f4075c;
    }

    public final H b(Set set, float f10, float f11) {
        p026bb.n.g(set, "anchors");
        if (set.size() <= 1) {
            return null;
        }
        Set set2 = set;
        Float fZ0 = AbstractC1199u.z0(set2);
        p026bb.n.d(fZ0);
        float fFloatValue = fZ0.floatValue();
        Float fB0 = AbstractC1199u.B0(set2);
        p026bb.n.d(fB0);
        return new H(fFloatValue - fB0.floatValue(), f10, f11);
    }
}
