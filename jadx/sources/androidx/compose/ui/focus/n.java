package androidx.compose.ui.focus;

import androidx.compose.ui.platform.AbstractC1716q0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p198o0.AbstractC2700i;
import p198o0.InterfaceC2698h;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21800a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f21801b = e(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f21802c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f21803d = e(2);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return n.f21801b;
        }

        public final int b() {
            return n.f21803d;
        }

        public final int c() {
            return n.f21802c;
        }

        private a() {
        }
    }

    public static final boolean d(int i10, InterfaceC2698h interfaceC2698h) {
        if (f(i10, f21801b)) {
            return true;
        }
        if (f(i10, f21802c)) {
            return !p072f0.a.f(((p072f0.b) AbstractC2700i.a(interfaceC2698h, AbstractC1716q0.g())).a(), p072f0.a.f35156b.b());
        }
        if (f(i10, f21803d)) {
            return false;
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    private static int e(int i10) {
        return i10;
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }
}
