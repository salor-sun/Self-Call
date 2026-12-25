package p087g1;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35657a;

    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C f35658a;

        a(C c10) {
            this.f35658a = c10;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            B b10 = this.f35658a.b(i10);
            if (b10 == null) {
                return null;
            }
            return b10.l1();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i10) {
            List listC = this.f35658a.c(str, i10);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(((B) listC.get(i11)).l1());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            B bD = this.f35658a.d(i10);
            if (bD == null) {
                return null;
            }
            return bD.l1();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f35658a.f(i10, i11, bundle);
        }
    }

    static class b extends a {
        b(C c10) {
            super(c10);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f35658a.a(i10, B.m1(accessibilityNodeInfo), str, bundle);
        }
    }

    public C() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f35657a = new b(this);
        } else {
            this.f35657a = new a(this);
        }
    }

    public B b(int i10) {
        return null;
    }

    public List c(String str, int i10) {
        return null;
    }

    public B d(int i10) {
        return null;
    }

    public Object e() {
        return this.f35657a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public C(Object obj) {
        this.f35657a = obj;
    }

    public void a(int i10, B b10, String str, Bundle bundle) {
    }
}
