package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.core.view.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1734a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f23407c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f23408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f23409b;

    /* JADX INFO: renamed from: androidx.core.view.a$a, reason: collision with other inner class name */
    static final class C0318a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C1734a f23410a;

        C0318a(C1734a c1734a) {
            this.f23410a = c1734a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f23410a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            p087g1.C cB = this.f23410a.b(view);
            if (cB != null) {
                return (AccessibilityNodeProvider) cB.e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f23410a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            p087g1.B bM1 = p087g1.B.m1(accessibilityNodeInfo);
            bM1.W0(AbstractC1735a0.U(view));
            bM1.G0(AbstractC1735a0.P(view));
            bM1.Q0(AbstractC1735a0.o(view));
            bM1.c1(AbstractC1735a0.H(view));
            this.f23410a.g(view, bM1);
            bM1.f(accessibilityNodeInfo.getText(), view);
            List listC = C1734a.c(view);
            for (int i10 = 0; i10 < listC.size(); i10++) {
                bM1.b((g1.B.a) listC.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f23410a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f23410a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f23410a.j(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i10) {
            this.f23410a.l(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f23410a.m(view, accessibilityEvent);
        }
    }

    public C1734a() {
        this(f23407c);
    }

    static List c(View view) {
        List list = (List) view.getTag(T0.c.f16546H);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrR = p087g1.B.r(view.createAccessibilityNodeInfo().getText());
            for (int i10 = 0; clickableSpanArrR != null && i10 < clickableSpanArrR.length; i10++) {
                if (clickableSpan.equals(clickableSpanArrR[i10])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i10, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(T0.c.f16547I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i10)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f23408a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public p087g1.C b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f23408a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new p087g1.C(accessibilityNodeProvider);
        }
        return null;
    }

    View.AccessibilityDelegate d() {
        return this.f23409b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f23408a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, p087g1.B b10) {
        this.f23408a.onInitializeAccessibilityNodeInfo(view, b10.l1());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f23408a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f23408a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i10, Bundle bundle) {
        List listC = c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i11 = 0; i11 < listC.size(); i11++) {
            g1.B.a aVar = (g1.B.a) listC.get(i11);
            if (aVar.b() == i10) {
                zPerformAccessibilityAction = aVar.d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f23408a.performAccessibilityAction(view, i10, bundle);
        }
        return (zPerformAccessibilityAction || i10 != T0.c.f16559a || bundle == null) ? zPerformAccessibilityAction : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i10) {
        this.f23408a.sendAccessibilityEvent(view, i10);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f23408a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C1734a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f23408a = accessibilityDelegate;
        this.f23409b = new C0318a(this);
    }
}
