package p126ic;

import p026bb.n;
import p251rb.l0;
import p251rb.m0;
import p265sb.c;

/* JADX INFO: renamed from: ic.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2552o0 {

    /* JADX INFO: renamed from: ic.o0$a */
    public static final class a implements InterfaceC2552o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f37899a = new a();

        private a() {
        }

        @Override // p126ic.InterfaceC2552o0
        public void a(l0 l0Var, m0 m0Var, S s10) {
            n.g(l0Var, "typeAlias");
            n.g(s10, "substitutedArgument");
        }

        @Override // p126ic.InterfaceC2552o0
        public void b(G0 g10, S s10, S s11, m0 m0Var) {
            n.g(g10, "substitutor");
            n.g(s10, "unsubstitutedArgument");
            n.g(s11, "argument");
            n.g(m0Var, "typeParameter");
        }

        @Override // p126ic.InterfaceC2552o0
        public void c(l0 l0Var) {
            n.g(l0Var, "typeAlias");
        }

        @Override // p126ic.InterfaceC2552o0
        public void d(c cVar) {
            n.g(cVar, "annotation");
        }
    }

    void a(l0 l0Var, m0 m0Var, S s10);

    void b(G0 g10, S s10, S s11, m0 m0Var);

    void c(l0 l0Var);

    void d(c cVar);
}
