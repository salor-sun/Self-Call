package p091g5;

import p026bb.n;
import p133j5.C2563a;
import p245r5.D;
import p245r5.i;
import p259s5.d;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f35818a = new e();

    private e() {
    }

    public static final d a(D d10, d dVar, C2563a c2563a) {
        n.g(d10, "poolFactory");
        n.g(dVar, "platformDecoder");
        n.g(c2563a, "closeableReferenceFactory");
        i iVarB = d10.b();
        n.f(iVarB, "getBitmapPool(...)");
        return new a(iVarB, c2563a);
    }
}
