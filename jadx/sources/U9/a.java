package U9;

import Ma.D;
import Na.AbstractC1193n;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.InvalidArgsNumberException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.E;
import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1967b[] f17428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p125ib.n f17430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f17432f;

    public a(String str, C1967b[] c1967bArr) {
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967bArr, "desiredArgsTypes");
        this.f17427a = str;
        this.f17428b = c1967bArr;
        this.f17431e = true;
        Iterator it = AbstractC1193n.t0(c1967bArr).iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (!((C1967b) it.next()).g().f()) {
                break;
            } else {
                i10++;
            }
        }
        this.f17432f = i10 >= 0 ? this.f17428b.length - i10 : 0;
    }

    public static /* synthetic */ Object[] c(a aVar, Object[] objArr, L9.c cVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertArgs");
        }
        if ((i10 & 2) != 0) {
            cVar = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return aVar.b(objArr, cVar, z10);
    }

    public abstract void a(L9.c cVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str);

    protected final Object[] b(Object[] objArr, L9.c cVar, boolean z10) throws expo.modules.kotlin.exception.a, InvalidArgsNumberException {
        CodedException unexpectedException;
        CodedException codedException;
        p026bb.n.g(objArr, "args");
        if (this.f17432f <= objArr.length) {
            int length = objArr.length;
            C1967b[] c1967bArr = this.f17428b;
            if (length <= c1967bArr.length) {
                Object[] objArr2 = c1967bArr.length == objArr.length ? objArr : new Object[c1967bArr.length];
                int length2 = objArr.length;
                for (int i10 = 0; i10 < length2; i10++) {
                    Object obj = objArr[i10];
                    C1967b c1967b = this.f17428b[i10];
                    try {
                        objArr2[i10] = c1967b.b(obj, cVar, z10);
                        D d10 = D.f10906a;
                    } catch (Throwable th) {
                        if (th instanceof CodedException) {
                            codedException = (CodedException) th;
                        } else {
                            if (th instanceof p053d9.a) {
                                p053d9.a aVar = (p053d9.a) th;
                                String strA = aVar.a();
                                p026bb.n.f(strA, "getCode(...)");
                                unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                            } else {
                                unexpectedException = new UnexpectedException(th);
                            }
                            codedException = unexpectedException;
                        }
                        throw new expo.modules.kotlin.exception.a(c1967b.g(), i10, String.valueOf(obj != null ? obj.getClass() : null), codedException);
                    }
                }
                return objArr2;
            }
        }
        throw new InvalidArgsNumberException(objArr.length, this.f17428b.length, this.f17432f);
    }

    public final a d(boolean z10) {
        this.f17431e = z10;
        return this;
    }

    public final List e() {
        C1967b[] c1967bArr = this.f17428b;
        ArrayList arrayList = new ArrayList(c1967bArr.length);
        for (C1967b c1967b : c1967bArr) {
            arrayList.add(c1967b.f());
        }
        return arrayList;
    }

    protected final C1967b[] f() {
        return this.f17428b;
    }

    protected final String g() {
        return this.f17427a;
    }

    public final p125ib.n h() {
        return this.f17430d;
    }

    public final boolean i() {
        p125ib.n nVarG;
        if (!this.f17429c) {
            return false;
        }
        C1967b c1967b = (C1967b) AbstractC1193n.S(this.f17428b);
        p125ib.e eVarD = (c1967b == null || (nVarG = c1967b.g()) == null) ? null : nVarG.d();
        p125ib.d dVar = eVarD instanceof p125ib.d ? (p125ib.d) eVarD : null;
        if (dVar == null) {
            return false;
        }
        if (p026bb.n.c(dVar, E.b(JavaScriptObject.class))) {
            return true;
        }
        p125ib.n nVar = this.f17430d;
        p125ib.e eVarD2 = nVar != null ? nVar.d() : null;
        p125ib.d dVar2 = eVarD2 instanceof p125ib.d ? (p125ib.d) eVarD2 : null;
        if (dVar2 == null) {
            return false;
        }
        return p026bb.n.c(dVar, dVar2);
    }

    public final boolean j() {
        return this.f17431e;
    }

    public final void k(boolean z10) {
        this.f17429c = z10;
    }

    public final void l(p125ib.n nVar) {
        this.f17430d = nVar;
    }
}
