package com.facebook.react.uimanager;

import android.widget.ImageView;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f30220a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f30221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f30222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f30223d;

    static {
        Pair pairA = Ma.v.a("topChange", Na.O.f(Ma.v.a("phasedRegistrationNames", Na.O.l(Ma.v.a("bubbled", "onChange"), Ma.v.a("captured", "onChangeCapture")))));
        Pair pairA2 = Ma.v.a("topSelect", Na.O.f(Ma.v.a("phasedRegistrationNames", Na.O.l(Ma.v.a("bubbled", "onSelect"), Ma.v.a("captured", "onSelectCapture")))));
        p6.x.a aVar = p218p6.x.f41175r;
        f30221b = Na.O.l(pairA, pairA2, Ma.v.a(aVar.a(p218p6.x.START), Na.O.f(Ma.v.a("phasedRegistrationNames", Na.O.l(Ma.v.a("bubbled", "onTouchStart"), Ma.v.a("captured", "onTouchStartCapture"))))), Ma.v.a(aVar.a(p218p6.x.MOVE), Na.O.f(Ma.v.a("phasedRegistrationNames", Na.O.l(Ma.v.a("bubbled", "onTouchMove"), Ma.v.a("captured", "onTouchMoveCapture"))))), Ma.v.a(aVar.a(p218p6.x.END), Na.O.f(Ma.v.a("phasedRegistrationNames", Na.O.l(Ma.v.a("bubbled", "onTouchEnd"), Ma.v.a("captured", "onTouchEndCapture"))))), Ma.v.a(aVar.a(p218p6.x.CANCEL), Na.O.f(Ma.v.a("phasedRegistrationNames", Na.O.l(Ma.v.a("bubbled", "onTouchCancel"), Ma.v.a("captured", "onTouchCancelCapture"))))));
        f30222c = Na.O.l(Ma.v.a("topContentSizeChange", Na.O.f(Ma.v.a("registrationName", "onContentSizeChange"))), Ma.v.a("topLayout", Na.O.f(Ma.v.a("registrationName", "onLayout"))), Ma.v.a("topLoadingError", Na.O.f(Ma.v.a("registrationName", "onLoadingError"))), Ma.v.a("topLoadingFinish", Na.O.f(Ma.v.a("registrationName", "onLoadingFinish"))), Ma.v.a("topLoadingStart", Na.O.f(Ma.v.a("registrationName", "onLoadingStart"))), Ma.v.a("topSelectionChange", Na.O.f(Ma.v.a("registrationName", "onSelectionChange"))), Ma.v.a("topMessage", Na.O.f(Ma.v.a("registrationName", "onMessage"))), Ma.v.a("topScrollBeginDrag", Na.O.f(Ma.v.a("registrationName", "onScrollBeginDrag"))), Ma.v.a("topScrollEndDrag", Na.O.f(Ma.v.a("registrationName", "onScrollEndDrag"))), Ma.v.a("topScroll", Na.O.f(Ma.v.a("registrationName", "onScroll"))), Ma.v.a("topMomentumScrollBegin", Na.O.f(Ma.v.a("registrationName", "onMomentumScrollBegin"))), Ma.v.a("topMomentumScrollEnd", Na.O.f(Ma.v.a("registrationName", "onMomentumScrollEnd"))));
        f30223d = Na.O.l(Ma.v.a("UIView", Na.O.f(Ma.v.a("ContentMode", Na.O.l(Ma.v.a("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal())), Ma.v.a("ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal())), Ma.v.a("ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal())))))), Ma.v.a("StyleConstants", Na.O.f(Ma.v.a("PointerEventsValues", Na.O.l(Ma.v.a("none", Integer.valueOf(K.NONE.ordinal())), Ma.v.a("boxNone", Integer.valueOf(K.BOX_NONE.ordinal())), Ma.v.a("boxOnly", Integer.valueOf(K.BOX_ONLY.ordinal())), Ma.v.a("unspecified", Integer.valueOf(K.AUTO.ordinal())))))), Ma.v.a("AccessibilityEventTypes", Na.O.l(Ma.v.a("typeWindowStateChanged", 32), Ma.v.a("typeViewFocused", 8), Ma.v.a("typeViewClicked", 1))));
    }

    private s0() {
    }
}
