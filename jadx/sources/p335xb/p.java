package p335xb;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class p implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final q f45251q;

    public p(q qVar) {
        this.f45251q = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Boolean.valueOf(q.W(this.f45251q, (Method) obj));
    }
}
