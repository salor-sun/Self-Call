package p321wb;

import java.util.List;
import p026bb.n;
import p070ec.InterfaceC2380w;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements InterfaceC2380w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f45083b = new j();

    private j() {
    }

    @Override // p070ec.InterfaceC2380w
    public void a(InterfaceC2928b interfaceC2928b) {
        n.g(interfaceC2928b, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + interfaceC2928b);
    }

    @Override // p070ec.InterfaceC2380w
    public void b(InterfaceC2931e interfaceC2931e, List list) {
        n.g(interfaceC2931e, "descriptor");
        n.g(list, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + interfaceC2931e.getName() + ", unresolved classes " + list);
    }
}
