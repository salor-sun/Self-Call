package Ab;

import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2948w;
import p251rb.Z;

/* JADX INFO: renamed from: Ab.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0642o {
    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "companionObject";
        } else if (i10 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i10 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i10 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i10 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(InterfaceC2928b interfaceC2928b) {
        InterfaceC2948w interfaceC2948wA0;
        if (interfaceC2928b == null) {
            a(3);
        }
        if ((interfaceC2928b instanceof Z) && (interfaceC2948wA0 = ((Z) interfaceC2928b).A0()) != null && interfaceC2948wA0.getAnnotations().k(H.f504b)) {
            return true;
        }
        return interfaceC2928b.getAnnotations().k(H.f504b);
    }

    public static boolean c(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(1);
        }
        return Ub.i.x(interfaceC2939m) && Ub.i.w(interfaceC2939m.b()) && !d((InterfaceC2931e) interfaceC2939m);
    }

    public static boolean d(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(2);
        }
        return p209ob.e.a(p209ob.d.f40787a, interfaceC2931e);
    }

    public static boolean e(Z z10) {
        if (z10 == null) {
            a(0);
        }
        if (z10.l() == InterfaceC2928b.a.FAKE_OVERRIDE) {
            return false;
        }
        if (c(z10.b())) {
            return true;
        }
        return Ub.i.x(z10.b()) && b(z10);
    }
}
