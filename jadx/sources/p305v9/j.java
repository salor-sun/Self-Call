package p305v9;

import V3.f;
import com.bumptech.glide.k;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final k a(k kVar, f fVar) {
        n.g(kVar, "<this>");
        if (fVar == null) {
            return kVar;
        }
        k kVarC = kVar.c(fVar);
        n.f(kVarC, "apply(...)");
        return kVarC;
    }

    public static final k b(k kVar, boolean z10, Function1 function1) {
        n.g(kVar, "<this>");
        n.g(function1, "block");
        return !z10 ? kVar : (k) function1.c(kVar);
    }
}
