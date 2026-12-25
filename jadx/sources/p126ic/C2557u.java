package p126ic;

import Ub.i;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p112hc.n;
import p251rb.InterfaceC2931e;
import p251rb.k0;

/* JADX INFO: renamed from: ic.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2557u extends AbstractC2525b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2931e f37912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f37913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Collection f37914f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2557u(InterfaceC2931e interfaceC2931e, List list, Collection collection, n nVar) {
        super(nVar);
        if (interfaceC2931e == null) {
            I(0);
        }
        if (list == null) {
            I(1);
        }
        if (collection == null) {
            I(2);
        }
        if (nVar == null) {
            I(3);
        }
        this.f37912d = interfaceC2931e;
        this.f37913e = Collections.unmodifiableList(new ArrayList(list));
        this.f37914f = Collections.unmodifiableCollection(collection);
    }

    private static /* synthetic */ void I(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p126ic.AbstractC2558v, p126ic.v0
    /* JADX INFO: renamed from: J */
    public InterfaceC2931e r() {
        InterfaceC2931e interfaceC2931e = this.f37912d;
        if (interfaceC2931e == null) {
            I(5);
        }
        return interfaceC2931e;
    }

    @Override // p126ic.v0
    public List b() {
        List list = this.f37913e;
        if (list == null) {
            I(4);
        }
        return list;
    }

    @Override // p126ic.AbstractC2553p
    protected Collection o() {
        Collection collection = this.f37914f;
        if (collection == null) {
            I(6);
        }
        return collection;
    }

    @Override // p126ic.v0
    public boolean s() {
        return true;
    }

    public String toString() {
        return i.m(this.f37912d).a();
    }

    @Override // p126ic.AbstractC2553p
    protected k0 w() {
        k0.a aVar = k0.a.f42543a;
        if (aVar == null) {
            I(7);
        }
        return aVar;
    }
}
