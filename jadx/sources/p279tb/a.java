package p279tb;

import Na.AbstractC1199u;
import Qb.f;
import java.util.Collection;
import p026bb.n;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: tb.a$a, reason: collision with other inner class name */
    public static final class C0586a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0586a f43293a = new C0586a();

        private C0586a() {
        }

        @Override // p279tb.a
        public Collection a(InterfaceC2931e interfaceC2931e) {
            n.g(interfaceC2931e, "classDescriptor");
            return AbstractC1199u.l();
        }

        @Override // p279tb.a
        public Collection c(f fVar, InterfaceC2931e interfaceC2931e) {
            n.g(fVar, "name");
            n.g(interfaceC2931e, "classDescriptor");
            return AbstractC1199u.l();
        }

        @Override // p279tb.a
        public Collection d(InterfaceC2931e interfaceC2931e) {
            n.g(interfaceC2931e, "classDescriptor");
            return AbstractC1199u.l();
        }

        @Override // p279tb.a
        public Collection e(InterfaceC2931e interfaceC2931e) {
            n.g(interfaceC2931e, "classDescriptor");
            return AbstractC1199u.l();
        }
    }

    Collection a(InterfaceC2931e interfaceC2931e);

    Collection c(f fVar, InterfaceC2931e interfaceC2931e);

    Collection d(InterfaceC2931e interfaceC2931e);

    Collection e(InterfaceC2931e interfaceC2931e);
}
