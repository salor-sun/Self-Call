package p039ca;

import L9.c;
import Na.AbstractC1199u;
import T9.C1464a;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.b;
import java.util.ArrayList;
import java.util.List;
import p026bb.E;
import p053d9.a;
import p125ib.n;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
public final class Q extends AbstractC1988x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f27855b;

    public Q(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "listType");
        this.f27854a = nVar;
        n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
        if (nVarC == null) {
            throw new IllegalArgumentException("The list type should contain the type of elements.");
        }
        this.f27855b = a0Var.a(nVarC);
    }

    private final List i(ReadableArray readableArray, c cVar, boolean z10) {
        CodedException unexpectedException;
        int size = readableArray.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            Dynamic dynamic = readableArray.getDynamic(i10);
            try {
                Object objA = this.f27855b.a(dynamic, cVar, z10);
                dynamic.recycle();
                arrayList.add(objA);
            } catch (Throwable th) {
                try {
                    if (th instanceof CodedException) {
                        unexpectedException = (CodedException) th;
                    } else if (th instanceof a) {
                        String strA = ((a) th).a();
                        p026bb.n.f(strA, "getCode(...)");
                        unexpectedException = new CodedException(strA, ((a) th).getMessage(), ((a) th).getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    n nVar = this.f27854a;
                    n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
                    p026bb.n.d(nVarC);
                    throw new C1464a(nVar, nVarC, dynamic.getType(), unexpectedException);
                } catch (Throwable th2) {
                    dynamic.recycle();
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return this.f27855b.b();
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return ExpectedType.INSTANCE.c(this.f27855b.c());
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public List e(Object obj, c cVar, boolean z10) throws C1464a {
        CodedException unexpectedException;
        p026bb.n.g(obj, "value");
        if (this.f27855b.b() && !z10) {
            return (List) obj;
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        for (Object obj2 : list) {
            try {
                arrayList.add(this.f27855b.a(obj2, cVar, z10));
            } catch (Throwable th) {
                if (th instanceof CodedException) {
                    unexpectedException = (CodedException) th;
                } else if (th instanceof a) {
                    a aVar = (a) th;
                    String strA = aVar.a();
                    p026bb.n.f(strA, "getCode(...)");
                    unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                } else {
                    unexpectedException = new UnexpectedException(th);
                }
                n nVar = this.f27854a;
                n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
                p026bb.n.d(nVarC);
                p026bb.n.d(obj2);
                throw new C1464a(nVar, nVarC, E.b(obj2.getClass()), unexpectedException);
            }
        }
        return arrayList;
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List f(Dynamic dynamic, c cVar, boolean z10) throws DynamicCastException, C1464a {
        CodedException unexpectedException;
        p026bb.n.g(dynamic, "value");
        if (dynamic.getType() == ReadableType.Array) {
            ReadableArray readableArrayAsArray = dynamic.asArray();
            if (readableArrayAsArray != null) {
                return i(readableArrayAsArray, cVar, z10);
            }
            throw new DynamicCastException(E.b(ReadableArray.class));
        }
        try {
            return AbstractC1199u.e(this.f27855b.a(dynamic, cVar, z10));
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof a) {
                a aVar = (a) th;
                String strA = aVar.a();
                p026bb.n.f(strA, "getCode(...)");
                unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            n nVar = this.f27854a;
            n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
            p026bb.n.d(nVarC);
            throw new C1464a(nVar, nVarC, E.b(dynamic.getClass()), unexpectedException);
        }
    }
}
