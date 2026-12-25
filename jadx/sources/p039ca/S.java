package p039ca;

import L9.c;
import Ma.D;
import Na.AbstractC1199u;
import Na.O;
import T9.C1464a;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p026bb.E;
import p053d9.a;
import p125ib.n;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends AbstractC1988x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f27857b;

    public S(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "mapType");
        this.f27856a = nVar;
        n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
        if (p026bb.n.c(nVarC != null ? nVarC.d() : null, E.b(String.class))) {
            p pVar = (p) AbstractC1199u.m0(nVar.n(), 1);
            n nVarC2 = pVar != null ? pVar.c() : null;
            if (nVarC2 == null) {
                throw new IllegalArgumentException("The map type should contain the key type.");
            }
            this.f27857b = a0Var.a(nVarC2);
            return;
        }
        throw new IllegalArgumentException(("The map key type should be String, but received " + AbstractC1199u.j0(nVar.n()) + ".").toString());
    }

    private final Map i(ReadableMap readableMap, c cVar, boolean z10) {
        CodedException unexpectedException;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, Object>> entryIterator = readableMap.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            String key = next.getKey();
            DynamicFromObject dynamicFromObject = new DynamicFromObject(next.getValue());
            try {
                linkedHashMap.put(key, this.f27857b.a(dynamicFromObject, cVar, z10));
                D d10 = D.f10906a;
                dynamicFromObject.recycle();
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
                    n nVar = this.f27856a;
                    n nVarC = ((p) nVar.n().get(1)).c();
                    p026bb.n.d(nVarC);
                    throw new C1464a(nVar, nVarC, dynamicFromObject.getType(), unexpectedException);
                } catch (Throwable th2) {
                    dynamicFromObject.recycle();
                    throw th2;
                }
            }
        }
        return linkedHashMap;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return this.f27857b.b();
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return ExpectedType.INSTANCE.d(this.f27857b.c());
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Map e(Object obj, c cVar, boolean z10) throws C1464a {
        CodedException unexpectedException;
        p026bb.n.g(obj, "value");
        if (this.f27857b.b() && !z10) {
            return (Map) obj;
        }
        Map map = (Map) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap(O.e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            try {
                linkedHashMap.put(key, this.f27857b.a(value, cVar, z10));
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
                n nVar = this.f27856a;
                n nVarC = ((p) nVar.n().get(1)).c();
                p026bb.n.d(nVarC);
                p026bb.n.d(value);
                throw new C1464a(nVar, nVarC, E.b(value.getClass()), unexpectedException);
            }
        }
        return linkedHashMap;
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Map f(Dynamic dynamic, c cVar, boolean z10) throws DynamicCastException {
        p026bb.n.g(dynamic, "value");
        ReadableMap readableMapAsMap = dynamic.asMap();
        if (readableMapAsMap != null) {
            return i(readableMapAsMap, cVar, z10);
        }
        throw new DynamicCastException(E.b(ReadableMap.class));
    }
}
