package p126ic;

import Yb.e;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p112hc.n;
import p209ob.i;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p266sc.j;

/* JADX INFO: renamed from: ic.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2525b extends AbstractC2553p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2525b(n nVar) {
        super(nVar);
        if (nVar == null) {
            I(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    private static /* synthetic */ void I(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: J */
    public abstract InterfaceC2931e r();

    @Override // p126ic.AbstractC2558v
    protected boolean e(InterfaceC2934h interfaceC2934h) {
        if (interfaceC2934h == null) {
            I(2);
        }
        return (interfaceC2934h instanceof InterfaceC2931e) && c(r(), interfaceC2934h);
    }

    @Override // p126ic.v0
    public i p() {
        i iVarM = e.m(r());
        if (iVarM == null) {
            I(1);
        }
        return iVarM;
    }

    @Override // p126ic.AbstractC2553p
    protected S t() {
        if (i.v0(r())) {
            return null;
        }
        return p().i();
    }

    @Override // p126ic.AbstractC2553p
    protected Collection u(boolean z10) {
        InterfaceC2939m interfaceC2939mB = r().b();
        if (!(interfaceC2939mB instanceof InterfaceC2931e)) {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                I(3);
            }
            return list;
        }
        j jVar = new j();
        InterfaceC2931e interfaceC2931e = (InterfaceC2931e) interfaceC2939mB;
        jVar.add(interfaceC2931e.r());
        InterfaceC2931e interfaceC2931eR0 = interfaceC2931e.r0();
        if (z10 && interfaceC2931eR0 != null) {
            jVar.add(interfaceC2931eR0.r());
        }
        return jVar;
    }
}
