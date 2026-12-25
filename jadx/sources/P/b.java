package P;

import G.AbstractC0806b0;
import G.AbstractC0823h;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.Q1;
import Ma.D;
import Q.B;
import p026bb.n;
import p308vc.AbstractC3083a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f12528a = 36;

    public static final String c(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final Object d(Object[] objArr, i iVar, String str, p012ab.a aVar, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        Object[] objArr2;
        final Object obj;
        Object objC;
        if ((i11 & 2) != 0) {
            iVar = l.f();
        }
        final i iVar2 = iVar;
        int i12 = i11 & 4;
        Object objInvoke = null;
        if (i12 != 0) {
            str = null;
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(441892779, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)");
        }
        long jB = AbstractC0823h.b(interfaceC0838m, 0);
        if (str == null || str.length() == 0) {
            str = Long.toString(jB, AbstractC3083a.a(f12528a));
            n.f(str, "toString(...)");
        }
        final String str2 = str;
        n.e(iVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final e eVar = (e) interfaceC0838m.R(h.g());
        Object objC2 = interfaceC0838m.C();
        InterfaceC0838m.a aVar2 = InterfaceC0838m.f5942a;
        if (objC2 == aVar2.a()) {
            if (eVar != null && (objC = eVar.c(str2)) != null) {
                objInvoke = iVar2.a(objC);
            }
            if (objInvoke == null) {
                objInvoke = aVar.invoke();
            }
            objArr2 = objArr;
            Object dVar = new d(iVar2, eVar, str2, objInvoke, objArr2);
            interfaceC0838m.u(dVar);
            objC2 = dVar;
        } else {
            objArr2 = objArr;
        }
        final d dVar2 = (d) objC2;
        Object objE = dVar2.e(objArr2);
        if (objE == null) {
            objE = aVar.invoke();
        }
        boolean zE = interfaceC0838m.E(dVar2) | ((((i10 & 112) ^ 48) > 32 && interfaceC0838m.E(iVar2)) || (i10 & 48) == 32) | interfaceC0838m.E(eVar) | interfaceC0838m.W(str2) | interfaceC0838m.E(objE) | interfaceC0838m.E(objArr2);
        Object objC3 = interfaceC0838m.C();
        if (zE || objC3 == aVar2.a()) {
            final Object[] objArr3 = objArr2;
            obj = objE;
            Object obj2 = new p012ab.a() { // from class: P.a
                @Override // p012ab.a
                public final Object invoke() {
                    return b.e(dVar2, iVar2, eVar, str2, obj, objArr3);
                }
            };
            interfaceC0838m.u(obj2);
            objC3 = obj2;
        } else {
            obj = objE;
        }
        AbstractC0806b0.e((p012ab.a) objC3, interfaceC0838m, 0);
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D e(d dVar, i iVar, e eVar, String str, Object obj, Object[] objArr) {
        dVar.g(iVar, eVar, str, obj, objArr);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(e eVar, Object obj) {
        String strC;
        if (obj == null || eVar.a(obj)) {
            return;
        }
        if (obj instanceof B) {
            B b10 = (B) obj;
            if (b10.c() == Q1.g() || b10.c() == Q1.k() || b10.c() == Q1.h()) {
                strC = "MutableState containing " + b10.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strC = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strC = c(obj);
        }
        throw new IllegalArgumentException(strC);
    }
}
