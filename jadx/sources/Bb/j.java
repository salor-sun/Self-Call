package Bb;

import Hb.q;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2938l;
import p251rb.Z;
import p251rb.g0;

/* JADX INFO: loaded from: classes2.dex */
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f2162a = new a();

    static class a implements j {
        a() {
        }

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 6:
                case 8:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = "element";
                    break;
                case 5:
                    objArr[0] = "field";
                    break;
                case 7:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    objArr[2] = "recordConstructor";
                    break;
                case 5:
                case 6:
                    objArr[2] = "recordField";
                    break;
                case 7:
                case 8:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Bb.j
        public void a(q qVar, g0 g0Var) {
            if (qVar == null) {
                f(1);
            }
            if (g0Var == null) {
                f(2);
            }
        }

        @Override // Bb.j
        public void b(Hb.g gVar, InterfaceC2931e interfaceC2931e) {
            if (gVar == null) {
                f(7);
            }
            if (interfaceC2931e == null) {
                f(8);
            }
        }

        @Override // Bb.j
        public void c(Hb.n nVar, Z z10) {
            if (nVar == null) {
                f(5);
            }
            if (z10 == null) {
                f(6);
            }
        }

        @Override // Bb.j
        public InterfaceC2931e d(Qb.c cVar) {
            if (cVar != null) {
                return null;
            }
            f(0);
            return null;
        }

        @Override // Bb.j
        public void e(Hb.l lVar, InterfaceC2938l interfaceC2938l) {
            if (lVar == null) {
                f(3);
            }
            if (interfaceC2938l == null) {
                f(4);
            }
        }
    }

    void a(q qVar, g0 g0Var);

    void b(Hb.g gVar, InterfaceC2931e interfaceC2931e);

    void c(Hb.n nVar, Z z10);

    InterfaceC2931e d(Qb.c cVar);

    void e(Hb.l lVar, InterfaceC2938l interfaceC2938l);
}
