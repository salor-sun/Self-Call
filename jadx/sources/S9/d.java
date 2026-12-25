package S9;

import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f16231b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Function1 function1) {
        super(fVar, null);
        n.g(fVar, "eventName");
        n.g(function1, "body");
        this.f16231b = function1;
    }

    public final void a(Object obj) {
        this.f16231b.c(obj);
    }
}
