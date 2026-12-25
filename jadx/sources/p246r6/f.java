package p246r6;

import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static final a Companion = new a(null);
    private Runnable completionRunnable;
    private boolean shouldAnimateLayout;
    private final p246r6.a layoutCreateAnimation = new i();
    private final p246r6.a layoutUpdateAnimation = new l();
    private final p246r6.a layoutDeleteAnimation = new j();
    private final SparseArray<k> layoutHandlers = new SparseArray<>(0);
    private long maxAnimationDuration = -1;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f42438b;

        b(int i10) {
            this.f42438b = i10;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            n.g(animation, "animation");
            f.this.layoutHandlers.remove(this.f42438b);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            n.g(animation, "animation");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            n.g(animation, "animation");
            f.this.layoutHandlers.put(this.f42438b, (k) animation);
        }
    }

    public static final class c implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f42439a;

        c(g gVar) {
            this.f42439a = gVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            n.g(animation, "anim");
            this.f42439a.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            n.g(animation, "anim");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            n.g(animation, "anim");
        }
    }

    static {
        G5.b.a("LayoutAnimationController", G5.a.ERROR);
    }

    private final void b(View view) {
        view.setClickable(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                n.f(childAt, "getChildAt(...)");
                b(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Callback callback) {
        callback.invoke(Boolean.TRUE);
    }

    private final void d(long j10) {
        if (this.completionRunnable != null) {
            Handler uiThreadHandler = UiThreadUtil.getUiThreadHandler();
            Runnable runnable = this.completionRunnable;
            n.d(runnable);
            uiThreadHandler.removeCallbacks(runnable);
            Runnable runnable2 = this.completionRunnable;
            n.d(runnable2);
            uiThreadHandler.postDelayed(runnable2, j10);
        }
    }

    public void applyLayoutUpdate(View view, int i10, int i11, int i12, int i13) {
        n.g(view, "view");
        UiThreadUtil.assertOnUiThread();
        int id = view.getId();
        k kVar = this.layoutHandlers.get(id);
        if (kVar != null) {
            if (kVar.isValid()) {
                kVar.c(i10, i11, i12, i13);
                return;
            }
            this.layoutHandlers.remove(id);
        }
        Animation animationB = ((view.getWidth() == 0 || view.getHeight() == 0) ? this.layoutCreateAnimation : this.layoutUpdateAnimation).b(view, i10, i11, i12, i13);
        if (animationB instanceof k) {
            animationB.setAnimationListener(new b(id));
        } else {
            view.layout(i10, i11, i10 + i12, i11 + i13);
        }
        if (animationB != null) {
            long duration = animationB.getDuration();
            if (duration > this.maxAnimationDuration) {
                this.maxAnimationDuration = duration;
                d(duration);
            }
            view.startAnimation(animationB);
        }
    }

    public void deleteView(View view, g gVar) {
        n.g(view, "view");
        n.g(gVar, "listener");
        UiThreadUtil.assertOnUiThread();
        Animation animationB = this.layoutDeleteAnimation.b(view, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight());
        if (animationB == null) {
            gVar.a();
            return;
        }
        b(view);
        animationB.setAnimationListener(new c(gVar));
        long duration = animationB.getDuration();
        if (duration > this.maxAnimationDuration) {
            d(duration);
            this.maxAnimationDuration = duration;
        }
        view.startAnimation(animationB);
    }

    public final void initializeFromConfig(ReadableMap readableMap, final Callback callback) {
        if (readableMap == null) {
            reset();
            return;
        }
        this.shouldAnimateLayout = false;
        int i10 = readableMap.hasKey("duration") ? readableMap.getInt("duration") : 0;
        h.a aVar = h.f42440q;
        h hVar = h.CREATE;
        if (readableMap.hasKey(aVar.a(hVar))) {
            p246r6.a aVar2 = this.layoutCreateAnimation;
            ReadableMap map = readableMap.getMap(aVar.a(hVar));
            n.d(map);
            aVar2.f(map, i10);
            this.shouldAnimateLayout = true;
        }
        h hVar2 = h.UPDATE;
        if (readableMap.hasKey(aVar.a(hVar2))) {
            p246r6.a aVar3 = this.layoutUpdateAnimation;
            ReadableMap map2 = readableMap.getMap(aVar.a(hVar2));
            n.d(map2);
            aVar3.f(map2, i10);
            this.shouldAnimateLayout = true;
        }
        h hVar3 = h.DELETE;
        if (readableMap.hasKey(aVar.a(hVar3))) {
            p246r6.a aVar4 = this.layoutDeleteAnimation;
            ReadableMap map3 = readableMap.getMap(aVar.a(hVar3));
            n.d(map3);
            aVar4.f(map3, i10);
            this.shouldAnimateLayout = true;
        }
        if (!this.shouldAnimateLayout || callback == null) {
            return;
        }
        this.completionRunnable = new Runnable() { // from class: r6.e
            @Override // java.lang.Runnable
            public final void run() {
                f.c(callback);
            }
        };
    }

    public void reset() {
        this.layoutCreateAnimation.h();
        this.layoutUpdateAnimation.h();
        this.layoutDeleteAnimation.h();
        this.completionRunnable = null;
        this.shouldAnimateLayout = false;
        this.maxAnimationDuration = -1L;
        int size = this.layoutHandlers.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            k kVarValueAt = this.layoutHandlers.valueAt(size);
            n.d(kVarValueAt);
            if (!kVarValueAt.isValid()) {
                this.layoutHandlers.removeAt(size);
            }
        }
    }

    public boolean shouldAnimateLayout(View view) {
        if (view == null) {
            return false;
        }
        return (this.shouldAnimateLayout && view.getParent() != null) || this.layoutHandlers.get(view.getId()) != null;
    }
}
