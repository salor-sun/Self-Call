package p198o0;

import Ma.g;
import androidx.compose.ui.focus.f;
import p156l0.a;

/* JADX INFO: renamed from: o0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2692e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2692e f40279a = new C2692e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f40280b;

    private C2692e() {
    }

    @Override // androidx.compose.ui.focus.f
    public boolean g() {
        Boolean bool = f40280b;
        if (bool != null) {
            return bool.booleanValue();
        }
        a.c("canFocus is read before it is written");
        throw new g();
    }

    public final boolean l() {
        return f40280b != null;
    }

    public final void m() {
        f40280b = null;
    }
}
