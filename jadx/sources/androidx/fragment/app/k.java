package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.K;

/* JADX INFO: loaded from: classes.dex */
abstract class k {
    private static int a(i iVar, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? iVar.X() : iVar.Y();
        }
        return z10 ? iVar.I() : iVar.L();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    static a b(Context context, i iVar, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int iT = iVar.T();
        int iA = a(iVar, z10, z11);
        iVar.M1(0, 0, 0, 0);
        ViewGroup viewGroup = iVar.f23937X;
        if (viewGroup != null && viewGroup.getTag(p269t1.b.f43186c) != null) {
            iVar.f23937X.setTag(p269t1.b.f43186c, null);
        }
        ViewGroup viewGroup2 = iVar.f23937X;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationF0 = iVar.F0(iT, z10, iA);
        if (animationF0 != null) {
            return new a(animationF0);
        }
        Animator animatorG0 = iVar.G0(iT, z10, iA);
        if (animatorG0 != null) {
            return new a(animatorG0);
        }
        if (iA == 0 && iT != 0) {
            iA = d(context, iT, z10);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? p269t1.a.f43182e : p269t1.a.f43183f;
        }
        if (i10 == 8194) {
            return z10 ? p269t1.a.f43178a : p269t1.a.f43179b;
        }
        if (i10 == 8197) {
            return z10 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? p269t1.a.f43180c : p269t1.a.f43181d;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f24001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f24002b;

        a(Animation animation) {
            this.f24001a = animation;
            this.f24002b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f24001a = null;
            this.f24002b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ViewGroup f24003q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final View f24004r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f24005s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f24006t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f24007u;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f24007u = true;
            this.f24003q = viewGroup;
            this.f24004r = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.f24007u = true;
            if (this.f24005s) {
                return !this.f24006t;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f24005s = true;
                K.a(this.f24003q, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f24005s || !this.f24007u) {
                this.f24003q.endViewTransition(this.f24004r);
                this.f24006t = true;
            } else {
                this.f24007u = false;
                this.f24003q.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f24007u = true;
            if (this.f24005s) {
                return !this.f24006t;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f24005s = true;
                K.a(this.f24003q, this);
            }
            return true;
        }
    }
}
