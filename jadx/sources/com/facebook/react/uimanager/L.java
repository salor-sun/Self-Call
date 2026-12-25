package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2082o;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class L extends p185n1.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final HashMap f29987u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f29988v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f29989w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f29990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Handler f29991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final HashMap f29992s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    View f29993t;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ((View) message.obj).sendAccessibilityEvent(4);
        }
    }

    class b extends p218p6.d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ WritableMap f29995i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, int i11, WritableMap writableMap) {
            super(i10, i11);
            this.f29995i = writableMap;
        }

        @Override // p218p6.d
        public String b() {
            return "topAccessibilityAction";
        }

        @Override // p218p6.d
        public WritableMap l() {
            return this.f29995i;
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f29997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f29998b;

        static {
            int[] iArr = new int[e.values().length];
            f29998b = iArr;
            try {
                iArr[e.ALERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29998b[e.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29998b[e.CHECKBOX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29998b[e.COMBOBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29998b[e.GRID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29998b[e.HEADING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29998b[e.IMG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29998b[e.LINK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f29998b[e.LIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f29998b[e.MENU.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f29998b[e.MENUBAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f29998b[e.MENUITEM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f29998b[e.NONE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f29998b[e.PROGRESSBAR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f29998b[e.RADIO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f29998b[e.RADIOGROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f29998b[e.SCROLLBAR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f29998b[e.SEARCHBOX.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f29998b[e.SLIDER.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f29998b[e.SPINBUTTON.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f29998b[e.SUMMARY.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f29998b[e.SWITCH.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f29998b[e.TAB.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f29998b[e.TABLIST.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f29998b[e.TIMER.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f29998b[e.TOOLBAR.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            int[] iArr2 = new int[d.values().length];
            f29997a = iArr2;
            try {
                iArr2[d.BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f29997a[d.DROPDOWNLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f29997a[d.TOGGLEBUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f29997a[d.SEARCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f29997a[d.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f29997a[d.IMAGEBUTTON.ordinal()] = 6;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f29997a[d.KEYBOARDKEY.ordinal()] = 7;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f29997a[d.TEXT.ordinal()] = 8;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f29997a[d.ADJUSTABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f29997a[d.CHECKBOX.ordinal()] = 10;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f29997a[d.RADIO.ordinal()] = 11;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f29997a[d.SPINBUTTON.ordinal()] = 12;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f29997a[d.SWITCH.ordinal()] = 13;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f29997a[d.LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f29997a[d.GRID.ordinal()] = 15;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f29997a[d.SCROLLVIEW.ordinal()] = 16;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f29997a[d.HORIZONTALSCROLLVIEW.ordinal()] = 17;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f29997a[d.PAGER.ordinal()] = 18;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f29997a[d.DRAWERLAYOUT.ordinal()] = 19;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f29997a[d.SLIDINGDRAWER.ordinal()] = 20;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f29997a[d.ICONMENU.ordinal()] = 21;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f29997a[d.VIEWGROUP.ordinal()] = 22;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f29997a[d.WEBVIEW.ordinal()] = 23;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f29997a[d.NONE.ordinal()] = 24;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f29997a[d.LINK.ordinal()] = 25;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f29997a[d.SUMMARY.ordinal()] = 26;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f29997a[d.HEADER.ordinal()] = 27;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f29997a[d.ALERT.ordinal()] = 28;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f29997a[d.COMBOBOX.ordinal()] = 29;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f29997a[d.MENU.ordinal()] = 30;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f29997a[d.MENUBAR.ordinal()] = 31;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f29997a[d.MENUITEM.ordinal()] = 32;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f29997a[d.PROGRESSBAR.ordinal()] = 33;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f29997a[d.RADIOGROUP.ordinal()] = 34;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f29997a[d.SCROLLBAR.ordinal()] = 35;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f29997a[d.TAB.ordinal()] = 36;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f29997a[d.TABLIST.ordinal()] = 37;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f29997a[d.TIMER.ordinal()] = 38;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f29997a[d.TOOLBAR.ordinal()] = 39;
            } catch (NoSuchFieldError unused65) {
            }
        }
    }

    public enum d {
        NONE,
        BUTTON,
        DROPDOWNLIST,
        TOGGLEBUTTON,
        LINK,
        SEARCH,
        IMAGE,
        IMAGEBUTTON,
        KEYBOARDKEY,
        TEXT,
        ADJUSTABLE,
        SUMMARY,
        HEADER,
        ALERT,
        CHECKBOX,
        COMBOBOX,
        MENU,
        MENUBAR,
        MENUITEM,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        SCROLLBAR,
        SPINBUTTON,
        SWITCH,
        TAB,
        TABLIST,
        TIMER,
        LIST,
        GRID,
        PAGER,
        SCROLLVIEW,
        HORIZONTALSCROLLVIEW,
        VIEWGROUP,
        WEBVIEW,
        DRAWERLAYOUT,
        SLIDINGDRAWER,
        ICONMENU,
        TOOLBAR;

        public static d f(e eVar) {
            switch (c.f29998b[eVar.ordinal()]) {
                case 1:
                    return ALERT;
                case 2:
                    return BUTTON;
                case 3:
                    return CHECKBOX;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return COMBOBOX;
                case 5:
                    return GRID;
                case 6:
                    return HEADER;
                case 7:
                    return IMAGE;
                case 8:
                    return LINK;
                case 9:
                    return LIST;
                case 10:
                    return MENU;
                case 11:
                    return MENUBAR;
                case 12:
                    return MENUITEM;
                case 13:
                    return NONE;
                case 14:
                    return PROGRESSBAR;
                case 15:
                    return RADIO;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    return RADIOGROUP;
                case 17:
                    return SCROLLBAR;
                case 18:
                    return SEARCH;
                case 19:
                    return ADJUSTABLE;
                case 20:
                    return SPINBUTTON;
                case 21:
                    return SUMMARY;
                case 22:
                    return SWITCH;
                case 23:
                    return TAB;
                case 24:
                    return TABLIST;
                case 25:
                    return TIMER;
                case 26:
                    return TOOLBAR;
                default:
                    return null;
            }
        }

        public static d g(String str) {
            if (str == null) {
                return NONE;
            }
            for (d dVar : values()) {
                if (dVar.name().equalsIgnoreCase(str)) {
                    return dVar;
                }
            }
            throw new IllegalArgumentException("Invalid accessibility role value: " + str);
        }

        public static d h(View view) {
            e eVar = (e) view.getTag(AbstractC2079l.f29584B);
            return eVar != null ? f(eVar) : (d) view.getTag(AbstractC2079l.f29598h);
        }

        public static String j(d dVar) {
            switch (c.f29997a[dVar.ordinal()]) {
                case 1:
                    return "android.widget.Button";
                case 2:
                    return "android.widget.Spinner";
                case 3:
                    return "android.widget.ToggleButton";
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return "android.widget.EditText";
                case 5:
                    return "android.widget.ImageView";
                case 6:
                    return "android.widget.ImageButton";
                case 7:
                    return "android.inputmethodservice.Keyboard$Key";
                case 8:
                    return "android.widget.TextView";
                case 9:
                    return "android.widget.SeekBar";
                case 10:
                    return "android.widget.CheckBox";
                case 11:
                    return "android.widget.RadioButton";
                case 12:
                    return "android.widget.SpinButton";
                case 13:
                    return "android.widget.Switch";
                case 14:
                    return "android.widget.AbsListView";
                case 15:
                    return "android.widget.GridView";
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    return "android.widget.ScrollView";
                case 17:
                    return "android.widget.HorizontalScrollView";
                case 18:
                    return "androidx.viewpager.widget.ViewPager";
                case 19:
                    return "androidx.drawerlayout.widget.DrawerLayout";
                case 20:
                    return "android.widget.SlidingDrawer";
                case 21:
                    return "com.android.internal.view.menu.IconMenuView";
                case 22:
                    return "android.view.ViewGroup";
                case 23:
                    return "android.webkit.WebView";
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                    return "android.view.View";
                default:
                    throw new IllegalArgumentException("Invalid accessibility role value: " + dVar);
            }
        }
    }

    public enum e {
        ALERT,
        ALERTDIALOG,
        APPLICATION,
        ARTICLE,
        BANNER,
        BUTTON,
        CELL,
        CHECKBOX,
        COLUMNHEADER,
        COMBOBOX,
        COMPLEMENTARY,
        CONTENTINFO,
        DEFINITION,
        DIALOG,
        DIRECTORY,
        DOCUMENT,
        FEED,
        FIGURE,
        FORM,
        GRID,
        GROUP,
        HEADING,
        IMG,
        LINK,
        LIST,
        LISTITEM,
        LOG,
        MAIN,
        MARQUEE,
        MATH,
        MENU,
        MENUBAR,
        MENUITEM,
        METER,
        NAVIGATION,
        NONE,
        NOTE,
        OPTION,
        PRESENTATION,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        REGION,
        ROW,
        ROWGROUP,
        ROWHEADER,
        SCROLLBAR,
        SEARCHBOX,
        SEPARATOR,
        SLIDER,
        SPINBUTTON,
        STATUS,
        SUMMARY,
        SWITCH,
        TAB,
        TABLE,
        TABLIST,
        TABPANEL,
        TERM,
        TIMER,
        TOOLBAR,
        TOOLTIP,
        TREE,
        TREEGRID,
        TREEITEM;

        public static e f(String str) {
            for (e eVar : values()) {
                if (eVar.name().equalsIgnoreCase(str)) {
                    return eVar;
                }
            }
            return null;
        }
    }

    static {
        HashMap map = new HashMap();
        f29987u = map;
        f29988v = 1056964608;
        f29989w = 2;
        map.put("activate", Integer.valueOf(g1.B.a.f35632i.b()));
        map.put("longpress", Integer.valueOf(g1.B.a.f35633j.b()));
        map.put("increment", Integer.valueOf(g1.B.a.f35640q.b()));
        map.put("decrement", Integer.valueOf(g1.B.a.f35641r.b()));
        map.put("expand", Integer.valueOf(g1.B.a.f35646w.b()));
        map.put("collapse", Integer.valueOf(g1.B.a.f35647x.b()));
    }

    public L(View view, boolean z10, int i10) {
        super(view);
        this.f29990q = view;
        this.f29992s = new HashMap();
        this.f29991r = new a();
        view.setFocusable(z10);
        AbstractC1735a0.v0(view, i10);
    }

    public static p087g1.B W(View view) {
        if (view == null) {
            return null;
        }
        p087g1.B bF0 = p087g1.B.f0();
        try {
            AbstractC1735a0.Z(view, bF0);
            return bF0;
        } catch (NullPointerException unused) {
            if (bF0 != null) {
                bF0.j0();
            }
            return null;
        }
    }

    public static CharSequence Y(View view, p087g1.B b10) {
        p087g1.B bW = b10 == null ? W(view) : p087g1.B.h0(b10);
        if (bW == null) {
            return null;
        }
        try {
            CharSequence charSequenceU = bW.u();
            CharSequence charSequenceF = bW.F();
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceF);
            boolean z10 = view instanceof EditText;
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(charSequenceU) && (!z10 || zIsEmpty)) {
                sb2.append(charSequenceU);
                return sb2;
            }
            if (!zIsEmpty) {
                sb2.append(charSequenceF);
                return sb2;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            StringBuilder sb3 = new StringBuilder();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                p087g1.B bF0 = p087g1.B.f0();
                AbstractC1735a0.Z(childAt, bF0);
                if (f0(bF0, childAt) && !d0(bF0, childAt)) {
                    CharSequence charSequenceY = Y(childAt, null);
                    if (!TextUtils.isEmpty(charSequenceY)) {
                        sb3.append(((Object) charSequenceY) + ", ");
                    }
                }
                bF0.j0();
            }
            return g0(sb3);
        } finally {
            bW.j0();
        }
    }

    public static boolean Z(p087g1.B b10, View view) {
        if (b10 != null && view != null && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    p087g1.B bF0 = p087g1.B.f0();
                    try {
                        AbstractC1735a0.Z(childAt, bF0);
                        if (bF0.e0() && !d0(bF0, childAt) && f0(bF0, childAt)) {
                            return true;
                        }
                        bF0.j0();
                    } finally {
                        if (bF0 != null) {
                            bF0.j0();
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean a0(p087g1.B b10) {
        if (b10 != null) {
            return !TextUtils.isEmpty(b10.E()) || b10.N() || c0(b10);
        }
        return false;
    }

    public static boolean b0(p087g1.B b10) {
        if (b10 == null || b10.s() != null) {
            return false;
        }
        return (TextUtils.isEmpty(b10.F()) && TextUtils.isEmpty(b10.u()) && TextUtils.isEmpty(b10.x())) ? false : true;
    }

    public static boolean c0(p087g1.B b10) {
        g1.B.g gVarC;
        if (b10 == null || (gVarC = b10.C()) == null) {
            return false;
        }
        float fB = gVarC.b();
        float fC = gVarC.c();
        float fA = gVarC.a();
        return fB - fC > 0.0f && fA >= fC && fA <= fB;
    }

    public static boolean d0(p087g1.B b10, View view) {
        if (b10 == null || view == null || !b10.e0()) {
            return false;
        }
        return b10.Z() || e0(b10);
    }

    public static boolean e0(p087g1.B b10) {
        if (b10 == null) {
            return false;
        }
        if (!b10.P() && !b10.X() && !b10.T()) {
            List listI = b10.i();
            if (!listI.contains(16) && !listI.contains(32) && !listI.contains(1)) {
                return false;
            }
        }
        return true;
    }

    public static boolean f0(p087g1.B b10, View view) {
        int iX;
        if (b10 == null || view == null || (iX = AbstractC1735a0.x(view)) == 4 || (iX == 2 && b10.p() <= 0)) {
            return false;
        }
        return b0(b10) || a0(b10) || b10.N() || Z(b10, view);
    }

    private static String g0(StringBuilder sb2) {
        int length = sb2.length();
        if (length > 0) {
            sb2.delete(length - f29989w, length);
        }
        return sb2.toString();
    }

    private void h0(View view) {
        if (this.f29991r.hasMessages(1, view)) {
            this.f29991r.removeMessages(1, view);
        }
        this.f29991r.sendMessageDelayed(this.f29991r.obtainMessage(1, view), 200L);
    }

    public static void i0(View view, boolean z10, int i10) {
        if (AbstractC1735a0.M(view)) {
            return;
        }
        if (view.getTag(AbstractC2079l.f29598h) == null && view.getTag(AbstractC2079l.f29599i) == null && view.getTag(AbstractC2079l.f29591a) == null && view.getTag(AbstractC2079l.f29612v) == null && view.getTag(AbstractC2079l.f29593c) == null && view.getTag(AbstractC2079l.f29596f) == null && view.getTag(AbstractC2079l.f29584B) == null) {
            return;
        }
        AbstractC1735a0.m0(view, new L(view, z10, i10));
    }

    public static void j0(p087g1.B b10, d dVar, Context context) {
        if (dVar == null) {
            dVar = d.NONE;
        }
        b10.u0(d.j(dVar));
        if (dVar.equals(d.LINK)) {
            b10.V0(context.getString(AbstractC2082o.f29785A));
            return;
        }
        if (dVar.equals(d.IMAGE)) {
            b10.V0(context.getString(AbstractC2082o.f29826y));
            return;
        }
        if (dVar.equals(d.IMAGEBUTTON)) {
            b10.V0(context.getString(AbstractC2082o.f29827z));
            b10.v0(true);
            return;
        }
        if (dVar.equals(d.BUTTON)) {
            b10.v0(true);
            return;
        }
        if (dVar.equals(d.TOGGLEBUTTON)) {
            b10.v0(true);
            b10.s0(true);
            return;
        }
        if (dVar.equals(d.SUMMARY)) {
            b10.V0(context.getString(AbstractC2082o.f29798N));
            return;
        }
        if (dVar.equals(d.HEADER)) {
            b10.G0(true);
            return;
        }
        if (dVar.equals(d.ALERT)) {
            b10.V0(context.getString(AbstractC2082o.f29802a));
            return;
        }
        if (dVar.equals(d.COMBOBOX)) {
            b10.V0(context.getString(AbstractC2082o.f29825x));
            return;
        }
        if (dVar.equals(d.MENU)) {
            b10.V0(context.getString(AbstractC2082o.f29786B));
            return;
        }
        if (dVar.equals(d.MENUBAR)) {
            b10.V0(context.getString(AbstractC2082o.f29787C));
            return;
        }
        if (dVar.equals(d.MENUITEM)) {
            b10.V0(context.getString(AbstractC2082o.f29788D));
            return;
        }
        if (dVar.equals(d.PROGRESSBAR)) {
            b10.V0(context.getString(AbstractC2082o.f29789E));
            return;
        }
        if (dVar.equals(d.RADIOGROUP)) {
            b10.V0(context.getString(AbstractC2082o.f29790F));
            return;
        }
        if (dVar.equals(d.SCROLLBAR)) {
            b10.V0(context.getString(AbstractC2082o.f29793I));
            return;
        }
        if (dVar.equals(d.SPINBUTTON)) {
            b10.V0(context.getString(AbstractC2082o.f29794J));
            return;
        }
        if (dVar.equals(d.TAB)) {
            b10.V0(context.getString(AbstractC2082o.f29792H));
            return;
        }
        if (dVar.equals(d.TABLIST)) {
            b10.V0(context.getString(AbstractC2082o.f29799O));
        } else if (dVar.equals(d.TIMER)) {
            b10.V0(context.getString(AbstractC2082o.f29800P));
        } else if (dVar.equals(d.TOOLBAR)) {
            b10.V0(context.getString(AbstractC2082o.f29801Q));
        }
    }

    private static void k0(p087g1.B b10, ReadableMap readableMap, Context context) {
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            Dynamic dynamic = readableMap.getDynamic(strNextKey);
            if (strNextKey.equals("selected") && dynamic.getType() == ReadableType.Boolean) {
                b10.Y0(dynamic.asBoolean());
            } else if (strNextKey.equals("disabled") && dynamic.getType() == ReadableType.Boolean) {
                b10.C0(!dynamic.asBoolean());
            } else if (strNextKey.equals("checked") && dynamic.getType() == ReadableType.Boolean) {
                boolean zAsBoolean = dynamic.asBoolean();
                b10.s0(true);
                b10.t0(zAsBoolean);
            }
        }
    }

    @Override // p185n1.a
    protected int B(float f10, float f11) {
        return Integer.MIN_VALUE;
    }

    @Override // p185n1.a
    protected void C(List list) {
    }

    @Override // p185n1.a
    protected boolean J(int i10, int i11, Bundle bundle) {
        return false;
    }

    @Override // p185n1.a
    protected void N(int i10, p087g1.B b10) {
        b10.y0("");
        b10.q0(new Rect(0, 0, 1, 1));
    }

    protected View X() {
        return this.f29990q;
    }

    @Override // p185n1.a, androidx.core.view.C1734a
    public p087g1.C b(View view) {
        return null;
    }

    @Override // p185n1.a, androidx.core.view.C1734a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        ReadableMap readableMap = (ReadableMap) view.getTag(AbstractC2079l.f29601k);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey("max")) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic("max");
            if (dynamic != null) {
                ReadableType type = dynamic.getType();
                ReadableType readableType = ReadableType.Number;
                if (type == readableType && dynamic2 != null && dynamic2.getType() == readableType && dynamic3 != null && dynamic3.getType() == readableType) {
                    int iAsInt = dynamic.asInt();
                    int iAsInt2 = dynamic2.asInt();
                    int iAsInt3 = dynamic3.asInt();
                    if (iAsInt3 <= iAsInt || iAsInt2 < iAsInt || iAsInt3 < iAsInt2) {
                        return;
                    }
                    accessibilityEvent.setItemCount(iAsInt3 - iAsInt);
                    accessibilityEvent.setCurrentItemIndex(iAsInt2);
                }
            }
        }
    }

    @Override // p185n1.a, androidx.core.view.C1734a
    public void g(View view, p087g1.B b10) {
        super.g(view, b10);
        if (view.getTag(AbstractC2079l.f29600j) != null) {
            b10.a(((Boolean) view.getTag(AbstractC2079l.f29600j)).booleanValue() ? 524288 : 262144);
        }
        d dVarH = d.h(view);
        String str = (String) view.getTag(AbstractC2079l.f29594d);
        if (dVarH != null) {
            j0(b10, dVarH, view.getContext());
        }
        if (str != null) {
            b10.f1(str);
        }
        Object tag = view.getTag(AbstractC2079l.f29608r);
        if (tag != null) {
            View viewA = p274t6.a.a(view.getRootView(), (String) tag);
            this.f29993t = viewA;
            if (viewA != null) {
                b10.K0(viewA);
            }
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(AbstractC2079l.f29599i);
        if (readableMap != null) {
            k0(b10, readableMap, view.getContext());
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(AbstractC2079l.f29591a);
        ReadableMap readableMap2 = (ReadableMap) view.getTag(AbstractC2079l.f29593c);
        if (readableMap2 != null) {
            b10.x0(g1.B.f.a(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        boolean z10 = true;
        if (readableArray != null) {
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (!map.hasKey("name")) {
                    throw new IllegalArgumentException("Unknown accessibility action.");
                }
                int iIntValue = f29988v;
                String string = map.hasKey("label") ? map.getString("label") : null;
                HashMap map2 = f29987u;
                if (map2.containsKey(map.getString("name"))) {
                    iIntValue = ((Integer) map2.get(map.getString("name"))).intValue();
                } else {
                    f29988v++;
                }
                this.f29992s.put(Integer.valueOf(iIntValue), map.getString("name"));
                b10.b(new g1.B.a(iIntValue, string));
            }
        }
        ReadableMap readableMap3 = (ReadableMap) view.getTag(AbstractC2079l.f29601k);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey("max")) {
            Dynamic dynamic = readableMap3.getDynamic("min");
            Dynamic dynamic2 = readableMap3.getDynamic("now");
            Dynamic dynamic3 = readableMap3.getDynamic("max");
            if (dynamic != null) {
                ReadableType type = dynamic.getType();
                ReadableType readableType = ReadableType.Number;
                if (type == readableType && dynamic2 != null && dynamic2.getType() == readableType && dynamic3 != null && dynamic3.getType() == readableType) {
                    int iAsInt = dynamic.asInt();
                    int iAsInt2 = dynamic2.asInt();
                    int iAsInt3 = dynamic3.asInt();
                    if (iAsInt3 > iAsInt && iAsInt2 >= iAsInt && iAsInt3 >= iAsInt2) {
                        b10.U0(g1.B.g.d(0, iAsInt, iAsInt3, iAsInt2));
                    }
                }
            }
        }
        String str2 = (String) view.getTag(AbstractC2079l.f29612v);
        if (str2 != null) {
            b10.j1(str2);
        }
        boolean z11 = TextUtils.isEmpty(b10.u()) && TextUtils.isEmpty(b10.F());
        if (readableArray == null && readableMap == null && tag == null && dVarH == null) {
            z10 = false;
        }
        if (z11 && z10) {
            b10.y0(Y(view, b10));
        }
    }

    @Override // androidx.core.view.C1734a
    public boolean j(View view, int i10, Bundle bundle) {
        if (i10 == 524288) {
            view.setTag(AbstractC2079l.f29600j, Boolean.FALSE);
        }
        if (i10 == 262144) {
            view.setTag(AbstractC2079l.f29600j, Boolean.TRUE);
        }
        if (!this.f29992s.containsKey(Integer.valueOf(i10))) {
            return super.j(view, i10, bundle);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("actionName", (String) this.f29992s.get(Integer.valueOf(i10)));
        ReactContext reactContext = (ReactContext) view.getContext();
        if (reactContext.hasActiveReactInstance()) {
            int id = view.getId();
            int iE = C2121q0.e(reactContext);
            UIManager uIManagerG = C2121q0.g(reactContext, p176m6.a.a(id));
            if (uIManagerG != null) {
                uIManagerG.getEventDispatcher().d(new b(iE, id, writableMapCreateMap));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        d dVar = (d) view.getTag(AbstractC2079l.f29598h);
        ReadableMap readableMap = (ReadableMap) view.getTag(AbstractC2079l.f29601k);
        if (dVar != d.ADJUSTABLE) {
            return true;
        }
        if (i10 != g1.B.a.f35640q.b() && i10 != g1.B.a.f35641r.b()) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            h0(view);
        }
        return super.j(view, i10, bundle);
    }

    public p087g1.C l0(View view) {
        return super.b(view);
    }
}
