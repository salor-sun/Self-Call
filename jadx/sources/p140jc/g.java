package p140jc;

import Qb.b;
import java.util.Collection;
import p026bb.n;
import p027bc.k;
import p126ic.S;
import p126ic.r;
import p126ic.v0;
import p182mc.i;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends r {

    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38409a = new a();

        private a() {
        }

        @Override // p140jc.g
        public InterfaceC2931e b(b bVar) {
            n.g(bVar, "classId");
            return null;
        }

        @Override // p140jc.g
        public k c(InterfaceC2931e interfaceC2931e, p012ab.a aVar) {
            n.g(interfaceC2931e, "classDescriptor");
            n.g(aVar, "compute");
            return (k) aVar.invoke();
        }

        @Override // p140jc.g
        public boolean d(H h10) {
            n.g(h10, "moduleDescriptor");
            return false;
        }

        @Override // p140jc.g
        public boolean e(v0 v0Var) {
            n.g(v0Var, "typeConstructor");
            return false;
        }

        @Override // p140jc.g
        public Collection g(InterfaceC2931e interfaceC2931e) {
            n.g(interfaceC2931e, "classDescriptor");
            Collection collectionM = interfaceC2931e.n().m();
            n.f(collectionM, "getSupertypes(...)");
            return collectionM;
        }

        @Override // p126ic.r
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public S a(i iVar) {
            n.g(iVar, "type");
            return (S) iVar;
        }

        @Override // p140jc.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public InterfaceC2931e f(InterfaceC2939m interfaceC2939m) {
            n.g(interfaceC2939m, "descriptor");
            return null;
        }
    }

    public abstract InterfaceC2931e b(b bVar);

    public abstract k c(InterfaceC2931e interfaceC2931e, p012ab.a aVar);

    public abstract boolean d(H h10);

    public abstract boolean e(v0 v0Var);

    public abstract InterfaceC2934h f(InterfaceC2939m interfaceC2939m);

    public abstract Collection g(InterfaceC2931e interfaceC2931e);

    /* JADX INFO: renamed from: h */
    public abstract S a(i iVar);
}
