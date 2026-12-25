package p106h6;

import Q5.b;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.InterfaceC2147z;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p253s.G;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements O5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37231e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SurfaceHandlerBinding f37232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f37233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference f37234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f37235d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean e(Context context) {
            return com.facebook.react.modules.i18nmanager.a.f29713a.a().d(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float f(Context context) {
            if (b.k()) {
                return context.getResources().getConfiguration().fontScale;
            }
            return 1.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean g(Context context) {
            return com.facebook.react.modules.i18nmanager.a.f29713a.a().i(context);
        }

        public final a0 d(Context context, String str, Bundle bundle) {
            n.g(context, "context");
            n.g(str, "moduleName");
            a0 a0Var = new a0(context, str, bundle);
            a0Var.d(new b0(context, a0Var));
            return a0Var;
        }

        private a() {
        }
    }

    public a0(SurfaceHandlerBinding surfaceHandlerBinding, Context context) {
        n.g(surfaceHandlerBinding, "surfaceHandler");
        n.g(context, "context");
        this.f37232a = surfaceHandlerBinding;
        this.f37233b = context;
        this.f37234c = new AtomicReference(null);
        this.f37235d = new AtomicReference(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(a0 a0Var) {
        ViewGroup viewGroupA = a0Var.a();
        if (viewGroupA != null) {
            viewGroupA.removeAllViews();
            viewGroupA.setId(-1);
        }
    }

    @Override // O5.a
    public ViewGroup a() {
        return (ViewGroup) this.f37234c.get();
    }

    public final void c(InterfaceC2147z interfaceC2147z) {
        n.g(interfaceC2147z, "host");
        if (!(interfaceC2147z instanceof ReactHostImpl)) {
            throw new IllegalArgumentException("ReactSurfaceImpl.attach can only attach to ReactHostImpl.");
        }
        if (!G.a(this.f37235d, null, interfaceC2147z)) {
            throw new IllegalStateException("This surface is already attached to a host!");
        }
    }

    public final void d(b0 b0Var) {
        n.g(b0Var, "view");
        if (!G.a(this.f37234c, null, b0Var)) {
            throw new IllegalStateException("Trying to call ReactSurface.attachView(), but the view is already attached.");
        }
        Context context = b0Var.getContext();
        n.f(context, "getContext(...)");
        this.f37233b = context;
    }

    public void e() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: h6.Z
            @Override // java.lang.Runnable
            public final void run() {
                a0.f(this.f37228q);
            }
        });
    }

    public Context g() {
        return this.f37233b;
    }

    public final EventDispatcher h() {
        ReactHostImpl reactHostImplJ = j();
        if (reactHostImplJ != null) {
            return reactHostImplJ.x0();
        }
        return null;
    }

    public String i() {
        return this.f37232a.getModuleName();
    }

    public final ReactHostImpl j() {
        return (ReactHostImpl) this.f37235d.get();
    }

    public final SurfaceHandlerBinding k() {
        return this.f37232a;
    }

    public int l() {
        return this.f37232a.getSurfaceId();
    }

    public final boolean m() {
        return j() != null;
    }

    public boolean n() {
        return this.f37232a.isRunning();
    }

    public final synchronized void o(int i10, int i11, int i12, int i13) {
        SurfaceHandlerBinding surfaceHandlerBinding = this.f37232a;
        a aVar = f37231e;
        surfaceHandlerBinding.setLayoutConstraints(i10, i11, i12, i13, aVar.e(g()), aVar.g(g()), g().getResources().getDisplayMetrics().density, aVar.f(g()));
    }

    @Override // O5.a
    public N5.a start() {
        if (this.f37234c.get() == null) {
            return p120i6.n.f37698g.q(new IllegalStateException("Trying to call ReactSurface.start(), but view is not created."));
        }
        ReactHostImpl reactHostImplJ = j();
        return reactHostImplJ == null ? p120i6.n.f37698g.q(new IllegalStateException("Trying to call ReactSurface.start(), but no ReactHost is attached.")) : reactHostImplJ.C1(this);
    }

    @Override // O5.a
    public N5.a stop() {
        ReactHostImpl reactHostImplJ = j();
        return reactHostImplJ == null ? p120i6.n.f37698g.q(new IllegalStateException("Trying to call ReactSurface.stop(), but no ReactHost is attached.")) : reactHostImplJ.F1(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a0(Context context, String str, Bundle bundle) {
        NativeMap nativeMap;
        this(new SurfaceHandlerBinding(str), context);
        n.g(context, "context");
        n.g(str, "moduleName");
        if (bundle != null) {
            Object objFromBundle = Arguments.fromBundle(bundle);
            n.e(objFromBundle, "null cannot be cast to non-null type com.facebook.react.bridge.NativeMap");
            nativeMap = (NativeMap) objFromBundle;
        } else {
            nativeMap = null;
        }
        this.f37232a.setProps(nativeMap);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        SurfaceHandlerBinding surfaceHandlerBinding = this.f37232a;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
        a aVar = f37231e;
        surfaceHandlerBinding.setLayoutConstraints(iMakeMeasureSpec, iMakeMeasureSpec2, 0, 0, aVar.e(context), aVar.g(context), displayMetrics.density, aVar.f(context));
    }
}
