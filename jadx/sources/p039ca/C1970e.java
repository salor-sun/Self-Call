package p039ca;

import L9.c;
import Na.AbstractC1199u;
import T9.C1464a;
import Za.a;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.b;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p026bb.E;
import p125ib.d;
import p125ib.e;
import p125ib.n;
import p125ib.p;

/* JADX INFO: renamed from: ca.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1970e extends AbstractC1988x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f27895b;

    public C1970e(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "arrayType");
        this.f27894a = nVar;
        p pVar = (p) AbstractC1199u.l0(nVar.n());
        n nVarC = pVar != null ? pVar.c() : null;
        if (nVarC == null) {
            throw new IllegalArgumentException("The array type should contain the type of the elements.");
        }
        this.f27895b = a0Var.a(nVarC);
    }

    private final Object[] i(int i10) {
        n nVarC = ((p) AbstractC1199u.j0(this.f27894a.n())).c();
        p026bb.n.d(nVarC);
        e eVarD = nVarC.d();
        p026bb.n.e(eVarD, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        Object objNewInstance = Array.newInstance((Class<?>) a.b((d) eVarD), i10);
        p026bb.n.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return (Object[]) objNewInstance;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return this.f27895b.b();
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return ExpectedType.INSTANCE.a(this.f27895b.c());
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object[] e(Object obj, c cVar, boolean z10) throws C1464a {
        CodedException unexpectedException;
        p026bb.n.g(obj, "value");
        if (this.f27895b.b() && !z10) {
            return (Object[]) obj;
        }
        Object[] objArr = (Object[]) obj;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj2 : objArr) {
            try {
                arrayList.add(this.f27895b.a(obj2, cVar, z10));
            } catch (Throwable th) {
                if (th instanceof CodedException) {
                    unexpectedException = (CodedException) th;
                } else if (th instanceof p053d9.a) {
                    p053d9.a aVar = (p053d9.a) th;
                    String strA = aVar.a();
                    p026bb.n.f(strA, "getCode(...)");
                    unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                } else {
                    unexpectedException = new UnexpectedException(th);
                }
                n nVar = this.f27894a;
                n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
                p026bb.n.d(nVarC);
                p026bb.n.d(obj2);
                throw new C1464a(nVar, nVarC, E.b(obj2.getClass()), unexpectedException);
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Object[] f(Dynamic dynamic, c cVar, boolean z10) throws DynamicCastException {
        CodedException unexpectedException;
        p026bb.n.g(dynamic, "value");
        ReadableArray readableArrayAsArray = dynamic.asArray();
        if (readableArrayAsArray == null) {
            throw new DynamicCastException(E.b(ReadableArray.class));
        }
        Object[] objArrI = i(readableArrayAsArray.size());
        int size = readableArrayAsArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            Dynamic dynamic2 = readableArrayAsArray.getDynamic(i10);
            try {
                Object objA = this.f27895b.a(dynamic2, cVar, z10);
                dynamic2.recycle();
                objArrI[i10] = objA;
            } catch (Throwable th) {
                try {
                    if (th instanceof CodedException) {
                        unexpectedException = (CodedException) th;
                    } else if (th instanceof p053d9.a) {
                        String strA = ((p053d9.a) th).a();
                        p026bb.n.f(strA, "getCode(...)");
                        unexpectedException = new CodedException(strA, ((p053d9.a) th).getMessage(), ((p053d9.a) th).getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    n nVar = this.f27894a;
                    n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
                    p026bb.n.d(nVarC);
                    throw new C1464a(nVar, nVarC, dynamic2.getType(), unexpectedException);
                } catch (Throwable th2) {
                    dynamic2.recycle();
                    throw th2;
                }
            }
        }
        return objArrI;
    }
}
