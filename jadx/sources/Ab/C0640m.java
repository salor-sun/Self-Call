package Ab;

import Na.AbstractC1199u;
import java.util.Collection;
import p251rb.InterfaceC2928b;

/* JADX INFO: renamed from: Ab.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0640m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0640m f632a = new C0640m();

    private C0640m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        return f632a.d(interfaceC2928b);
    }

    private final boolean e(InterfaceC2928b interfaceC2928b) {
        if (AbstractC1199u.b0(C0637j.f625a.c(), Yb.e.k(interfaceC2928b)) && interfaceC2928b.k().isEmpty()) {
            return true;
        }
        if (!p209ob.i.h0(interfaceC2928b)) {
            return false;
        }
        Collection collectionD = interfaceC2928b.d();
        p026bb.n.f(collectionD, "getOverriddenDescriptors(...)");
        Collection<InterfaceC2928b> collection = collectionD;
        if (collection.isEmpty()) {
            return false;
        }
        for (InterfaceC2928b interfaceC2928b2 : collection) {
            C0640m c0640m = f632a;
            p026bb.n.d(interfaceC2928b2);
            if (c0640m.d(interfaceC2928b2)) {
                return true;
            }
        }
        return false;
    }

    public final String b(InterfaceC2928b interfaceC2928b) {
        Qb.f fVar;
        p026bb.n.g(interfaceC2928b, "<this>");
        p209ob.i.h0(interfaceC2928b);
        InterfaceC2928b interfaceC2928bI = Yb.e.i(Yb.e.w(interfaceC2928b), false, C0639l.f631q, 1, null);
        if (interfaceC2928bI == null || (fVar = (Qb.f) C0637j.f625a.a().get(Yb.e.o(interfaceC2928bI))) == null) {
            return null;
        }
        return fVar.f();
    }

    public final boolean d(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "callableMemberDescriptor");
        if (C0637j.f625a.d().contains(interfaceC2928b.getName())) {
            return e(interfaceC2928b);
        }
        return false;
    }
}
