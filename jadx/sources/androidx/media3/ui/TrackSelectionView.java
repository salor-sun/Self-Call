package androidx.media3.ui;

import D1.C0739v;
import D1.X;
import D1.Y;
import D1.e0;
import G1.AbstractC0879a;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private CheckedTextView[][] f25337A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f25338B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Comparator f25339C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f25340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final LayoutInflater f25341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CheckedTextView f25342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final CheckedTextView f25343t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f25344u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f25345v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Map f25346w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f25347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25348y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private T2.f f25349z;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.c(view);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e0.a f25351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25352b;

        public c(e0.a aVar, int i10) {
            this.f25351a = aVar;
            this.f25352b = i10;
        }

        public C0739v a() {
            return this.f25351a.d(this.f25352b);
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static Map b(Map map, List list, boolean z10) {
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Y y10 = (Y) map.get(((e0.a) list.get(i10)).c());
            if (y10 != null && (z10 || map2.isEmpty())) {
                map2.put(y10.f3044a, y10);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(View view) {
        if (view == this.f25342s) {
            e();
        } else if (view == this.f25343t) {
            d();
        } else {
            f(view);
        }
        i();
    }

    private void d() {
        this.f25338B = false;
        this.f25346w.clear();
    }

    private void e() {
        this.f25338B = true;
        this.f25346w.clear();
    }

    private void f(View view) {
        this.f25338B = false;
        c cVar = (c) AbstractC0879a.e(view.getTag());
        X xC = cVar.f25351a.c();
        int i10 = cVar.f25352b;
        Y y10 = (Y) this.f25346w.get(xC);
        if (y10 == null) {
            if (!this.f25348y && !this.f25346w.isEmpty()) {
                this.f25346w.clear();
            }
            this.f25346w.put(xC, new Y(xC, AbstractC1937u.G(Integer.valueOf(i10))));
            return;
        }
        ArrayList arrayList = new ArrayList(y10.f3045b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zG = g(cVar.f25351a);
        boolean z10 = zG || h();
        if (zIsChecked && z10) {
            arrayList.remove(Integer.valueOf(i10));
            if (arrayList.isEmpty()) {
                this.f25346w.remove(xC);
                return;
            } else {
                this.f25346w.put(xC, new Y(xC, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zG) {
            this.f25346w.put(xC, new Y(xC, AbstractC1937u.G(Integer.valueOf(i10))));
        } else {
            arrayList.add(Integer.valueOf(i10));
            this.f25346w.put(xC, new Y(xC, arrayList));
        }
    }

    private boolean g(e0.a aVar) {
        return this.f25347x && aVar.f();
    }

    private boolean h() {
        return this.f25348y && this.f25345v.size() > 1;
    }

    private void i() {
        this.f25342s.setChecked(this.f25338B);
        this.f25343t.setChecked(!this.f25338B && this.f25346w.isEmpty());
        for (int i10 = 0; i10 < this.f25337A.length; i10++) {
            Y y10 = (Y) this.f25346w.get(((e0.a) this.f25345v.get(i10)).c());
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f25337A[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (y10 != null) {
                        this.f25337A[i10][i11].setChecked(y10.f3045b.contains(Integer.valueOf(((c) AbstractC0879a.e(checkedTextViewArr[i11].getTag())).f25352b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    private void j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f25345v.isEmpty()) {
            this.f25342s.setEnabled(false);
            this.f25343t.setEnabled(false);
            return;
        }
        this.f25342s.setEnabled(true);
        this.f25343t.setEnabled(true);
        this.f25337A = new CheckedTextView[this.f25345v.size()][];
        boolean zH = h();
        for (int i10 = 0; i10 < this.f25345v.size(); i10++) {
            e0.a aVar = (e0.a) this.f25345v.get(i10);
            boolean zG = g(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f25337A;
            int i11 = aVar.f3216a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            c[] cVarArr = new c[i11];
            for (int i12 = 0; i12 < aVar.f3216a; i12++) {
                cVarArr[i12] = new c(aVar, i12);
            }
            Comparator comparator = this.f25339C;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f25341r.inflate(T2.c.f16668a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f25341r.inflate((zG || zH) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f25340q);
                checkedTextView.setText(this.f25349z.a(cVarArr[i13].a()));
                checkedTextView.setTag(cVarArr[i13]);
                if (aVar.i(i13)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f25344u);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f25337A[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
        }
        i();
    }

    public boolean getIsDisabled() {
        return this.f25338B;
    }

    public Map<X, Y> getOverrides() {
        return this.f25346w;
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f25347x != z10) {
            this.f25347x = z10;
            j();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f25348y != z10) {
            this.f25348y = z10;
            if (!z10 && this.f25346w.size() > 1) {
                Map mapB = b(this.f25346w, this.f25345v, false);
                this.f25346w.clear();
                this.f25346w.putAll(mapB);
            }
            j();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f25342s.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(T2.f fVar) {
        this.f25349z = (T2.f) AbstractC0879a.e(fVar);
        j();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f25340q = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f25341r = layoutInflaterFrom;
        b bVar = new b();
        this.f25344u = bVar;
        this.f25349z = new T2.b(getResources());
        this.f25345v = new ArrayList();
        this.f25346w = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f25342s = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(T2.d.f16678j);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(T2.c.f16668a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f25343t = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(T2.d.f16677i);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
