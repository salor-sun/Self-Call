package p296v0;

import Ma.InterfaceC1153e;
import kotlin.jvm.functions.Function2;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class z extends p implements Function2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final z f44531r = new z();

    public z() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C3034a w(C3034a c3034a, C3034a c3034a2) {
        String strB;
        InterfaceC1153e interfaceC1153eA;
        if (c3034a == null || (strB = c3034a.b()) == null) {
            strB = c3034a2.b();
        }
        if (c3034a == null || (interfaceC1153eA = c3034a.a()) == null) {
            interfaceC1153eA = c3034a2.a();
        }
        return new C3034a(strB, interfaceC1153eA);
    }
}
