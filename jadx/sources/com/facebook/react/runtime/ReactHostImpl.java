package com.facebook.react.runtime;

import M5.g;
import Ma.D;
import Ma.InterfaceC1153e;
import Na.AbstractC1199u;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.A;
import com.facebook.react.ComponentCallbacks2C2075h;
import com.facebook.react.InterfaceC2147z;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashBridgeNotAllowedSoftException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.C2065t;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.O;
import com.facebook.react.devsupport.S;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.devsupport.r;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.C2096e;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.InterfaceC1951i;
import p106h6.C2481b;
import p106h6.C2482c;
import p106h6.InterfaceC2485f;
import p106h6.T;
import p106h6.Y;
import p106h6.a0;
import p106h6.b0;
import p120i6.n;
import p120i6.o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ¡\u00022\u00020\u0001:\u0004©\u0001§\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b(\u0010)J+\u0010-\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J;\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b022\u0006\u0010*\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u00020\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001500H\u0002¢\u0006\u0004\b3\u00104J;\u00106\u001a\b\u0012\u0004\u0012\u000205022\u0006\u0010*\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u00020\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001500H\u0002¢\u0006\u0004\b6\u00104J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020!02H\u0002¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020!02H\u0003¢\u0006\u0004\b<\u0010;J%\u0010@\u001a\b\u0012\u0004\u0012\u00020!022\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=H\u0003¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\b\u0012\u0004\u0012\u00020!02H\u0003¢\u0006\u0004\bB\u0010;J\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00020C02H\u0002¢\u0006\u0004\bD\u0010;J\u001f\u0010F\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u0018H\u0002¢\u0006\u0004\bH\u0010\u001bJ\u001f\u0010I\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bK\u0010JJA\u0010O\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020!02\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010!0N2\u0006\u0010L\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u0018H\u0002¢\u0006\u0004\bO\u0010PJ\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020!022\u0006\u0010M\u001a\u00020\u0018H\u0003¢\u0006\u0004\bQ\u0010RJ-\u0010V\u001a\b\u0012\u0004\u0012\u000205022\u0006\u0010M\u001a\u00020\u00182\u000e\u0010U\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0003¢\u0006\u0004\bV\u0010WJ\u001d\u0010[\u001a\b\u0012\u0004\u0012\u0002050Z2\u0006\u0010Y\u001a\u00020XH\u0000¢\u0006\u0004\b[\u0010\\J\u001d\u0010]\u001a\b\u0012\u0004\u0012\u0002050Z2\u0006\u0010Y\u001a\u00020XH\u0000¢\u0006\u0004\b]\u0010\\J#\u0010b\u001a\u00020\u00152\b\u0010_\u001a\u0004\u0018\u00010^2\b\u0010a\u001a\u0004\u0018\u00010`H\u0017¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u00020\u00152\b\u0010_\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\bd\u0010eJ\u0019\u0010f\u001a\u00020\u00152\b\u0010_\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\bf\u0010eJ\u0019\u0010g\u001a\u00020\u00152\b\u0010_\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\bg\u0010eJ\u0019\u0010h\u001a\u00020\u00152\b\u0010_\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\bh\u0010eJ)\u0010m\u001a\u00020l2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010i\u001a\u00020\u00182\b\u0010k\u001a\u0004\u0018\u00010jH\u0016¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\u000bH\u0017¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u001d\u0010t\u001a\b\u0012\u0004\u0012\u0002050Z2\u0006\u0010M\u001a\u00020\u0018H\u0016¢\u0006\u0004\bt\u0010uJ-\u0010v\u001a\b\u0012\u0004\u0012\u0002050Z2\u0006\u0010M\u001a\u00020\u00182\u000e\u0010U\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016¢\u0006\u0004\bv\u0010wJ'\u0010|\u001a\u00020\u000b\"\b\b\u0000\u0010y*\u00020x2\f\u0010{\u001a\b\u0012\u0004\u0012\u00028\u00000zH\u0000¢\u0006\u0004\b|\u0010}J)\u0010~\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010y*\u00020x2\f\u0010{\u001a\b\u0012\u0004\u0012\u00028\u00000zH\u0000¢\u0006\u0004\b~\u0010\u007fJ\u001d\u0010\u0081\u0001\u001a\u0004\u0018\u00010x2\u0007\u0010\u0080\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J8\u0010\u0087\u0001\u001a\u00020\u00152\u0006\u0010_\u001a\u00020^2\u0007\u0010\u0083\u0001\u001a\u00020=2\u0007\u0010\u0084\u0001\u001a\u00020=2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0017¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001a\u0010\u008a\u0001\u001a\u00020\u00152\u0007\u0010\u0089\u0001\u001a\u00020\u000bH\u0017¢\u0006\u0005\b\u008a\u0001\u0010\u0017J\u001c\u0010\u008c\u0001\u001a\u00020\u00152\b\u0010\u008b\u0001\u001a\u00030\u0085\u0001H\u0017¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001a\u0010\u008e\u0001\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J6\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b022\u0007\u0010\u0090\u0001\u001a\u00020=2\u0007\u0010\u0091\u0001\u001a\u00020\u00182\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001e\u0010\u0096\u0001\u001a\u00020\u00152\n\u0010o\u001a\u00060Sj\u0002`TH\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J3\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b022\u0006\u0010i\u001a\u00020\u00182\u0007\u0010\u0098\u0001\u001a\u00020\u00182\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020XH\u0000¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020XH\u0000¢\u0006\u0006\b\u009f\u0001\u0010\u009e\u0001J\u001a\u0010 \u0001\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\u0018H\u0000¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0015\u0010£\u0001\u001a\u0005\u0018\u00010¢\u0001H\u0000¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001c\u0010¥\u0001\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010!H\u0001¢\u0006\u0006\b¥\u0001\u0010¦\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bt\u0010\u00ad\u0001R\u0015\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bo\u0010\u00ad\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bm\u0010®\u0001R\u0016\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010®\u0001R \u0010³\u0001\u001a\u00030°\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010±\u0001\u001a\u0006\b¯\u0001\u0010²\u0001R \u0010¹\u0001\u001a\u00030´\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R\u001d\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020X0º\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bg\u0010»\u0001R#\u0010¿\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020!020½\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bb\u0010¾\u0001R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bh\u0010À\u0001R\u001e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u0002070½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010¾\u0001R\u001e\u0010_\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0Ã\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bf\u0010Ä\u0001R9\u0010È\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0006\u0012\u0004\u0018\u00010^ Æ\u0001*\r\u0012\u0006\u0012\u0004\u0018\u00010^\u0018\u00010Å\u00010Å\u00010Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010Ä\u0001R\u0018\u0010Ì\u0001\u001a\u00030É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0018\u0010Ð\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0017\u0010Ó\u0001\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001b\u0010Ö\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001b\u0010Ù\u0001\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001e\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020q0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R%\u0010à\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00150Þ\u00010Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010Ü\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0019\u0010å\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010®\u0001R!\u0010è\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R!\u0010ê\u0001\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ç\u0001R!\u0010ì\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ç\u0001R&\u0010ð\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00180í\u00018CX\u0082\u0004¢\u0006\b\u001a\u0006\bî\u0001\u0010ï\u0001R,\u0010ô\u0001\u001a\u0004\u0018\u00010^2\b\u0010_\u001a\u0004\u0018\u00010^8@@BX\u0080\u000e¢\u0006\u000f\u001a\u0006\bñ\u0001\u0010ò\u0001\"\u0005\bó\u0001\u0010eR\u001c\u0010ö\u0001\u001a\b\u0012\u0004\u0012\u00020C028BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010;R\u001c\u0010ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b028BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b÷\u0001\u0010;R\u0018\u0010û\u0001\u001a\u00030ù\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010ú\u0001R\u0019\u0010ý\u0001\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010ü\u0001R\u0016\u0010ÿ\u0001\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bþ\u0001\u0010pR\u001a\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0080\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0019\u0010\u0085\u0002\u001a\u0004\u0018\u00010^8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010ò\u0001R\u0018\u0010\u0089\u0002\u001a\u00030\u0086\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002R\u001a\u0010\u008d\u0002\u001a\u0005\u0018\u00010\u008a\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002R\u001e\u0010\u0091\u0002\u001a\t\u0012\u0004\u0012\u00020x0\u008e\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002R\u001a\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u0092\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002R\u001a\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u0096\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R\u001a\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009a\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R\u0017\u0010 \u0002\u001a\u00020`8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002¨\u0006¢\u0002"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "Lcom/facebook/react/z;", "Landroid/content/Context;", "context", "Lh6/f;", "reactHostDelegate", "Lcom/facebook/react/fabric/ComponentFactory;", "componentFactory", "Ljava/util/concurrent/Executor;", "bgExecutor", "uiExecutor", "", "allowPackagerServerAccess", "useDevSupport", "Lcom/facebook/react/devsupport/S;", "devSupportManagerFactory", "<init>", "(Landroid/content/Context;Lh6/f;Lcom/facebook/react/fabric/ComponentFactory;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZLcom/facebook/react/devsupport/S;)V", "delegate", "(Landroid/content/Context;Lh6/f;Lcom/facebook/react/fabric/ComponentFactory;ZZ)V", "enabled", "LMa/D;", "q1", "(Z)V", "", "message", "setPausedInDebuggerMessage", "(Ljava/lang/String;)V", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", "listener", "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "Lcom/facebook/react/runtime/ReactInstance;", "reactInstance", "Lcom/facebook/react/bridge/MemoryPressureListener;", "m0", "(Lcom/facebook/react/runtime/ReactInstance;)Lcom/facebook/react/bridge/MemoryPressureListener;", "Lcom/facebook/react/bridge/ReactContext;", "currentContext", "r1", "(Lcom/facebook/react/bridge/ReactContext;)V", "callingMethod", "", "throwable", "t1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "executor", "Lkotlin/Function1;", "runnable", "Li6/n;", "j0", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)Li6/n;", "Ljava/lang/Void;", "e0", "Lh6/b;", "M0", "()Lh6/b;", "P0", "()Li6/n;", "I1", "", "tryNum", "maxTries", "J1", "(II)Li6/n;", "R0", "Lcom/facebook/react/bridge/JSBundleLoader;", "n1", "method", "p1", "(Ljava/lang/String;Ljava/lang/String;)V", "o1", "E1", "(Ljava/lang/String;Lcom/facebook/react/runtime/ReactInstance;)V", "B1", "tag", "reason", "Lkotlin/Function2;", "p0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", "Y0", "(Ljava/lang/String;)Li6/n;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ex", "G0", "(Ljava/lang/String;Ljava/lang/Exception;)Li6/n;", "Lh6/a0;", "surface", "LN5/a;", "C1", "(Lh6/a0;)LN5/a;", "F1", "Landroid/app/Activity;", "activity", "LZ5/a;", "defaultBackButtonImpl", "k", "(Landroid/app/Activity;LZ5/a;)V", "s1", "(Landroid/app/Activity;)V", "n", "j", "l", "moduleName", "Landroid/os/Bundle;", "initialProps", "LO5/a;", "f", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)LO5/a;", "e", "()Z", "Lcom/facebook/react/A;", "c0", "(Lcom/facebook/react/A;)V", "d", "(Ljava/lang/String;)LN5/a;", "r0", "(Ljava/lang/String;Ljava/lang/Exception;)LN5/a;", "Lcom/facebook/react/bridge/NativeModule;", "T", "Ljava/lang/Class;", "nativeModuleInterface", "j1", "(Ljava/lang/Class;)Z", "D0", "(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;", "nativeModuleName", "E0", "(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(Landroid/app/Activity;IILandroid/content/Intent;)V", "hasFocus", "onWindowFocusChange", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "h", "(Landroid/content/Context;)V", "segmentId", "path", "Lcom/facebook/react/bridge/Callback;", "callback", "v1", "(ILjava/lang/String;Lcom/facebook/react/bridge/Callback;)Li6/n;", "i1", "(Ljava/lang/Exception;)V", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "h0", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)Li6/n;", "d0", "(Lh6/a0;)V", "u0", "m1", "(Ljava/lang/String;)Z", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "O0", "()Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "H1", "(Lcom/facebook/react/runtime/ReactInstance;)V", "a", "Landroid/content/Context;", "b", "Lh6/f;", "c", "Lcom/facebook/react/fabric/ComponentFactory;", "Ljava/util/concurrent/Executor;", "Z", "g", "LM5/e;", "LM5/e;", "()LM5/e;", "devSupportManager", "Lcom/facebook/react/h;", "i", "Lcom/facebook/react/h;", "C0", "()Lcom/facebook/react/h;", "memoryPressureRouter", "", "Ljava/util/Set;", "attachedSurfaces", "Lcom/facebook/react/runtime/a;", "Lcom/facebook/react/runtime/a;", "createReactInstanceTaskRef", "Lcom/facebook/react/runtime/ReactInstance;", "m", "bridgelessReactContextRef", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "o", "lastUsedActivityRef", "Lh6/c;", "p", "Lh6/c;", "bridgelessReactStateTracker", "Lh6/Y;", "q", "Lh6/Y;", "reactLifecycleStateManager", "r", "I", "id", "s", "Lcom/facebook/react/bridge/MemoryPressureListener;", "memoryPressureListener", "t", "LZ5/a;", "defaultHardwareBackBtnHandler", "", "u", "Ljava/util/List;", "reactInstanceEventListeners", "Lkotlin/Function0;", "v", "beforeDestroyListeners", "w", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "reactHostInspectorTarget", "x", "hostInvalidated", "y", "Li6/n;", "startTask", "z", "reloadTask", "A", "destroyTask", "", "getHostMetadata", "()Ljava/util/Map;", "hostMetadata", "v0", "()Landroid/app/Activity;", "A1", "currentActivity", "z0", "jsBundleLoader", "l1", "isMetroRunning", "Lcom/facebook/react/common/LifecycleState;", "()Lcom/facebook/react/common/LifecycleState;", "lifecycleState", "()Lcom/facebook/react/bridge/ReactContext;", "currentReactContext", "k1", "isInstanceInitialized", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "f1", "()Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "reactQueueConfiguration", "B0", "lastUsedActivity", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "x0", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "Lcom/facebook/react/fabric/FabricUIManager;", "h1", "()Lcom/facebook/react/fabric/FabricUIManager;", "uiManager", "", "F0", "()Ljava/util/Collection;", "nativeModules", "Lcom/facebook/react/bridge/RuntimeExecutor;", "g1", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "runtimeExecutor", "Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "A0", "()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "jsCallInvokerHolder", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "y0", "()Lcom/facebook/react/bridge/JavaScriptContextHolder;", "javaScriptContextHolder", "w0", "()LZ5/a;", "defaultBackButtonHandler", "B", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ReactHostImpl implements InterfaceC2147z {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final a f29839B = new a(null);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final AtomicInteger f29840C = new AtomicInteger(0);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private n destroyTask;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2485f reactHostDelegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ComponentFactory componentFactory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Executor bgExecutor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Executor uiExecutor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean allowPackagerServerAccess;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean useDevSupport;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final M5.e devSupportManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ComponentCallbacks2C2075h memoryPressureRouter;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Set attachedSurfaces;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final com.facebook.react.runtime.a createReactInstanceTaskRef;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private ReactInstance reactInstance;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final com.facebook.react.runtime.a bridgelessReactContextRef;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference activity;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference lastUsedActivityRef;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final C2482c bridgelessReactStateTracker;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Y reactLifecycleStateManager;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private MemoryPressureListener memoryPressureListener;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private Z5.a defaultHardwareBackBtnHandler;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final List reactInstanceEventListeners;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final List beforeDestroyListeners;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private ReactHostInspectorTarget reactHostInspectorTarget;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private volatile boolean hostInvalidated;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private n startTask;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private n reloadTask;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReactInstance f29868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReactContext f29869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f29870c;

        public b(ReactInstance reactInstance, ReactContext reactContext, boolean z10) {
            p026bb.n.g(reactInstance, "instance");
            p026bb.n.g(reactContext, "context");
            this.f29868a = reactInstance;
            this.f29869b = reactContext;
            this.f29870c = z10;
        }

        public final ReactContext a() {
            return this.f29869b;
        }

        public final ReactInstance b() {
            return this.f29868a;
        }

        public final boolean c() {
            return this.f29870c;
        }
    }

    public static final class c implements M5.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f29873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ O f29874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o f29875e;

        c(String str, String str2, O o10, o oVar) {
            this.f29872b = str;
            this.f29873c = str2;
            this.f29874d = o10;
            this.f29875e = oVar;
        }

        @Override // M5.a
        public void a() {
            ReactHostImpl.this.p1(this.f29872b, "Creating BundleLoader");
            this.f29875e.d(JSBundleLoader.INSTANCE.createCachedBundleFromNetworkLoader(this.f29873c, this.f29874d.k()));
        }

        @Override // M5.a
        public void b(Exception exc) {
            p026bb.n.g(exc, "cause");
            this.f29875e.c(exc);
        }
    }

    static final class d implements p120i6.a, InterfaceC1951i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f29876a;

        d(Function1 function1) {
            p026bb.n.g(function1, "function");
            this.f29876a = function1;
        }

        @Override // p120i6.a
        public final /* synthetic */ Object a(n nVar) {
            return this.f29876a.c(nVar);
        }

        @Override // p026bb.InterfaceC1951i
        public final InterfaceC1153e b() {
            return this.f29876a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof p120i6.a) && (obj instanceof InterfaceC1951i)) {
                return p026bb.n.c(b(), ((InterfaceC1951i) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }
    }

    public static final class e implements M5.e.a {
        e() {
        }

        @Override // M5.e.a
        public void b() {
            UiThreadUtil.assertOnUiThread();
            ReactHostInspectorTarget reactHostInspectorTarget = ReactHostImpl.this.reactHostInspectorTarget;
            if (reactHostInspectorTarget != null) {
                reactHostInspectorTarget.sendDebuggerResumeCommand();
            }
        }
    }

    public ReactHostImpl(Context context, InterfaceC2485f interfaceC2485f, ComponentFactory componentFactory, Executor executor, Executor executor2, boolean z10, boolean z11, S s10) {
        p026bb.n.g(context, "context");
        p026bb.n.g(interfaceC2485f, "reactHostDelegate");
        p026bb.n.g(componentFactory, "componentFactory");
        p026bb.n.g(executor, "bgExecutor");
        p026bb.n.g(executor2, "uiExecutor");
        this.context = context;
        this.reactHostDelegate = interfaceC2485f;
        this.componentFactory = componentFactory;
        this.bgExecutor = executor;
        this.uiExecutor = executor2;
        this.allowPackagerServerAccess = z10;
        this.useDevSupport = z11;
        S rVar = s10 == null ? new r() : s10;
        Context applicationContext = context.getApplicationContext();
        p026bb.n.f(applicationContext, "getApplicationContext(...)");
        this.devSupportManager = rVar.b(applicationContext, new T(this), interfaceC2485f.getJsMainModulePath(), true, null, null, 2, null, null, null, null, z11);
        this.memoryPressureRouter = new ComponentCallbacks2C2075h(context);
        this.attachedSurfaces = new HashSet();
        this.createReactInstanceTaskRef = new com.facebook.react.runtime.a(n.f37698g.r(null));
        this.bridgelessReactContextRef = new com.facebook.react.runtime.a(null, 1, null);
        this.activity = new AtomicReference();
        this.lastUsedActivityRef = new AtomicReference(new WeakReference(null));
        C2482c c2482c = new C2482c(I5.a.f7553b);
        this.bridgelessReactStateTracker = c2482c;
        this.reactLifecycleStateManager = new Y(c2482c);
        this.id = f29840C.getAndIncrement();
        this.reactInstanceEventListeners = new CopyOnWriteArrayList();
        this.beforeDestroyListeners = new CopyOnWriteArrayList();
    }

    private final void A1(Activity activity) {
        this.activity.set(activity);
        if (activity != null) {
            this.lastUsedActivityRef.set(new WeakReference(activity));
        }
    }

    private final void B1(String method, ReactInstance reactInstance) {
        p1(method, "Restarting previously running React Native Surfaces");
        synchronized (this.attachedSurfaces) {
            try {
                Iterator it = this.attachedSurfaces.iterator();
                while (it.hasNext()) {
                    reactInstance.B((a0) it.next());
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D D1(ReactHostImpl reactHostImpl, String str, a0 a0Var, ReactInstance reactInstance) {
        p026bb.n.g(reactInstance, "reactInstance");
        reactHostImpl.p1(str, "Execute");
        reactInstance.B(a0Var);
        return D.f10906a;
    }

    private final void E1(String method, ReactInstance reactInstance) {
        p1(method, "Stopping all React Native surfaces");
        synchronized (this.attachedSurfaces) {
            try {
                for (a0 a0Var : this.attachedSurfaces) {
                    reactInstance.C(a0Var);
                    a0Var.e();
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final n G0(final String reason, Exception ex) {
        final String str = "getOrCreateDestroyTask()";
        o1("getOrCreateDestroyTask()");
        t1("getOrCreateDestroyTask()", reason, ex);
        n nVar = this.destroyTask;
        if (nVar != null) {
            return nVar;
        }
        final Function2 function2P0 = p0("Destroy", "getOrCreateDestroyTask()", reason);
        p1("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        n nVarM = n.m(((n) this.createReactInstanceTaskRef.b()).o(new p120i6.a() { // from class: h6.l
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.H0(this.f37268a, str, function2P0, reason, nVar2);
            }
        }, this.uiExecutor).o(new p120i6.a() { // from class: h6.m
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.I0(function2P0, this, str, nVar2);
            }
        }, this.bgExecutor).o(new p120i6.a() { // from class: h6.n
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.J0(function2P0, this, str, reason, nVar2);
            }
        }, this.uiExecutor).o(new p120i6.a() { // from class: h6.o
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.K0(function2P0, this, str, nVar2);
            }
        }, this.bgExecutor), new p120i6.a() { // from class: h6.p
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.L0(this.f37282a, str, reason, nVar2);
            }
        }, null, 2, null);
        this.destroyTask = nVarM;
        return nVarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D G1(ReactHostImpl reactHostImpl, String str, a0 a0Var, ReactInstance reactInstance) {
        p026bb.n.g(reactInstance, "reactInstance");
        reactHostImpl.p1(str, "Execute");
        reactInstance.C(a0Var);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n H0(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, n nVar) {
        ReactHostImpl reactHostImpl2;
        String str3;
        p026bb.n.g(nVar, "task");
        reactHostImpl.p1(str, "Starting React Native destruction");
        ReactInstance reactInstance = (ReactInstance) function2.w(nVar, "1: Starting destroy");
        reactHostImpl.H1(reactInstance);
        if (reactHostImpl.hostInvalidated) {
            ReactHostInspectorTarget reactHostInspectorTarget = reactHostImpl.reactHostInspectorTarget;
            if (reactHostInspectorTarget != null) {
                reactHostInspectorTarget.close();
            }
            reactHostImpl.reactHostInspectorTarget = null;
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.p1(str, "DevSupportManager cleanup");
            reactHostImpl.getDevSupportManager().m();
        }
        C2481b c2481b = (C2481b) reactHostImpl.bridgelessReactContextRef.c();
        if (c2481b == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            u1(reactHostImpl2, str3, "ReactContext is null. Destroy reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.p1(str3, "Move ReactHost to onHostDestroy()");
        reactHostImpl2.reactLifecycleStateManager.b(c2481b);
        return n.f37698g.r(reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n I0(Function2 function2, ReactHostImpl reactHostImpl, String str, n nVar) {
        p026bb.n.g(nVar, "task");
        ReactInstance reactInstance = (ReactInstance) function2.w(nVar, "2: Stopping surfaces");
        if (reactInstance == null) {
            u1(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return nVar;
        }
        reactHostImpl.E1(str, reactInstance);
        synchronized (reactHostImpl.attachedSurfaces) {
            reactHostImpl.attachedSurfaces.clear();
            D d10 = D.f10906a;
        }
        return nVar;
    }

    private final n I1() {
        return J1(0, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n J0(Function2 function2, ReactHostImpl reactHostImpl, String str, String str2, n nVar) {
        ReactHostImpl reactHostImpl2;
        String str3;
        p026bb.n.g(nVar, "task");
        function2.w(nVar, "3: Destroying ReactContext");
        Iterator it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            ((p012ab.a) it.next()).invoke();
        }
        C2481b c2481b = (C2481b) reactHostImpl.bridgelessReactContextRef.c();
        if (c2481b == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            u1(reactHostImpl2, str3, "ReactContext is null. Destroy reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.p1(str3, "Destroying MemoryPressureRouter");
        reactHostImpl2.getMemoryPressureRouter().b(reactHostImpl2.context);
        if (c2481b != null) {
            reactHostImpl2.p1(str3, "Resetting ReactContext ref");
            reactHostImpl2.bridgelessReactContextRef.e();
            reactHostImpl2.p1(str3, "Destroying ReactContext");
            c2481b.destroy();
        }
        reactHostImpl2.A1(null);
        p344y6.c.b();
        return nVar;
    }

    private final n J1(final int tryNum, final int maxTries) {
        n nVar = this.reloadTask;
        if (nVar != null) {
            p1("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return nVar;
        }
        n nVar2 = this.destroyTask;
        if (nVar2 != null) {
            if (tryNum < maxTries) {
                p1("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + tryNum + ").");
                return nVar2.B(new p120i6.a() { // from class: h6.t
                    @Override // p120i6.a
                    public final Object a(n nVar3) {
                        return ReactHostImpl.K1(this.f37294a, tryNum, maxTries, nVar3);
                    }
                }, this.bgExecutor);
            }
            u1(this, "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null, 4, null);
        }
        return R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n K0(Function2 function2, ReactHostImpl reactHostImpl, String str, n nVar) {
        ReactHostImpl reactHostImpl2;
        String str2;
        p026bb.n.g(nVar, "task");
        ReactInstance reactInstance = (ReactInstance) function2.w(nVar, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            u1(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.p1(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.p1(str2, "Destroying ReactInstance");
            reactInstance.n();
        }
        reactHostImpl2.p1(str2, "Resetting start task ref");
        reactHostImpl2.startTask = null;
        reactHostImpl2.p1(str2, "Resetting destroy task ref");
        reactHostImpl2.destroyTask = null;
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n K1(ReactHostImpl reactHostImpl, int i10, int i11, n nVar) {
        p026bb.n.g(nVar, "it");
        return reactHostImpl.J1(i10 + 1, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void L0(ReactHostImpl reactHostImpl, String str, String str2, n nVar) {
        p026bb.n.g(nVar, "task");
        if (nVar.v()) {
            Exception excR = nVar.r();
            if (excR == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.t1(str, "React destruction failed. ReactInstance task faulted. Fault reason: " + excR.getMessage() + ". Destroy reason: " + str2, nVar.r());
        }
        if (!nVar.t()) {
            return null;
        }
        u1(reactHostImpl, str, "React destruction failed. ReactInstance task cancelled. Destroy reason: " + str2, null, 4, null);
        return null;
    }

    private final C2481b M0() {
        final String str = "getOrCreateReactContext()";
        return (C2481b) this.bridgelessReactContextRef.d(new com.facebook.react.runtime.a.InterfaceC0409a() { // from class: h6.E
            @Override // com.facebook.react.runtime.a.InterfaceC0409a
            public final Object get() {
                return ReactHostImpl.N0(this.f37186a, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2481b N0(ReactHostImpl reactHostImpl, String str) {
        reactHostImpl.p1(str, "Creating BridgelessReactContext");
        return new C2481b(reactHostImpl.context, reactHostImpl);
    }

    private final n P0() {
        return n.f37698g.h(new Callable() { // from class: h6.P
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.Q0(this.f37211a);
            }
        }, this.bgExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n Q0(ReactHostImpl reactHostImpl) {
        return reactHostImpl.I1();
    }

    private final n R0() {
        final String str = "getOrCreateReactInstanceTask()";
        o1("getOrCreateReactInstanceTask()");
        return (n) this.createReactInstanceTaskRef.d(new com.facebook.react.runtime.a.InterfaceC0409a() { // from class: h6.u
            @Override // com.facebook.react.runtime.a.InterfaceC0409a
            public final Object get() {
                return ReactHostImpl.S0(this.f37297a, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n S0(final ReactHostImpl reactHostImpl, final String str) {
        reactHostImpl.p1(str, "Start");
        A5.a.b(!reactHostImpl.hostInvalidated, "Cannot start a new ReactInstance on an invalidated ReactHost");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
        n nVarY = reactHostImpl.z0().y(new p120i6.a() { // from class: h6.x
            @Override // p120i6.a
            public final Object a(n nVar) {
                return ReactHostImpl.T0(this.f37306a, str, nVar);
            }
        }, reactHostImpl.bgExecutor);
        nVarY.y(new d(new Function1() { // from class: h6.y
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return ReactHostImpl.W0(this.f37308q, str, (n) obj);
            }
        }), reactHostImpl.uiExecutor);
        return n.z(nVarY, new p120i6.a() { // from class: h6.z
            @Override // p120i6.a
            public final Object a(n nVar) {
                return ReactHostImpl.X0(nVar);
            }
        }, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b T0(final ReactHostImpl reactHostImpl, String str, n nVar) {
        p026bb.n.g(nVar, "task");
        Object objS = nVar.s();
        if (objS == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C2481b c2481bM0 = reactHostImpl.M0();
        c2481bM0.setJSExceptionHandler(reactHostImpl.getDevSupportManager());
        reactHostImpl.p1(str, "Creating ReactInstance");
        ReactInstance reactInstance = new ReactInstance(c2481bM0, reactHostImpl.reactHostDelegate, reactHostImpl.componentFactory, reactHostImpl.getDevSupportManager(), new QueueThreadExceptionHandler() { // from class: h6.B
            @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
            public final void handleException(Exception exc) {
                ReactHostImpl.U0(this.f37182a, exc);
            }
        }, reactHostImpl.useDevSupport, reactHostImpl.O0());
        reactHostImpl.reactInstance = reactInstance;
        MemoryPressureListener memoryPressureListenerM0 = reactHostImpl.m0(reactInstance);
        reactHostImpl.memoryPressureListener = memoryPressureListenerM0;
        reactHostImpl.getMemoryPressureRouter().a(memoryPressureListenerM0);
        reactInstance.x();
        reactHostImpl.p1(str, "Loading JS Bundle");
        reactInstance.z((JSBundleLoader) objS);
        reactHostImpl.p1(str, "Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)");
        reactHostImpl.getDevSupportManager().w(c2481bM0);
        c2481bM0.runOnJSQueueThread(new Runnable() { // from class: h6.D
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.V0();
            }
        });
        return new b(reactInstance, c2481bM0, reactHostImpl.reloadTask != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(ReactHostImpl reactHostImpl, Exception exc) {
        p026bb.n.g(exc, "e");
        reactHostImpl.i1(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0() {
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactInstance W0(ReactHostImpl reactHostImpl, String str, n nVar) {
        p026bb.n.g(nVar, "task");
        Object objS = nVar.s();
        if (objS == null) {
            throw new IllegalStateException("Required value was null.");
        }
        b bVar = (b) objS;
        ReactInstance reactInstanceB = bVar.b();
        ReactContext reactContextA = bVar.a();
        boolean zC = bVar.c();
        boolean z10 = reactHostImpl.reactLifecycleStateManager.a() == LifecycleState.RESUMED;
        if (!zC || z10) {
            reactHostImpl.reactLifecycleStateManager.e(reactContextA, reactHostImpl.v0());
        } else {
            reactHostImpl.reactLifecycleStateManager.d(reactContextA, reactHostImpl.v0());
        }
        reactHostImpl.p1(str, "Executing ReactInstanceEventListeners");
        Iterator it = reactHostImpl.reactInstanceEventListeners.iterator();
        while (it.hasNext()) {
            ((A) it.next()).a(reactContextA);
        }
        return reactInstanceB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(ReactHostImpl reactHostImpl) {
        UiThreadUtil.assertOnUiThread();
        Z5.a aVar = reactHostImpl.defaultHardwareBackBtnHandler;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactInstance X0(n nVar) {
        p026bb.n.g(nVar, "task");
        Object objS = nVar.s();
        if (objS != null) {
            return ((b) objS).b();
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(ReactHostImpl reactHostImpl, String str, o oVar, boolean z10) {
        reactHostImpl.p1(str, "Async result = " + z10);
        oVar.d(Boolean.valueOf(z10));
    }

    private final n Y0(final String reason) {
        final String str = "getOrCreateReloadTask()";
        o1("getOrCreateReloadTask()");
        u1(this, "getOrCreateReloadTask()", reason, null, 4, null);
        n nVar = this.reloadTask;
        if (nVar != null) {
            return nVar;
        }
        final Function2 function2P0 = p0("Reload", "getOrCreateReloadTask()", reason);
        p1("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        n nVarO = ((n) this.createReactInstanceTaskRef.b()).o(new p120i6.a() { // from class: h6.Q
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.Z0(this.f37212a, str, function2P0, reason, nVar2);
            }
        }, this.uiExecutor).o(new p120i6.a() { // from class: h6.S
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.a1(function2P0, this, str, nVar2);
            }
        }, this.bgExecutor).o(new p120i6.a() { // from class: h6.h
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.b1(function2P0, this, str, nVar2);
            }
        }, this.uiExecutor).o(new p120i6.a() { // from class: h6.i
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.c1(function2P0, this, str, nVar2);
            }
        }, this.bgExecutor).o(new p120i6.a() { // from class: h6.j
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.d1(function2P0, this, str, nVar2);
            }
        }, this.bgExecutor).o(new p120i6.a() { // from class: h6.k
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.e1(this.f37265a, str, reason, nVar2);
            }
        }, this.bgExecutor);
        this.reloadTask = nVarO;
        return nVarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n Z(ReactHostImpl reactHostImpl, n nVar) {
        p026bb.n.g(nVar, "task");
        Object objS = nVar.s();
        if (objS != null) {
            return ((Boolean) objS).booleanValue() ? reactHostImpl.n1() : n.f37698g.r(reactHostImpl.reactHostDelegate.getJsBundleLoader());
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n Z0(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, n nVar) {
        ReactHostImpl reactHostImpl2;
        String str3;
        p026bb.n.g(nVar, "task");
        reactHostImpl.p1(str, "Starting React Native reload");
        ReactInstance reactInstance = (ReactInstance) function2.w(nVar, "1: Starting reload");
        reactHostImpl.H1(reactInstance);
        C2481b c2481b = (C2481b) reactHostImpl.bridgelessReactContextRef.c();
        if (c2481b == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            u1(reactHostImpl2, str3, "ReactContext is null. Reload reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        if (c2481b != null && reactHostImpl2.reactLifecycleStateManager.a() == LifecycleState.RESUMED) {
            reactHostImpl2.p1(str3, "Calling ReactContext.onHostPause()");
            c2481b.onHostPause();
        }
        return n.f37698g.r(reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n a1(Function2 function2, ReactHostImpl reactHostImpl, String str, n nVar) {
        p026bb.n.g(nVar, "task");
        ReactInstance reactInstance = (ReactInstance) function2.w(nVar, "2: Surface shutdown");
        if (reactInstance == null) {
            u1(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return nVar;
        }
        reactHostImpl.E1(str, reactInstance);
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n b1(Function2 function2, ReactHostImpl reactHostImpl, String str, n nVar) {
        p026bb.n.g(nVar, "task");
        function2.w(nVar, "3: Destroying ReactContext");
        Iterator it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            ((p012ab.a) it.next()).invoke();
        }
        MemoryPressureListener memoryPressureListener = reactHostImpl.memoryPressureListener;
        if (memoryPressureListener != null) {
            reactHostImpl.p1(str, "Removing memory pressure listener");
            reactHostImpl.getMemoryPressureRouter().d(memoryPressureListener);
        }
        C2481b c2481b = (C2481b) reactHostImpl.bridgelessReactContextRef.c();
        if (c2481b != null) {
            reactHostImpl.p1(str, "Resetting ReactContext ref");
            reactHostImpl.bridgelessReactContextRef.e();
            reactHostImpl.p1(str, "Destroying ReactContext");
            c2481b.destroy();
        }
        if (reactHostImpl.useDevSupport && c2481b != null) {
            reactHostImpl.p1(str, "Calling DevSupportManager.onReactInstanceDestroyed(reactContext)");
            reactHostImpl.getDevSupportManager().C(c2481b);
        }
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n c1(Function2 function2, ReactHostImpl reactHostImpl, String str, n nVar) {
        ReactHostImpl reactHostImpl2;
        String str2;
        p026bb.n.g(nVar, "task");
        ReactInstance reactInstance = (ReactInstance) function2.w(nVar, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            u1(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.p1(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.p1(str2, "Destroying ReactInstance");
            reactInstance.n();
        }
        reactHostImpl2.p1(str2, "Resetting start task ref");
        reactHostImpl2.startTask = null;
        return reactHostImpl2.R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n d1(Function2 function2, ReactHostImpl reactHostImpl, String str, n nVar) {
        p026bb.n.g(nVar, "task");
        ReactInstance reactInstance = (ReactInstance) function2.w(nVar, "5: Restarting surfaces");
        if (reactInstance == null) {
            u1(reactHostImpl, str, "Skipping surface restart: ReactInstance null", null, 4, null);
            return nVar;
        }
        reactHostImpl.B1(str, reactInstance);
        return nVar;
    }

    private final n e0(final String callingMethod, Executor executor, final Function1 runnable) {
        return n.m(P0().y(new p120i6.a() { // from class: h6.C
            @Override // p120i6.a
            public final Object a(n nVar) {
                return ReactHostImpl.f0(this.f37183a, callingMethod, runnable, nVar);
            }
        }, executor), new p120i6.a() { // from class: h6.L
            @Override // p120i6.a
            public final Object a(n nVar) {
                return ReactHostImpl.g0(this.f37204a, nVar);
            }
        }, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n e1(ReactHostImpl reactHostImpl, String str, String str2, n nVar) {
        ReactHostImpl reactHostImpl2;
        String str3;
        p026bb.n.g(nVar, "task");
        if (nVar.v()) {
            Exception excR = nVar.r();
            if (excR == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.t1(str, "Error during reload. ReactInstance task faulted. Fault reason: " + excR.getMessage() + ". Reload reason: " + str2, nVar.r());
        }
        if (nVar.t()) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            u1(reactHostImpl2, str3, "Error during reload. ReactInstance task cancelled. Reload reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.p1(str3, "Resetting reload task ref");
        reactHostImpl2.reloadTask = null;
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void f0(ReactHostImpl reactHostImpl, String str, Function1 function1, n nVar) {
        p026bb.n.g(nVar, "task");
        ReactInstance reactInstance = (ReactInstance) nVar.s();
        if (reactInstance != null) {
            function1.c(reactInstance);
            return null;
        }
        u1(reactHostImpl, "callAfterGetOrCreateReactInstance(" + str + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void g0(ReactHostImpl reactHostImpl, n nVar) {
        p026bb.n.g(nVar, "task");
        if (!nVar.v()) {
            return null;
        }
        Exception excR = nVar.r();
        if (excR == null) {
            throw new IllegalStateException("Required value was null.");
        }
        reactHostImpl.i1(excR);
        return null;
    }

    private final Map<String, String> getHostMetadata() {
        return com.facebook.react.modules.systeminfo.a.f(this.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D i0(String str, String str2, NativeArray nativeArray, ReactInstance reactInstance) {
        p026bb.n.g(reactInstance, "reactInstance");
        reactInstance.callFunctionOnModule(str, str2, nativeArray);
        return D.f10906a;
    }

    private final n j0(final String callingMethod, Executor executor, final Function1 runnable) {
        return ((n) this.createReactInstanceTaskRef.a()).y(new p120i6.a() { // from class: h6.v
            @Override // p120i6.a
            public final Object a(n nVar) {
                return ReactHostImpl.l0(this.f37299a, callingMethod, runnable, nVar);
            }
        }, executor);
    }

    static /* synthetic */ n k0(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = n.f37699h;
        }
        return reactHostImpl.j0(str, executor, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean l0(ReactHostImpl reactHostImpl, String str, Function1 function1, n nVar) {
        boolean z10;
        p026bb.n.g(nVar, "task");
        ReactInstance reactInstance = (ReactInstance) nVar.s();
        if (reactInstance == null) {
            u1(reactHostImpl, "callWithExistingReactInstance(" + str + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
            z10 = false;
        } else {
            function1.c(reactInstance);
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    private final n l1() {
        final String str = "isMetroRunning()";
        o1("isMetroRunning()");
        final o oVar = new o();
        getDevSupportManager().y(new g() { // from class: h6.G
            @Override // M5.g
            public final void a(boolean z10) {
                ReactHostImpl.Y(this.f37190a, str, oVar, z10);
            }
        });
        return oVar.a();
    }

    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        L5.a.a(url, listener);
    }

    private final MemoryPressureListener m0(ReactInstance reactInstance) {
        final WeakReference weakReference = new WeakReference(reactInstance);
        return new MemoryPressureListener() { // from class: h6.F
            @Override // com.facebook.react.bridge.MemoryPressureListener
            public final void handleMemoryPressure(int i10) {
                ReactHostImpl.n0(this.f37188a, weakReference, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(ReactHostImpl reactHostImpl, final WeakReference weakReference, final int i10) {
        reactHostImpl.bgExecutor.execute(new Runnable() { // from class: h6.J
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.o0(weakReference, i10);
            }
        });
    }

    private final n n1() {
        o1("loadJSBundleFromMetro()");
        o oVar = new o();
        M5.e devSupportManager = getDevSupportManager();
        p026bb.n.e(devSupportManager, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
        O o10 = (O) devSupportManager;
        C2065t c2065tF0 = o10.f0();
        String strG0 = o10.g0();
        if (strG0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String strQ = c2065tF0.q(strG0);
        o10.p0(strQ, new c("loadJSBundleFromMetro()", strQ, o10, oVar));
        return oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(WeakReference weakReference, int i10) {
        ReactInstance reactInstance = (ReactInstance) weakReference.get();
        if (reactInstance != null) {
            reactInstance.v(i10);
        }
    }

    private final void o1(String method) {
        this.bridgelessReactStateTracker.a("ReactHost{" + this.id + "}." + method);
    }

    private final Function2 p0(final String tag, final String method, final String reason) {
        return new Function2() { // from class: h6.w
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return ReactHostImpl.q0(this.f37302q, tag, reason, method, (n) obj, (String) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p1(String method, String message) {
        this.bridgelessReactStateTracker.a("ReactHost{" + this.id + "}." + method + ": " + message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactInstance q0(ReactHostImpl reactHostImpl, String str, String str2, String str3, n nVar, String str4) {
        p026bb.n.g(nVar, "task");
        p026bb.n.g(str4, "stage");
        ReactInstance reactInstance = (ReactInstance) nVar.s();
        ReactInstance reactInstance2 = reactHostImpl.reactInstance;
        String str5 = "Stage: " + str4;
        String str6 = str + " reason: " + str2;
        if (nVar.v()) {
            Exception excR = nVar.r();
            if (excR == null) {
                throw new IllegalStateException("Required value was null.");
            }
            u1(reactHostImpl, str3, str + ": ReactInstance task faulted. " + str5 + ". " + ("Fault reason: " + excR.getMessage()) + ". " + str6, null, 4, null);
            return reactInstance2;
        }
        if (nVar.t()) {
            u1(reactHostImpl, str3, str + ": ReactInstance task cancelled. " + str5 + ". " + str6, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance == null) {
            u1(reactHostImpl, str3, str + ": ReactInstance task returned null. " + str5 + ". " + str6, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance2 != null && !p026bb.n.c(reactInstance, reactInstance2)) {
            u1(reactHostImpl, str3, str + ": Detected two different ReactInstances. Returning old. " + str5 + ". " + str6, null, 4, null);
        }
        return reactInstance;
    }

    private final void q1(boolean enabled) {
        if (this.useDevSupport) {
            getDevSupportManager().q(enabled);
        }
    }

    private final void r1(ReactContext currentContext) {
        this.reactLifecycleStateManager.b(currentContext);
        A1(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n s0(final ReactHostImpl reactHostImpl, final String str, final Exception exc) {
        n nVar = reactHostImpl.reloadTask;
        if (nVar == null) {
            return reactHostImpl.G0(str, exc);
        }
        reactHostImpl.p1("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
        return nVar.o(new p120i6.a() { // from class: h6.s
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.t0(this.f37291a, str, exc, nVar2);
            }
        }, reactHostImpl.bgExecutor);
    }

    private final void setPausedInDebuggerMessage(String message) {
        if (message == null) {
            getDevSupportManager().f();
        } else {
            getDevSupportManager().h(message, new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n t0(ReactHostImpl reactHostImpl, String str, Exception exc, n nVar) {
        p026bb.n.g(nVar, "it");
        return reactHostImpl.G0(str, exc);
    }

    private final void t1(String callingMethod, String message, Throwable throwable) {
        String str = "raiseSoftException(" + callingMethod + ")";
        p1(str, message);
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(str + ": " + message, throwable));
    }

    static /* synthetic */ void u1(ReactHostImpl reactHostImpl, String str, String str2, Throwable th, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            th = null;
        }
        reactHostImpl.t1(str, str2, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D w1(ReactHostImpl reactHostImpl, String str, int i10, String str2, Callback callback, ReactInstance reactInstance) {
        p026bb.n.g(reactInstance, "reactInstance");
        reactHostImpl.p1(str, "Execute");
        reactInstance.A(i10, str2);
        if (callback == null) {
            throw new IllegalStateException("Required value was null.");
        }
        callback.invoke(new Object[0]);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    public static final n x1(final ReactHostImpl reactHostImpl, final String str) {
        n nVarY0;
        n nVar = reactHostImpl.destroyTask;
        if (nVar != null) {
            reactHostImpl.p1("reload()", "Waiting for destroy to finish, before reloading React Native.");
            nVarY0 = nVar.o(new p120i6.a() { // from class: h6.M
                @Override // p120i6.a
                public final Object a(n nVar2) {
                    return ReactHostImpl.y1(this.f37205a, str, nVar2);
                }
            }, reactHostImpl.bgExecutor);
            if (nVarY0 == null) {
                nVarY0 = reactHostImpl.Y0(str);
            }
        } else {
            nVarY0 = reactHostImpl.Y0(str);
        }
        return nVarY0.w().o(new p120i6.a() { // from class: h6.N
            @Override // p120i6.a
            public final Object a(n nVar2) {
                return ReactHostImpl.z1(this.f37207a, nVar2);
            }
        }, reactHostImpl.bgExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n y1(ReactHostImpl reactHostImpl, String str, n nVar) {
        p026bb.n.g(nVar, "it");
        return reactHostImpl.Y0(str);
    }

    private final n z0() {
        o1("getJSBundleLoader()");
        if (this.useDevSupport && this.allowPackagerServerAccess) {
            return l1().B(new p120i6.a() { // from class: h6.A
                @Override // p120i6.a
                public final Object a(n nVar) {
                    return ReactHostImpl.Z(this.f37181a, nVar);
                }
            }, this.bgExecutor);
        }
        if (I5.a.f7553b) {
            p146k4.a.b("ReactHost", "Packager server access is disabled in this environment");
        }
        try {
            return n.f37698g.r(this.reactHostDelegate.getJsBundleLoader());
        } catch (Exception e10) {
            return n.f37698g.q(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n z1(ReactHostImpl reactHostImpl, n nVar) {
        p026bb.n.g(nVar, "task");
        if (!nVar.v()) {
            return nVar;
        }
        Exception excR = nVar.r();
        if (excR == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.getDevSupportManager().handleException(excR);
        } else {
            reactHostImpl.reactHostDelegate.e(excR);
        }
        return reactHostImpl.G0("Reload failed", excR);
    }

    public final CallInvokerHolder A0() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        u1(this, "getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null, 4, null);
        return null;
    }

    public final Activity B0() {
        WeakReference weakReference = (WeakReference) this.lastUsedActivityRef.get();
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public ComponentCallbacks2C2075h getMemoryPressureRouter() {
        return this.memoryPressureRouter;
    }

    public final N5.a C1(final a0 surface) {
        p026bb.n.g(surface, "surface");
        final String str = "startSurface(surfaceId = " + surface.l() + ")";
        p1(str, "Schedule");
        d0(surface);
        return e0(str, this.bgExecutor, new Function1() { // from class: h6.r
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return ReactHostImpl.D1(this.f37288q, str, surface, (ReactInstance) obj);
            }
        });
    }

    public final NativeModule D0(Class nativeModuleInterface) {
        p026bb.n.g(nativeModuleInterface, "nativeModuleInterface");
        if (!I5.a.f7557f && p026bb.n.c(nativeModuleInterface, UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new ReactNoCrashBridgeNotAllowedSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.r(nativeModuleInterface);
        }
        return null;
    }

    public final NativeModule E0(String nativeModuleName) {
        p026bb.n.g(nativeModuleName, "nativeModuleName");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.s(nativeModuleName);
        }
        return null;
    }

    public final Collection F0() {
        Collection collectionT;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (collectionT = reactInstance.t()) == null) ? AbstractC1199u.l() : collectionT;
    }

    public final N5.a F1(final a0 surface) {
        p026bb.n.g(surface, "surface");
        final String str = "stopSurface(surfaceId = " + surface.l() + ")";
        p1(str, "Schedule");
        u0(surface);
        return j0(str, this.bgExecutor, new Function1() { // from class: h6.q
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return ReactHostImpl.G1(this.f37285q, str, surface, (ReactInstance) obj);
            }
        }).w();
    }

    public final void H1(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.reactHostInspectorTarget;
                boolean z10 = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z10 = true;
                }
                A5.a.b(z10, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    public final ReactHostInspectorTarget O0() {
        if (this.reactHostInspectorTarget == null && InspectorFlags.getFuseboxEnabled()) {
            this.reactHostInspectorTarget = new ReactHostInspectorTarget(this);
        }
        return this.reactHostInspectorTarget;
    }

    public void c0(A listener) {
        p026bb.n.g(listener, "listener");
        this.reactInstanceEventListeners.add(listener);
    }

    @Override // com.facebook.react.InterfaceC2147z
    public N5.a d(final String reason) {
        p026bb.n.g(reason, "reason");
        return n.f37698g.h(new Callable() { // from class: h6.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.x1(this.f37254a, reason);
            }
        }, this.bgExecutor);
    }

    public final void d0(a0 surface) {
        p026bb.n.g(surface, "surface");
        o1("attachSurface(surfaceId = " + surface.l() + ")");
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.add(surface);
        }
    }

    @Override // com.facebook.react.InterfaceC2147z
    public boolean e() {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance == null || (deviceEventManagerModule = (DeviceEventManagerModule) reactInstance.r(DeviceEventManagerModule.class)) == null) {
            return false;
        }
        deviceEventManagerModule.emitHardwareBackPressed();
        return true;
    }

    @Override // com.facebook.react.InterfaceC2147z
    public O5.a f(Context context, String moduleName, Bundle initialProps) {
        p026bb.n.g(context, "context");
        p026bb.n.g(moduleName, "moduleName");
        a0 a0Var = new a0(context, moduleName, initialProps);
        b0 b0Var = new b0(context, a0Var);
        b0Var.setShouldLogContentAppeared(true);
        a0Var.d(b0Var);
        a0Var.c(this);
        return a0Var;
    }

    public ReactQueueConfiguration f1() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getReactQueueConfiguration();
        }
        return null;
    }

    @Override // com.facebook.react.InterfaceC2147z
    /* JADX INFO: renamed from: g, reason: from getter */
    public M5.e getDevSupportManager() {
        return this.devSupportManager;
    }

    public final RuntimeExecutor g1() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getBufferedRuntimeExecutor();
        }
        u1(this, "getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready", null, 4, null);
        return null;
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void h(Context context) {
        p026bb.n.g(context, "context");
        ReactContext reactContextI = i();
        if (reactContextI != null) {
            if (Q5.b.k()) {
                C2096e.f(reactContextI);
            }
            AppearanceModule appearanceModule = (AppearanceModule) reactContextI.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(context);
            }
        }
    }

    public final n h0(final String moduleName, final String methodName, final NativeArray args) {
        p026bb.n.g(moduleName, "moduleName");
        p026bb.n.g(methodName, "methodName");
        p026bb.n.g(args, "args");
        return k0(this, "callFunctionOnModule(\"" + moduleName + "\", \"" + methodName + "\")", null, new Function1() { // from class: h6.H
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return ReactHostImpl.i0(moduleName, methodName, args, (ReactInstance) obj);
            }
        }, 2, null);
    }

    public final FabricUIManager h1() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getFabricUIManager();
        }
        return null;
    }

    @Override // com.facebook.react.InterfaceC2147z
    public ReactContext i() {
        return (ReactContext) this.bridgelessReactContextRef.c();
    }

    public final void i1(Exception e10) {
        p026bb.n.g(e10, "e");
        String str = "handleHostException(message = \"" + e10.getMessage() + "\")";
        o1(str);
        if (this.useDevSupport) {
            getDevSupportManager().handleException(e10);
        } else {
            this.reactHostDelegate.e(e10);
        }
        r0(str, e10);
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void j(Activity activity) {
        o1("onHostPause(activity)");
        Activity activityV0 = v0();
        if (activityV0 != null) {
            String simpleName = activityV0.getClass().getSimpleName();
            String simpleName2 = activity == null ? "null" : activity.getClass().getSimpleName();
            A5.a.b(activity == activityV0, "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + simpleName + " Paused activity: " + simpleName2);
        }
        q1(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.c(i(), activityV0);
    }

    public final boolean j1(Class nativeModuleInterface) {
        p026bb.n.g(nativeModuleInterface, "nativeModuleInterface");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.w(nativeModuleInterface);
        }
        return false;
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void k(Activity activity, Z5.a defaultBackButtonImpl) {
        this.defaultHardwareBackBtnHandler = defaultBackButtonImpl;
        s1(activity);
    }

    public final boolean k1() {
        return this.reactInstance != null;
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void l(Activity activity) {
        o1("onHostDestroy(activity)");
        if (v0() == activity) {
            q1(false);
            r1(i());
        }
    }

    @Override // com.facebook.react.InterfaceC2147z
    public LifecycleState m() {
        return this.reactLifecycleStateManager.a();
    }

    public final boolean m1(String moduleName) {
        boolean z10;
        p026bb.n.g(moduleName, "moduleName");
        synchronized (this.attachedSurfaces) {
            try {
                Set set = this.attachedSurfaces;
                z10 = false;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (p026bb.n.c(((a0) it.next()).i(), moduleName)) {
                            z10 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void n(Activity activity) {
        o1("onUserLeaveHint(activity)");
        ReactContext reactContextI = i();
        if (reactContextI != null) {
            reactContextI.onUserLeaveHint(activity);
        }
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        p026bb.n.g(activity, "activity");
        String str = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + requestCode + "\", resultCode = \"" + resultCode + "\", data = \"" + data + "\")";
        ReactContext reactContextI = i();
        if (reactContextI != null) {
            reactContextI.onActivityResult(activity, requestCode, resultCode, data);
        } else {
            u1(this, str, "Tried to access onActivityResult while context is not ready", null, 4, null);
        }
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void onNewIntent(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        p026bb.n.g(intent, "intent");
        ReactContext reactContextI = i();
        if (reactContextI == null) {
            u1(this, "onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready", null, 4, null);
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && ((p026bb.n.c("android.intent.action.VIEW", action) || p026bb.n.c("android.nfc.action.NDEF_DISCOVERED", action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextI.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextI.onNewIntent(v0(), intent);
    }

    @Override // com.facebook.react.InterfaceC2147z
    public void onWindowFocusChange(boolean hasFocus) {
        ReactContext reactContextI = i();
        if (reactContextI != null) {
            reactContextI.onWindowFocusChange(hasFocus);
            return;
        }
        u1(this, "onWindowFocusChange(hasFocus = \"" + hasFocus + "\")", "Tried to access onWindowFocusChange while context is not ready", null, 4, null);
    }

    public N5.a r0(final String reason, final Exception ex) {
        p026bb.n.g(reason, "reason");
        return n.f37698g.h(new Callable() { // from class: h6.O
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.s0(this.f37208a, reason, ex);
            }
        }, this.bgExecutor);
    }

    public void s1(Activity activity) {
        o1("onHostResume(activity)");
        A1(activity);
        q1(true);
        this.reactLifecycleStateManager.d(i(), activity);
    }

    public final void u0(a0 surface) {
        p026bb.n.g(surface, "surface");
        o1("detachSurface(surfaceId = " + surface.l() + ")");
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.remove(surface);
        }
    }

    public final Activity v0() {
        return (Activity) this.activity.get();
    }

    public final n v1(final int segmentId, final String path, final Callback callback) {
        p026bb.n.g(path, "path");
        final String str = "registerSegment(segmentId = \"" + segmentId + "\", path = \"" + path + "\")";
        p1(str, "Schedule");
        return k0(this, str, null, new Function1() { // from class: h6.I
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return ReactHostImpl.w1(this.f37196q, str, segmentId, path, callback, (ReactInstance) obj);
            }
        }, 2, null);
    }

    public final Z5.a w0() {
        return new Z5.a() { // from class: h6.K
            @Override // Z5.a
            public final void b() {
                ReactHostImpl.X(this.f37203q);
            }
        };
    }

    public final EventDispatcher x0() {
        EventDispatcher eventDispatcherO;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (eventDispatcherO = reactInstance.o()) == null) ? p218p6.b.f41071q : eventDispatcherO;
    }

    public final JavaScriptContextHolder y0() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJavaScriptContextHolder();
        }
        return null;
    }

    public /* synthetic */ ReactHostImpl(Context context, InterfaceC2485f interfaceC2485f, ComponentFactory componentFactory, Executor executor, Executor executor2, boolean z10, boolean z11, S s10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, interfaceC2485f, componentFactory, (i10 & 8) != 0 ? Executors.newSingleThreadExecutor() : executor, (i10 & 16) != 0 ? n.f37700i : executor2, z10, z11, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? null : s10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReactHostImpl(Context context, InterfaceC2485f interfaceC2485f, ComponentFactory componentFactory, boolean z10, boolean z11) {
        p026bb.n.g(context, "context");
        p026bb.n.g(interfaceC2485f, "delegate");
        p026bb.n.g(componentFactory, "componentFactory");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        p026bb.n.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(context, interfaceC2485f, componentFactory, executorServiceNewSingleThreadExecutor, n.f37700i, z10, z11, null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null);
    }
}
