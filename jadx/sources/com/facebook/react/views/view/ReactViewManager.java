package com.facebook.react.views.view;

import Ma.InterfaceC1149a;
import Ma.v;
import Na.O;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.M;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import p026bb.n;
import p260s6.o;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = ReactViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b,\n\u0002\u0010%\n\u0002\b\t\b\u0017\u0018\u0000 c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u001e\u0010\u0010J\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0019H\u0017¢\u0006\u0004\b \u0010\u001cJ!\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\"\u0010\u0010J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\bH\u0017¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\bH\u0017¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\bH\u0017¢\u0006\u0004\b'\u0010%J\u001f\u0010(\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\bH\u0017¢\u0006\u0004\b(\u0010%J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\bH\u0017¢\u0006\u0004\b)\u0010%J'\u0010-\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0017¢\u0006\u0004\b-\u0010.J'\u0010-\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0017¢\u0006\u0004\b-\u00101J!\u00103\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u00105\u001a\u00020+H\u0017¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b9\u00104J!\u0010;\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b>\u0010<J\u001f\u0010@\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u0019H\u0017¢\u0006\u0004\b@\u0010\u001cJ'\u0010B\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\b2\u0006\u0010A\u001a\u00020/H\u0017¢\u0006\u0004\bB\u00101J)\u0010D\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\bD\u0010EJ\u001f\u0010G\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u0019H\u0017¢\u0006\u0004\bG\u0010\u001cJ\u001f\u0010I\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u0019H\u0017¢\u0006\u0004\bI\u0010\u001cJ\u001f\u0010K\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010J\u001a\u00020\u0019H\u0017¢\u0006\u0004\bK\u0010\u001cJ!\u0010M\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\bM\u00104J\u001f\u0010O\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u0006H\u0017¢\u0006\u0004\bO\u00104J\u001f\u0010Q\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010P\u001a\u00020/H\u0016¢\u0006\u0004\bQ\u0010RJ+\u0010U\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\f2\b\u0010T\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020\u0012H\u0016¢\u0006\u0004\bZ\u0010[J\u001b\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\\H\u0016¢\u0006\u0004\b]\u0010^J)\u0010`\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010_\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b`\u0010aJ)\u0010`\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010_\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b`\u0010b¨\u0006e"}, d2 = {"Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lcom/facebook/react/views/view/g;", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "", "key", "", "px", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I", "root", "Lcom/facebook/react/bridge/ReadableArray;", "args", "LMa/D;", "handleSetPressed", "(Lcom/facebook/react/views/view/g;Lcom/facebook/react/bridge/ReadableArray;)V", "handleHotspotUpdate", "Lcom/facebook/react/uimanager/m0;", "reactContext", "view", "prepareToRecycleView", "(Lcom/facebook/react/uimanager/m0;Lcom/facebook/react/views/view/g;)Lcom/facebook/react/views/view/g;", "onDropViewInstance", "(Lcom/facebook/react/views/view/g;)V", "", "accessible", "setAccessible", "(Lcom/facebook/react/views/view/g;Z)V", "nativeIds", "setAccessibilityOrder", "hasTVPreferredFocus", "setTVPreferredFocus", "backgroundImage", "setBackgroundImage", "viewId", "nextFocusDown", "(Lcom/facebook/react/views/view/g;I)V", "nextFocusForward", "nextFocusLeft", "nextFocusRight", "nextFocusUp", "index", "Lcom/facebook/react/bridge/Dynamic;", "rawBorderRadius", "setBorderRadius", "(Lcom/facebook/react/views/view/g;ILcom/facebook/react/bridge/Dynamic;)V", "", Snapshot.BORDER_RADIUS, "(Lcom/facebook/react/views/view/g;IF)V", "borderStyle", "setBorderStyle", "(Lcom/facebook/react/views/view/g;Ljava/lang/String;)V", "hitSlop", "setHitSlop", "(Lcom/facebook/react/views/view/g;Lcom/facebook/react/bridge/Dynamic;)V", "pointerEventsStr", "setPointerEvents", AppStateModule.APP_STATE_BACKGROUND, "setNativeBackground", "(Lcom/facebook/react/views/view/g;Lcom/facebook/react/bridge/ReadableMap;)V", "foreground", "setNativeForeground", "needsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", Snapshot.WIDTH, "setBorderWidth", "color", "setBorderColor", "(Lcom/facebook/react/views/view/g;ILjava/lang/Integer;)V", "collapsable", "setCollapsable", "collapsableChildren", "setCollapsableChildren", "focusable", "setFocusable", "overflow", "setOverflow", "backfaceVisibility", "setBackfaceVisibility", "opacity", "setOpacity", "(Lcom/facebook/react/views/view/g;F)V", "transforms", "transformOrigin", "setTransformProperty", "(Lcom/facebook/react/views/view/g;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/view/g;", "", "getCommandsMap", "()Ljava/util/Map;", "commandId", "receiveCommand", "(Lcom/facebook/react/views/view/g;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/view/g;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class ReactViewManager extends ReactClippingViewManager<g> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";
    public static final String REACT_CLASS = "RCTView";
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30925a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Map.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Null.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30925a = iArr;
        }
    }

    public ReactViewManager() {
        if (Q5.b.p()) {
            setupViewRecycling();
        }
    }

    private final void handleHotspotUpdate(g root, ReadableArray args) {
        if (args == null || args.size() != 2) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'updateHotspot' command");
        }
        J j10 = J.f29976a;
        root.drawableHotspotChanged(j10.a(args.getDouble(0)), j10.a(args.getDouble(1)));
    }

    private final void handleSetPressed(g root, ReadableArray args) {
        if (args == null || args.size() != 1) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'setPressed' command");
        }
        root.setPressed(args.getBoolean(0));
    }

    private final int px(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return (int) J.f29976a.a(readableMap.getDouble(str));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusable$lambda$2(g gVar, View view) {
        Context context = gVar.getContext();
        n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, gVar.getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new i(C2121q0.e(gVar.getContext()), gVar.getId()));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return O.m(v.a(HOTSPOT_UPDATE_KEY, 1), v.a("setPressed", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @p162l6.a(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(g view, int viewId) {
        n.g(view, "view");
        view.setNextFocusDownId(viewId);
    }

    @p162l6.a(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(g view, int viewId) {
        n.g(view, "view");
        view.setNextFocusForwardId(viewId);
    }

    @p162l6.a(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(g view, int viewId) {
        n.g(view, "view");
        view.setNextFocusLeftId(viewId);
    }

    @p162l6.a(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(g view, int viewId) {
        n.g(view, "view");
        view.setNextFocusRightId(viewId);
    }

    @p162l6.a(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(g view, int viewId) {
        n.g(view, "view");
        view.setNextFocusUpId(viewId);
    }

    @p162l6.a(name = "experimental_accessibilityOrder")
    public void setAccessibilityOrder(g view, ReadableArray nativeIds) {
        n.g(view, "view");
        if (Q5.b.d()) {
            M.b(view);
            if (nativeIds == null) {
                view.setAxOrderList(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = nativeIds.size();
            for (int i10 = 0; i10 < size; i10++) {
                String string = nativeIds.getString(i10);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            view.setAxOrderList(arrayList);
        }
    }

    @p162l6.a(name = "accessible")
    public void setAccessible(g view, boolean accessible) {
        n.g(view, "view");
        view.setFocusable(accessible);
    }

    @p162l6.a(name = "backfaceVisibility")
    public void setBackfaceVisibility(g view, String backfaceVisibility) {
        n.g(view, "view");
        n.g(backfaceVisibility, "backfaceVisibility");
        view.setBackfaceVisibility(backfaceVisibility);
    }

    @p162l6.a(customType = "BackgroundImage", name = "experimental_backgroundImage")
    public void setBackgroundImage(g view, ReadableArray backgroundImage) {
        n.g(view, "view");
        if (p176m6.a.c(view) == 2) {
            if (backgroundImage == null || backgroundImage.size() <= 0) {
                C2088a.p(view, null);
                return;
            }
            ArrayList arrayList = new ArrayList(backgroundImage.size());
            int size = backgroundImage.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = backgroundImage.getMap(i10);
                p260s6.a.C0570a c0570a = p260s6.a.f42852b;
                Context context = view.getContext();
                n.f(context, "getContext(...)");
                p260s6.a aVarA = c0570a.a(map, context);
                if (aVarA != null) {
                    arrayList.add(aVarA);
                }
            }
            C2088a.p(view, arrayList);
        }
    }

    @p162l6.b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public void setBorderColor(g view, int index, Integer color) {
        n.g(view, "view");
        C2088a.q(view, o.f42931q.a(SPACING_TYPES[index]), color);
    }

    @p162l6.b(names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"})
    public void setBorderRadius(g view, int index, Dynamic rawBorderRadius) {
        n.g(view, "view");
        n.g(rawBorderRadius, "rawBorderRadius");
        A a10 = A.f29918c.a(rawBorderRadius);
        if (p176m6.a.c(view) != 2 && a10 != null && a10.a() == B.PERCENT) {
            a10 = null;
        }
        C2088a.r(view, p260s6.d.values()[index], a10);
    }

    @p162l6.a(name = "borderStyle")
    public void setBorderStyle(g view, String borderStyle) {
        n.g(view, "view");
        C2088a.s(view, borderStyle == null ? null : p260s6.f.f42884q.a(borderStyle));
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public void setBorderWidth(g view, int index, float width) {
        n.g(view, "view");
        C2088a.t(view, o.values()[index], Float.valueOf(width));
    }

    @p162l6.a(name = "collapsable")
    public void setCollapsable(g view, boolean collapsable) {
        n.g(view, "view");
    }

    @p162l6.a(name = "collapsableChildren")
    public void setCollapsableChildren(g view, boolean collapsableChildren) {
        n.g(view, "view");
    }

    @p162l6.a(name = "focusable")
    public void setFocusable(final g view, boolean focusable) {
        n.g(view, "view");
        if (focusable) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.views.view.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ReactViewManager.setFocusable$lambda$2(view, view2);
                }
            });
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    @p162l6.a(name = "hitSlop")
    public void setHitSlop(g view, Dynamic hitSlop) {
        n.g(view, "view");
        n.g(hitSlop, "hitSlop");
        int i10 = b.f30925a[hitSlop.getType().ordinal()];
        if (i10 == 1) {
            ReadableMap readableMapAsMap = hitSlop.asMap();
            if (readableMapAsMap == null) {
                view.setHitSlopRect(null);
                return;
            } else {
                view.setHitSlopRect(new Rect(px(readableMapAsMap, "left"), px(readableMapAsMap, "top"), px(readableMapAsMap, "right"), px(readableMapAsMap, "bottom")));
                return;
            }
        }
        if (i10 == 2) {
            int iA = (int) J.f29976a.a(hitSlop.asDouble());
            view.setHitSlopRect(new Rect(iA, iA, iA, iA));
        } else {
            if (i10 == 3) {
                view.setHitSlopRect(null);
                return;
            }
            p146k4.a.I("ReactNative", "Invalid type for 'hitSlop' value " + hitSlop.getType());
            view.setHitSlopRect(null);
        }
    }

    @p162l6.a(name = "nativeBackgroundAndroid")
    public void setNativeBackground(g view, ReadableMap background) {
        Drawable drawableA;
        n.g(view, "view");
        if (background != null) {
            Context context = view.getContext();
            n.f(context, "getContext(...)");
            drawableA = d.a(context, background);
        } else {
            drawableA = null;
        }
        C2088a.w(view, drawableA);
    }

    @p162l6.a(name = "nativeForegroundAndroid")
    public void setNativeForeground(g view, ReadableMap foreground) {
        Drawable drawableA;
        n.g(view, "view");
        if (foreground != null) {
            Context context = view.getContext();
            n.f(context, "getContext(...)");
            drawableA = d.a(context, foreground);
        } else {
            drawableA = null;
        }
        view.setForeground(drawableA);
    }

    @p162l6.a(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(g view, boolean needsOffscreenAlphaCompositing) {
        n.g(view, "view");
        view.setNeedsOffscreenAlphaCompositing(needsOffscreenAlphaCompositing);
    }

    @p162l6.a(name = "overflow")
    public void setOverflow(g view, String overflow) {
        n.g(view, "view");
        view.setOverflow(overflow);
    }

    @p162l6.a(name = "pointerEvents")
    public void setPointerEvents(g view, String pointerEventsStr) {
        n.g(view, "view");
        view.setPointerEvents(K.f29978q.c(pointerEventsStr));
    }

    @p162l6.a(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(g view, boolean hasTVPreferredFocus) {
        n.g(view, "view");
        if (hasTVPreferredFocus) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public g createViewInstance(C2113m0 context) {
        n.g(context, "context");
        return new g(context);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(g view) {
        n.g(view, "view");
        super.onDropViewInstance(view);
        view.q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public g prepareToRecycleView(C2113m0 reactContext, g view) {
        n.g(reactContext, "reactContext");
        n.g(view, "view");
        view.setRemoveClippedSubviews(false);
        g gVar = (g) super.prepareToRecycleView(reactContext, view);
        if (gVar != null) {
            gVar.x();
        }
        return gVar;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setOpacity(g view, float opacity) {
        n.g(view, "view");
        view.setOpacityIfPossible(opacity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransformProperty(g view, ReadableArray transforms, ReadableArray transformOrigin) {
        n.g(view, "view");
        super.setTransformProperty(view, transforms, transformOrigin);
        view.C();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC1149a
    public void receiveCommand(g root, int commandId, ReadableArray args) {
        n.g(root, "root");
        if (commandId == 1) {
            handleHotspotUpdate(root, args);
        } else {
            if (commandId != 2) {
                return;
            }
            handleSetPressed(root, args);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(g root, String commandId, ReadableArray args) {
        n.g(root, "root");
        n.g(commandId, "commandId");
        if (n.c(commandId, HOTSPOT_UPDATE_KEY)) {
            handleHotspotUpdate(root, args);
        } else if (n.c(commandId, "setPressed")) {
            handleSetPressed(root, args);
        }
    }

    @InterfaceC1149a
    public void setBorderRadius(g view, int index, float borderRadius) {
        n.g(view, "view");
        setBorderRadius(view, index, new DynamicFromObject(Float.valueOf(borderRadius)));
    }
}
