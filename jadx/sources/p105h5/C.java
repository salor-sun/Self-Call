package p105h5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p048d4.d;
import p146k4.a;
import p203o5.k;

/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f37102b = C.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f37103a = new HashMap();

    private C() {
    }

    public static C d() {
        return new C();
    }

    private synchronized void e() {
        a.y(f37102b, "Count = %d", Integer.valueOf(this.f37103a.size()));
    }

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f37103a.values());
            this.f37103a.clear();
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            k kVar = (k) arrayList.get(i10);
            if (kVar != null) {
                kVar.close();
            }
        }
    }

    public synchronized boolean b(d dVar) {
        p132j4.k.g(dVar);
        if (!this.f37103a.containsKey(dVar)) {
            return false;
        }
        k kVar = (k) this.f37103a.get(dVar);
        synchronized (kVar) {
            if (k.a0(kVar)) {
                return true;
            }
            this.f37103a.remove(dVar);
            a.G(f37102b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(kVar)), dVar.a(), Integer.valueOf(System.identityHashCode(dVar)));
            return false;
        }
    }

    public synchronized k c(d dVar) {
        p132j4.k.g(dVar);
        k kVarB = (k) this.f37103a.get(dVar);
        if (kVarB != null) {
            synchronized (kVarB) {
                if (!k.a0(kVarB)) {
                    this.f37103a.remove(dVar);
                    a.G(f37102b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(kVarB)), dVar.a(), Integer.valueOf(System.identityHashCode(dVar)));
                    return null;
                }
                kVarB = k.b(kVarB);
            }
        }
        return kVarB;
    }

    public synchronized void f(d dVar, k kVar) {
        p132j4.k.g(dVar);
        p132j4.k.b(Boolean.valueOf(k.a0(kVar)));
        k.e((k) this.f37103a.put(dVar, k.b(kVar)));
        e();
    }

    public boolean g(d dVar) {
        k kVar;
        p132j4.k.g(dVar);
        synchronized (this) {
            kVar = (k) this.f37103a.remove(dVar);
        }
        if (kVar == null) {
            return false;
        }
        try {
            return kVar.Y();
        } finally {
            kVar.close();
        }
    }

    public synchronized boolean h(d dVar, k kVar) {
        p132j4.k.g(dVar);
        p132j4.k.g(kVar);
        p132j4.k.b(Boolean.valueOf(k.a0(kVar)));
        k kVar2 = (k) this.f37103a.get(dVar);
        if (kVar2 == null) {
            return false;
        }
        p188n4.a aVarM = kVar2.m();
        p188n4.a aVarM2 = kVar.m();
        if (aVarM != null && aVarM2 != null) {
            try {
                if (aVarM.M() == aVarM2.M()) {
                    this.f37103a.remove(dVar);
                    p188n4.a.E(aVarM2);
                    p188n4.a.E(aVarM);
                    k.e(kVar2);
                    e();
                    return true;
                }
            } catch (Throwable th) {
                p188n4.a.E(aVarM2);
                p188n4.a.E(aVarM);
                k.e(kVar2);
                throw th;
            }
        }
        p188n4.a.E(aVarM2);
        p188n4.a.E(aVarM);
        k.e(kVar2);
        return false;
    }
}
