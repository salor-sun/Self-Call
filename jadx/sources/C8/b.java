package C8;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.Q;
import com.facebook.react.uimanager.U;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends ViewGroup implements Q, U {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f2545r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g f2546q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, float f10, g gVar) {
        super(context);
        n.g(context, "context");
        n.g(gVar, "pointerEventsProxy");
        this.f2546q = gVar;
        gVar.a(new f(this));
        setBackgroundColor(-16777216);
        setAlpha(f10);
    }

    @Override // com.facebook.react.uimanager.P
    public int d(float f10, float f11) {
        throw new IllegalStateException("[RNScreens] DimmingView should never be asked for the view tag!");
    }

    @Override // com.facebook.react.uimanager.Q
    public boolean e(float f10, float f11) {
        return getBlockGestures$react_native_screens_release();
    }

    public final boolean getBlockGestures$react_native_screens_release() {
        return !E8.b.b(getAlpha(), 0.0f, 0.0f, 2, null);
    }

    @Override // com.facebook.react.uimanager.U
    public K getPointerEvents() {
        return this.f2546q.getPointerEvents();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2546q.a(null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getBlockGestures$react_native_screens_release()) {
            callOnClick();
        }
        return getBlockGestures$react_native_screens_release();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(Context context, float f10) {
        this(context, f10, new g(null));
        n.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
