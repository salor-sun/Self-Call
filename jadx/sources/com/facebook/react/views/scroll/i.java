package com.facebook.react.views.scroll;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C1734a;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.L;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends C1734a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f30574d;

    public i() {
        String simpleName = i.class.getSimpleName();
        p026bb.n.f(simpleName, "getSimpleName(...)");
        this.f30574d = simpleName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n(View view, AccessibilityEvent accessibilityEvent) {
        Object tag = view.getTag(AbstractC2079l.f29592b);
        Integer numValueOf = null;
        ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
        if (readableMap == null) {
            return;
        }
        accessibilityEvent.setItemCount(readableMap.getInt("itemCount"));
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup2 == null) {
            return;
        }
        int childCount = viewGroup2.getChildCount();
        Integer numValueOf2 = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = viewGroup2.getChildAt(i10);
            if (!(view instanceof e)) {
                return;
            }
            p026bb.n.d(childAt2);
            boolean zD = ((e) view).d(childAt2);
            Object tag2 = childAt2.getTag(AbstractC2079l.f29593c);
            p026bb.n.e(tag2, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
            ReadableMap readableMap2 = (ReadableMap) tag2;
            if (!(childAt2 instanceof ViewGroup)) {
                return;
            }
            ((ViewGroup) childAt2).getChildCount();
            if (zD) {
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(readableMap2.getInt("itemIndex"));
                }
                numValueOf2 = Integer.valueOf(readableMap2.getInt("itemIndex"));
            }
            if (numValueOf != null && numValueOf2 != null) {
                accessibilityEvent.setFromIndex(numValueOf.intValue());
                accessibilityEvent.setToIndex(numValueOf2.intValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o(View view, B b10) {
        L.d dVarH = L.d.h(view);
        if (dVarH != null) {
            L.j0(b10, dVarH, view.getContext());
        }
        Object tag = view.getTag(AbstractC2079l.f29592b);
        ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
        if (readableMap != null) {
            b10.w0(B.e.a(readableMap.getInt("rowCount"), readableMap.getInt("columnCount"), readableMap.getBoolean("hierarchical")));
        }
        if (view instanceof e) {
            b10.X0(((e) view).getScrollEnabled());
        }
    }

    @Override // androidx.core.view.C1734a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        p026bb.n.g(view, "host");
        p026bb.n.g(accessibilityEvent, "event");
        super.f(view, accessibilityEvent);
        if (view instanceof e) {
            n(view, accessibilityEvent);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(this.f30574d, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: " + view.getClass().getSimpleName()));
    }

    @Override // androidx.core.view.C1734a
    public void g(View view, B b10) {
        p026bb.n.g(view, "host");
        p026bb.n.g(b10, "info");
        super.g(view, b10);
        if (view instanceof e) {
            o(view, b10);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(this.f30574d, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: " + view.getClass().getSimpleName()));
    }
}
