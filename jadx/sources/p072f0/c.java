package p072f0;

import G.InterfaceC0877z0;
import G.W1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f35160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0877z0 f35161b;

    public /* synthetic */ c(int i10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, function1);
    }

    @Override // p072f0.b
    public int a() {
        return ((a) this.f35161b.getValue()).i();
    }

    public void b(int i10) {
        this.f35161b.setValue(a.c(i10));
    }

    private c(int i10, Function1 function1) {
        this.f35160a = function1;
        this.f35161b = W1.d(a.c(i10), null, 2, null);
    }
}
