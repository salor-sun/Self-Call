package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 extends View implements p198o0.m0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c f22400r = new c(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f22401s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Function2 f22402t = b.f22406r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ViewOutlineProvider f22403u = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static boolean f22404v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final R0 f22405q;

    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            p026bb.n.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineA = ((e1) view).f22405q.a();
            p026bb.n.d(outlineA);
            outline.set(outlineA);
        }
    }

    static final class b extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f22406r = new b();

        b() {
            super(2);
        }

        public final void a(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((View) obj, (Matrix) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return e1.f22404v;
        }

        private c() {
        }
    }
}
