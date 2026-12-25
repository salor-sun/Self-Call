package com.facebook.react.uimanager;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2082o;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C2129y;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseViewManager<T extends View, C extends C2129y> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final C.a sMatrixDecompositionContext = new C.a();
    private static final double[] sTransformDecompositionArray = new double[16];

    private class a implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnFocusChangeListener f29930a;

        public a(View.OnFocusChangeListener onFocusChangeListener) {
            this.f29930a = onFocusChangeListener;
        }

        public void a(View view) {
            view.setOnFocusChangeListener(this);
        }

        public void b(View view) {
            view.setOnFocusChangeListener(this.f29930a);
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            EventDispatcher eventDispatcherC;
            View.OnFocusChangeListener onFocusChangeListener = this.f29930a;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z10);
            }
            int iE = C2121q0.e(view.getContext());
            if (iE == -1 || !(view.getContext() instanceof C2113m0) || (eventDispatcherC = C2121q0.c((C2113m0) view.getContext(), view.getId())) == null) {
                return;
            }
            if (z10) {
                eventDispatcherC.d(new p218p6.o(iE, view.getId()));
            } else {
                eventDispatcherC.d(new p218p6.c(iE, view.getId()));
            }
        }
    }

    private static class b {
        public static void a(View view, ReadableArray readableArray, Boolean bool) {
            Paint paint;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                view.setRenderEffect(null);
            }
            if (readableArray == null) {
                paint = null;
            } else if (C2118p.t(readableArray)) {
                paint = new Paint();
                paint.setColorFilter(C2118p.v(readableArray));
            } else {
                if (i10 >= 31) {
                    view.setRenderEffect(C2118p.w(readableArray));
                }
                paint = null;
            }
            if (paint == null) {
                view.setLayerType((bool == null || !bool.booleanValue()) ? 0 : 2, null);
            } else {
                view.setLayerType(2, paint);
            }
        }
    }

    public BaseViewManager() {
        super(null);
    }

    private void logUnsupportedPropertyWarning(String str) {
        p146k4.a.K("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static float sanitizeFloatPropertyValue(float f10) {
        if (f10 >= -3.4028235E38f && f10 <= Float.MAX_VALUE) {
            return f10;
        }
        if (f10 < -3.4028235E38f || f10 == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f10 > Float.MAX_VALUE || f10 == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f10)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f10);
    }

    private static void setPointerEventsFlag(View view, p6.t.a aVar, boolean z10) {
        Integer num = (Integer) view.getTag(AbstractC2079l.f29611u);
        int iIntValue = num != null ? num.intValue() : 0;
        int iOrdinal = 1 << aVar.ordinal();
        view.setTag(AbstractC2079l.f29611u, Integer.valueOf(z10 ? iOrdinal | iIntValue : (~iOrdinal) & iIntValue));
    }

    private void updateViewContentDescription(T t10) {
        Dynamic dynamic;
        String str = (String) t10.getTag(AbstractC2079l.f29595e);
        ReadableMap readableMap = (ReadableMap) t10.getTag(AbstractC2079l.f29599i);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t10.getTag(AbstractC2079l.f29601k);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(strNextKey);
                if (strNextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t10.getContext().getString(AbstractC2082o.f29796L));
                } else if (strNextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t10.getContext().getString(AbstractC2082o.f29795K));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t10.setContentDescription(TextUtils.join(", ", arrayList));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void addEventEmitters(C2113m0 c2113m0, T t10) {
        super.addEventEmitters(c2113m0, t10);
        new a(t10.getOnFocusChangeListener()).a(t10);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        E5.d.a aVarB = E5.d.a().b("topPointerCancel", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onPointerCancel", "captured", "onPointerCancelCapture"))).b("topPointerDown", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onPointerDown", "captured", "onPointerDownCapture")));
        Boolean bool = Boolean.TRUE;
        exportedCustomDirectEventTypeConstants.putAll(aVarB.b("topPointerEnter", E5.d.c("phasedRegistrationNames", E5.d.e("bubbled", "onPointerEnter", "captured", "onPointerEnterCapture", "skipBubbling", bool))).b("topPointerLeave", E5.d.c("phasedRegistrationNames", E5.d.e("bubbled", "onPointerLeave", "captured", "onPointerLeaveCapture", "skipBubbling", bool))).b("topPointerMove", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onPointerMove", "captured", "onPointerMoveCapture"))).b("topPointerUp", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onPointerUp", "captured", "onPointerUpCapture"))).b("topPointerOut", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onPointerOut", "captured", "onPointerOutCapture"))).b("topPointerOver", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onPointerOver", "captured", "onPointerOverCapture"))).b("topClick", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onClick", "captured", "onClickCapture"))).b("topBlur", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onBlur", "captured", "onBlurCapture"))).b("topFocus", E5.d.c("phasedRegistrationNames", E5.d.d("bubbled", "onFocus", "captured", "onFocusCapture"))).a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(E5.d.a().b("topAccessibilityAction", E5.d.c("registrationName", "onAccessibilityAction")).a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void onAfterUpdateTransaction(T t10) {
        super.onAfterUpdateTransaction(t10);
        updateViewAccessibility(t10);
        Boolean bool = (Boolean) t10.getTag(AbstractC2079l.f29607q);
        if (bool != null && bool.booleanValue()) {
            t10.addOnLayoutChangeListener(this);
            setTransformProperty(t10, (ReadableArray) t10.getTag(AbstractC2079l.f29585C), (ReadableArray) t10.getTag(AbstractC2079l.f29586D));
            t10.setTag(AbstractC2079l.f29607q, Boolean.FALSE);
        }
        b.a(t10, (ReadableArray) t10.getTag(AbstractC2079l.f29605o), (Boolean) t10.getTag(AbstractC2079l.f29587E));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(T t10) {
        super.onDropViewInstance(t10);
        View.OnFocusChangeListener onFocusChangeListener = t10.getOnFocusChangeListener();
        if (onFocusChangeListener instanceof a) {
            ((a) onFocusChangeListener).b(t10);
        }
        if (t10 instanceof ViewGroup) {
            ((ViewGroup) t10).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i16 - i14;
        int i19 = i12 - i10;
        if (i13 - i11 == i17 - i15 && i19 == i18) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(AbstractC2079l.f29586D);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(AbstractC2079l.f29585C);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T prepareToRecycleView(C2113m0 c2113m0, T t10) {
        t10.setTag(null);
        t10.setTag(AbstractC2079l.f29611u, null);
        t10.setTag(AbstractC2079l.f29612v, null);
        t10.setTag(AbstractC2079l.f29590H, null);
        t10.setTag(AbstractC2079l.f29608r, null);
        t10.setTag(AbstractC2079l.f29595e, null);
        t10.setTag(AbstractC2079l.f29594d, null);
        t10.setTag(AbstractC2079l.f29598h, null);
        t10.setTag(AbstractC2079l.f29599i, null);
        t10.setTag(AbstractC2079l.f29591a, null);
        t10.setTag(AbstractC2079l.f29601k, null);
        t10.setTag(AbstractC2079l.f29600j, null);
        t10.setTag(AbstractC2079l.f29588F, null);
        setTransformProperty(t10, null, null);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            return null;
        }
        t10.resetPivot();
        t10.setTop(0);
        t10.setBottom(0);
        t10.setLeft(0);
        t10.setRight(0);
        t10.setElevation(0.0f);
        if (i10 >= 29) {
            t10.setAnimationMatrix(null);
        }
        t10.setTag(AbstractC2079l.f29585C, null);
        t10.setTag(AbstractC2079l.f29586D, null);
        t10.setTag(AbstractC2079l.f29607q, null);
        t10.removeOnLayoutChangeListener(this);
        t10.setTag(AbstractC2079l.f29587E, null);
        t10.setTag(AbstractC2079l.f29605o, null);
        t10.setTag(AbstractC2079l.f29609s, null);
        b.a(t10, null, null);
        if (i10 >= 28) {
            t10.setOutlineAmbientShadowColor(-16777216);
            t10.setOutlineSpotShadowColor(-16777216);
        }
        t10.setNextFocusDownId(-1);
        t10.setNextFocusForwardId(-1);
        t10.setNextFocusRightId(-1);
        t10.setNextFocusUpId(-1);
        t10.setFocusable(false);
        t10.setFocusableInTouchMode(false);
        t10.setElevation(0.0f);
        t10.setAlpha(1.0f);
        setPadding(t10, 0, 0, 0, 0);
        t10.setForeground(null);
        return t10;
    }

    @p162l6.a(name = "accessibilityActions")
    public void setAccessibilityActions(T t10, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t10.setTag(AbstractC2079l.f29591a, readableArray);
    }

    @p162l6.a(name = "accessibilityCollection")
    public void setAccessibilityCollection(T t10, ReadableMap readableMap) {
        t10.setTag(AbstractC2079l.f29592b, readableMap);
    }

    @p162l6.a(name = "accessibilityCollectionItem")
    public void setAccessibilityCollectionItem(T t10, ReadableMap readableMap) {
        t10.setTag(AbstractC2079l.f29593c, readableMap);
    }

    @p162l6.a(name = "accessibilityHint")
    public void setAccessibilityHint(T t10, String str) {
        t10.setTag(AbstractC2079l.f29594d, str);
        updateViewContentDescription(t10);
    }

    @p162l6.a(name = "accessibilityLabel")
    public void setAccessibilityLabel(T t10, String str) {
        t10.setTag(AbstractC2079l.f29595e, str);
        updateViewContentDescription(t10);
    }

    @p162l6.a(name = "accessibilityLabelledBy")
    public void setAccessibilityLabelledBy(T t10, Dynamic dynamic) {
        if (dynamic.isNull()) {
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t10.setTag(AbstractC2079l.f29608r, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            t10.setTag(AbstractC2079l.f29608r, dynamic.asArray().getString(0));
        }
    }

    @p162l6.a(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(T t10, String str) {
        if (str == null || str.equals("none")) {
            AbstractC1735a0.o0(t10, 0);
        } else if (str.equals("polite")) {
            AbstractC1735a0.o0(t10, 1);
        } else if (str.equals("assertive")) {
            AbstractC1735a0.o0(t10, 2);
        }
    }

    @p162l6.a(name = "accessibilityRole")
    public void setAccessibilityRole(T t10, String str) {
        if (str == null) {
            t10.setTag(AbstractC2079l.f29598h, null);
        } else {
            t10.setTag(AbstractC2079l.f29598h, L.d.g(str));
        }
    }

    @p162l6.a(name = "accessibilityValue")
    public void setAccessibilityValue(T t10, ReadableMap readableMap) {
        if (readableMap == null) {
            t10.setTag(AbstractC2079l.f29601k, null);
            t10.setContentDescription(null);
        } else {
            t10.setTag(AbstractC2079l.f29601k, readableMap);
            if (readableMap.hasKey("text")) {
                updateViewContentDescription(t10);
            }
        }
    }

    @p162l6.a(customType = "Color", defaultInt = BuildConfig.EXOPACKAGE_FLAGS, name = "backgroundColor")
    public void setBackgroundColor(T t10, int i10) {
        C2088a.o(t10, Integer.valueOf(i10));
    }

    public void setBorderBottomLeftRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_BOTTOM_LEFT_RADIUS);
    }

    public void setBorderBottomRightRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_BOTTOM_RIGHT_RADIUS);
    }

    public void setBorderRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_RADIUS);
    }

    public void setBorderTopLeftRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_TOP_LEFT_RADIUS);
    }

    public void setBorderTopRightRadius(T t10, float f10) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_TOP_RIGHT_RADIUS);
    }

    @p162l6.a(customType = "BoxShadow", name = "boxShadow")
    public void setBoxShadow(T t10, ReadableArray readableArray) {
        C2088a.u(t10, readableArray);
    }

    @p162l6.a(name = "onClick")
    public void setClick(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.CLICK, z10);
    }

    @p162l6.a(name = "onClickCapture")
    public void setClickCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.CLICK_CAPTURE, z10);
    }

    @p162l6.a(name = "elevation")
    public void setElevation(T t10, float f10) {
        AbstractC1735a0.u0(t10, J.i(f10));
    }

    @p162l6.a(customType = "Filter", name = "filter")
    public void setFilter(T t10, ReadableArray readableArray) {
        if (p176m6.a.c(t10) == 2) {
            t10.setTag(AbstractC2079l.f29605o, readableArray);
        }
    }

    @p162l6.a(name = "importantForAccessibility")
    public void setImportantForAccessibility(T t10, String str) {
        if (str == null || str.equals("auto")) {
            AbstractC1735a0.v0(t10, 0);
            return;
        }
        if (str.equals("yes")) {
            AbstractC1735a0.v0(t10, 1);
        } else if (str.equals("no")) {
            AbstractC1735a0.v0(t10, 2);
        } else if (str.equals("no-hide-descendants")) {
            AbstractC1735a0.v0(t10, 4);
        }
    }

    @p162l6.a(name = "mixBlendMode")
    public void setMixBlendMode(T t10, String str) {
        if (p176m6.a.c(t10) == 2) {
            t10.setTag(AbstractC2079l.f29609s, C2094d.b(str));
            if (t10.getParent() instanceof View) {
                ((View) t10.getParent()).invalidate();
            }
        }
    }

    @p162l6.a(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T t10, boolean z10) {
    }

    @p162l6.a(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T t10, boolean z10) {
    }

    @p162l6.a(name = "nativeID")
    public void setNativeId(T t10, String str) {
        t10.setTag(AbstractC2079l.f29590H, str);
        p274t6.a.c(t10);
    }

    @p162l6.a(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(T t10, float f10) {
        t10.setAlpha(f10);
    }

    @p162l6.a(customType = "Color", name = "outlineColor")
    public void setOutlineColor(T t10, Integer num) {
        C2088a.x(t10, num);
    }

    @p162l6.a(name = "outlineOffset")
    public void setOutlineOffset(T t10, float f10) {
        C2088a.y(t10, f10);
    }

    @p162l6.a(name = "outlineStyle")
    public void setOutlineStyle(T t10, String str) {
        C2088a.z(t10, str == null ? null : p260s6.p.f(str));
    }

    @p162l6.a(name = "outlineWidth")
    public void setOutlineWidth(T t10, float f10) {
        C2088a.A(t10, f10);
    }

    @p162l6.a(name = "onPointerEnter")
    public void setPointerEnter(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.ENTER, z10);
    }

    @p162l6.a(name = "onPointerEnterCapture")
    public void setPointerEnterCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.ENTER_CAPTURE, z10);
    }

    @p162l6.a(name = "onPointerLeave")
    public void setPointerLeave(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.LEAVE, z10);
    }

    @p162l6.a(name = "onPointerLeaveCapture")
    public void setPointerLeaveCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.LEAVE_CAPTURE, z10);
    }

    @p162l6.a(name = "onPointerMove")
    public void setPointerMove(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.MOVE, z10);
    }

    @p162l6.a(name = "onPointerMoveCapture")
    public void setPointerMoveCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.MOVE_CAPTURE, z10);
    }

    @p162l6.a(name = "onPointerOut")
    public void setPointerOut(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.OUT, z10);
    }

    @p162l6.a(name = "onPointerOutCapture")
    public void setPointerOutCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.OUT_CAPTURE, z10);
    }

    @p162l6.a(name = "onPointerOver")
    public void setPointerOver(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.OVER, z10);
    }

    @p162l6.a(name = "onPointerOverCapture")
    public void setPointerOverCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, p6.t.a.OVER_CAPTURE, z10);
    }

    @p162l6.a(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(T t10, boolean z10) {
        t10.setTag(AbstractC2079l.f29587E, Boolean.valueOf(z10));
    }

    @p162l6.a(name = "onResponderEnd")
    public void setResponderEnd(T t10, boolean z10) {
    }

    @p162l6.a(name = "onResponderGrant")
    public void setResponderGrant(T t10, boolean z10) {
    }

    @p162l6.a(name = "onResponderMove")
    public void setResponderMove(T t10, boolean z10) {
    }

    @p162l6.a(name = "onResponderReject")
    public void setResponderReject(T t10, boolean z10) {
    }

    @p162l6.a(name = "onResponderRelease")
    public void setResponderRelease(T t10, boolean z10) {
    }

    @p162l6.a(name = "onResponderStart")
    public void setResponderStart(T t10, boolean z10) {
    }

    @p162l6.a(name = "onResponderTerminate")
    public void setResponderTerminate(T t10, boolean z10) {
    }

    @p162l6.a(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T t10, boolean z10) {
    }

    @p162l6.a(name = "role")
    public void setRole(T t10, String str) {
        if (str == null) {
            t10.setTag(AbstractC2079l.f29584B, null);
        } else {
            t10.setTag(AbstractC2079l.f29584B, L.e.f(str));
        }
    }

    @p162l6.a(name = "rotation")
    @Deprecated
    public void setRotation(T t10, float f10) {
        t10.setRotation(f10);
    }

    @p162l6.a(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(T t10, float f10) {
        t10.setScaleX(f10);
    }

    @p162l6.a(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(T t10, float f10) {
        t10.setScaleY(f10);
    }

    @p162l6.a(name = "screenReaderFocusable")
    public void setScreenReaderFocusable(T t10, boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            t10.setScreenReaderFocusable(z10);
        }
    }

    @p162l6.a(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(T t10, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            t10.setOutlineAmbientShadowColor(i10);
            t10.setOutlineSpotShadowColor(i10);
        }
    }

    @p162l6.a(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T t10, boolean z10) {
    }

    @p162l6.a(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T t10, boolean z10) {
    }

    @p162l6.a(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T t10, boolean z10) {
    }

    @p162l6.a(name = "testID")
    public void setTestId(T t10, String str) {
        t10.setTag(AbstractC2079l.f29612v, str);
        t10.setTag(str);
    }

    @p162l6.a(name = "onTouchCancel")
    public void setTouchCancel(T t10, boolean z10) {
    }

    @p162l6.a(name = "onTouchEnd")
    public void setTouchEnd(T t10, boolean z10) {
    }

    @p162l6.a(name = "onTouchMove")
    public void setTouchMove(T t10, boolean z10) {
    }

    @p162l6.a(name = "onTouchStart")
    public void setTouchStart(T t10, boolean z10) {
    }

    @p162l6.a(name = "transform")
    public void setTransform(T t10, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t10.getTag(AbstractC2079l.f29585C), readableArray)) {
            return;
        }
        t10.setTag(AbstractC2079l.f29585C, readableArray);
        t10.setTag(AbstractC2079l.f29607q, Boolean.TRUE);
    }

    @p162l6.a(name = "transformOrigin")
    public void setTransformOrigin(T t10, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t10.getTag(AbstractC2079l.f29586D), readableArray)) {
            return;
        }
        t10.setTag(AbstractC2079l.f29586D, readableArray);
        t10.setTag(AbstractC2079l.f29607q, Boolean.TRUE);
    }

    protected void setTransformProperty(T t10, ReadableArray readableArray, ReadableArray readableArray2) {
        if (readableArray == null) {
            t10.setTranslationX(J.i(0.0f));
            t10.setTranslationY(J.i(0.0f));
            t10.setRotation(0.0f);
            t10.setRotationX(0.0f);
            t10.setRotationY(0.0f);
            t10.setScaleX(1.0f);
            t10.setScaleY(1.0f);
            t10.setCameraDistance(0.0f);
            return;
        }
        boolean z10 = p176m6.a.c(t10) == 2;
        C.a aVar = sMatrixDecompositionContext;
        aVar.a();
        double[] dArr = sTransformDecompositionArray;
        TransformHelper.d(readableArray, dArr, J.g(t10.getWidth()), J.g(t10.getHeight()), readableArray2, z10);
        C.k(dArr, aVar);
        t10.setTranslationX(J.i(sanitizeFloatPropertyValue((float) aVar.f29937d[0])));
        t10.setTranslationY(J.i(sanitizeFloatPropertyValue((float) aVar.f29937d[1])));
        t10.setRotation(sanitizeFloatPropertyValue((float) aVar.f29938e[2]));
        t10.setRotationX(sanitizeFloatPropertyValue((float) aVar.f29938e[0]));
        t10.setRotationY(sanitizeFloatPropertyValue((float) aVar.f29938e[1]));
        t10.setScaleX(sanitizeFloatPropertyValue((float) aVar.f29935b[0]));
        t10.setScaleY(sanitizeFloatPropertyValue((float) aVar.f29935b[1]));
        double[] dArr2 = aVar.f29934a;
        if (dArr2.length > 2) {
            float f10 = (float) dArr2[2];
            if (f10 == 0.0f) {
                f10 = 7.8125E-4f;
            }
            float f11 = (-1.0f) / f10;
            float f12 = C2096e.c().density;
            t10.setCameraDistance(sanitizeFloatPropertyValue(f12 * f12 * f11 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
    }

    @p162l6.a(defaultFloat = 0.0f, name = "translateX")
    @Deprecated
    public void setTranslateX(T t10, float f10) {
        t10.setTranslationX(J.i(f10));
    }

    @p162l6.a(defaultFloat = 0.0f, name = "translateY")
    @Deprecated
    public void setTranslateY(T t10, float f10) {
        t10.setTranslationY(J.i(f10));
    }

    @p162l6.a(name = "accessibilityState")
    public void setViewState(T t10, ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t10.setTag(AbstractC2079l.f29600j, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean zIsSelected = t10.isSelected();
            boolean z10 = readableMap.getBoolean("selected");
            t10.setSelected(z10);
            if (t10.isAccessibilityFocused() && zIsSelected && !z10) {
                t10.announceForAccessibility(t10.getContext().getString(AbstractC2082o.f29797M));
            }
        } else {
            t10.setSelected(false);
        }
        t10.setTag(AbstractC2079l.f29599i, readableMap);
        if (readableMap.hasKey("disabled") && !readableMap.getBoolean("disabled")) {
            t10.setEnabled(true);
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (strNextKey.equals(STATE_BUSY) || strNextKey.equals(STATE_EXPANDED) || (strNextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t10);
                return;
            } else if (t10.isAccessibilityFocused()) {
                t10.sendAccessibilityEvent(1);
            }
        }
    }

    @p162l6.a(name = "zIndex")
    public void setZIndex(T t10, float f10) {
        ViewGroupManager.setViewZIndex(t10, Math.round(f10));
        ViewParent parent = t10.getParent();
        if (parent instanceof InterfaceC2097e0) {
            ((InterfaceC2097e0) parent).e();
        }
    }

    protected void updateViewAccessibility(T t10) {
        L.i0(t10, t10.isFocusable(), t10.getImportantForAccessibility());
    }

    public BaseViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }
}
