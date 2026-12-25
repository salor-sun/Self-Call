package p126ic;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
public class D0 extends C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0 f37782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S f37783b;

    public D0(N0 n10, S s10) {
        if (n10 == null) {
            c(0);
        }
        if (s10 == null) {
            c(1);
        }
        this.f37782a = n10;
        this.f37783b = s10;
    }

    private static /* synthetic */ void c(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p126ic.B0
    public boolean a() {
        return false;
    }

    @Override // p126ic.B0
    public N0 b() {
        N0 n10 = this.f37782a;
        if (n10 == null) {
            c(4);
        }
        return n10;
    }

    @Override // p126ic.B0
    public S getType() {
        S s10 = this.f37783b;
        if (s10 == null) {
            c(5);
        }
        return s10;
    }

    @Override // p126ic.B0
    public B0 q(g gVar) {
        if (gVar == null) {
            c(6);
        }
        return new D0(this.f37782a, gVar.a(this.f37783b));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public D0(S s10) {
        this(N0.INVARIANT, s10);
        if (s10 == null) {
            c(2);
        }
    }
}
