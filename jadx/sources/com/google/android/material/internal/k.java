package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.AbstractC1882k;
import androidx.transition.v;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class k extends AbstractC1882k {

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f32604a;

        a(TextView textView) {
            this.f32604a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f32604a.setScaleX(fFloatValue);
            this.f32604a.setScaleY(fFloatValue);
        }
    }

    private void k0(v vVar) {
        View view = vVar.f26215b;
        if (view instanceof TextView) {
            vVar.f26214a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.AbstractC1882k
    public void h(v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1882k
    public void k(v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1882k
    public Animator o(ViewGroup viewGroup, v vVar, v vVar2) {
        if (vVar == null || vVar2 == null || !(vVar.f26215b instanceof TextView)) {
            return null;
        }
        View view = vVar2.f26215b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map map = vVar.f26214a;
        Map map2 = vVar2.f26214a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
