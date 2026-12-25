package p039ca;

import L9.c;
import Ma.w;
import Na.AbstractC1199u;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C {
    private static final AbstractC1986v c(Object obj, boolean z10, b bVar, ExpectedType expectedType, c cVar) {
        Object objF;
        for (SingleType singleType : expectedType.getInnerPossibleTypes()) {
            if (z10) {
                return new k0(obj, bVar, cVar);
            }
            if ((singleType.getExpectedCppType().f().y(obj) || (obj instanceof Dynamic)) && (objF = f(bVar, obj, cVar)) != null) {
                return new C1979n(objF);
            }
        }
        return I.f27843a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(Object obj, c cVar, List list, List list2) {
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AbstractC1986v abstractC1986vC = c(obj, z10, (b) pair.getSecond(), (ExpectedType) pair.getFirst(), cVar);
            if (abstractC1986vC instanceof C1979n) {
                z10 = true;
            }
            arrayList.add(abstractC1986vC);
        }
        if (z10) {
            return arrayList;
        }
        throw new w("Cannot cast '" + obj + "' to 'Either<" + AbstractC1199u.t0(list2, ", ", null, null, 0, null, new Function1() { // from class: ca.B
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj2) {
                return C.e((n) obj2);
            }
        }, 30, null) + ">'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence e(n nVar) {
        p026bb.n.g(nVar, "it");
        return nVar.toString();
    }

    private static final Object f(b bVar, Object obj, c cVar) {
        try {
            return (!bVar.b() || (obj instanceof Dynamic)) ? bVar.a(obj, cVar, true) : obj;
        } catch (Throwable unused) {
            return null;
        }
    }
}
