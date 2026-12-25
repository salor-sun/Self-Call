package Tb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.m0;

/* JADX INFO: renamed from: Tb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1466b {

    /* JADX INFO: renamed from: Tb.b$a */
    public static final class a implements InterfaceC1466b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16865a = new a();

        private a() {
        }

        @Override // Tb.InterfaceC1466b
        public String a(InterfaceC2934h interfaceC2934h, n nVar) {
            p026bb.n.g(interfaceC2934h, "classifier");
            p026bb.n.g(nVar, "renderer");
            if (interfaceC2934h instanceof m0) {
                Qb.f name = ((m0) interfaceC2934h).getName();
                p026bb.n.f(name, "getName(...)");
                return nVar.R(name, false);
            }
            Qb.d dVarM = Ub.i.m(interfaceC2934h);
            p026bb.n.f(dVarM, "getFqName(...)");
            return nVar.Q(dVarM);
        }
    }

    /* JADX INFO: renamed from: Tb.b$b, reason: collision with other inner class name */
    public static final class C0243b implements InterfaceC1466b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0243b f16866a = new C0243b();

        private C0243b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, rb.h] */
        /* JADX WARN: Type inference failed for: r2v1, types: [rb.J, rb.m] */
        /* JADX WARN: Type inference failed for: r2v2, types: [rb.m] */
        @Override // Tb.InterfaceC1466b
        public String a(InterfaceC2934h interfaceC2934h, n nVar) {
            p026bb.n.g(interfaceC2934h, "classifier");
            p026bb.n.g(nVar, "renderer");
            if (interfaceC2934h instanceof m0) {
                Qb.f name = ((m0) interfaceC2934h).getName();
                p026bb.n.f(name, "getName(...)");
                return nVar.R(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(interfaceC2934h.getName());
                interfaceC2934h = interfaceC2934h.b();
            } while (interfaceC2934h instanceof InterfaceC2931e);
            return G.c(AbstractC1199u.S(arrayList));
        }
    }

    /* JADX INFO: renamed from: Tb.b$c */
    public static final class c implements InterfaceC1466b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f16867a = new c();

        private c() {
        }

        private final String b(InterfaceC2934h interfaceC2934h) {
            Qb.f name = interfaceC2934h.getName();
            p026bb.n.f(name, "getName(...)");
            String strB = G.b(name);
            if (interfaceC2934h instanceof m0) {
                return strB;
            }
            InterfaceC2939m interfaceC2939mB = interfaceC2934h.b();
            p026bb.n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            String strC = c(interfaceC2939mB);
            if (strC == null || p026bb.n.c(strC, "")) {
                return strB;
            }
            return strC + '.' + strB;
        }

        private final String c(InterfaceC2939m interfaceC2939m) {
            if (interfaceC2939m instanceof InterfaceC2931e) {
                return b((InterfaceC2934h) interfaceC2939m);
            }
            if (interfaceC2939m instanceof N) {
                return G.a(((N) interfaceC2939m).f().i());
            }
            return null;
        }

        @Override // Tb.InterfaceC1466b
        public String a(InterfaceC2934h interfaceC2934h, n nVar) {
            p026bb.n.g(interfaceC2934h, "classifier");
            p026bb.n.g(nVar, "renderer");
            return b(interfaceC2934h);
        }
    }

    String a(InterfaceC2934h interfaceC2934h, n nVar);
}
