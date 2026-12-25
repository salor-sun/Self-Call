package com.google.android.material.button;

import B7.j;
import T7.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1775v;
import androidx.core.view.C1734a;
import com.google.android.material.internal.m;
import com.google.android.material.internal.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f32079A = j.f1589u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f32080q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e f32081r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final LinkedHashSet f32082s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Comparator f32083t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Integer[] f32084u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f32085v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f32086w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f32087x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f32088y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Set f32089z;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    class b extends C1734a {
        b() {
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            b10.x0(B.f.b(0, 1, MaterialButtonToggleGroup.this.j(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    private static class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T7.c f32092e = new T7.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        T7.c f32093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        T7.c f32094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T7.c f32095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T7.c f32096d;

        c(T7.c cVar, T7.c cVar2, T7.c cVar3, T7.c cVar4) {
            this.f32093a = cVar;
            this.f32094b = cVar3;
            this.f32095c = cVar4;
            this.f32096d = cVar2;
        }

        public static c a(c cVar) {
            T7.c cVar2 = f32092e;
            return new c(cVar2, cVar.f32096d, cVar2, cVar.f32095c);
        }

        public static c b(c cVar, View view) {
            return p.h(view) ? c(cVar) : d(cVar);
        }

        public static c c(c cVar) {
            T7.c cVar2 = cVar.f32093a;
            T7.c cVar3 = cVar.f32096d;
            T7.c cVar4 = f32092e;
            return new c(cVar2, cVar3, cVar4, cVar4);
        }

        public static c d(c cVar) {
            T7.c cVar2 = f32092e;
            return new c(cVar2, cVar2, cVar.f32094b, cVar.f32095c);
        }

        public static c e(c cVar, View view) {
            return p.h(view) ? d(cVar) : c(cVar);
        }

        public static c f(c cVar) {
            T7.c cVar2 = cVar.f32093a;
            T7.c cVar3 = f32092e;
            return new c(cVar2, cVar3, cVar.f32094b, cVar3);
        }
    }

    public interface d {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10);
    }

    private class e implements MaterialButton.a {
        private e() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z10) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ e(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1290C);
    }

    private void c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonI = i(i10);
            int iMin = Math.min(materialButtonI.getStrokeWidth(), i(i10 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsD = d(materialButtonI);
            if (getOrientation() == 0) {
                AbstractC1775v.c(layoutParamsD, 0);
                AbstractC1775v.d(layoutParamsD, -iMin);
                layoutParamsD.topMargin = 0;
            } else {
                layoutParamsD.bottomMargin = 0;
                layoutParamsD.topMargin = -iMin;
                AbstractC1775v.d(layoutParamsD, 0);
            }
            materialButtonI.setLayoutParams(layoutParamsD);
        }
        o(firstVisibleChildIndex);
    }

    private LinearLayout.LayoutParams d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void f(int i10, boolean z10) {
        if (i10 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i10);
            return;
        }
        HashSet hashSet = new HashSet(this.f32089z);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f32086w && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.f32087x || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        r(hashSet);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (l(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (l(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && l(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private void h(int i10, boolean z10) {
        Iterator it = this.f32082s.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a(this, i10, z10);
        }
    }

    private MaterialButton i(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && l(i11)) {
                i10++;
            }
        }
        return -1;
    }

    private c k(int i10, int i11, int i12) {
        c cVar = (c) this.f32080q.get(i10);
        if (i11 == i12) {
            return cVar;
        }
        boolean z10 = getOrientation() == 0;
        if (i10 == i11) {
            return z10 ? c.e(cVar, this) : c.f(cVar);
        }
        if (i10 == i12) {
            return z10 ? c.b(cVar, this) : c.a(cVar);
        }
        return null;
    }

    private boolean l(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    private void o(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) i(i10).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            AbstractC1775v.c(layoutParams, 0);
            AbstractC1775v.d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void p(int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.f32085v = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.f32085v = false;
        }
    }

    private static void q(k.b bVar, c cVar) {
        if (cVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.C(cVar.f32093a).t(cVar.f32096d).H(cVar.f32094b).x(cVar.f32095c);
        }
    }

    private void r(Set set) {
        Set set2 = this.f32089z;
        this.f32089z = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = i(i10).getId();
            p(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                h(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    private void s() {
        TreeMap treeMap = new TreeMap(this.f32083t);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(i(i10), Integer.valueOf(i10));
        }
        this.f32084u = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(AbstractC1735a0.k());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f32081r);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private void u() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            i(i10).setA11yClassName((this.f32086w ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        f(materialButton.getId(), materialButton.isChecked());
        k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f32080q.add(new c(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        materialButton.setEnabled(isEnabled());
        AbstractC1735a0.m0(materialButton, new b());
    }

    public void b(d dVar) {
        this.f32082s.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        s();
        super.dispatchDraw(canvas);
    }

    public void e(int i10) {
        f(i10, true);
    }

    public void g() {
        r(new HashSet());
    }

    public int getCheckedButtonId() {
        if (!this.f32086w || this.f32089z.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f32089z.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = i(i10).getId();
            if (this.f32089z.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f32084u;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i11;
    }

    public boolean m() {
        return this.f32086w;
    }

    void n(MaterialButton materialButton, boolean z10) {
        if (this.f32085v) {
            return;
        }
        f(materialButton.getId(), z10);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f32088y;
        if (i10 != -1) {
            r(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        B.m1(accessibilityNodeInfo).w0(B.e.b(1, getVisibleButtonCount(), false, m() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        t();
        c();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f32080q.remove(iIndexOfChild);
        }
        t();
        c();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            i(i10).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f32087x = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f32086w != z10) {
            this.f32086w = z10;
            g();
        }
        u();
    }

    void t() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButtonI = i(i10);
            if (materialButtonI.getVisibility() != 8) {
                k.b bVarV = materialButtonI.getShapeAppearanceModel().v();
                q(bVarV, k(i10, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonI.setShapeAppearanceModel(bVarV.m());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f32079A;
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f32080q = new ArrayList();
        this.f32081r = new e(this, null);
        this.f32082s = new LinkedHashSet();
        this.f32083t = new a();
        this.f32085v = false;
        this.f32089z = new HashSet();
        TypedArray typedArrayI = m.i(getContext(), attributeSet, B7.k.f1939l3, i10, i11, new int[0]);
        setSingleSelection(typedArrayI.getBoolean(B7.k.f1975p3, false));
        this.f32088y = typedArrayI.getResourceId(B7.k.f1957n3, -1);
        this.f32087x = typedArrayI.getBoolean(B7.k.f1966o3, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayI.getBoolean(B7.k.f1948m3, true));
        typedArrayI.recycle();
        AbstractC1735a0.v0(this, 1);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
