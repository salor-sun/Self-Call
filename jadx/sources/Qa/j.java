package Qa;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements i, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f13810q = new j();

    private j() {
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        n.g(function2, "operation");
        return obj;
    }

    @Override // Qa.i
    public i R0(i iVar) {
        n.g(iVar, "context");
        return iVar;
    }

    public int hashCode() {
        return 0;
    }

    @Override // Qa.i
    public i.b m(i.c cVar) {
        n.g(cVar, "key");
        return null;
    }

    @Override // Qa.i
    public i p0(i.c cVar) {
        n.g(cVar, "key");
        return this;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
