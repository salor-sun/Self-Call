package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: renamed from: com.facebook.react.uimanager.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2092c implements C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BaseViewManager f30170a;

    public AbstractC2092c(BaseViewManager baseViewManager) {
        p026bb.n.g(baseViewManager, "mViewManager");
        this.f30170a = baseViewManager;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        p026bb.n.g(view, "view");
        p026bb.n.g(str, "propName");
        switch (str.hashCode()) {
            case -2018402664:
                if (str.equals("mixBlendMode")) {
                    this.f30170a.setMixBlendMode(view, (String) obj);
                    break;
                }
                break;
            case -1898517556:
                if (str.equals("onPointerEnterCapture")) {
                    Boolean bool = (Boolean) obj;
                    this.f30170a.setPointerEnterCapture(view, bool != null ? bool.booleanValue() : false);
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    Double d10 = (Double) obj;
                    this.f30170a.setTranslateX(view, d10 != null ? (float) d10.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    Double d11 = (Double) obj;
                    this.f30170a.setTranslateY(view, d11 != null ? (float) d11.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    BaseViewManager baseViewManager = this.f30170a;
                    Context context = view.getContext();
                    p026bb.n.f(context, "getContext(...)");
                    baseViewManager.setShadowColor(view, ColorPropConverter.getColor(obj, context, 0));
                    break;
                }
                break;
            case -1489432511:
                if (str.equals("outlineColor")) {
                    this.f30170a.setOutlineColor(view, (Integer) obj);
                    break;
                }
                break;
            case -1474494833:
                if (str.equals("outlineStyle")) {
                    this.f30170a.setOutlineStyle(view, (String) obj);
                    break;
                }
                break;
            case -1471148380:
                if (str.equals("outlineWidth")) {
                    Double d12 = (Double) obj;
                    this.f30170a.setOutlineWidth(view, d12 != null ? (float) d12.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1351902487:
                if (str.equals("onClick")) {
                    Boolean bool2 = (Boolean) obj;
                    this.f30170a.setClick(view, bool2 != null ? bool2.booleanValue() : false);
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    this.f30170a.setFilter(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    Double d13 = (Double) obj;
                    this.f30170a.setOpacity(view, d13 != null ? (float) d13.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -1247970794:
                if (str.equals("onPointerOutCapture")) {
                    Boolean bool3 = (Boolean) obj;
                    this.f30170a.setPointerOutCapture(view, bool3 != null ? bool3.booleanValue() : false);
                    break;
                }
                break;
            case -1228066334:
                if (str.equals(Snapshot.BORDER_TOP_LEFT_RADIUS)) {
                    Double d14 = (Double) obj;
                    this.f30170a.setBorderTopLeftRadius(view, d14 != null ? (float) d14.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1219666915:
                if (str.equals("onClickCapture")) {
                    Boolean bool4 = (Boolean) obj;
                    this.f30170a.setClickCapture(view, bool4 != null ? bool4.booleanValue() : false);
                    break;
                }
                break;
            case -1036769289:
                if (str.equals("onPointerMoveCapture")) {
                    Boolean bool5 = (Boolean) obj;
                    this.f30170a.setPointerMoveCapture(view, bool5 != null ? bool5.booleanValue() : false);
                    break;
                }
                break;
            case -994557277:
                if (str.equals("screenReaderFocusable")) {
                    Boolean bool6 = (Boolean) obj;
                    this.f30170a.setScreenReaderFocusable(view, bool6 != null ? bool6.booleanValue() : false);
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    Double d15 = (Double) obj;
                    this.f30170a.setScaleX(view, d15 != null ? (float) d15.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    Double d16 = (Double) obj;
                    this.f30170a.setScaleY(view, d16 != null ? (float) d16.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -877170387:
                if (str.equals("testID")) {
                    this.f30170a.setTestId(view, (String) obj);
                    break;
                }
                break;
            case -781597262:
                if (str.equals("transformOrigin")) {
                    this.f30170a.setTransformOrigin(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -731417480:
                if (str.equals("zIndex")) {
                    Double d17 = (Double) obj;
                    this.f30170a.setZIndex(view, d17 != null ? (float) d17.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -112141555:
                if (str.equals("onPointerLeaveCapture")) {
                    Boolean bool7 = (Boolean) obj;
                    this.f30170a.setPointerLeaveCapture(view, bool7 != null ? bool7.booleanValue() : false);
                    break;
                }
                break;
            case -101663499:
                if (str.equals("accessibilityHint")) {
                    this.f30170a.setAccessibilityHint(view, (String) obj);
                    break;
                }
                break;
            case -101359900:
                if (str.equals("accessibilityRole")) {
                    this.f30170a.setAccessibilityRole(view, (String) obj);
                    break;
                }
                break;
            case -80891667:
                if (str.equals("renderToHardwareTextureAndroid")) {
                    Boolean bool8 = (Boolean) obj;
                    this.f30170a.setRenderToHardwareTexture(view, bool8 != null ? bool8.booleanValue() : false);
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    Double d18 = (Double) obj;
                    this.f30170a.setRotation(view, d18 != null ? (float) d18.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    Double d19 = (Double) obj;
                    this.f30170a.setElevation(view, d19 != null ? (float) d19.doubleValue() : 0.0f);
                    break;
                }
                break;
            case 3506294:
                if (str.equals("role")) {
                    this.f30170a.setRole(view, (String) obj);
                    break;
                }
                break;
            case 17941018:
                if (str.equals("onPointerEnter")) {
                    Boolean bool9 = (Boolean) obj;
                    this.f30170a.setPointerEnter(view, bool9 != null ? bool9.booleanValue() : false);
                    break;
                }
                break;
            case 24119801:
                if (str.equals("onPointerLeave")) {
                    Boolean bool10 = (Boolean) obj;
                    this.f30170a.setPointerLeave(view, bool10 != null ? bool10.booleanValue() : false);
                    break;
                }
                break;
            case 36255470:
                if (str.equals("accessibilityLiveRegion")) {
                    this.f30170a.setAccessibilityLiveRegion(view, (String) obj);
                    break;
                }
                break;
            case 132353428:
                if (str.equals("onPointerOverCapture")) {
                    Boolean bool11 = (Boolean) obj;
                    this.f30170a.setPointerOverCapture(view, bool11 != null ? bool11.booleanValue() : false);
                    break;
                }
                break;
            case 317346576:
                if (str.equals("onPointerOut")) {
                    Boolean bool12 = (Boolean) obj;
                    this.f30170a.setPointerOut(view, bool12 != null ? bool12.booleanValue() : false);
                    break;
                }
                break;
            case 333432965:
                if (str.equals(Snapshot.BORDER_TOP_RIGHT_RADIUS)) {
                    Double d20 = (Double) obj;
                    this.f30170a.setBorderTopRightRadius(view, d20 != null ? (float) d20.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 581268560:
                if (str.equals(Snapshot.BORDER_BOTTOM_LEFT_RADIUS)) {
                    Double d21 = (Double) obj;
                    this.f30170a.setBorderBottomLeftRadius(view, d21 != null ? (float) d21.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 588239831:
                if (str.equals(Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)) {
                    Double d22 = (Double) obj;
                    this.f30170a.setBorderBottomRightRadius(view, d22 != null ? (float) d22.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 743055051:
                if (str.equals("boxShadow")) {
                    this.f30170a.setBoxShadow(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 746986311:
                if (str.equals("importantForAccessibility")) {
                    this.f30170a.setImportantForAccessibility(view, (String) obj);
                    break;
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    this.f30170a.setTransform(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1146842694:
                if (str.equals("accessibilityLabel")) {
                    this.f30170a.setAccessibilityLabel(view, (String) obj);
                    break;
                }
                break;
            case 1153872867:
                if (str.equals("accessibilityState")) {
                    this.f30170a.setViewState(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1156088003:
                if (str.equals("accessibilityValue")) {
                    this.f30170a.setAccessibilityValue(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1247744079:
                if (str.equals("onPointerMove")) {
                    Boolean bool13 = (Boolean) obj;
                    this.f30170a.setPointerMove(view, bool13 != null ? bool13.booleanValue() : false);
                    break;
                }
                break;
            case 1247809874:
                if (str.equals("onPointerOver")) {
                    Boolean bool14 = (Boolean) obj;
                    this.f30170a.setPointerOver(view, bool14 != null ? bool14.booleanValue() : false);
                    break;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    BaseViewManager baseViewManager2 = this.f30170a;
                    Context context2 = view.getContext();
                    p026bb.n.f(context2, "getContext(...)");
                    baseViewManager2.setBackgroundColor(view, ColorPropConverter.getColor(obj, context2, 0));
                    break;
                }
                break;
            case 1349188574:
                if (str.equals(Snapshot.BORDER_RADIUS)) {
                    Double d23 = (Double) obj;
                    this.f30170a.setBorderRadius(view, d23 != null ? (float) d23.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1407295349:
                if (str.equals("outlineOffset")) {
                    Double d24 = (Double) obj;
                    this.f30170a.setOutlineOffset(view, d24 != null ? (float) d24.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1505602511:
                if (str.equals("accessibilityActions")) {
                    this.f30170a.setAccessibilityActions(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1761903244:
                if (str.equals("accessibilityCollection")) {
                    this.f30170a.setAccessibilityCollection(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1865277756:
                if (str.equals("accessibilityLabelledBy")) {
                    this.f30170a.setAccessibilityLabelledBy(view, new DynamicFromObject(obj));
                    break;
                }
                break;
            case 1993034687:
                if (str.equals("accessibilityCollectionItem")) {
                    this.f30170a.setAccessibilityCollectionItem(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 2045685618:
                if (str.equals("nativeID")) {
                    this.f30170a.setNativeId(view, (String) obj);
                    break;
                }
                break;
        }
    }

    @Override // com.facebook.react.uimanager.C0
    public void b(View view, String str, ReadableArray readableArray) {
        p026bb.n.g(view, "view");
        p026bb.n.g(str, "commandName");
        p026bb.n.g(readableArray, "args");
    }
}
