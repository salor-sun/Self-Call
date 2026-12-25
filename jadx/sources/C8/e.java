package C8;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.C2113m0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.C2321s;
import com.swmansion.rnscreens.T;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2113m0 f2549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f2551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BottomSheetBehavior.f f2552d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a extends BottomSheetBehavior.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2321s f2553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f2554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f2555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f2556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f2557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f2558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ValueAnimator f2559g;

        public a(C2321s c2321s, View view, float f10) {
            n.g(c2321s, "screen");
            n.g(view, "viewToAnimate");
            this.f2553a = c2321s;
            this.f2554b = view;
            this.f2555c = f10;
            this.f2556d = f(c2321s.getSheetLargestUndimmedDetentIndex());
            float f11 = f(p111hb.g.m(c2321s.getSheetLargestUndimmedDetentIndex() + 1, 0, c2321s.getSheetDetents().size() - 1));
            this.f2557e = f11;
            this.f2558f = f11 - this.f2556d;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f10);
            valueAnimatorOfFloat.setDuration(1L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: C8.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    e.a.e(this.f2548a, valueAnimator);
                }
            });
            this.f2559g = valueAnimatorOfFloat;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(a aVar, ValueAnimator valueAnimator) {
            n.g(valueAnimator, "it");
            View view = aVar.f2554b;
            Object animatedValue = valueAnimator.getAnimatedValue();
            n.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }

        private final float f(int i10) {
            int size = this.f2553a.getSheetDetents().size();
            if (size == 1) {
                return (i10 == -1 || i10 != 0) ? -1.0f : 1.0f;
            }
            if (size == 2) {
                if (i10 == -1) {
                    return -1.0f;
                }
                if (i10 != 0) {
                    return i10 != 1 ? -1.0f : 1.0f;
                }
                return 0.0f;
            }
            if (size != 3 || i10 == -1) {
                return -1.0f;
            }
            if (i10 == 0) {
                return 0.0f;
            }
            if (i10 != 1) {
                return i10 != 2 ? -1.0f : 1.0f;
            }
            BottomSheetBehavior<C2321s> sheetBehavior = this.f2553a.getSheetBehavior();
            n.d(sheetBehavior);
            return sheetBehavior.o0();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
            n.g(view, "bottomSheet");
            float f11 = this.f2556d;
            if (f11 >= f10 || f10 >= this.f2557e) {
                return;
            }
            this.f2559g.setCurrentFraction((f10 - f11) / this.f2558f);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            n.g(view, "bottomSheet");
            if (i10 == 1 || i10 == 2) {
                this.f2556d = f(this.f2553a.getSheetLargestUndimmedDetentIndex());
                float f10 = f(p111hb.g.m(this.f2553a.getSheetLargestUndimmedDetentIndex() + 1, 0, this.f2553a.getSheetDetents().size() - 1));
                this.f2557e = f10;
                this.f2558f = f10 - this.f2556d;
            }
        }
    }

    public e(C2113m0 c2113m0, C2321s c2321s) {
        n.g(c2113m0, "reactContext");
        n.g(c2321s, "screen");
        this.f2549a = c2113m0;
        this.f2550b = b(c2321s);
        this.f2551c = 0.3f;
    }

    private final b b(final C2321s c2321s) {
        b bVar = new b(this.f2549a, this.f2551c);
        bVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bVar.setOnClickListener(new View.OnClickListener() { // from class: C8.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.c(c2321s, view);
            }
        });
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C2321s c2321s, View view) {
        if (c2321s.getSheetClosesOnTouchOutside()) {
            androidx.fragment.app.i fragment = c2321s.getFragment();
            n.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
            ((T) fragment).v2();
        }
    }

    private final BottomSheetBehavior.f i(C2321s c2321s, boolean z10) {
        if (this.f2552d == null || z10) {
            this.f2552d = new a(c2321s, this.f2550b, this.f2551c);
        }
        BottomSheetBehavior.f fVar = this.f2552d;
        n.d(fVar);
        return fVar;
    }

    public final b d() {
        return this.f2550b;
    }

    public final float e() {
        return this.f2551c;
    }

    public final void f(BottomSheetBehavior bottomSheetBehavior) {
        BottomSheetBehavior.f fVar = this.f2552d;
        if (fVar == null || bottomSheetBehavior == null) {
            return;
        }
        bottomSheetBehavior.A0(fVar);
    }

    public final void g(C2321s c2321s, BottomSheetBehavior bottomSheetBehavior) {
        n.g(c2321s, "screen");
        n.g(bottomSheetBehavior, "behavior");
        bottomSheetBehavior.Y(i(c2321s, true));
    }

    public final void h(C2321s c2321s, ViewGroup viewGroup) {
        n.g(c2321s, "screen");
        n.g(viewGroup, "root");
        viewGroup.addView(this.f2550b, 0);
        if (j(c2321s, c2321s.getSheetInitialDetentIndex())) {
            this.f2550b.setAlpha(this.f2551c);
        } else {
            this.f2550b.setAlpha(0.0f);
        }
    }

    public final boolean j(C2321s c2321s, int i10) {
        n.g(c2321s, "screen");
        return i10 > c2321s.getSheetLargestUndimmedDetentIndex();
    }
}
