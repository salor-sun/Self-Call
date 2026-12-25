package p167lb;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: lb.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2608a0 implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function2 f39024q;

    public C2608a0(Function2 function2) {
        this.f39024q = function2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return AbstractC2614d0.L(this.f39024q, obj, obj2);
    }
}
