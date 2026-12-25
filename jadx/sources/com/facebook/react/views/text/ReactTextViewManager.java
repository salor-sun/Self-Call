package com.facebook.react.views.text;

import Ma.D;
import Na.O;
import android.content.Context;
import android.os.Build;
import android.text.Spannable;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.InterfaceC2124t;
import com.facebook.react.uimanager.Z;
import com.swmansion.reanimated.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = "RCTText")
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0017\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001EB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010!\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b!\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b'\u0010\u001aJ\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J)\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J7\u0010;\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u00109\u001a\u0002062\u0006\u0010:\u001a\u000206H\u0016¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b>\u0010?R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0007¨\u0006F"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewManager;", "Lcom/facebook/react/views/text/ReactTextAnchorViewManager;", "Lcom/facebook/react/views/text/h;", "Lcom/facebook/react/uimanager/t;", "Lcom/facebook/react/views/text/o;", "reactTextViewManagerCallback", "<init>", "(Lcom/facebook/react/views/text/o;)V", "Lcom/facebook/react/views/text/m;", "view", "Lcom/facebook/react/uimanager/Z;", "props", "Lcom/facebook/react/common/mapbuffer/a;", "state", "", "getReactTextUpdate", "(Lcom/facebook/react/views/text/m;Lcom/facebook/react/uimanager/Z;Lcom/facebook/react/common/mapbuffer/a;)Ljava/lang/Object;", "Lcom/facebook/react/uimanager/m0;", "reactContext", "prepareToRecycleView", "(Lcom/facebook/react/uimanager/m0;Lcom/facebook/react/views/text/m;)Lcom/facebook/react/views/text/m;", "", "getName", "()Ljava/lang/String;", "LMa/D;", "updateViewAccessibility", "(Lcom/facebook/react/views/text/m;)V", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/text/m;", "extraData", "updateExtraData", "(Lcom/facebook/react/views/text/m;Ljava/lang/Object;)V", "createShadowNodeInstance", "()Lcom/facebook/react/views/text/h;", "(Lcom/facebook/react/views/text/o;)Lcom/facebook/react/views/text/h;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "onAfterUpdateTransaction", "", "needsCustomLayoutForChildren", "()Z", "Lcom/facebook/react/uimanager/l0;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/text/m;Lcom/facebook/react/uimanager/Z;Lcom/facebook/react/uimanager/l0;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "", "left", "top", "right", "bottom", "setPadding", "(Lcom/facebook/react/views/text/m;IIII)V", "overflow", "setOverflow", "(Lcom/facebook/react/views/text/m;Ljava/lang/String;)V", "Lcom/facebook/react/views/text/o;", "getReactTextViewManagerCallback", "()Lcom/facebook/react/views/text/o;", "setReactTextViewManagerCallback", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class ReactTextViewManager extends ReactTextAnchorViewManager<h> implements InterfaceC2124t, o {
    public static final String REACT_CLASS = "RCTText";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private o reactTextViewManagerCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final Object getReactTextUpdate(m view, Z props, com.facebook.react.common.mapbuffer.a state) {
        com.facebook.react.common.mapbuffer.a aVarU = state.u(0);
        com.facebook.react.common.mapbuffer.a aVarU2 = state.u(1);
        t tVar = t.f30793a;
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        Spannable spannableM = tVar.m(context, aVarU, this.reactTextViewManagerCallback);
        view.setSpanned(spannableM);
        view.setMinimumFontSize((float) aVarU2.getDouble(6));
        return new i(spannableM, -1, false, t.p(aVarU, spannableM), r.s(aVarU2.getString(2)), r.m(props, Build.VERSION.SDK_INT >= 26 ? view.getJustificationMode() : 0));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(O.f(Ma.v.a("topTextLayout", O.f(Ma.v.a("registrationName", "onTextLayout")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTText";
    }

    protected final o getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<h> getShadowNodeClass() {
        return h.class;
    }

    @Override // com.facebook.react.uimanager.InterfaceC2124t
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.views.text.o
    public void onPostProcessSpannable(Spannable text) {
        p026bb.n.g(text, "text");
        o oVar = this.reactTextViewManagerCallback;
        if (oVar != null) {
            oVar.onPostProcessSpannable(text);
        }
    }

    @p162l6.a(name = "overflow")
    public final void setOverflow(m view, String overflow) {
        p026bb.n.g(view, "view");
        view.setOverflow(overflow);
    }

    protected final void setReactTextViewManagerCallback(o oVar) {
        this.reactTextViewManagerCallback = oVar;
    }

    public /* synthetic */ ReactTextViewManager(o oVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : oVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public h createShadowNodeInstance() {
        return new h(this.reactTextViewManagerCallback);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public m createViewInstance(C2113m0 context) {
        p026bb.n.g(context, "context");
        return new m(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(m view) {
        p026bb.n.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.y();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public m prepareToRecycleView(C2113m0 reactContext, m view) {
        p026bb.n.g(reactContext, "reactContext");
        p026bb.n.g(view, "view");
        m mVar = (m) super.prepareToRecycleView(reactContext, view);
        if (mVar != null) {
            mVar.w();
            setSelectionColor$ReactAndroid_release(mVar, null);
        }
        return mVar;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(m view, int left, int top, int right, int bottom) {
        p026bb.n.g(view, "view");
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(m view, Object extraData) throws Exception {
        p026bb.n.g(view, "view");
        p026bb.n.g(extraData, "extraData");
        P5.c cVar = new P5.c("ReactTextViewManager.updateExtraData");
        try {
            i iVar = (i) extraData;
            Spannable spannableH = iVar.h();
            if (iVar.a()) {
                A6.p.f180q.a(spannableH, view);
            }
            view.setText(iVar);
            n.a aVar = new n.a(spannableH);
            int i10 = AbstractC2079l.f29596f;
            if (aVar.c() <= 0) {
                aVar = null;
            }
            view.setTag(i10, aVar);
            n.f30743y.a(view, view.isFocusable(), view.getImportantForAccessibility());
            D d10 = D.f10906a;
            Ya.a.a(cVar, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ya.a.a(cVar, th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(m view, Z props, InterfaceC2111l0 stateWrapper) throws Exception {
        p026bb.n.g(view, "view");
        p026bb.n.g(props, "props");
        p026bb.n.g(stateWrapper, "stateWrapper");
        P5.c cVar = new P5.c("ReactTextViewManager.updateState");
        try {
            ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
            Object reactTextUpdate = stateDataMapBuffer != null ? getReactTextUpdate(view, props, stateDataMapBuffer) : null;
            Ya.a.a(cVar, null);
            return reactTextUpdate;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ya.a.a(cVar, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(m view) {
        p026bb.n.g(view, "view");
        n.f30743y.b(view, view.isFocusable(), view.getImportantForAccessibility());
    }

    public ReactTextViewManager(o oVar) {
        this.reactTextViewManagerCallback = oVar;
        if (Q5.b.o()) {
            setupViewRecycling();
        }
    }

    public h createShadowNodeInstance(o reactTextViewManagerCallback) {
        return new h(reactTextViewManagerCallback);
    }
}
