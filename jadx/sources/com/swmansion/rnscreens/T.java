package com.swmansion.rnscreens;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1765p0;
import androidx.core.view.D0;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.reanimated.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u0014J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0007J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010+J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0007J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0007J\u000f\u00100\u001a\u00020\bH\u0000¢\u0006\u0004\b0\u0010\u0007J\u0019\u00103\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J+\u00109\u001a\u00020\u00192\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b<\u0010=J)\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ)\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u000eH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\u0007J\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010\u0007J\u0017\u0010I\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bI\u0010\u0018J\u001f\u0010K\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00106\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0012H\u0016¢\u0006\u0004\bM\u0010\u0014J\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0007R\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010X\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010YR$\u0010a\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R0\u0010h\u001a\u0010\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020\b\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0016\u0010k\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR$\u0010t\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010\"\"\u0004\br\u0010sR\u0014\u0010x\u001a\u00020u8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010w¨\u0006y"}, d2 = {"Lcom/swmansion/rnscreens/T;", "Lcom/swmansion/rnscreens/z;", "Lcom/swmansion/rnscreens/U;", "Lcom/swmansion/rnscreens/s;", "screenView", "<init>", "(Lcom/swmansion/rnscreens/s;)V", "()V", "LMa/D;", "A2", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "t2", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "screen", "", "L2", "(Lcom/swmansion/rnscreens/s;)Ljava/lang/Integer;", "r2", "", "Q2", "()Z", "Landroid/view/Menu;", "menu", "R2", "(Landroid/view/Menu;)V", "Landroid/view/View;", "w2", "()Landroid/view/View;", "forceCreation", "LC8/e;", "I2", "(Z)LC8/e;", "LC8/j;", "K2", "()LC8/j;", "a", "H2", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "N2", "(Landroidx/appcompat/widget/Toolbar;)V", "hidden", "O2", "(Z)V", "translucent", "P2", "l", "h2", "v2", "Landroid/os/Bundle;", "savedInstanceState", "E0", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "I0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "d1", "(Landroid/view/View;Landroid/os/Bundle;)V", "transit", "enter", "nextAnim", "Landroid/view/animation/Animation;", "F0", "(IZI)Landroid/view/animation/Animation;", "Landroid/animation/Animator;", "G0", "(IZI)Landroid/animation/Animator;", "b1", "c1", "W0", "Landroid/view/MenuInflater;", "H0", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "s2", "u2", "Lcom/google/android/material/appbar/AppBarLayout;", "B0", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "C0", "Landroidx/appcompat/widget/Toolbar;", "D0", "Z", "isToolbarShadowHidden", "isToolbarTranslucent", "Landroid/view/View;", "lastFocusedChild", "Lcom/swmansion/rnscreens/c;", "Lcom/swmansion/rnscreens/c;", "y2", "()Lcom/swmansion/rnscreens/c;", "setSearchView", "(Lcom/swmansion/rnscreens/c;)V", "searchView", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnSearchViewCreate", "()Lkotlin/jvm/functions/Function1;", "M2", "(Lkotlin/jvm/functions/Function1;)V", "onSearchViewCreate", "LJ8/e;", "LJ8/e;", "coordinatorLayout", "J0", "LC8/e;", "dimmingDelegate", "K0", "LC8/j;", "z2", "setSheetDelegate$react_native_screens_release", "(LC8/j;)V", "sheetDelegate", "Lcom/swmansion/rnscreens/L;", "x2", "()Lcom/swmansion/rnscreens/L;", "screenStack", "react-native-screens_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class T extends C2328z implements U {

    /* JADX INFO: renamed from: B0, reason: collision with root package name and from kotlin metadata */
    private AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: C0, reason: collision with root package name and from kotlin metadata */
    private Toolbar toolbar;

    /* JADX INFO: renamed from: D0, reason: collision with root package name and from kotlin metadata */
    private boolean isToolbarShadowHidden;

    /* JADX INFO: renamed from: E0, reason: collision with root package name and from kotlin metadata */
    private boolean isToolbarTranslucent;

    /* JADX INFO: renamed from: F0, reason: collision with root package name and from kotlin metadata */
    private View lastFocusedChild;

    /* JADX INFO: renamed from: G0, reason: collision with root package name and from kotlin metadata */
    private C2306c searchView;

    /* JADX INFO: renamed from: H0, reason: collision with root package name and from kotlin metadata */
    private Function1 onSearchViewCreate;

    /* JADX INFO: renamed from: I0, reason: collision with root package name and from kotlin metadata */
    private J8.e coordinatorLayout;

    /* JADX INFO: renamed from: J0, reason: collision with root package name and from kotlin metadata */
    private C8.e dimmingDelegate;

    /* JADX INFO: renamed from: K0, reason: collision with root package name and from kotlin metadata */
    private C8.j sheetDelegate;

    public static final class a extends C1765p0.b {
        a() {
            super(0);
        }

        @Override // androidx.core.view.C1765p0.b
        public D0 onProgress(D0 d10, List list) {
            p026bb.n.g(d10, "insets");
            p026bb.n.g(list, "runningAnimations");
            return d10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(C2321s c2321s) {
        super(c2321s);
        p026bb.n.g(c2321s, "screenView");
    }

    private final void A2() {
        View viewJ0 = j0();
        ViewParent parent = viewJ0 != null ? viewJ0.getParent() : null;
        if (parent instanceof L) {
            ((L) parent).a0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(C8.e eVar, ValueAnimator valueAnimator) {
        p026bb.n.g(valueAnimator, "anim");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            eVar.d().setAlpha(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float C2(T t10, Number number) {
        return t10.f().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float D2(Number number) {
        return Float.valueOf(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2(T t10, ValueAnimator valueAnimator) {
        p026bb.n.g(valueAnimator, "anim");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            t10.f().setTranslationY(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(C8.e eVar, ValueAnimator valueAnimator) {
        p026bb.n.g(valueAnimator, "anim");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            eVar.d().setAlpha(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(T t10, ValueAnimator valueAnimator) {
        p026bb.n.g(valueAnimator, "anim");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            t10.f().setTranslationY(f10.floatValue());
        }
    }

    private final C8.e I2(boolean forceCreation) {
        C8.e eVar = this.dimmingDelegate;
        if (eVar == null || forceCreation) {
            if (eVar != null) {
                eVar.f(f().getSheetBehavior());
            }
            this.dimmingDelegate = new C8.e(f().getReactContext(), f());
        }
        C8.e eVar2 = this.dimmingDelegate;
        p026bb.n.d(eVar2);
        return eVar2;
    }

    static /* synthetic */ C8.e J2(T t10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return t10.I2(z10);
    }

    private final C8.j K2() {
        if (this.sheetDelegate == null) {
            this.sheetDelegate = new C8.j(f());
        }
        C8.j jVar = this.sheetDelegate;
        p026bb.n.d(jVar);
        return jVar;
    }

    private final Integer L2(C2321s screen) {
        Integer numValueOf;
        ColorStateList colorStateListD;
        Drawable background = screen.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            numValueOf = Integer.valueOf(colorDrawable.getColor());
        } else {
            Drawable background2 = screen.getBackground();
            T7.g gVar = background2 instanceof T7.g ? (T7.g) background2 : null;
            numValueOf = (gVar == null || (colorStateListD = gVar.D()) == null) ? null : Integer.valueOf(colorStateListD.getDefaultColor());
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        C2324v contentWrapper = screen.getContentWrapper();
        if (contentWrapper == null) {
            return null;
        }
        return L8.i.a(contentWrapper);
    }

    private final boolean Q2() {
        W headerConfig = f().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig != null && configSubviewsCount > 0) {
            for (int i10 = 0; i10 < configSubviewsCount; i10++) {
                if (headerConfig.g(i10).getType() == Y.a.SEARCH_BAR) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void R2(Menu menu) {
        menu.clear();
        if (Q2()) {
            Context contextH = H();
            if (this.searchView == null && contextH != null) {
                C2306c c2306c = new C2306c(contextH, this);
                this.searchView = c2306c;
                Function1 function1 = this.onSearchViewCreate;
                if (function1 != null) {
                    function1.c(c2306c);
                }
            }
            MenuItem menuItemAdd = menu.add("");
            menuItemAdd.setShowAsAction(2);
            menuItemAdd.setActionView(this.searchView);
        }
    }

    private final void r2(C2321s screen) {
        float fI = com.facebook.react.uimanager.J.i(screen.getSheetCornerRadius());
        T7.k.b bVar = new T7.k.b();
        bVar.y(0, fI);
        bVar.D(0, fI);
        T7.k kVarM = bVar.m();
        p026bb.n.f(kVarM, "build(...)");
        T7.g gVar = new T7.g(kVarM);
        Integer numL2 = L2(screen);
        gVar.setTint(numL2 != null ? numL2.intValue() : 0);
        screen.setBackground(gVar);
    }

    private final BottomSheetBehavior t2() {
        return new BottomSheetBehavior();
    }

    private final View w2() {
        View viewF = f();
        while (viewF != null) {
            if (viewF.isFocused()) {
                return viewF;
            }
            viewF = viewF instanceof ViewGroup ? ((ViewGroup) viewF).getFocusedChild() : null;
        }
        return null;
    }

    private final L x2() {
        C2323u container = f().getContainer();
        if (container instanceof L) {
            return (L) container;
        }
        throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
    }

    @Override // androidx.fragment.app.i
    public void E0(Bundle savedInstanceState) {
        super.E0(savedInstanceState);
    }

    @Override // androidx.fragment.app.i
    public Animation F0(int transit, boolean enter, int nextAnim) {
        return null;
    }

    @Override // androidx.fragment.app.i
    public Animator G0(int transit, boolean enter, int nextAnim) {
        J8.e eVar = null;
        if (!C8.l.d(f())) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        final C8.e eVarJ2 = J2(this, false, 1, null);
        if (enter) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, eVarJ2.e());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.M
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    T.B2(eVarJ2, valueAnimator);
                }
            });
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new K8.a(new Function1() { // from class: com.swmansion.rnscreens.N
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return Float.valueOf(T.C2(this.f33451q, (Number) obj));
                }
            }, new Function1() { // from class: com.swmansion.rnscreens.O
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return T.D2((Number) obj);
                }
            }), Float.valueOf(f().getHeight()), Float.valueOf(0.0f));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.P
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    T.E2(this.f33454a, valueAnimator);
                }
            });
            AnimatorSet.Builder builderPlay = eVarJ2.j(f(), f().getSheetInitialDetentIndex()) ? animatorSet.play(valueAnimatorOfObject) : null;
            if (builderPlay != null) {
                builderPlay.with(valueAnimatorOfFloat);
            }
        } else {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(eVarJ2.d().getAlpha(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.Q
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    T.F2(eVarJ2, valueAnimator);
                }
            });
            J8.e eVar2 = this.coordinatorLayout;
            if (eVar2 == null) {
                p026bb.n.t("coordinatorLayout");
            } else {
                eVar = eVar2;
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, eVar.getBottom() - f().getTop());
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.S
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    T.G2(this.f33456a, valueAnimator);
                }
            });
            animatorSet.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3);
        }
        animatorSet.addListener(new D8.e(this, new D8.i(f()), enter ? D8.e.a.ENTER : D8.e.a.EXIT));
        return animatorSet;
    }

    @Override // androidx.fragment.app.i
    public void H0(Menu menu, MenuInflater inflater) {
        p026bb.n.g(menu, "menu");
        p026bb.n.g(inflater, "inflater");
        R2(menu);
        super.H0(menu, inflater);
    }

    public void H2() {
        Toolbar toolbar;
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null && (toolbar = this.toolbar) != null && toolbar.getParent() == appBarLayout) {
            appBarLayout.removeView(toolbar);
        }
        this.toolbar = null;
    }

    @Override // com.swmansion.rnscreens.C2328z, androidx.fragment.app.i
    public View I0(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        CoordinatorLayout.c scrollingViewBehavior;
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        AppBarLayout appBarLayout3;
        p026bb.n.g(inflater, "inflater");
        Context contextH1 = H1();
        p026bb.n.f(contextH1, "requireContext(...)");
        this.coordinatorLayout = new J8.e(contextH1, this);
        C2321s c2321sF = f();
        CoordinatorLayout.f fVar = new CoordinatorLayout.f(-1, -1);
        if (C8.l.d(f())) {
            scrollingViewBehavior = t2();
        } else {
            scrollingViewBehavior = this.isToolbarTranslucent ? null : new AppBarLayout.ScrollingViewBehavior();
        }
        fVar.n(scrollingViewBehavior);
        c2321sF.setLayoutParams(fVar);
        J8.e eVar = this.coordinatorLayout;
        if (eVar == null) {
            p026bb.n.t("coordinatorLayout");
            eVar = null;
        }
        eVar.addView(E8.c.b(f()));
        if (C8.l.d(f())) {
            f().setClipToOutline(true);
            r2(f());
            f().setElevation(f().getSheetElevation());
            C8.j jVarK2 = K2();
            BottomSheetBehavior<C2321s> sheetBehavior = f().getSheetBehavior();
            p026bb.n.d(sheetBehavior);
            C8.j.d(jVarK2, sheetBehavior, null, 0, 6, null);
            C8.e eVarI2 = I2(true);
            C2321s c2321sF2 = f();
            J8.e eVar2 = this.coordinatorLayout;
            if (eVar2 == null) {
                p026bb.n.t("coordinatorLayout");
                eVar2 = null;
            }
            eVarI2.h(c2321sF2, eVar2);
            C2321s c2321sF3 = f();
            BottomSheetBehavior<C2321s> sheetBehavior2 = f().getSheetBehavior();
            p026bb.n.d(sheetBehavior2);
            eVarI2.g(c2321sF3, sheetBehavior2);
            C2323u container2 = f().getContainer();
            p026bb.n.d(container2);
            J8.e eVar3 = this.coordinatorLayout;
            if (eVar3 == null) {
                p026bb.n.t("coordinatorLayout");
                eVar3 = null;
            }
            eVar3.measure(View.MeasureSpec.makeMeasureSpec(container2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(container2.getHeight(), 1073741824));
            J8.e eVar4 = this.coordinatorLayout;
            if (eVar4 == null) {
                p026bb.n.t("coordinatorLayout");
                eVar4 = null;
            }
            eVar4.layout(0, 0, container2.getWidth(), container2.getHeight());
            AbstractC1735a0.H0(f(), new a());
        } else {
            Context contextH = H();
            if (contextH != null) {
                appBarLayout = new AppBarLayout(contextH);
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setLayoutParams(new AppBarLayout.d(-1, -2));
            } else {
                appBarLayout = null;
            }
            this.appBarLayout = appBarLayout;
            J8.e eVar5 = this.coordinatorLayout;
            if (eVar5 == null) {
                p026bb.n.t("coordinatorLayout");
                eVar5 = null;
            }
            eVar5.addView(this.appBarLayout);
            if (this.isToolbarShadowHidden && (appBarLayout3 = this.appBarLayout) != null) {
                appBarLayout3.setTargetElevation(0.0f);
            }
            Toolbar toolbar = this.toolbar;
            if (toolbar != null && (appBarLayout2 = this.appBarLayout) != null) {
                appBarLayout2.addView(E8.c.b(toolbar));
            }
            P1(true);
        }
        J8.e eVar6 = this.coordinatorLayout;
        if (eVar6 != null) {
            return eVar6;
        }
        p026bb.n.t("coordinatorLayout");
        return null;
    }

    public final void M2(Function1 function1) {
        this.onSearchViewCreate = function1;
    }

    public void N2(Toolbar toolbar) {
        p026bb.n.g(toolbar, "toolbar");
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addView(toolbar);
        }
        AppBarLayout.d dVar = new AppBarLayout.d(-1, -2);
        dVar.g(0);
        toolbar.setLayoutParams(dVar);
        this.toolbar = toolbar;
    }

    public void O2(boolean hidden) {
        if (this.isToolbarShadowHidden != hidden) {
            AppBarLayout appBarLayout = this.appBarLayout;
            if (appBarLayout != null) {
                appBarLayout.setElevation(hidden ? 0.0f : com.facebook.react.uimanager.J.i(4.0f));
            }
            AppBarLayout appBarLayout2 = this.appBarLayout;
            if (appBarLayout2 != null) {
                appBarLayout2.setStateListAnimator(null);
            }
            this.isToolbarShadowHidden = hidden;
        }
    }

    public void P2(boolean translucent) {
        if (this.isToolbarTranslucent != translucent) {
            ViewGroup.LayoutParams layoutParams = f().getLayoutParams();
            p026bb.n.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((CoordinatorLayout.f) layoutParams).n(translucent ? null : new AppBarLayout.ScrollingViewBehavior());
            this.isToolbarTranslucent = translucent;
        }
    }

    @Override // androidx.fragment.app.i
    public void W0(Menu menu) {
        W headerConfig;
        p026bb.n.g(menu, "menu");
        if (!f().q() || ((headerConfig = f().getHeaderConfig()) != null && !headerConfig.h())) {
            R2(menu);
        }
        super.W0(menu);
    }

    @Override // com.swmansion.rnscreens.C2328z, com.swmansion.rnscreens.A
    public boolean a() {
        return f().q();
    }

    @Override // androidx.fragment.app.i
    public void b1() {
        View view = this.lastFocusedChild;
        if (view != null) {
            view.requestFocus();
        }
        super.b1();
    }

    @Override // androidx.fragment.app.i
    public void c1() {
        if (L8.a.f8585a.a(H())) {
            this.lastFocusedChild = w2();
        }
        super.c1();
    }

    @Override // androidx.fragment.app.i
    public void d1(View view, Bundle savedInstanceState) {
        p026bb.n.g(view, "view");
        super.d1(view, savedInstanceState);
    }

    @Override // com.swmansion.rnscreens.C2328z
    public void h2() {
        super.h2();
        A2();
        f().g();
    }

    @Override // com.swmansion.rnscreens.C2328z, com.swmansion.rnscreens.A
    public void l() {
        super.l();
        W headerConfig = f().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.l();
        }
    }

    public boolean s2() {
        C2323u container = f().getContainer();
        if (!(container instanceof L)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
        }
        if (!p026bb.n.c(((L) container).getRootScreen(), f())) {
            return true;
        }
        androidx.fragment.app.i iVarU = U();
        if (iVarU instanceof T) {
            return ((T) iVarU).s2();
        }
        return false;
    }

    public void u2() {
        x2().M(this);
    }

    public final void v2() {
        if (u0() && p0()) {
            return;
        }
        C2113m0 reactContext = f().getReactContext();
        int iE = C2121q0.e(reactContext);
        EventDispatcher eventDispatcherC = C2121q0.c(reactContext, f().getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new D8.h(iE, f().getId()));
        }
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final C2306c getSearchView() {
        return this.searchView;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public final C8.j getSheetDelegate() {
        return this.sheetDelegate;
    }

    public T() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }
}
