package p279tb;

import p026bb.n;
import p251rb.InterfaceC2931e;
import p251rb.g0;

/* JADX INFO: loaded from: classes2.dex */
public interface c {

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f43294a = new a();

        private a() {
        }

        @Override // p279tb.c
        public boolean b(InterfaceC2931e interfaceC2931e, g0 g0Var) {
            n.g(interfaceC2931e, "classDescriptor");
            n.g(g0Var, "functionDescriptor");
            return true;
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f43295a = new b();

        private b() {
        }

        @Override // p279tb.c
        public boolean b(InterfaceC2931e interfaceC2931e, g0 g0Var) {
            n.g(interfaceC2931e, "classDescriptor");
            n.g(g0Var, "functionDescriptor");
            return !g0Var.getAnnotations().k(d.a());
        }
    }

    boolean b(InterfaceC2931e interfaceC2931e, g0 g0Var);
}
