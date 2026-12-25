package G;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class O extends W0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P f5693b;

    public O(Function1 function1) {
        super(new p012ab.a() { // from class: G.N
            @Override // p012ab.a
            public final Object invoke() {
                return O.h();
            }
        });
        this.f5693b = new P(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h() {
        AbstractC0867w.u("Unexpected call to default provider");
        throw new Ma.g();
    }

    @Override // G.W0
    public X0 c(Object obj) {
        return new X0(this, obj, obj == null, null, null, null, true);
    }

    @Override // G.D
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public P a() {
        return this.f5693b;
    }
}
