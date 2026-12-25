package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function2 f22048a;

    public /* synthetic */ s(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    public abstract float a(float f10, p170m0.i iVar, p170m0.i iVar2);

    public final Function2 b() {
        return this.f22048a;
    }

    private s(Function2 function2) {
        this.f22048a = function2;
    }
}
