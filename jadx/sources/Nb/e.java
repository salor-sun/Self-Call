package Nb;

import Lb.p;
import Lb.q;
import Ma.u;
import Na.AbstractC1199u;
import java.util.LinkedList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f11740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f11741b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11742a;

        static {
            int[] iArr = new int[p.c.EnumC0144c.values().length];
            try {
                iArr[p.c.EnumC0144c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.c.EnumC0144c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.c.EnumC0144c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11742a = iArr;
        }
    }

    public e(q qVar, p pVar) {
        n.g(qVar, "strings");
        n.g(pVar, "qualifiedNames");
        this.f11740a = qVar;
        this.f11741b = pVar;
    }

    private final u c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            p.c cVarV = this.f11741b.v(i10);
            String strV = this.f11740a.v(cVarV.z());
            p.c.EnumC0144c enumC0144cX = cVarV.x();
            n.d(enumC0144cX);
            int i11 = a.f11742a[enumC0144cX.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(strV);
            } else if (i11 == 2) {
                linkedList.addFirst(strV);
            } else {
                if (i11 != 3) {
                    throw new Ma.n();
                }
                linkedList2.addFirst(strV);
                z10 = true;
            }
            i10 = cVarV.y();
        }
        return new u(linkedList, linkedList2, Boolean.valueOf(z10));
    }

    @Override // Nb.d
    public boolean a(int i10) {
        return ((Boolean) c(i10).f()).booleanValue();
    }

    @Override // Nb.d
    public String b(int i10) {
        u uVarC = c(i10);
        List list = (List) uVarC.a();
        String strT0 = AbstractC1199u.t0((List) uVarC.b(), ".", null, null, 0, null, null, 62, null);
        if (list.isEmpty()) {
            return strT0;
        }
        return AbstractC1199u.t0(list, "/", null, null, 0, null, null, 62, null) + '/' + strT0;
    }

    @Override // Nb.d
    public String getString(int i10) {
        String strV = this.f11740a.v(i10);
        n.f(strV, "getString(...)");
        return strV;
    }
}
