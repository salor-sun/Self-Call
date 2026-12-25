.class public final Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008/\n\u0002\u0010\u0006\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u0010\u0010\u0008\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u000b\u0010\u0006J\u0010\u0010\u000c\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u000c\u0010\u0006J\u0010\u0010\r\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u000e\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u000f\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0010\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0011\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0012\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0013\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0014\u0010\u0006J\u0010\u0010\u0015\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0015\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0016\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0017\u0010\u0006J\u0010\u0010\u0018\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0018\u0010\u0006J\u0010\u0010\u0019\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u0019\u0010\u0006J\u0010\u0010\u001a\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u001a\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u001b\u0010\u0006J\u0010\u0010\u001c\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u001c\u0010\u0006J\u0010\u0010\u001d\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u001d\u0010\u0006J\u0010\u0010\u001e\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u001e\u0010\u0006J\u0010\u0010\u001f\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\u001f\u0010\u0006J\u0010\u0010 \u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008 \u0010\u0006J\u0010\u0010!\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008!\u0010\u0006J\u0010\u0010\"\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\"\u0010\u0006J\u0010\u0010#\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008#\u0010\u0006J\u0010\u0010$\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008$\u0010\u0006J\u0010\u0010%\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008%\u0010\u0006J\u0010\u0010&\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008&\u0010\u0006J\u0010\u0010\'\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008\'\u0010\u0006J\u0010\u0010(\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008(\u0010\u0006J\u0010\u0010)\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008)\u0010\u0006J\u0010\u0010*\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008*\u0010\u0006J\u0010\u0010+\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008+\u0010\u0006J\u0010\u0010,\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008,\u0010\u0006J\u0010\u0010-\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008-\u0010\u0006J\u0010\u0010.\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008.\u0010\u0006J\u0010\u0010/\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008/\u0010\u0006J\u0010\u00100\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u00080\u0010\u0006J\u0010\u00101\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u00081\u0010\u0006J\u0010\u00102\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u00082\u0010\u0006J\u0010\u00103\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u00083\u0010\u0006J\u0010\u00105\u001a\u000204H\u0087 \u00a2\u0006\u0004\u00085\u00106J\u0010\u00107\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u00087\u0010\u0006J\u0010\u00108\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u00088\u0010\u0006J\u0010\u00109\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u00089\u0010\u0006J\u0010\u0010:\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008:\u0010\u0006J\u0010\u0010;\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008;\u0010\u0006J\u0010\u0010<\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008<\u0010\u0006J\u0010\u0010=\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008=\u0010\u0006J\u0010\u0010>\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008>\u0010\u0006J\u0010\u0010?\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008?\u0010\u0006J\u0010\u0010@\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008@\u0010\u0006J\u0010\u0010A\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008A\u0010\u0006J\u0010\u0010B\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008B\u0010\u0006J\u0010\u0010C\u001a\u00020\u0004H\u0087 \u00a2\u0006\u0004\u0008C\u0010\u0006J\u0010\u0010D\u001a\u000204H\u0087 \u00a2\u0006\u0004\u0008D\u00106J\u0018\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020\u0001H\u0087 \u00a2\u0006\u0004\u0008G\u0010HJ\u0010\u0010I\u001a\u00020FH\u0087 \u00a2\u0006\u0004\u0008I\u0010\u0003J\u001a\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010E\u001a\u00020\u0001H\u0087 \u00a2\u0006\u0004\u0008K\u0010L\u00a8\u0006M"
    }
    d2 = {
        "Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;",
        "",
        "<init>",
        "()V",
        "",
        "commonTestFlag",
        "()Z",
        "animatedShouldSignalBatch",
        "cxxNativeAnimatedEnabled",
        "cxxNativeAnimatedRemoveJsSync",
        "disableMainQueueSyncDispatchIOS",
        "disableMountItemReorderingAndroid",
        "disableTextLayoutManagerCacheAndroid",
        "enableAccessibilityOrder",
        "enableAccumulatedUpdatesInRawPropsAndroid",
        "enableAndroidTextMeasurementOptimizations",
        "enableBridgelessArchitecture",
        "enableCppPropsIteratorSetter",
        "enableCustomFocusSearchOnClippedElementsAndroid",
        "enableDestroyShadowTreeRevisionAsync",
        "enableDoubleMeasurementFixAndroid",
        "enableEagerRootViewAttachment",
        "enableFabricLogs",
        "enableFabricRenderer",
        "enableFixForParentTagDuringReparenting",
        "enableFontScaleChangesUpdatingLayout",
        "enableIOSTextBaselineOffsetPerLine",
        "enableIOSViewClipToPaddingBox",
        "enableInteropViewManagerClassLookUpOptimizationIOS",
        "enableLayoutAnimationsOnAndroid",
        "enableLayoutAnimationsOnIOS",
        "enableMainQueueCoordinatorOnIOS",
        "enableMainQueueModulesOnIOS",
        "enableModuleArgumentNSNullConversionIOS",
        "enableNativeCSSParsing",
        "enableNetworkEventReporting",
        "enableNewBackgroundAndBorderDrawables",
        "enablePreparedTextLayout",
        "enablePropsUpdateReconciliationAndroid",
        "enableResourceTimingAPI",
        "enableSynchronousStateUpdates",
        "enableViewCulling",
        "enableViewRecycling",
        "enableViewRecyclingForText",
        "enableViewRecyclingForView",
        "enableVirtualViewDebugFeatures",
        "enableVirtualViewRenderState",
        "enableVirtualViewWindowFocusDetection",
        "fixMappingOfEventPrioritiesBetweenFabricAndReact",
        "fuseboxEnabledRelease",
        "fuseboxNetworkInspectionEnabled",
        "hideOffscreenVirtualViewsOnIOS",
        "",
        "preparedTextCacheSize",
        "()D",
        "preventShadowTreeCommitExhaustion",
        "traceTurboModulePromiseRejectionsOnAndroid",
        "updateRuntimeShadowNodeReferencesOnCommit",
        "useAlwaysAvailableJSErrorHandling",
        "useFabricInterop",
        "useNativeEqualsInNativeReadableArrayAndroid",
        "useNativeTransformHelperAndroid",
        "useNativeViewConfigsInBridgelessMode",
        "useOptimizedEventBatchingOnAndroid",
        "useRawPropsJsiValue",
        "useShadowNodeStateOnClone",
        "useTurboModuleInterop",
        "useTurboModules",
        "virtualViewPrerenderRatio",
        "provider",
        "LMa/D;",
        "override",
        "(Ljava/lang/Object;)V",
        "dangerouslyReset",
        "",
        "dangerouslyForceOverride",
        "(Ljava/lang/Object;)Ljava/lang/String;",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;->a:Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;

    .line 7
    .line 8
    const-string v0, "react_featureflagsjni"

    .line 9
    .line 10
    invoke-static {v0}, Lcom/facebook/soloader/SoLoader;->t(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native animatedShouldSignalBatch()Z
.end method

.method public static final native commonTestFlag()Z
.end method

.method public static final native cxxNativeAnimatedEnabled()Z
.end method

.method public static final native cxxNativeAnimatedRemoveJsSync()Z
.end method

.method public static final native dangerouslyForceOverride(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static final native dangerouslyReset()V
.end method

.method public static final native disableMainQueueSyncDispatchIOS()Z
.end method

.method public static final native disableMountItemReorderingAndroid()Z
.end method

.method public static final native disableTextLayoutManagerCacheAndroid()Z
.end method

.method public static final native enableAccessibilityOrder()Z
.end method

.method public static final native enableAccumulatedUpdatesInRawPropsAndroid()Z
.end method

.method public static final native enableAndroidTextMeasurementOptimizations()Z
.end method

.method public static final native enableBridgelessArchitecture()Z
.end method

.method public static final native enableCppPropsIteratorSetter()Z
.end method

.method public static final native enableCustomFocusSearchOnClippedElementsAndroid()Z
.end method

.method public static final native enableDestroyShadowTreeRevisionAsync()Z
.end method

.method public static final native enableDoubleMeasurementFixAndroid()Z
.end method

.method public static final native enableEagerRootViewAttachment()Z
.end method

.method public static final native enableFabricLogs()Z
.end method

.method public static final native enableFabricRenderer()Z
.end method

.method public static final native enableFixForParentTagDuringReparenting()Z
.end method

.method public static final native enableFontScaleChangesUpdatingLayout()Z
.end method

.method public static final native enableIOSTextBaselineOffsetPerLine()Z
.end method

.method public static final native enableIOSViewClipToPaddingBox()Z
.end method

.method public static final native enableInteropViewManagerClassLookUpOptimizationIOS()Z
.end method

.method public static final native enableLayoutAnimationsOnAndroid()Z
.end method

.method public static final native enableLayoutAnimationsOnIOS()Z
.end method

.method public static final native enableMainQueueCoordinatorOnIOS()Z
.end method

.method public static final native enableMainQueueModulesOnIOS()Z
.end method

.method public static final native enableModuleArgumentNSNullConversionIOS()Z
.end method

.method public static final native enableNativeCSSParsing()Z
.end method

.method public static final native enableNetworkEventReporting()Z
.end method

.method public static final native enableNewBackgroundAndBorderDrawables()Z
.end method

.method public static final native enablePreparedTextLayout()Z
.end method

.method public static final native enablePropsUpdateReconciliationAndroid()Z
.end method

.method public static final native enableResourceTimingAPI()Z
.end method

.method public static final native enableSynchronousStateUpdates()Z
.end method

.method public static final native enableViewCulling()Z
.end method

.method public static final native enableViewRecycling()Z
.end method

.method public static final native enableViewRecyclingForText()Z
.end method

.method public static final native enableViewRecyclingForView()Z
.end method

.method public static final native enableVirtualViewDebugFeatures()Z
.end method

.method public static final native enableVirtualViewRenderState()Z
.end method

.method public static final native enableVirtualViewWindowFocusDetection()Z
.end method

.method public static final native fixMappingOfEventPrioritiesBetweenFabricAndReact()Z
.end method

.method public static final native fuseboxEnabledRelease()Z
.end method

.method public static final native fuseboxNetworkInspectionEnabled()Z
.end method

.method public static final native hideOffscreenVirtualViewsOnIOS()Z
.end method

.method public static final native override(Ljava/lang/Object;)V
.end method

.method public static final native preparedTextCacheSize()D
.end method

.method public static final native preventShadowTreeCommitExhaustion()Z
.end method

.method public static final native traceTurboModulePromiseRejectionsOnAndroid()Z
.end method

.method public static final native updateRuntimeShadowNodeReferencesOnCommit()Z
.end method

.method public static final native useAlwaysAvailableJSErrorHandling()Z
.end method

.method public static final native useFabricInterop()Z
.end method

.method public static final native useNativeEqualsInNativeReadableArrayAndroid()Z
.end method

.method public static final native useNativeTransformHelperAndroid()Z
.end method

.method public static final native useNativeViewConfigsInBridgelessMode()Z
.end method

.method public static final native useOptimizedEventBatchingOnAndroid()Z
.end method

.method public static final native useRawPropsJsiValue()Z
.end method

.method public static final native useShadowNodeStateOnClone()Z
.end method

.method public static final native useTurboModuleInterop()Z
.end method

.method public static final native useTurboModules()Z
.end method

.method public static final native virtualViewPrerenderRatio()D
.end method
