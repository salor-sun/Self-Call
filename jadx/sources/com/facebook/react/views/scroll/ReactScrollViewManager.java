package com.facebook.react.views.scroll;

import Ma.InterfaceC1149a;
import Ma.v;
import Na.O;
import android.view.View;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.Z;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = ReactScrollViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0017\u0018\u0000 n2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001oB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u0019J!\u0010 \u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0010H\u0007¢\u0006\u0004\b&\u0010\u0014J\u001f\u0010(\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0010H\u0007¢\u0006\u0004\b(\u0010\u0014J\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0010H\u0007¢\u0006\u0004\b*\u0010\u0014J\u001f\u0010,\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0010H\u0007¢\u0006\u0004\b,\u0010\u0014J!\u0010.\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b.\u0010$J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0010H\u0007¢\u0006\u0004\b0\u0010\u0014J\u001f\u00103\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104J!\u00105\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b5\u0010$J!\u00106\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b6\u0010\u0014J\u001d\u00108\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000201\u0018\u000107H\u0016¢\u0006\u0004\b8\u00109J)\u0010=\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010;\u001a\u0002012\b\u0010<\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b=\u0010>J)\u0010=\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b=\u0010?J\u0017\u0010@\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ)\u0010H\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u0002012\u0006\u0010G\u001a\u00020\u0016H\u0007¢\u0006\u0004\bH\u0010IJ#\u0010K\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bK\u0010$J)\u0010M\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u0002012\u0006\u0010L\u001a\u00020\u0016H\u0007¢\u0006\u0004\bM\u0010IJ+\u0010N\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000101H\u0007¢\u0006\u0004\bN\u0010OJ!\u0010Q\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bQ\u0010$J\u001f\u0010S\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010C\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\bU\u0010\u0014J\u001f\u0010W\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020VH\u0007¢\u0006\u0004\bW\u0010XJ!\u0010Z\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010YH\u0007¢\u0006\u0004\bZ\u0010[J!\u0010\\\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010YH\u0007¢\u0006\u0004\b\\\u0010[J)\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\bb\u0010cJ\u001d\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020a\u0018\u000107H\u0016¢\u0006\u0004\bd\u00109J!\u0010f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010e\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bf\u0010$J\u001f\u0010h\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010g\u001a\u000201H\u0007¢\u0006\u0004\bh\u00104J!\u0010j\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010i\u001a\u00020\u0010H\u0007¢\u0006\u0004\bj\u0010\u0014J\u001f\u0010l\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u0010H\u0007¢\u0006\u0004\bl\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010m¨\u0006p"}, d2 = {"Lcom/facebook/react/views/scroll/ReactScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/scroll/h;", "Lcom/facebook/react/views/scroll/j$b;", "Lcom/facebook/react/views/scroll/a;", "fpsListener", "<init>", "(Lcom/facebook/react/views/scroll/a;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/scroll/h;", "view", "", "value", "LMa/D;", "setScrollEnabled", "(Lcom/facebook/react/views/scroll/h;Z)V", "setShowsVerticalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Lcom/facebook/react/views/scroll/h;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "snapToInterval", "setSnapToInterval", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Lcom/facebook/react/views/scroll/h;Lcom/facebook/react/bridge/ReadableArray;)V", "alignment", "setSnapToAlignment", "(Lcom/facebook/react/views/scroll/h;Ljava/lang/String;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "", "color", "setBottomFillColor", "(Lcom/facebook/react/views/scroll/h;I)V", "setOverScrollMode", "setNestedScrollEnabled", "", "getCommandsMap", "()Ljava/util/Map;", "scrollView", "commandId", "args", "receiveCommand", "(Lcom/facebook/react/views/scroll/h;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/scroll/h;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Lcom/facebook/react/views/scroll/h;)V", "Lcom/facebook/react/views/scroll/j$c;", "data", "scrollTo", "(Lcom/facebook/react/views/scroll/h;Lcom/facebook/react/views/scroll/j$c;)V", "index", Snapshot.BORDER_RADIUS, "setBorderRadius", "(Lcom/facebook/react/views/scroll/h;IF)V", "borderStyle", "setBorderStyle", Snapshot.WIDTH, "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/scroll/h;ILjava/lang/Integer;)V", "overflow", "setOverflow", "Lcom/facebook/react/views/scroll/j$d;", "scrollToEnd", "(Lcom/facebook/react/views/scroll/h;Lcom/facebook/react/views/scroll/j$d;)V", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Lcom/facebook/react/views/scroll/h;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Lcom/facebook/react/views/scroll/h;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "Lcom/facebook/react/uimanager/Z;", "props", "Lcom/facebook/react/uimanager/l0;", "stateWrapper", "", "updateState", "(Lcom/facebook/react/views/scroll/h;Lcom/facebook/react/uimanager/Z;Lcom/facebook/react/uimanager/l0;)Ljava/lang/Object;", "getExportedCustomDirectEventTypeConstants", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "applyFix", "setIsInvertedVirtualizedList", "Lcom/facebook/react/views/scroll/a;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class ReactScrollViewManager extends ViewGroupManager<h> implements j.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String REACT_CLASS = "RCTScrollView";
    private final a fpsListener;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.ReactScrollViewManager$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map a() {
            q.a aVar = q.f30613q;
            return O.l(v.a(aVar.a(q.SCROLL), O.f(v.a("registrationName", "onScroll"))), v.a(aVar.a(q.BEGIN_DRAG), O.f(v.a("registrationName", "onScrollBeginDrag"))), v.a(aVar.a(q.END_DRAG), O.f(v.a("registrationName", "onScrollEndDrag"))), v.a(aVar.a(q.MOMENTUM_BEGIN), O.f(v.a("registrationName", "onMomentumScrollBegin"))), v.a(aVar.a(q.MOMENTUM_END), O.f(v.a("registrationName", "onMomentumScrollEnd"))));
        }

        private Companion() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30468a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30468a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return j.f30575a.a();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(INSTANCE.a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC2123s
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @p162l6.b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(h view, int index, Integer color) {
        if (view != null) {
            C2088a.q(view, p260s6.o.ALL, color);
        }
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(h view, int index, float borderRadius) {
        if (view != null) {
            C2088a.r(view, (p260s6.d) p260s6.d.f().get(index), Float.isNaN(borderRadius) ? null : new A(borderRadius, B.POINT));
        }
    }

    @p162l6.a(name = "borderStyle")
    public final void setBorderStyle(h view, String borderStyle) {
        if (view != null) {
            C2088a.s(view, borderStyle == null ? null : p260s6.f.f42884q.a(borderStyle));
        }
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(h view, int index, float width) {
        if (view != null) {
            C2088a.t(view, (p260s6.o) p260s6.o.f().get(index), Float.valueOf(width));
        }
    }

    @p162l6.a(customType = "Color", defaultInt = BuildConfig.EXOPACKAGE_FLAGS, name = "endFillColor")
    public final void setBottomFillColor(h view, int color) {
        p026bb.n.g(view, "view");
        view.setEndFillColor(color);
    }

    @p162l6.a(customType = "Point", name = "contentOffset")
    public final void setContentOffset(h view, ReadableMap value) {
        p026bb.n.g(view, "view");
        view.setContentOffset(value);
    }

    @p162l6.a(name = "decelerationRate")
    public final void setDecelerationRate(h view, float decelerationRate) {
        p026bb.n.g(view, "view");
        view.setDecelerationRate(decelerationRate);
    }

    @p162l6.a(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(h view, boolean disableIntervalMomentum) {
        p026bb.n.g(view, "view");
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @p162l6.a(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(h view, Dynamic value) {
        ReadableMap readableMapAsMap;
        p026bb.n.g(view, "view");
        p026bb.n.g(value, "value");
        int i10 = b.f30468a[value.getType().ordinal()];
        if (i10 == 1) {
            view.setFadingEdgeLengthStart(value.asInt());
            view.setFadingEdgeLengthEnd(value.asInt());
        } else if (i10 == 2 && (readableMapAsMap = value.asMap()) != null) {
            int i11 = (!readableMapAsMap.hasKey("start") || readableMapAsMap.getInt("start") <= 0) ? 0 : readableMapAsMap.getInt("start");
            int i12 = (!readableMapAsMap.hasKey("end") || readableMapAsMap.getInt("end") <= 0) ? 0 : readableMapAsMap.getInt("end");
            view.setFadingEdgeLengthStart(i11);
            view.setFadingEdgeLengthEnd(i12);
        }
        if (view.getFadingEdgeLengthStart() > 0 || view.getFadingEdgeLengthEnd() > 0) {
            view.setVerticalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(J.f29976a.c(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setVerticalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @p162l6.a(name = "horizontal")
    public final void setHorizontal(h view, boolean horizontal) {
    }

    @p162l6.a(name = "isInvertedVirtualizedList")
    public final void setIsInvertedVirtualizedList(h view, boolean applyFix) {
        p026bb.n.g(view, "view");
        if (applyFix) {
            view.setVerticalScrollbarPosition(1);
        } else {
            view.setVerticalScrollbarPosition(0);
        }
    }

    @p162l6.a(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(h view, ReadableMap value) {
        p026bb.n.g(view, "view");
        if (value != null) {
            view.setMaintainVisibleContentPosition(c.a.f30476c.a(value));
        } else {
            view.setMaintainVisibleContentPosition(null);
        }
    }

    @p162l6.a(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(h view, boolean value) {
        if (view != null) {
            AbstractC1735a0.z0(view, value);
        }
    }

    @p162l6.a(name = "overScrollMode")
    public void setOverScrollMode(h view, String value) {
        p026bb.n.g(view, "view");
        view.setOverScrollMode(o.u(value));
    }

    @p162l6.a(name = "overflow")
    public final void setOverflow(h view, String overflow) {
        p026bb.n.g(view, "view");
        view.setOverflow(overflow);
    }

    @p162l6.a(name = "pagingEnabled")
    public final void setPagingEnabled(h view, boolean pagingEnabled) {
        p026bb.n.g(view, "view");
        view.setPagingEnabled(pagingEnabled);
    }

    @p162l6.a(name = "persistentScrollbar")
    public final void setPersistentScrollbar(h view, boolean value) {
        p026bb.n.g(view, "view");
        view.setScrollbarFadingEnabled(!value);
    }

    @p162l6.a(name = "pointerEvents")
    public final void setPointerEvents(h view, String pointerEventsStr) {
        p026bb.n.g(view, "view");
        view.setPointerEvents(K.f29978q.c(pointerEventsStr));
    }

    @p162l6.a(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(h view, boolean removeClippedSubviews) {
        p026bb.n.g(view, "view");
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "scrollEnabled")
    public final void setScrollEnabled(h view, boolean value) {
        p026bb.n.g(view, "view");
        view.setScrollEnabled(value);
        view.setFocusable(value);
    }

    @p162l6.a(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(h view, int scrollEventThrottle) {
        p026bb.n.g(view, "view");
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @p162l6.a(name = "scrollPerfTag")
    public final void setScrollPerfTag(h view, String scrollPerfTag) {
        p026bb.n.g(view, "view");
        view.setScrollPerfTag(scrollPerfTag);
    }

    @p162l6.a(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(h view, boolean sendMomentumEvents) {
        p026bb.n.g(view, "view");
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "showsVerticalScrollIndicator")
    public final void setShowsVerticalScrollIndicator(h view, boolean value) {
        p026bb.n.g(view, "view");
        view.setVerticalScrollBarEnabled(value);
    }

    @p162l6.a(name = "snapToAlignment")
    public final void setSnapToAlignment(h view, String alignment) {
        p026bb.n.g(view, "view");
        view.setSnapToAlignment(o.v(alignment));
    }

    @p162l6.a(name = "snapToEnd")
    public final void setSnapToEnd(h view, boolean snapToEnd) {
        p026bb.n.g(view, "view");
        view.setSnapToEnd(snapToEnd);
    }

    @p162l6.a(name = "snapToInterval")
    public final void setSnapToInterval(h view, float snapToInterval) {
        p026bb.n.g(view, "view");
        view.setSnapInterval((int) (snapToInterval * J.d()));
    }

    @p162l6.a(name = "snapToOffsets")
    public final void setSnapToOffsets(h view, ReadableArray snapToOffsets) {
        p026bb.n.g(view, "view");
        if (snapToOffsets == null || snapToOffsets.size() == 0) {
            view.setSnapOffsets(null);
            return;
        }
        float fD = J.d();
        ArrayList arrayList = new ArrayList();
        int size = snapToOffsets.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(Integer.valueOf((int) (snapToOffsets.getDouble(i10) * ((double) fD))));
        }
        view.setSnapOffsets(arrayList);
    }

    @p162l6.a(name = "snapToStart")
    public final void setSnapToStart(h view, boolean snapToStart) {
        p026bb.n.g(view, "view");
        view.setSnapToStart(snapToStart);
    }

    public /* synthetic */ ReactScrollViewManager(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : aVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public h createViewInstance(C2113m0 context) {
        p026bb.n.g(context, "context");
        return new h(context, null);
    }

    @Override // com.facebook.react.views.scroll.j.b
    public void flashScrollIndicators(h scrollView) {
        p026bb.n.g(scrollView, "scrollView");
        scrollView.t();
    }

    @Override // com.facebook.react.views.scroll.j.b
    public void scrollTo(h scrollView, j.c data) {
        p026bb.n.g(scrollView, "scrollView");
        p026bb.n.g(data, "data");
        scrollView.o();
        if (data.f30578c) {
            scrollView.b(data.f30576a, data.f30577b);
        } else {
            scrollView.scrollTo(data.f30576a, data.f30577b);
        }
    }

    @Override // com.facebook.react.views.scroll.j.b
    public void scrollToEnd(h scrollView, j.d data) {
        p026bb.n.g(scrollView, "scrollView");
        p026bb.n.g(data, "data");
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on ScrollView without child");
        }
        int height = childAt.getHeight() + scrollView.getPaddingBottom();
        scrollView.o();
        if (data.f30579a) {
            scrollView.b(scrollView.getScrollX(), height);
        } else {
            scrollView.scrollTo(scrollView.getScrollX(), height);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(h view, Z props, InterfaceC2111l0 stateWrapper) {
        p026bb.n.g(view, "view");
        p026bb.n.g(props, "props");
        p026bb.n.g(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }

    public ReactScrollViewManager(a aVar) {
        super(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC1149a
    public void receiveCommand(h scrollView, int commandId, ReadableArray args) {
        p026bb.n.g(scrollView, "scrollView");
        j.f30575a.b(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(h scrollView, String commandId, ReadableArray args) {
        p026bb.n.g(scrollView, "scrollView");
        p026bb.n.g(commandId, "commandId");
        j.f30575a.c(this, scrollView, commandId, args);
    }
}
