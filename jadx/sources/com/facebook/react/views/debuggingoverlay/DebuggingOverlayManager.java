package com.facebook.react.views.debuggingoverlay;

import Ma.D;
import android.graphics.RectF;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.SimpleViewManager;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import kotlin.Metadata;
import p026bb.n;
import p302v6.C3050i;
import p302v6.InterfaceC3051j;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = DebuggingOverlayManager.REACT_CLASS)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/facebook/react/views/debuggingoverlay/b;", "Lv6/j;", "<init>", "()V", "Lcom/facebook/react/uimanager/C0;", "getDelegate", "()Lcom/facebook/react/uimanager/C0;", "view", "Lcom/facebook/react/bridge/ReadableArray;", "providedTraceUpdates", "LMa/D;", "highlightTraceUpdates", "(Lcom/facebook/react/views/debuggingoverlay/b;Lcom/facebook/react/bridge/ReadableArray;)V", "providedElements", "highlightElements", "clearElementsHighlights", "(Lcom/facebook/react/views/debuggingoverlay/b;)V", "Lcom/facebook/react/uimanager/m0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/debuggingoverlay/b;", "", "getName", "()Ljava/lang/String;", "delegate", "Lcom/facebook/react/uimanager/C0;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class DebuggingOverlayManager extends SimpleViewManager<b> implements InterfaceC3051j {
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final C0 delegate = new C3050i(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected C0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // p302v6.InterfaceC3051j
    public void clearElementsHighlights(b view) {
        n.g(view, "view");
        view.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public b createViewInstance(C2113m0 context) {
        n.g(context, "context");
        return new b(context);
    }

    @Override // p302v6.InterfaceC3051j
    public void highlightElements(b view, ReadableArray providedElements) throws Exception {
        n.g(view, "view");
        n.g(providedElements, "providedElements");
        ArrayList arrayList = new ArrayList();
        int size = providedElements.size();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = providedElements.getMap(i10);
            if (map != null) {
                try {
                    float f10 = (float) map.getDouble("x");
                    float f11 = (float) map.getDouble("y");
                    float f12 = (float) (((double) f10) + map.getDouble(Snapshot.WIDTH));
                    float f13 = (float) (((double) f11) + map.getDouble(Snapshot.HEIGHT));
                    J j10 = J.f29976a;
                    arrayList.add(new RectF(j10.b(f10), j10.b(f11), j10.b(f12), j10.b(f13)));
                } catch (Exception e10) {
                    if (!(e10 instanceof NoSuchKeyException) && !(e10 instanceof UnexpectedNativeTypeException)) {
                        throw e10;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    D d10 = D.f10906a;
                    z10 = false;
                }
            }
        }
        if (z10) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    @Override // p302v6.InterfaceC3051j
    public void highlightTraceUpdates(b view, ReadableArray providedTraceUpdates) throws Exception {
        boolean z10;
        n.g(view, "view");
        n.g(providedTraceUpdates, "providedTraceUpdates");
        ArrayList arrayList = new ArrayList();
        int size = providedTraceUpdates.size();
        boolean z11 = true;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = z11;
                break;
            }
            ReadableMap map = providedTraceUpdates.getMap(i10);
            if (map != null) {
                ReadableMap map2 = map.getMap("rectangle");
                if (map2 == null) {
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                    z10 = false;
                    break;
                }
                int i11 = map.getInt("id");
                int i12 = map.getInt("color");
                try {
                    float f10 = (float) map2.getDouble("x");
                    float f11 = (float) map2.getDouble("y");
                    float f12 = (float) (((double) f10) + map2.getDouble(Snapshot.WIDTH));
                    float f13 = (float) (((double) f11) + map2.getDouble(Snapshot.HEIGHT));
                    J j10 = J.f29976a;
                    arrayList.add(new c(i11, new RectF(j10.b(f10), j10.b(f11), j10.b(f12), j10.b(f13)), i12));
                } catch (Exception e10) {
                    if (!(e10 instanceof NoSuchKeyException) && !(e10 instanceof UnexpectedNativeTypeException)) {
                        throw e10;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                    D d10 = D.f10906a;
                    z11 = false;
                }
            }
            i10++;
        }
        if (z10) {
            view.setTraceUpdates(arrayList);
        }
    }
}
