package p039ca;

import L9.c;
import Na.AbstractC1199u;
import T9.C1464a;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.b;
import java.util.List;
import kotlin.Pair;
import p026bb.E;
import p053d9.a;
import p125ib.n;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
public final class V extends AbstractC1988x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f27861b;

    public V(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "pairType");
        this.f27860a = nVar;
        p pVar = (p) AbstractC1199u.m0(nVar.n(), 0);
        n nVarC = pVar != null ? pVar.c() : null;
        if (nVarC == null) {
            throw new IllegalArgumentException("The pair type should contain the type of the first parameter.");
        }
        b bVarA = a0Var.a(nVarC);
        p pVar2 = (p) AbstractC1199u.m0(nVar.n(), 1);
        n nVarC2 = pVar2 != null ? pVar2.c() : null;
        if (nVarC2 == null) {
            throw new IllegalArgumentException("The pair type should contain the type of the second parameter.");
        }
        this.f27861b = AbstractC1199u.o(bVarA, a0Var.a(nVarC2));
    }

    private final Object g(c cVar, ReadableArray readableArray, int i10, boolean z10) {
        CodedException unexpectedException;
        Dynamic dynamic = readableArray.getDynamic(i10);
        try {
            Object objA = ((b) this.f27861b.get(i10)).a(dynamic, cVar, z10);
            dynamic.recycle();
            return objA;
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
                n nVar = this.f27860a;
                n nVarC = ((p) nVar.n().get(i10)).c();
                p026bb.n.d(nVarC);
                throw new C1464a(nVar, nVarC, dynamic.getType(), unexpectedException);
            } catch (Throwable th2) {
                dynamic.recycle();
                throw th2;
            }
        }
    }

    private final Pair j(ReadableArray readableArray, c cVar, boolean z10) {
        return new Pair(g(cVar, readableArray, 0, z10), g(cVar, readableArray, 1, z10));
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(new SingleType(V9.a.f17974B, null, 2, null));
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Pair e(Object obj, c cVar, boolean z10) {
        p026bb.n.g(obj, "value");
        return obj instanceof ReadableArray ? j((ReadableArray) obj, cVar, z10) : (Pair) obj;
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Pair f(Dynamic dynamic, c cVar, boolean z10) throws DynamicCastException {
        p026bb.n.g(dynamic, "value");
        ReadableArray readableArrayAsArray = dynamic.asArray();
        if (readableArrayAsArray != null) {
            return j(readableArrayAsArray, cVar, z10);
        }
        throw new DynamicCastException(E.b(ReadableArray.class));
    }
}
