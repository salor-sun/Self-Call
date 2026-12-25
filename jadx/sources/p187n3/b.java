package p187n3;

import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Function1 f39678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f39679b = d.f39680a;

    public b(Function1 function1) {
        this.f39678a = function1;
    }

    public final Object a(Object obj) {
        Object objC;
        Object obj2 = this.f39679b;
        d dVar = d.f39680a;
        if (obj2 != dVar) {
            return obj2;
        }
        synchronized (this) {
            objC = this.f39679b;
            if (objC == dVar) {
                Function1 function1 = this.f39678a;
                n.d(function1);
                objC = function1.c(obj);
                this.f39679b = objC;
                this.f39678a = null;
            }
        }
        return objC;
    }
}
