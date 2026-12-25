package p087g1;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f35602d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f35603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35604b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35605c = -1;

    public static class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final a f35606A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final a f35607B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final a f35608C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final a f35609D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final a f35610E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final a f35611F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final a f35612G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final a f35613H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final a f35614I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final a f35615J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final a f35616K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final a f35617L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final a f35618M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public static final a f35619N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public static final a f35620O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public static final a f35621P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public static final a f35622Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public static final a f35623R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public static final a f35624S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public static final a f35625T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public static final a f35626U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final a f35627V;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f35628e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f35629f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f35630g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f35631h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f35632i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f35633j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f35634k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f35635l = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f35636m = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, (CharSequence) null, E.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f35637n = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, (CharSequence) null, E.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f35638o = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, (CharSequence) null, E.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f35639p = new a(2048, (CharSequence) null, E.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f35640q = new a(4096, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f35641r = new a(8192, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f35642s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f35643t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f35644u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f35645v = new a(131072, (CharSequence) null, E.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f35646w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f35647x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f35648y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f35649z = new a(2097152, (CharSequence) null, E.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f35650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f35651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class f35652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final E f35653d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            f35606A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f35607B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, E.e.class);
            f35608C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f35609D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f35610E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f35611F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f35612G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f35613H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f35614I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f35615J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f35616K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f35617L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, E.f.class);
            f35618M = new a(i10 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, E.d.class);
            f35619N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f35620O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f35621P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f35622Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f35623R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f35624S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f35625T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f35626U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f35627V = new a(i10 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, E e10) {
            return new a(null, this.f35651b, charSequence, e10, this.f35652c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f35650a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f35650a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f35653d == null) {
                return false;
            }
            Class cls = this.f35652c;
            if (cls != null) {
                try {
                    android.support.v4.media.session.b.a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception e10) {
                    Class cls2 = this.f35652c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e10);
                }
            }
            return this.f35653d.a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f35650a;
            if (obj2 == null) {
                return aVar.f35650a == null;
            }
            return obj2.equals(aVar.f35650a);
        }

        public int hashCode() {
            Object obj = this.f35650a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strJ = B.j(this.f35651b);
            if (strJ.equals("ACTION_UNKNOWN") && c() != null) {
                strJ = c().toString();
            }
            sb2.append(strJ);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, E e10) {
            this(null, i10, charSequence, e10, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, E e10, Class cls) {
            this.f35651b = i10;
            this.f35653d = e10;
            if (obj == null) {
                this.f35650a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f35650a = obj;
            }
            this.f35652c = cls;
        }
    }

    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void e(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z10);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f35654a;

        e(Object obj) {
            this.f35654a = obj;
        }

        public static e a(int i10, int i11, boolean z10) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static e b(int i10, int i11, boolean z10, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f35655a;

        f(Object obj) {
            this.f35655a = obj;
        }

        public static f a(int i10, int i11, int i12, int i13, boolean z10) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10));
        }

        public static f b(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f35656a;

        g(Object obj) {
            this.f35656a = obj;
        }

        public static g d(int i10, float f10, float f11, float f12) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }

        public float a() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f35656a).getCurrent();
        }

        public float b() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f35656a).getMax();
        }

        public float c() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f35656a).getMin();
        }
    }

    private B(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f35603a = accessibilityNodeInfo;
    }

    private SparseArray A(View view) {
        SparseArray sparseArrayD = D(view);
        if (sparseArrayD != null) {
            return sparseArrayD;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(T0.c.f16547I, sparseArray);
        return sparseArray;
    }

    private SparseArray D(View view) {
        return (SparseArray) view.getTag(T0.c.f16547I);
    }

    private boolean J() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int K(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i10)).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f35602d;
        f35602d = i11 + 1;
        return i11;
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    public static B f0() {
        return m1(AccessibilityNodeInfo.obtain());
    }

    private void g() {
        this.f35603a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f35603a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f35603a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f35603a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    public static B g0(View view) {
        return m1(AccessibilityNodeInfo.obtain(view));
    }

    private List h(String str) {
        ArrayList<Integer> integerArrayList = this.f35603a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f35603a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public static B h0(B b10) {
        return m1(AccessibilityNodeInfo.obtain(b10.f35603a));
    }

    static String j(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return "ACTION_CLICK";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                return "ACTION_LONG_CLICK";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER /* 256 */:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean l(int i10) {
        Bundle bundleW = w();
        return bundleW != null && (bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    private void l0(View view) {
        SparseArray sparseArrayD = D(view);
        if (sparseArrayD != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < sparseArrayD.size(); i10++) {
                if (((WeakReference) sparseArrayD.valueAt(i10)).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                sparseArrayD.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    public static B m1(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new B(accessibilityNodeInfo);
    }

    private void p0(int i10, boolean z10) {
        Bundle bundleW = w();
        if (bundleW != null) {
            int i11 = bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleW.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    public static ClickableSpan[] r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public void A0(int i10) {
        this.f35603a.setDrawingOrder(i10);
    }

    public CharSequence B() {
        return this.f35603a.getPackageName();
    }

    public void B0(boolean z10) {
        this.f35603a.setEditable(z10);
    }

    public g C() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.f35603a.getRangeInfo();
        if (rangeInfo != null) {
            return new g(rangeInfo);
        }
        return null;
    }

    public void C0(boolean z10) {
        this.f35603a.setEnabled(z10);
    }

    public void D0(CharSequence charSequence) {
        this.f35603a.setError(charSequence);
    }

    public CharSequence E() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f35603a) : this.f35603a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void E0(boolean z10) {
        this.f35603a.setFocusable(z10);
    }

    public CharSequence F() {
        if (!J()) {
            return this.f35603a.getText();
        }
        List listH = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listH2 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listH3 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listH4 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f35603a.getText(), 0, this.f35603a.getText().length()));
        for (int i10 = 0; i10 < listH.size(); i10++) {
            spannableString.setSpan(new C2412a(((Integer) listH4.get(i10)).intValue(), this, w().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listH.get(i10)).intValue(), ((Integer) listH2.get(i10)).intValue(), ((Integer) listH3.get(i10)).intValue());
        }
        return spannableString;
    }

    public void F0(boolean z10) {
        this.f35603a.setFocused(z10);
    }

    public CharSequence G() {
        return Build.VERSION.SDK_INT >= 28 ? this.f35603a.getTooltipText() : this.f35603a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void G0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f35603a.setHeading(z10);
        } else {
            p0(2, z10);
        }
    }

    public String H() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f35603a) : this.f35603a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void H0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f35603a.setHintText(charSequence);
        } else {
            this.f35603a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public String I() {
        return this.f35603a.getViewIdResourceName();
    }

    public void I0(boolean z10) {
        this.f35603a.setImportantForAccessibility(z10);
    }

    public void J0(View view) {
        this.f35603a.setLabelFor(view);
    }

    public void K0(View view) {
        this.f35603a.setLabeledBy(view);
    }

    public boolean L() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f35603a) : l(64);
    }

    public void L0(int i10) {
        this.f35603a.setLiveRegion(i10);
    }

    public boolean M() {
        return this.f35603a.isAccessibilityFocused();
    }

    public void M0(boolean z10) {
        this.f35603a.setLongClickable(z10);
    }

    public boolean N() {
        return this.f35603a.isCheckable();
    }

    public void N0(int i10) {
        this.f35603a.setMaxTextLength(i10);
    }

    public boolean O() {
        return this.f35603a.isChecked();
    }

    public void O0(int i10) {
        this.f35603a.setMovementGranularities(i10);
    }

    public boolean P() {
        return this.f35603a.isClickable();
    }

    public void P0(CharSequence charSequence) {
        this.f35603a.setPackageName(charSequence);
    }

    public boolean Q() {
        return this.f35603a.isContextClickable();
    }

    public void Q0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f35603a.setPaneTitle(charSequence);
        } else {
            this.f35603a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public boolean R() {
        return this.f35603a.isEnabled();
    }

    public void R0(View view) {
        this.f35604b = -1;
        this.f35603a.setParent(view);
    }

    public boolean S() {
        return this.f35603a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public void S0(View view, int i10) {
        this.f35604b = i10;
        this.f35603a.setParent(view, i10);
    }

    public boolean T() {
        return this.f35603a.isFocusable();
    }

    public void T0(boolean z10) {
        this.f35603a.setPassword(z10);
    }

    public boolean U() {
        return this.f35603a.isFocused();
    }

    public void U0(g gVar) {
        this.f35603a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.f35656a);
    }

    public boolean V() {
        return l(67108864);
    }

    public void V0(CharSequence charSequence) {
        this.f35603a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean W() {
        return this.f35603a.isImportantForAccessibility();
    }

    public void W0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f35603a.setScreenReaderFocusable(z10);
        } else {
            p0(1, z10);
        }
    }

    public boolean X() {
        return this.f35603a.isLongClickable();
    }

    public void X0(boolean z10) {
        this.f35603a.setScrollable(z10);
    }

    public boolean Y() {
        return this.f35603a.isPassword();
    }

    public void Y0(boolean z10) {
        this.f35603a.setSelected(z10);
    }

    public boolean Z() {
        return Build.VERSION.SDK_INT >= 28 ? this.f35603a.isScreenReaderFocusable() : l(1);
    }

    public void Z0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f35603a.setShowingHintText(z10);
        } else {
            p0(4, z10);
        }
    }

    public void a(int i10) {
        this.f35603a.addAction(i10);
    }

    public boolean a0() {
        return this.f35603a.isScrollable();
    }

    public void a1(View view) {
        this.f35605c = -1;
        this.f35603a.setSource(view);
    }

    public void b(a aVar) {
        this.f35603a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f35650a);
    }

    public boolean b0() {
        return this.f35603a.isSelected();
    }

    public void b1(View view, int i10) {
        this.f35605c = i10;
        this.f35603a.setSource(view, i10);
    }

    public void c(View view) {
        this.f35603a.addChild(view);
    }

    public boolean c0() {
        return Build.VERSION.SDK_INT >= 26 ? this.f35603a.isShowingHintText() : l(4);
    }

    public void c1(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f35603a, charSequence);
        } else {
            this.f35603a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void d(View view, int i10) {
        this.f35603a.addChild(view, i10);
    }

    public boolean d0() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f35603a) : l(8388608);
    }

    public void d1(CharSequence charSequence) {
        this.f35603a.setText(charSequence);
    }

    public boolean e0() {
        return this.f35603a.isVisibleToUser();
    }

    public void e1(int i10, int i11) {
        this.f35603a.setTextSelection(i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f35603a;
        if (accessibilityNodeInfo == null) {
            if (b10.f35603a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(b10.f35603a)) {
            return false;
        }
        return this.f35605c == b10.f35605c && this.f35604b == b10.f35604b;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            l0(view);
            ClickableSpan[] clickableSpanArrR = r(charSequence);
            if (clickableSpanArrR == null || clickableSpanArrR.length <= 0) {
                return;
            }
            w().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", T0.c.f16559a);
            SparseArray sparseArrayA = A(view);
            for (int i10 = 0; i10 < clickableSpanArrR.length; i10++) {
                int iK = K(clickableSpanArrR[i10], sparseArrayA);
                sparseArrayA.put(iK, new WeakReference(clickableSpanArrR[i10]));
                e(clickableSpanArrR[i10], (Spanned) charSequence, iK);
            }
        }
    }

    public void f1(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f35603a.setTooltipText(charSequence);
        } else {
            this.f35603a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", charSequence);
        }
    }

    public void g1(View view) {
        this.f35603a.setTraversalAfter(view);
    }

    public void h1(View view) {
        this.f35603a.setTraversalBefore(view);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f35603a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f35603a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public boolean i0(int i10, Bundle bundle) {
        return this.f35603a.performAction(i10, bundle);
    }

    public void i1(View view, int i10) {
        this.f35603a.setTraversalBefore(view, i10);
    }

    public void j1(String str) {
        this.f35603a.setViewIdResourceName(str);
    }

    public int k() {
        return this.f35603a.getActions();
    }

    public boolean k0(a aVar) {
        return this.f35603a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f35650a);
    }

    public void k1(boolean z10) {
        this.f35603a.setVisibleToUser(z10);
    }

    public AccessibilityNodeInfo l1() {
        return this.f35603a;
    }

    public void m(Rect rect) {
        this.f35603a.getBoundsInParent(rect);
    }

    public void m0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.e(this.f35603a, z10);
        } else {
            p0(64, z10);
        }
    }

    public void n(Rect rect) {
        this.f35603a.getBoundsInScreen(rect);
    }

    public void n0(boolean z10) {
        this.f35603a.setAccessibilityFocused(z10);
    }

    public void o(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f35603a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f35603a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void o0(List list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f35603a.setAvailableExtraData(list);
        }
    }

    public int p() {
        return this.f35603a.getChildCount();
    }

    public CharSequence q() {
        return this.f35603a.getClassName();
    }

    public void q0(Rect rect) {
        this.f35603a.setBoundsInParent(rect);
    }

    public void r0(Rect rect) {
        this.f35603a.setBoundsInScreen(rect);
    }

    public e s() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f35603a.getCollectionInfo();
        if (collectionInfo != null) {
            return new e(collectionInfo);
        }
        return null;
    }

    public void s0(boolean z10) {
        this.f35603a.setCheckable(z10);
    }

    public CharSequence t() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f35603a) : this.f35603a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void t0(boolean z10) {
        this.f35603a.setChecked(z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb2.append("; boundsInParent: " + rect);
        n(rect);
        sb2.append("; boundsInScreen: " + rect);
        o(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(B());
        sb2.append("; className: ");
        sb2.append(q());
        sb2.append("; text: ");
        sb2.append(F());
        sb2.append("; error: ");
        sb2.append(v());
        sb2.append("; maxTextLength: ");
        sb2.append(y());
        sb2.append("; stateDescription: ");
        sb2.append(E());
        sb2.append("; contentDescription: ");
        sb2.append(u());
        sb2.append("; tooltipText: ");
        sb2.append(G());
        sb2.append("; viewIdResName: ");
        sb2.append(I());
        sb2.append("; uniqueId: ");
        sb2.append(H());
        sb2.append("; checkable: ");
        sb2.append(N());
        sb2.append("; checked: ");
        sb2.append(O());
        sb2.append("; fieldRequired: ");
        sb2.append(S());
        sb2.append("; focusable: ");
        sb2.append(T());
        sb2.append("; focused: ");
        sb2.append(U());
        sb2.append("; selected: ");
        sb2.append(b0());
        sb2.append("; clickable: ");
        sb2.append(P());
        sb2.append("; longClickable: ");
        sb2.append(X());
        sb2.append("; contextClickable: ");
        sb2.append(Q());
        sb2.append("; enabled: ");
        sb2.append(R());
        sb2.append("; password: ");
        sb2.append(Y());
        sb2.append("; scrollable: " + a0());
        sb2.append("; containerTitle: ");
        sb2.append(t());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(V());
        sb2.append("; importantForAccessibility: ");
        sb2.append(W());
        sb2.append("; visible: ");
        sb2.append(e0());
        sb2.append("; isTextSelectable: ");
        sb2.append(d0());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(L());
        sb2.append("; [");
        List listI = i();
        for (int i10 = 0; i10 < listI.size(); i10++) {
            a aVar = (a) listI.get(i10);
            String strJ = j(aVar.b());
            if (strJ.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strJ = aVar.c().toString();
            }
            sb2.append(strJ);
            if (i10 != listI.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public CharSequence u() {
        return this.f35603a.getContentDescription();
    }

    public void u0(CharSequence charSequence) {
        this.f35603a.setClassName(charSequence);
    }

    public CharSequence v() {
        return this.f35603a.getError();
    }

    public void v0(boolean z10) {
        this.f35603a.setClickable(z10);
    }

    public Bundle w() {
        return this.f35603a.getExtras();
    }

    public void w0(Object obj) {
        this.f35603a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f35654a);
    }

    public CharSequence x() {
        return Build.VERSION.SDK_INT >= 26 ? this.f35603a.getHintText() : this.f35603a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY");
    }

    public void x0(Object obj) {
        this.f35603a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f35655a);
    }

    public int y() {
        return this.f35603a.getMaxTextLength();
    }

    public void y0(CharSequence charSequence) {
        this.f35603a.setContentDescription(charSequence);
    }

    public int z() {
        return this.f35603a.getMovementGranularities();
    }

    public void z0(boolean z10) {
        this.f35603a.setContentInvalid(z10);
    }

    public void j0() {
    }
}
