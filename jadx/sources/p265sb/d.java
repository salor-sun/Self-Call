package p265sb;

import Qb.c;
import Tb.n;
import java.util.Map;
import p126ic.S;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S f43038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f43040c;

    public d(S s10, Map map, h0 h0Var) {
        if (s10 == null) {
            b(0);
        }
        if (map == null) {
            b(1);
        }
        if (h0Var == null) {
            b(2);
        }
        this.f43038a = s10;
        this.f43039b = map;
        this.f43040c = h0Var;
    }

    private static /* synthetic */ void b(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p265sb.c
    public Map a() {
        Map map = this.f43039b;
        if (map == null) {
            b(4);
        }
        return map;
    }

    @Override // p265sb.c
    public c f() {
        return c.a.a(this);
    }

    @Override // p265sb.c
    public S getType() {
        S s10 = this.f43038a;
        if (s10 == null) {
            b(3);
        }
        return s10;
    }

    @Override // p265sb.c
    public h0 m() {
        h0 h0Var = this.f43040c;
        if (h0Var == null) {
            b(5);
        }
        return h0Var;
    }

    public String toString() {
        return n.f16886h.N(this, null);
    }
}
