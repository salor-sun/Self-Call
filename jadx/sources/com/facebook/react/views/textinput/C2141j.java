package com.facebook.react.views.textinput;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.text.method.QwertyKeyListener;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.C1667l;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1945c;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2141j extends C1667l {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final a f30858i0 = new a(null);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final boolean f30859j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final KeyListener f30860k0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f30861A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f30862B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private CopyOnWriteArrayList f30863C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f30864D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f30865E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private String f30866F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private List f30867G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f30868H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private L f30869I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private InterfaceC2132a f30870J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private K f30871K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private b f30872L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f30873M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f30874N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final com.facebook.react.views.text.s f30875O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f30876P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private String f30877Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f30878R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f30879S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f30880T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f30881U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f30882V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f30883W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f30884a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private p260s6.q f30885b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private InterfaceC2111l0 f30886c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f30887d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f30888e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private EventDispatcher f30889f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private c f30890g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f30891h0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final InputMethodManager f30892w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f30893x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f30894y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f30895z;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(Editable editable, SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            if (i10 > spannableStringBuilder.length() || i11 > spannableStringBuilder.length()) {
                return false;
            }
            while (i10 < i11) {
                if (editable.charAt(i10) != spannableStringBuilder.charAt(i10)) {
                    return false;
                }
                i10++;
            }
            return true;
        }

        public final boolean b() {
            return C2141j.f30859j0;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$b */
    private static final class b implements KeyListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f30896a;

        public final void a(int i10) {
            this.f30896a = i10;
        }

        @Override // android.text.method.KeyListener
        public void clearMetaKeyState(View view, Editable editable, int i10) {
            p026bb.n.g(view, "view");
            p026bb.n.g(editable, "content");
            C2141j.f30860k0.clearMetaKeyState(view, editable, i10);
        }

        @Override // android.text.method.KeyListener
        public int getInputType() {
            return this.f30896a;
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
            p026bb.n.g(view, "view");
            p026bb.n.g(editable, "text");
            p026bb.n.g(keyEvent, "event");
            return C2141j.f30860k0.onKeyDown(view, editable, i10, keyEvent);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
            p026bb.n.g(view, "view");
            p026bb.n.g(editable, "text");
            p026bb.n.g(keyEvent, "event");
            return C2141j.f30860k0.onKeyOther(view, editable, keyEvent);
        }

        @Override // android.text.method.KeyListener
        public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
            p026bb.n.g(view, "view");
            p026bb.n.g(editable, "text");
            p026bb.n.g(keyEvent, "event");
            return C2141j.f30860k0.onKeyUp(view, editable, i10, keyEvent);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$c */
    private final class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            p026bb.n.g(editable, "s");
            if (C2141j.this.E() || (copyOnWriteArrayList = C2141j.this.f30863C) == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).afterTextChanged(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            p026bb.n.g(charSequence, "s");
            if (C2141j.this.E() || (copyOnWriteArrayList = C2141j.this.f30863C) == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).beforeTextChanged(charSequence, i10, i11, i12);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            p026bb.n.g(charSequence, "s");
            if (C2141j.f30858i0.b()) {
                p146k4.a.m(C2141j.this.f30893x, "onTextChanged[" + C2141j.this.getId() + "]: " + ((Object) charSequence) + " " + i10 + " " + i11 + " " + i12);
            }
            if (!C2141j.this.E() && (copyOnWriteArrayList = C2141j.this.f30863C) != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((TextWatcher) it.next()).onTextChanged(charSequence, i10, i11, i12);
                }
            }
            C2141j.this.d0();
            C2141j.this.M();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$d */
    public static final class d implements ActionMode.Callback {
        d() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            p026bb.n.g(actionMode, "mode");
            p026bb.n.g(menuItem, "item");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            p026bb.n.g(actionMode, "mode");
            p026bb.n.g(menu, "menu");
            if (C2141j.this.f30881U) {
                return false;
            }
            menu.removeItem(R.id.pasteAsPlainText);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            p026bb.n.g(actionMode, "mode");
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            p026bb.n.g(actionMode, "mode");
            p026bb.n.g(menu, "menu");
            return true;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.j$e */
    public static final class e extends com.facebook.react.uimanager.L {
        e(boolean z10, int i10) {
            super(C2141j.this, z10, i10);
        }

        @Override // com.facebook.react.uimanager.L, androidx.core.view.C1734a
        public boolean j(View view, int i10, Bundle bundle) {
            p026bb.n.g(view, "host");
            if (i10 != 16) {
                return super.j(view, i10, bundle);
            }
            Editable text = C2141j.this.getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int length = text.length();
            if (length > 0) {
                C2141j.this.setSelection(length);
            }
            return C2141j.this.O();
        }
    }

    static {
        I5.a aVar = I5.a.f7552a;
        f30859j0 = false;
        QwertyKeyListener instanceForFullKeyboard = QwertyKeyListener.getInstanceForFullKeyboard();
        p026bb.n.f(instanceForFullKeyboard, "getInstanceForFullKeyboard(...)");
        f30860k0 = instanceForFullKeyboard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2141j(Context context) {
        super(context);
        p026bb.n.g(context, "context");
        String simpleName = C2141j.class.getSimpleName();
        p026bb.n.f(simpleName, "getSimpleName(...)");
        this.f30893x = simpleName;
        this.f30878R = -1;
        this.f30879S = -1;
        this.f30885b0 = p260s6.q.VISIBLE;
        Object systemService = context.getSystemService("input_method");
        p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.f30892w = (InputMethodManager) systemService;
        this.f30895z = getGravity() & 8388615;
        this.f30861A = getGravity() & 112;
        this.f30862B = 0;
        this.f30894y = false;
        this.f30868H = false;
        this.f30863C = null;
        this.f30864D = getInputType();
        if (this.f30872L == null) {
            this.f30872L = new b();
        }
        this.f30871K = null;
        this.f30875O = new com.facebook.react.views.text.s();
        u();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26 && i10 <= 27) {
            setLayerType(1, null);
        }
        AbstractC1735a0.m0(this, new e(isFocusable(), getImportantForAccessibility()));
        d dVar = new d();
        setCustomSelectionActionModeCallback(dVar);
        setCustomInsertionActionModeCallback(dVar);
    }

    private final boolean D() {
        return (getInputType() & 144) != 0;
    }

    private final void F(SpannableStringBuilder spannableStringBuilder) {
        Editable text = getText();
        if (text == null) {
            throw new IllegalStateException("Required value was null.");
        }
        for (Object obj : text.getSpans(0, length(), Object.class)) {
            int spanFlags = text.getSpanFlags(obj);
            boolean z10 = (spanFlags & 33) == 33;
            if (obj instanceof A6.i) {
                text.removeSpan(obj);
            }
            if (z10) {
                int spanStart = text.getSpanStart(obj);
                int spanEnd = text.getSpanEnd(obj);
                text.removeSpan(obj);
                if (f30858i0.c(text, spannableStringBuilder, spanStart, spanEnd)) {
                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                }
            }
        }
    }

    private final void G(int i10, int i11) {
        if (i10 == -1 || i11 == -1) {
            return;
        }
        setSelection(w(i10), w(i11));
    }

    private final void I(com.facebook.react.views.text.i iVar) {
        if (!(D() && p026bb.n.c(getText(), iVar.h())) && v(iVar.b())) {
            if (f30859j0) {
                p146k4.a.m(this.f30893x, "maybeSetText[" + getId() + "]: current text: " + ((Object) getText()) + " update: " + ((Object) iVar.h()));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(iVar.h());
            F(spannableStringBuilder);
            V(spannableStringBuilder);
            this.f30865E = iVar.a();
            this.f30887d0 = true;
            if (iVar.h().length() == 0) {
                setText((CharSequence) null);
            } else {
                Editable text = getText();
                if (text == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                text.replace(0, length(), spannableStringBuilder);
            }
            this.f30887d0 = false;
            if (getBreakStrategy() != iVar.j()) {
                setBreakStrategy(iVar.j());
            }
            d0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        InterfaceC2132a interfaceC2132a = this.f30870J;
        if (interfaceC2132a != null) {
            interfaceC2132a.a();
        }
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean O() {
        boolean zRequestFocus = super.requestFocus(130, null);
        if (isInTouchMode() && getShowSoftInputOnFocus()) {
            T();
        }
        return zRequestFocus;
    }

    private final void Q() {
        ReactContext reactContextD = C2121q0.d(this);
        if (I5.a.f7557f || this.f30886c0 != null || reactContextD.isBridgeless()) {
            return;
        }
        p pVar = new p(this);
        UIManagerModule uIManagerModule = (UIManagerModule) reactContextD.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), pVar);
        }
    }

    private final void U(SpannableStringBuilder spannableStringBuilder, Class cls, p073f1.h hVar) {
        Iterator itA = AbstractC1945c.a(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cls));
        while (itA.hasNext()) {
            Object next = itA.next();
            if (hVar.test(next)) {
                spannableStringBuilder.removeSpan(next);
            }
        }
    }

    private final void V(SpannableStringBuilder spannableStringBuilder) {
        U(spannableStringBuilder, A6.d.class, new p073f1.h() { // from class: com.facebook.react.views.textinput.c
            @Override // p073f1.h
            public final boolean test(Object obj) {
                return C2141j.W(this.f30851a, (A6.d) obj);
            }
        });
        U(spannableStringBuilder, A6.e.class, new p073f1.h() { // from class: com.facebook.react.views.textinput.d
            @Override // p073f1.h
            public final boolean test(Object obj) {
                return C2141j.X(this.f30852a, (A6.e) obj);
            }
        });
        U(spannableStringBuilder, A6.g.class, new p073f1.h() { // from class: com.facebook.react.views.textinput.e
            @Override // p073f1.h
            public final boolean test(Object obj) {
                return C2141j.Y(this.f30853a, (A6.g) obj);
            }
        });
        U(spannableStringBuilder, A6.j.class, new p073f1.h() { // from class: com.facebook.react.views.textinput.f
            @Override // p073f1.h
            public final boolean test(Object obj) {
                return C2141j.Z(this.f30854a, (A6.j) obj);
            }
        });
        U(spannableStringBuilder, A6.m.class, new p073f1.h() { // from class: com.facebook.react.views.textinput.g
            @Override // p073f1.h
            public final boolean test(Object obj) {
                return C2141j.a0(this.f30855a, (A6.m) obj);
            }
        });
        U(spannableStringBuilder, A6.a.class, new p073f1.h() { // from class: com.facebook.react.views.textinput.h
            @Override // p073f1.h
            public final boolean test(Object obj) {
                return C2141j.b0(this.f30856a, (A6.a) obj);
            }
        });
        U(spannableStringBuilder, A6.c.class, new p073f1.h() { // from class: com.facebook.react.views.textinput.i
            @Override // p073f1.h
            public final boolean test(Object obj) {
                return C2141j.c0(this.f30857a, (A6.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(C2141j c2141j, A6.d dVar) {
        p026bb.n.g(dVar, "span");
        return dVar.getSize() == c2141j.f30875O.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(C2141j c2141j, A6.e eVar) {
        p026bb.n.g(eVar, "span");
        int backgroundColor = eVar.getBackgroundColor();
        Integer numI = C2088a.i(c2141j);
        return numI != null && backgroundColor == numI.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y(C2141j c2141j, A6.g gVar) {
        p026bb.n.g(gVar, "span");
        return gVar.getForegroundColor() == c2141j.getCurrentTextColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z(C2141j c2141j, A6.j jVar) {
        return (c2141j.getPaintFlags() & 16) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a0(C2141j c2141j, A6.m mVar) {
        return (c2141j.getPaintFlags() & 8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b0(C2141j c2141j, A6.a aVar) {
        p026bb.n.g(aVar, "span");
        return aVar.b() == c2141j.f30875O.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c0(C2141j c2141j, A6.c cVar) {
        p026bb.n.g(cVar, "span");
        return cVar.c() == c2141j.f30879S && p026bb.n.c(cVar.a(), c2141j.f30877Q) && cVar.d() == c2141j.f30878R && p026bb.n.c(cVar.b(), c2141j.getFontFeatureSettings());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    public final void d0() {
        if (this.f30886c0 == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z10 = text == null || text.length() == 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (text != null && !z10) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e10) {
                ReactSoftExceptionLogger.logSoftException(this.f30893x, e10);
            }
        }
        if (z10) {
            if (getHint() != null) {
                CharSequence hint = getHint();
                p026bb.n.f(hint, "getHint(...)");
                if (hint.length() > 0) {
                    spannableStringBuilder.append(getHint());
                } else if (p176m6.a.c(this) != 2) {
                    spannableStringBuilder.append("I");
                }
            } else if (p176m6.a.c(this) != 2) {
                spannableStringBuilder.append("I");
            }
        }
        t(spannableStringBuilder);
        spannableStringBuilder.setSpan(new A6.l(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        com.facebook.react.views.text.t.f30793a.A(getId(), spannableStringBuilder);
    }

    private final void e0() {
        String str = this.f30891h0;
        int i10 = 6;
        if (str != null) {
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        i10 = 7;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        i10 = 3;
                    }
                    break;
                case 3304:
                    if (str.equals("go")) {
                        i10 = 2;
                    }
                    break;
                case 3089282:
                    str.equals("done");
                    break;
                case 3377907:
                    if (str.equals("next")) {
                        i10 = 5;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        i10 = 1;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        i10 = 4;
                    }
                    break;
            }
        }
        if (this.f30868H) {
            i10 |= 33554432;
        }
        setImeOptions(i10);
    }

    private final c getTextWatcherDelegator() {
        if (this.f30890g0 == null) {
            this.f30890g0 = new c();
        }
        return this.f30890g0;
    }

    private final void t(SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.setSpan(new A6.d(this.f30875O.c()), 0, spannableStringBuilder.length(), 16711698);
        spannableStringBuilder.setSpan(new A6.g(getCurrentTextColor()), 0, spannableStringBuilder.length(), 16711698);
        Integer numI = C2088a.i(this);
        if (numI != null && numI.intValue() != 0) {
            spannableStringBuilder.setSpan(new A6.e(numI.intValue()), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 16) != 0) {
            spannableStringBuilder.setSpan(new A6.j(), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            spannableStringBuilder.setSpan(new A6.m(), 0, spannableStringBuilder.length(), 16711698);
        }
        float fD = this.f30875O.d();
        if (!Float.isNaN(fD)) {
            spannableStringBuilder.setSpan(new A6.a(fD), 0, spannableStringBuilder.length(), 16711698);
        }
        if (this.f30879S != -1 || this.f30878R != -1 || this.f30877Q != null || getFontFeatureSettings() != null) {
            int i10 = this.f30879S;
            int i11 = this.f30878R;
            String fontFeatureSettings = getFontFeatureSettings();
            String str = this.f30877Q;
            AssetManager assets = getContext().getAssets();
            p026bb.n.f(assets, "getAssets(...)");
            spannableStringBuilder.setSpan(new A6.c(i10, i11, fontFeatureSettings, str, assets), 0, spannableStringBuilder.length(), 16711698);
        }
        float fE = this.f30875O.e();
        if (Float.isNaN(fE)) {
            return;
        }
        spannableStringBuilder.setSpan(new A6.b(fE), 0, spannableStringBuilder.length(), 16711698);
    }

    private final int w(int i10) {
        int length;
        if (getText() == null) {
            length = 0;
        } else {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            length = text.length();
        }
        return (int) Math.max(0.0d, Math.min(i10, length));
    }

    protected final void A() {
        this.f30892w.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public final int B() {
        int i10 = this.f30862B + 1;
        this.f30862B = i10;
        return i10;
    }

    public final boolean C() {
        return (getInputType() & 131072) != 0;
    }

    protected final boolean E() {
        return this.f30894y;
    }

    public final void H(int i10, int i11, int i12) {
        if (v(i10)) {
            G(i11, i12);
        }
    }

    public final void J(com.facebook.react.views.text.i iVar) {
        p026bb.n.g(iVar, "reactTextUpdate");
        this.f30894y = true;
        I(iVar);
        this.f30894y = false;
    }

    public final void K(com.facebook.react.views.text.i iVar) {
        p026bb.n.g(iVar, "reactTextUpdate");
        this.f30888e0 = true;
        I(iVar);
        this.f30888e0 = false;
    }

    public final void L() {
        if (this.f30876P) {
            this.f30876P = false;
            Typeface typeface = getTypeface();
            int i10 = this.f30879S;
            int i11 = this.f30878R;
            String str = this.f30877Q;
            AssetManager assets = getContext().getAssets();
            p026bb.n.f(assets, "getAssets(...)");
            setTypeface(com.facebook.react.views.text.p.a(typeface, i10, i11, str, assets));
            setPaintFlags((this.f30879S == -1 && this.f30878R == -1 && this.f30877Q == null && getFontFeatureSettings() == null) ? getPaintFlags() & (-129) : getPaintFlags() | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        }
    }

    public final void N() {
        O();
    }

    public final void P(float f10, int i10) {
        C2088a.r(this, (p260s6.d) p260s6.d.f().get(i10), Float.isNaN(f10) ? null : new com.facebook.react.uimanager.A(com.facebook.react.uimanager.J.g(f10), com.facebook.react.uimanager.B.POINT));
    }

    public final boolean R() {
        String str = this.f30866F;
        if (str == null) {
            return !C();
        }
        return p026bb.n.c(str, "blurAndSubmit");
    }

    public final boolean S() {
        String str = this.f30866F;
        if (str == null) {
            return !C();
        }
        return p026bb.n.c(str, "submit") || p026bb.n.c(str, "blurAndSubmit");
    }

    protected final boolean T() {
        return this.f30892w.showSoftInput(this, 0);
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher textWatcher) {
        p026bb.n.g(textWatcher, "watcher");
        if (this.f30863C == null) {
            this.f30863C = new CopyOnWriteArrayList();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f30863C;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(textWatcher);
        }
    }

    protected final void finalize() {
        if (f30859j0) {
            p146k4.a.m(this.f30893x, "finalize[" + getId() + "] delete cached spannable");
        }
        com.facebook.react.views.text.t.f30793a.l(getId());
    }

    protected final boolean getContainsImages() {
        return this.f30865E;
    }

    public final boolean getDisableFullscreenUI() {
        return this.f30868H;
    }

    public final boolean getDisableTextDiffing$ReactAndroid_release() {
        return this.f30887d0;
    }

    public final List<String> getDragAndDropFilter() {
        return this.f30867G;
    }

    public final int getGravityHorizontal$ReactAndroid_release() {
        return getGravity() & 8388615;
    }

    public final int getGravityVertical$ReactAndroid_release() {
        return getGravity() & 112;
    }

    protected final int getNativeEventCount() {
        return this.f30862B;
    }

    public final String getReturnKeyType() {
        return this.f30891h0;
    }

    public final int getStagedInputType() {
        return this.f30864D;
    }

    public final InterfaceC2111l0 getStateWrapper() {
        return this.f30886c0;
    }

    public final String getSubmitBehavior() {
        return this.f30866F;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        p026bb.n.g(drawable, "drawable");
        if (this.f30865E) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Iterator itA = AbstractC1945c.a((A6.p[]) text.getSpans(0, text.length(), A6.p.class));
            while (itA.hasNext()) {
                if (((A6.p) itA.next()).a() == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View
    public boolean isLayoutRequested() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setTextIsSelectable(true);
        G(selectionStart, selectionEnd);
        if (this.f30865E) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Iterator itA = AbstractC1945c.a((A6.p[]) text.getSpans(0, text.length(), A6.p.class));
            while (itA.hasNext()) {
                ((A6.p) itA.next()).c();
            }
        }
        if (this.f30880T && !this.f30882V) {
            O();
        }
        this.f30882V = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        p026bb.n.g(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (Q5.i.a() && Q5.b.k()) {
            u();
        }
    }

    @Override // androidx.appcompat.widget.C1667l, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        p026bb.n.g(editorInfo, "outAttrs");
        ReactContext reactContextD = C2121q0.d(this);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && this.f30874N) {
            EventDispatcher eventDispatcher = this.f30889f0;
            if (eventDispatcher == null) {
                throw new IllegalStateException("Required value was null.");
            }
            inputConnectionOnCreateInputConnection = new C2142k(inputConnectionOnCreateInputConnection, reactContextD, this, eventDispatcher);
        }
        if (C() && (R() || S())) {
            editorInfo.imeOptions &= -1073741825;
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // androidx.appcompat.widget.C1667l, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f30865E) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Iterator itA = AbstractC1945c.a((A6.p[]) text.getSpans(0, text.length(), A6.p.class));
            while (itA.hasNext()) {
                ((A6.p) itA.next()).d();
            }
        }
    }

    @Override // androidx.appcompat.widget.C1667l, android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        p026bb.n.g(dragEvent, "event");
        List list = this.f30867G;
        if (list != null && dragEvent.getAction() == 1) {
            if (list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (dragEvent.getClipDescription().hasMimeType((String) it.next())) {
                }
            }
            return false;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        p026bb.n.g(canvas, "canvas");
        if (this.f30885b0 != p260s6.q.VISIBLE) {
            C2088a.a(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f30865E) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Iterator itA = AbstractC1945c.a((A6.p[]) text.getSpans(0, text.length(), A6.p.class));
            while (itA.hasNext()) {
                ((A6.p) itA.next()).e();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        L l10;
        super.onFocusChanged(z10, i10, rect);
        if (!z10 || (l10 = this.f30869I) == null || l10 == null) {
            return;
        }
        l10.a(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        p026bb.n.g(keyEvent, "event");
        if (i10 != 66 || C()) {
            return super.onKeyUp(i10, keyEvent);
        }
        A();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        M();
        if (this.f30883W && isFocused()) {
            selectAll();
            this.f30883W = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        K k10 = this.f30871K;
        if (k10 != null) {
            k10.a(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i10, int i11) {
        L l10;
        if (f30859j0) {
            p146k4.a.m(this.f30893x, "onSelectionChanged[" + getId() + "]: " + i10 + " " + i11);
        }
        super.onSelectionChanged(i10, i11);
        if (this.f30869I == null || !hasFocus() || (l10 = this.f30869I) == null) {
            return;
        }
        l10.a(i10, i11);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f30865E) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Iterator itA = AbstractC1945c.a((A6.p[]) text.getSpans(0, text.length(), A6.p.class));
            while (itA.hasNext()) {
                ((A6.p) itA.next()).f();
            }
        }
    }

    @Override // androidx.appcompat.widget.C1667l, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (i10 == 16908322) {
            i10 = R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "ev");
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f30873M = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.f30873M) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.f30873M = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher textWatcher) {
        p026bb.n.g(textWatcher, "watcher");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f30863C;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(textWatcher);
            if (copyOnWriteArrayList.isEmpty()) {
                this.f30863C = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    public final void setAllowFontScaling(boolean z10) {
        if (this.f30875O.b() != z10) {
            this.f30875O.h(z10);
            u();
        }
    }

    public final void setAutoFocus(boolean z10) {
        this.f30880T = z10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C2088a.o(this, Integer.valueOf(i10));
    }

    public final void setBorderRadius(float f10) {
        P(f10, p260s6.d.BORDER_RADIUS.ordinal());
    }

    public final void setBorderStyle(String str) {
        C2088a.s(this, str == null ? null : p260s6.f.f42884q.a(str));
    }

    protected final void setContainsImages(boolean z10) {
        this.f30865E = z10;
    }

    public final void setContentSizeWatcher(InterfaceC2132a interfaceC2132a) {
        this.f30870J = interfaceC2132a;
    }

    public final void setContextMenuHidden(boolean z10) {
        this.f30881U = z10;
    }

    public final void setDisableFullscreenUI(boolean z10) {
        this.f30868H = z10;
        e0();
    }

    public final void setDisableTextDiffing$ReactAndroid_release(boolean z10) {
        this.f30887d0 = z10;
    }

    public final void setDragAndDropFilter(List<String> list) {
        this.f30867G = list;
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.f30889f0 = eventDispatcher;
    }

    public final void setFontFamily(String str) {
        this.f30877Q = str;
        this.f30876P = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(String str) {
        if (p026bb.n.c(str, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(str);
        this.f30876P = true;
    }

    public final void setFontSize(float f10) {
        this.f30875O.i(f10);
        u();
    }

    public final void setFontStyle(String str) {
        int iB = com.facebook.react.views.text.p.b(str);
        if (iB != this.f30879S) {
            this.f30879S = iB;
            this.f30876P = true;
        }
    }

    public final void setFontWeight(String str) {
        int iD = com.facebook.react.views.text.p.d(str);
        if (iD != this.f30878R) {
            this.f30878R = iD;
            this.f30876P = true;
        }
    }

    public final void setGravityHorizontal$ReactAndroid_release(int i10) {
        if (i10 == 0) {
            i10 = this.f30895z;
        }
        setGravity(i10 | (getGravity() & (-8388616)));
    }

    public final void setGravityVertical$ReactAndroid_release(int i10) {
        if (i10 == 0) {
            i10 = this.f30861A;
        }
        setGravity(i10 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int i10) {
        Typeface typeface = super.getTypeface();
        super.setInputType(i10);
        this.f30864D = i10;
        super.setTypeface(typeface);
        if (C()) {
            setSingleLine(false);
        }
        if (this.f30872L == null) {
            this.f30872L = new b();
        }
        b bVar = this.f30872L;
        if (bVar != null) {
            bVar.a(i10);
        }
        super.setKeyListener(this.f30872L);
    }

    public final void setLetterSpacingPt(float f10) {
        this.f30875O.k(f10);
        u();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        this.f30875O.l(i10);
    }

    public final void setMaxFontSizeMultiplier(float f10) {
        if (f10 == this.f30875O.g()) {
            return;
        }
        this.f30875O.m(f10);
        u();
    }

    protected final void setNativeEventCount(int i10) {
        this.f30862B = i10;
    }

    public final void setOnKeyPress(boolean z10) {
        this.f30874N = z10;
    }

    public final void setOverflow(String str) {
        if (str == null) {
            this.f30885b0 = p260s6.q.VISIBLE;
        } else {
            p260s6.q qVarA = p260s6.q.f42947q.a(str);
            if (qVarA == null) {
                qVarA = p260s6.q.VISIBLE;
            }
            this.f30885b0 = qVarA;
        }
        invalidate();
    }

    public final void setPlaceholder(String str) {
        if (p026bb.n.c(str, this.f30884a0)) {
            return;
        }
        this.f30884a0 = str;
        setHint(str);
    }

    public final void setReturnKeyType(String str) {
        this.f30891h0 = str;
        e0();
    }

    public final void setScrollWatcher(K k10) {
        this.f30871K = k10;
    }

    public final void setSelectTextOnFocus(boolean z10) {
        super.setSelectAllOnFocus(z10);
        this.f30883W = z10;
    }

    @Override // android.widget.EditText
    public void setSelection(int i10, int i11) {
        if (f30859j0) {
            p146k4.a.m(this.f30893x, "setSelection[" + getId() + "]: " + i10 + " " + i11);
        }
        super.setSelection(i10, i11);
    }

    public final void setSelectionWatcher$ReactAndroid_release(L l10) {
        this.f30869I = l10;
    }

    protected final void setSettingTextFromJS(boolean z10) {
        this.f30894y = z10;
    }

    protected final void setSettingTextFromState(boolean z10) {
        this.f30888e0 = z10;
    }

    public final void setStagedInputType(int i10) {
        this.f30864D = i10;
    }

    public final void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.f30886c0 = interfaceC2111l0;
    }

    public final void setSubmitBehavior(String str) {
        this.f30866F = str;
    }

    protected final void u() {
        setTextSize(0, this.f30875O.c());
        float fD = this.f30875O.d();
        if (Float.isNaN(fD)) {
            return;
        }
        setLetterSpacing(fD);
    }

    public final boolean v(int i10) {
        return i10 >= this.f30862B;
    }

    @Override // android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        p026bb.n.g(drawable, "drawable");
        if (this.f30865E) {
            Editable text = getText();
            if (text == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Iterator itA = AbstractC1945c.a((A6.p[]) text.getSpans(0, text.length(), A6.p.class));
            while (itA.hasNext()) {
                if (((A6.p) itA.next()).a() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    public final void x() {
        if (Build.VERSION.SDK_INT > 28 || !isInTouchMode()) {
            super.clearFocus();
        } else {
            View rootView = getRootView();
            p026bb.n.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) rootView;
            int descendantFocusability = viewGroup.getDescendantFocusability();
            viewGroup.setDescendantFocusability(393216);
            super.clearFocus();
            viewGroup.setDescendantFocusability(descendantFocusability);
        }
        A();
    }

    public final void y() {
        x();
    }

    public final void z() {
        if (getInputType() != this.f30864D) {
            int selectionStart = getSelectionStart();
            int selectionEnd = getSelectionEnd();
            setInputType(this.f30864D);
            G(selectionStart, selectionEnd);
        }
    }
}
