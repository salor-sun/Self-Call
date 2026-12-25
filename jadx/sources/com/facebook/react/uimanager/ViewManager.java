package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.X;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewManager<T extends View, C extends X> extends BaseJavaModule {
    private static final String TAG = "ViewManager";
    private C0 mDelegate;
    private HashMap<Integer, Stack<T>> mRecyclableViews;

    public ViewManager() {
        super(null);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    private C0 getOrCreateViewManagerDelegate() {
        C0 c10 = this.mDelegate;
        if (c10 != null) {
            return c10;
        }
        C0 delegate = getDelegate();
        this.mDelegate = delegate;
        return delegate;
    }

    private Stack<T> getRecyclableViewStack(int i10, boolean z10) {
        HashMap<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map == null) {
            return null;
        }
        if (z10 && !map.containsKey(Integer.valueOf(i10))) {
            this.mRecyclableViews.put(Integer.valueOf(i10), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(i10));
    }

    protected void addEventEmitters(C2113m0 c2113m0, T t10) {
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    public T createView(int i10, C2113m0 c2113m0, Z z10, InterfaceC2111l0 interfaceC2111l0, p148k6.a aVar) {
        T t10 = (T) createViewInstance(i10, c2113m0, z10, interfaceC2111l0);
        if (t10 instanceof p148k6.d) {
            ((p148k6.d) t10).setOnInterceptTouchEventListener(aVar);
        }
        return t10;
    }

    protected T createViewInstance(int i10, C2113m0 c2113m0, Z z10, InterfaceC2111l0 interfaceC2111l0) {
        Object objUpdateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(c2113m0.c(), true);
        T t10 = (recyclableViewStack == null || recyclableViewStack.empty()) ? (T) createViewInstance(c2113m0) : (T) recycleView(c2113m0, recyclableViewStack.pop());
        t10.setId(i10);
        addEventEmitters(c2113m0, t10);
        if (z10 != null) {
            updateProperties(t10, z10);
        }
        if (interfaceC2111l0 != null && (objUpdateState = updateState(t10, z10, interfaceC2111l0)) != null) {
            updateExtraData(t10, objUpdateState);
        }
        return t10;
    }

    protected abstract T createViewInstance(C2113m0 c2113m0);

    protected boolean experimental_isPrefetchingEnabled() {
        return false;
    }

    public void experimental_prefetchResource(ReactContext reactContext, int i10, int i11, com.facebook.react.common.mapbuffer.a aVar) {
    }

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    protected C0 getDelegate() {
        if (this instanceof M0) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("ViewManager using codegen must override getDelegate method (name: " + getName() + ")."));
        }
        return new D0.c(this);
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        return (I5.a.f7557f && Q5.i.a()) ? D0.f(getClass(), null) : D0.f(getClass(), getShadowNodeClass());
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2, float[] fArr) {
        return 0L;
    }

    protected void onAfterUpdateTransaction(T t10) {
    }

    public void onDropViewInstance(T t10) {
        View viewPrepareToRecycleView;
        Context context = t10.getContext();
        if (context == null) {
            p146k4.a.m(TAG, "onDropViewInstance: view [" + t10.getId() + "] has a null context");
            return;
        }
        if (!(context instanceof C2113m0)) {
            p146k4.a.m(TAG, "onDropViewInstance: view [" + t10.getId() + "] has a context that is not a ThemedReactContext: " + context);
            return;
        }
        C2113m0 c2113m0 = (C2113m0) context;
        Stack<T> recyclableViewStack = getRecyclableViewStack(c2113m0.c(), false);
        if (recyclableViewStack == null || (viewPrepareToRecycleView = prepareToRecycleView(c2113m0, t10)) == null) {
            return;
        }
        A5.a.b(viewPrepareToRecycleView.getParent() == null, "Recycled view [" + t10.getId() + "] should not be attached to a parent. View: " + t10 + " Parent: " + viewPrepareToRecycleView.getParent() + " ThemedReactContext: " + c2113m0);
        recyclableViewStack.push(viewPrepareToRecycleView);
    }

    public void onSurfaceStopped(int i10) {
        HashMap<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map != null) {
            map.remove(Integer.valueOf(i10));
        }
    }

    protected abstract T prepareToRecycleView(C2113m0 c2113m0, T t10);

    @Deprecated
    public void receiveCommand(T t10, int i10, ReadableArray readableArray) {
    }

    protected T recycleView(C2113m0 c2113m0, T t10) {
        return t10;
    }

    public void setPadding(T t10, int i10, int i11, int i12, int i13) {
    }

    protected void setupViewRecycling() {
        if (Q5.b.n()) {
            this.mRecyclableViews = new HashMap<>();
        }
    }

    void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap<>();
        }
    }

    public abstract void updateExtraData(T t10, Object obj);

    public void updateProperties(T t10, Z z10) {
        C0 orCreateViewManagerDelegate = getOrCreateViewManagerDelegate();
        Iterator<Map.Entry<String, Object>> entryIterator = z10.d().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            orCreateViewManagerDelegate.a(t10, next.getKey(), next.getValue());
        }
        onAfterUpdateTransaction(t10);
    }

    public Object updateState(T t10, Z z10, InterfaceC2111l0 interfaceC2111l0) {
        return null;
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return (C) createShadowNodeInstance();
    }

    public void receiveCommand(T t10, String str, ReadableArray readableArray) {
        getOrCreateViewManagerDelegate().b(t10, str, readableArray);
    }

    public ViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }
}
