package p224pc;

import p026bb.n;
import p251rb.InterfaceC2951z;

/* JADX INFO: loaded from: classes2.dex */
public interface f {

    public static final class a {
        public static String a(f fVar, InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "functionDescriptor");
            if (fVar.c(interfaceC2951z)) {
                return null;
            }
            return fVar.b();
        }
    }

    String a(InterfaceC2951z interfaceC2951z);

    String b();

    boolean c(InterfaceC2951z interfaceC2951z);
}
