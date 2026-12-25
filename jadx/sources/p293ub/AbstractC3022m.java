package p293ub;

import Qb.f;
import Tb.n;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p251rb.InterfaceC2939m;
import p265sb.b;
import p265sb.h;

/* JADX INFO: renamed from: ub.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3022m extends b implements InterfaceC2939m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f43988r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3022m(h hVar, f fVar) {
        super(hVar);
        if (hVar == null) {
            m0(0);
        }
        if (fVar == null) {
            m0(1);
        }
        this.f43988r = fVar;
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (i10 != 5 && i10 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static String x0(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            m0(4);
        }
        try {
            String str = n.f16889k.M(interfaceC2939m) + "[" + interfaceC2939m.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC2939m)) + "]";
            if (str == null) {
                m0(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = interfaceC2939m.getClass().getSimpleName() + " " + interfaceC2939m.getName();
            if (str2 == null) {
                m0(6);
            }
            return str2;
        }
    }

    @Override // p251rb.J
    public f getName() {
        f fVar = this.f43988r;
        if (fVar == null) {
            m0(2);
        }
        return fVar;
    }

    public String toString() {
        return x0(this);
    }

    public InterfaceC2939m a() {
        return this;
    }
}
