package com.facebook.react.modules.image;

import Ma.D;
import T5.a;
import android.net.Uri;
import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.image.f;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import p026bb.n;
import p133j5.C2581t;

/* JADX INFO: loaded from: classes2.dex */
@a(name = "ImageLoader")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001AB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010!\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0014H\u0016¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u0014H\u0016¢\u0006\u0004\b0\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00108R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b9\u0010:R$\u0010\u000b\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/facebook/react/modules/image/ImageLoaderModule;", "Lcom/facebook/fbreact/specs/NativeImageLoaderAndroidSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "callerContext", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/Object;)V", "Lj5/t;", "imagePipeline", "Lcom/facebook/react/views/image/f;", "callerContextFactory", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lj5/t;Lcom/facebook/react/views/image/f;)V", "", "requestId", "Lt4/c;", "Ljava/lang/Void;", "request", "LMa/D;", "registerRequest", "(ILt4/c;)V", "removeRequest", "(I)Lt4/c;", "", "uriString", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "getSize", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "getSizeWithHeaders", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "", "requestIdAsDouble", "prefetchImage", "(Ljava/lang/String;DLcom/facebook/react/bridge/Promise;)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/ReadableArray;", "uris", "queryCache", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "onHostResume", "()V", "onHostPause", "onHostDestroy", "_imagePipeline", "Lj5/t;", "enqueuedRequestMonitor", "Ljava/lang/Object;", "Landroid/util/SparseArray;", "enqueuedRequests", "Landroid/util/SparseArray;", "Lcom/facebook/react/views/image/f;", "getCallerContext", "()Ljava/lang/Object;", "value", "getImagePipeline", "()Lj5/t;", "setImagePipeline", "(Lj5/t;)V", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ImageLoaderModule extends NativeImageLoaderAndroidSpec implements LifecycleEventListener {
    private static final String ERROR_GET_SIZE_FAILURE = "E_GET_SIZE_FAILURE";
    private static final String ERROR_INVALID_URI = "E_INVALID_URI";
    private static final String ERROR_PREFETCH_FAILURE = "E_PREFETCH_FAILURE";
    public static final String NAME = "ImageLoader";
    private C2581t _imagePipeline;
    private final Object callerContext;
    private f callerContextFactory;
    private final Object enqueuedRequestMonitor;
    private final SparseArray<p272t4.c> enqueuedRequests;

    public static final class b extends p272t4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f29715a;

        b(Promise promise) {
            this.f29715a = promise;
        }

        @Override // p272t4.b
        protected void e(p272t4.c cVar) {
            n.g(cVar, "dataSource");
            this.f29715a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, cVar.d());
        }

        @Override // p272t4.b
        protected void f(p272t4.c cVar) {
            n.g(cVar, "dataSource");
            if (cVar.c()) {
                p188n4.a aVar = (p188n4.a) cVar.a();
                if (aVar == null) {
                    this.f29715a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, "Failed to get the size of the image");
                    return;
                }
                try {
                    Object objM = aVar.M();
                    n.f(objM, "get(...)");
                    p203o5.e eVar = (p203o5.e) objM;
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    n.f(writableMapCreateMap, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put(Snapshot.WIDTH, eVar.getWidth());
                    readableMapBuilder.put(Snapshot.HEIGHT, eVar.getHeight());
                    this.f29715a.resolve(writableMapCreateMap);
                } catch (Exception e10) {
                    this.f29715a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, e10);
                } finally {
                    p188n4.a.E(aVar);
                }
            }
        }
    }

    public static final class c extends p272t4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f29716a;

        c(Promise promise) {
            this.f29716a = promise;
        }

        @Override // p272t4.b
        protected void e(p272t4.c cVar) {
            n.g(cVar, "dataSource");
            this.f29716a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, cVar.d());
        }

        @Override // p272t4.b
        protected void f(p272t4.c cVar) {
            n.g(cVar, "dataSource");
            if (cVar.c()) {
                p188n4.a aVar = (p188n4.a) cVar.a();
                if (aVar == null) {
                    this.f29716a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, "Failed to get the size of the image");
                    return;
                }
                try {
                    Object objM = aVar.M();
                    n.f(objM, "get(...)");
                    p203o5.e eVar = (p203o5.e) objM;
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    n.f(writableMapCreateMap, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put(Snapshot.WIDTH, eVar.getWidth());
                    readableMapBuilder.put(Snapshot.HEIGHT, eVar.getHeight());
                    this.f29716a.resolve(writableMapCreateMap);
                } catch (Exception e10) {
                    this.f29716a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, e10);
                } finally {
                    p188n4.a.E(aVar);
                }
            }
        }
    }

    public static final class d extends p272t4.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f29718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Promise f29719c;

        d(int i10, Promise promise) {
            this.f29718b = i10;
            this.f29719c = promise;
        }

        @Override // p272t4.b
        protected void e(p272t4.c cVar) {
            n.g(cVar, "dataSource");
            try {
                ImageLoaderModule.this.removeRequest(this.f29718b);
                this.f29719c.reject(ImageLoaderModule.ERROR_PREFETCH_FAILURE, cVar.d());
            } finally {
                cVar.close();
            }
        }

        @Override // p272t4.b
        protected void f(p272t4.c cVar) {
            n.g(cVar, "dataSource");
            if (cVar.c()) {
                try {
                    ImageLoaderModule.this.removeRequest(this.f29718b);
                    this.f29719c.resolve(Boolean.TRUE);
                } catch (Exception e10) {
                    this.f29719c.reject(ImageLoaderModule.ERROR_PREFETCH_FAILURE, e10);
                } finally {
                    cVar.close();
                }
            }
        }
    }

    public static final class e extends GuardedAsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f29720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageLoaderModule f29721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ReadableArray f29722c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Promise promise, ImageLoaderModule imageLoaderModule, ReadableArray readableArray, ReactApplicationContext reactApplicationContext) {
            super(reactApplicationContext);
            this.f29720a = promise;
            this.f29721b = imageLoaderModule;
            this.f29722c = readableArray;
            n.d(reactApplicationContext);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            n.g(voidArr, "params");
            ImageLoaderModule imageLoaderModule = this.f29721b;
            ReadableArray readableArray = this.f29722c;
            WritableMap writableMapCreateMap = Arguments.createMap();
            n.f(writableMapCreateMap, "createMap(...)");
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
            C2581t imagePipeline = imageLoaderModule.getImagePipeline();
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                String string = readableArray.getString(i10);
                if (string != null && string.length() != 0) {
                    Uri uri = Uri.parse(string);
                    if (imagePipeline.r(uri)) {
                        readableMapBuilder.put(string, "memory");
                    } else if (imagePipeline.s(uri)) {
                        readableMapBuilder.put(string, "disk");
                    }
                }
            }
            this.f29720a.resolve(writableMapCreateMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        n.g(reactApplicationContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = this;
    }

    private final Object getCallerContext() {
        return this.callerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2581t getImagePipeline() {
        C2581t c2581t = this._imagePipeline;
        if (c2581t != null) {
            return c2581t;
        }
        C2581t c2581tA = p342y4.d.a();
        n.f(c2581tA, "getImagePipeline(...)");
        return c2581tA;
    }

    private final void registerRequest(int requestId, p272t4.c request) {
        synchronized (this.enqueuedRequestMonitor) {
            this.enqueuedRequests.put(requestId, request);
            D d10 = D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p272t4.c removeRequest(int requestId) {
        p272t4.c cVar;
        synchronized (this.enqueuedRequestMonitor) {
            cVar = this.enqueuedRequests.get(requestId);
            this.enqueuedRequests.remove(requestId);
        }
        return cVar;
    }

    private final void setImagePipeline(C2581t c2581t) {
        this._imagePipeline = c2581t;
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void abortRequest(double requestId) {
        p272t4.c cVarRemoveRequest = removeRequest((int) requestId);
        if (cVarRemoveRequest != null) {
            cVarRemoveRequest.close();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSize(String uriString, Promise promise) {
        n.g(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        n.f(reactApplicationContext, "getReactApplicationContext(...)");
        p287u5.b bVarA = p287u5.c.x(new p344y6.a(reactApplicationContext, uriString, 0.0d, 0.0d, null, 28, null).f()).a();
        n.f(bVarA, "build(...)");
        getImagePipeline().k(bVarA, getCallerContext()).g(new b(promise), p104h4.a.b());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSizeWithHeaders(String uriString, ReadableMap headers, Promise promise) {
        n.g(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        n.f(reactApplicationContext, "getReactApplicationContext(...)");
        p287u5.c cVarX = p287u5.c.x(new p344y6.a(reactApplicationContext, uriString, 0.0d, 0.0d, null, 28, null).f());
        n.f(cVarX, "newBuilderWithSource(...)");
        getImagePipeline().k(d6.b.a.b(p050d6.b.f34297D, cVarX, headers, null, 4, null), getCallerContext()).g(new c(promise), p104h4.a.b());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        synchronized (this.enqueuedRequestMonitor) {
            try {
                int size = this.enqueuedRequests.size();
                for (int i10 = 0; i10 < size; i10++) {
                    p272t4.c cVarValueAt = this.enqueuedRequests.valueAt(i10);
                    n.f(cVarValueAt, "valueAt(...)");
                    cVarValueAt.close();
                }
                this.enqueuedRequests.clear();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void prefetchImage(String uriString, double requestIdAsDouble, Promise promise) {
        n.g(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        int i10 = (int) requestIdAsDouble;
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot prefetch an image for an empty URI");
            return;
        }
        p287u5.b bVarA = p287u5.c.x(Uri.parse(uriString)).a();
        n.f(bVarA, "build(...)");
        p272t4.c cVarY = getImagePipeline().y(bVarA, getCallerContext());
        d dVar = new d(i10, promise);
        registerRequest(i10, cVarY);
        cVarY.g(dVar, p104h4.a.b());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void queryCache(ReadableArray uris, Promise promise) {
        n.g(uris, "uris");
        n.g(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        new e(promise, this, uris, getReactApplicationContext()).executeOnExecutor(GuardedAsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, Object obj) {
        super(reactApplicationContext);
        n.g(reactApplicationContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, C2581t c2581t, f fVar) {
        super(reactApplicationContext);
        n.g(reactApplicationContext, "reactContext");
        n.g(c2581t, "imagePipeline");
        n.g(fVar, "callerContextFactory");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        setImagePipeline(c2581t);
        this.callerContext = null;
    }
}
