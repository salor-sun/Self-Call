package S9;

import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f16232b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Function2 function2) {
        super(fVar, null);
        n.g(fVar, "eventName");
        n.g(function2, "body");
        this.f16232b = function2;
    }

    public final void a(Object obj, Object obj2) {
        this.f16232b.w(obj, obj2);
    }
}
