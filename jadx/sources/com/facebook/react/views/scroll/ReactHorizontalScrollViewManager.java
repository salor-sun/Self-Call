package com.facebook.react.views.scroll;

import Ma.InterfaceC1149a;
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
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = ReactHorizontalScrollViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 h2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001iB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\"\u0010\u001bJ\u001f\u0010$\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001dH\u0007¢\u0006\u0004\b$\u0010 J!\u0010&\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0017H\u0007¢\u0006\u0004\b-\u0010\u001bJ\u001f\u0010/\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0017H\u0007¢\u0006\u0004\b/\u0010\u001bJ\u001f\u00101\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0017H\u0007¢\u0006\u0004\b1\u0010\u001bJ\u001f\u00103\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0017H\u0007¢\u0006\u0004\b3\u0010\u001bJ!\u00105\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b5\u0010'J\u001f\u00107\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0017H\u0007¢\u0006\u0004\b7\u0010\u001bJ!\u00108\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b8\u0010'J!\u00109\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b9\u0010\u001bJ)\u0010>\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010(H\u0017¢\u0006\u0004\b>\u0010?J)\u0010>\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b>\u0010@J\u0017\u0010A\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010E\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010D\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010J\u001a\u00020;H\u0007¢\u0006\u0004\bK\u0010LJ)\u0010O\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010M\u001a\u00020;2\u0006\u0010N\u001a\u00020\u001dH\u0007¢\u0006\u0004\bO\u0010PJ#\u0010R\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bR\u0010'J)\u0010T\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010M\u001a\u00020;2\u0006\u0010S\u001a\u00020\u001dH\u0007¢\u0006\u0004\bT\u0010PJ)\u0010U\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010M\u001a\u00020;2\b\u0010J\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0004\bU\u0010VJ!\u0010X\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010W\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bX\u0010'J\u001f\u0010Y\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\bY\u0010\u001bJ\u001f\u0010[\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020ZH\u0007¢\u0006\u0004\b[\u0010\\J!\u0010^\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010]H\u0007¢\u0006\u0004\b^\u0010_J!\u0010`\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010]H\u0007¢\u0006\u0004\b`\u0010_J!\u0010b\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010a\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bb\u0010'J\u001f\u0010d\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010c\u001a\u00020;H\u0007¢\u0006\u0004\bd\u0010LJ!\u0010f\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010e\u001a\u00020\u0017H\u0007¢\u0006\u0004\bf\u0010\u001bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010g¨\u0006j"}, d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/scroll/g;", "Lcom/facebook/react/views/scroll/j$b;", "Lcom/facebook/react/views/scroll/a;", "fpsListener", "<init>", "(Lcom/facebook/react/views/scroll/a;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/scroll/g;", "view", "Lcom/facebook/react/uimanager/Z;", "props", "Lcom/facebook/react/uimanager/l0;", "stateWrapper", "", "updateState", "(Lcom/facebook/react/views/scroll/g;Lcom/facebook/react/uimanager/Z;Lcom/facebook/react/uimanager/l0;)Ljava/lang/Object;", "", "value", "LMa/D;", "setScrollEnabled", "(Lcom/facebook/react/views/scroll/g;Z)V", "setShowsHorizontalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Lcom/facebook/react/views/scroll/g;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "snapToInterval", "setSnapToInterval", "alignment", "setSnapToAlignment", "(Lcom/facebook/react/views/scroll/g;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Lcom/facebook/react/views/scroll/g;Lcom/facebook/react/bridge/ReadableArray;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "setOverScrollMode", "setNestedScrollEnabled", "scrollView", "", "commandId", "args", "receiveCommand", "(Lcom/facebook/react/views/scroll/g;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/scroll/g;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Lcom/facebook/react/views/scroll/g;)V", "Lcom/facebook/react/views/scroll/j$c;", "data", "scrollTo", "(Lcom/facebook/react/views/scroll/g;Lcom/facebook/react/views/scroll/j$c;)V", "Lcom/facebook/react/views/scroll/j$d;", "scrollToEnd", "(Lcom/facebook/react/views/scroll/g;Lcom/facebook/react/views/scroll/j$d;)V", "color", "setBottomFillColor", "(Lcom/facebook/react/views/scroll/g;I)V", "index", Snapshot.BORDER_RADIUS, "setBorderRadius", "(Lcom/facebook/react/views/scroll/g;IF)V", "borderStyle", "setBorderStyle", Snapshot.WIDTH, "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/scroll/g;ILjava/lang/Integer;)V", "overflow", "setOverflow", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Lcom/facebook/react/views/scroll/g;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Lcom/facebook/react/views/scroll/g;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "Lcom/facebook/react/views/scroll/a;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class ReactHorizontalScrollViewManager extends ViewGroupManager<g> implements j.b {
    public static final String REACT_CLASS = "AndroidHorizontalScrollView";
    private final a fpsListener;

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30467a;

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
            f30467a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactHorizontalScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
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
    public final void setBorderColor(g view, int index, Integer color) {
        p026bb.n.g(view, "view");
        C2088a.q(view, p260s6.o.ALL, color);
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(g view, int index, float borderRadius) {
        if (view != null) {
            C2088a.r(view, (p260s6.d) p260s6.d.f().get(index), Float.isNaN(borderRadius) ? null : new A(borderRadius, B.POINT));
        }
    }

    @p162l6.a(name = "borderStyle")
    public final void setBorderStyle(g view, String borderStyle) {
        if (view != null) {
            C2088a.s(view, borderStyle == null ? null : p260s6.f.f42884q.a(borderStyle));
        }
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(g view, int index, float width) {
        if (view != null) {
            C2088a.t(view, (p260s6.o) p260s6.o.f().get(index), Float.valueOf(width));
        }
    }

    @p162l6.a(customType = "Color", defaultInt = BuildConfig.EXOPACKAGE_FLAGS, name = "endFillColor")
    public final void setBottomFillColor(g view, int color) {
        p026bb.n.g(view, "view");
        view.setEndFillColor(color);
    }

    @p162l6.a(name = "contentOffset")
    public final void setContentOffset(g view, ReadableMap value) {
        p026bb.n.g(view, "view");
        if (value != null) {
            view.scrollTo((int) J.h(value.hasKey("x") ? value.getDouble("x") : 0.0d), (int) J.h(value.hasKey("y") ? value.getDouble("y") : 0.0d));
        } else {
            view.scrollTo(0, 0);
        }
    }

    @p162l6.a(name = "decelerationRate")
    public final void setDecelerationRate(g view, float decelerationRate) {
        p026bb.n.g(view, "view");
        view.setDecelerationRate(decelerationRate);
    }

    @p162l6.a(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(g view, boolean disableIntervalMomentum) {
        p026bb.n.g(view, "view");
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @p162l6.a(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(g view, Dynamic value) {
        ReadableMap readableMapAsMap;
        p026bb.n.g(view, "view");
        p026bb.n.g(value, "value");
        int i10 = b.f30467a[value.getType().ordinal()];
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
            view.setHorizontalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(J.f29976a.c(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setHorizontalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @p162l6.a(name = "horizontal")
    public final void setHorizontal(g view, boolean horizontal) {
    }

    @p162l6.a(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(g view, ReadableMap value) {
        p026bb.n.g(view, "view");
        if (value != null) {
            view.setMaintainVisibleContentPosition(c.a.f30476c.a(value));
        } else {
            view.setMaintainVisibleContentPosition(null);
        }
    }

    @p162l6.a(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(g view, boolean value) {
        if (view != null) {
            AbstractC1735a0.z0(view, value);
        }
    }

    @p162l6.a(name = "overScrollMode")
    public void setOverScrollMode(g view, String value) {
        p026bb.n.g(view, "view");
        view.setOverScrollMode(o.u(value));
    }

    @p162l6.a(name = "overflow")
    public final void setOverflow(g view, String overflow) {
        p026bb.n.g(view, "view");
        view.setOverflow(overflow);
    }

    @p162l6.a(name = "pagingEnabled")
    public final void setPagingEnabled(g view, boolean pagingEnabled) {
        p026bb.n.g(view, "view");
        view.setPagingEnabled(pagingEnabled);
    }

    @p162l6.a(name = "persistentScrollbar")
    public final void setPersistentScrollbar(g view, boolean value) {
        p026bb.n.g(view, "view");
        view.setScrollbarFadingEnabled(!value);
    }

    @p162l6.a(name = "pointerEvents")
    public final void setPointerEvents(g view, String pointerEventsStr) {
        p026bb.n.g(view, "view");
        view.setPointerEvents(K.f29978q.c(pointerEventsStr));
    }

    @p162l6.a(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(g view, boolean removeClippedSubviews) {
        p026bb.n.g(view, "view");
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "scrollEnabled")
    public final void setScrollEnabled(g view, boolean value) {
        p026bb.n.g(view, "view");
        view.setScrollEnabled(value);
    }

    @p162l6.a(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(g view, int scrollEventThrottle) {
        p026bb.n.g(view, "view");
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @p162l6.a(name = "scrollPerfTag")
    public final void setScrollPerfTag(g view, String scrollPerfTag) {
        p026bb.n.g(view, "view");
        view.setScrollPerfTag(scrollPerfTag);
    }

    @p162l6.a(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(g view, boolean sendMomentumEvents) {
        p026bb.n.g(view, "view");
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "showsHorizontalScrollIndicator")
    public final void setShowsHorizontalScrollIndicator(g view, boolean value) {
        p026bb.n.g(view, "view");
        view.setHorizontalScrollBarEnabled(value);
    }

    @p162l6.a(name = "snapToAlignment")
    public final void setSnapToAlignment(g view, String alignment) {
        p026bb.n.g(view, "view");
        view.setSnapToAlignment(o.v(alignment));
    }

    @p162l6.a(name = "snapToEnd")
    public final void setSnapToEnd(g view, boolean snapToEnd) {
        p026bb.n.g(view, "view");
        view.setSnapToEnd(snapToEnd);
    }

    @p162l6.a(name = "snapToInterval")
    public final void setSnapToInterval(g view, float snapToInterval) {
        p026bb.n.g(view, "view");
        view.setSnapInterval((int) (snapToInterval * J.d()));
    }

    @p162l6.a(name = "snapToOffsets")
    public final void setSnapToOffsets(g view, ReadableArray snapToOffsets) {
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
    public final void setSnapToStart(g view, boolean snapToStart) {
        p026bb.n.g(view, "view");
        view.setSnapToStart(snapToStart);
    }

    public /* synthetic */ ReactHorizontalScrollViewManager(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : aVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public g createViewInstance(C2113m0 context) {
        p026bb.n.g(context, "context");
        return new g(context, null);
    }

    @Override // com.facebook.react.views.scroll.j.b
    public void flashScrollIndicators(g scrollView) {
        p026bb.n.g(scrollView, "scrollView");
        scrollView.v();
    }

    @Override // com.facebook.react.views.scroll.j.b
    public void scrollTo(g scrollView, j.c data) {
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
    public void scrollToEnd(g scrollView, j.d data) {
        p026bb.n.g(scrollView, "scrollView");
        p026bb.n.g(data, "data");
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on HorizontalScrollView without child");
        }
        int width = childAt.getWidth() + scrollView.getPaddingRight();
        scrollView.o();
        if (data.f30579a) {
            scrollView.b(width, scrollView.getScrollY());
        } else {
            scrollView.scrollTo(width, scrollView.getScrollY());
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(g view, Z props, InterfaceC2111l0 stateWrapper) {
        p026bb.n.g(view, "view");
        p026bb.n.g(props, "props");
        p026bb.n.g(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }

    public ReactHorizontalScrollViewManager(a aVar) {
        super(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC1149a
    public void receiveCommand(g scrollView, int commandId, ReadableArray args) {
        p026bb.n.g(scrollView, "scrollView");
        j.f30575a.b(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(g scrollView, String commandId, ReadableArray args) {
        p026bb.n.g(scrollView, "scrollView");
        p026bb.n.g(commandId, "commandId");
        j.f30575a.c(this, scrollView, commandId, args);
    }
}
