.class public final Lcom/swmansion/rnscreens/r;
.super Lcom/facebook/react/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/r$a;
    }
.end annotation


# static fields
.field public static final b:Lcom/swmansion/rnscreens/r$a;


# instance fields
.field private a:Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/rnscreens/r$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/rnscreens/r$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/swmansion/rnscreens/r;->b:Lcom/swmansion/rnscreens/r$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-static {}, Lcom/swmansion/rnscreens/r;->f()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method private static final f()Ljava/util/Map;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/facebook/react/module/model/ReactModuleInfo;

    .line 7
    .line 8
    const/4 v6, 0x1

    .line 9
    const/4 v7, 0x0

    .line 10
    const-string v2, "RNSModule"

    .line 11
    .line 12
    const-string v3, "RNSModule"

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v8, 0x1

    .line 17
    invoke-direct/range {v1 .. v8}, Lcom/facebook/react/module/model/ReactModuleInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZZ)V

    .line 18
    .line 19
    .line 20
    const-string v2, "RNSModule"

    .line 21
    .line 22
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    return-object v0
.end method


# virtual methods
.method public createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 12

    .line 1
    const-string v0, "reactContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/swmansion/rnscreens/r;->a:Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;

    .line 12
    .line 13
    sget-object v0, Lcom/swmansion/rnscreens/j;->q:Lcom/swmansion/rnscreens/j;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/swmansion/rnscreens/j;->f(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 16
    .line 17
    .line 18
    new-instance p1, Lcom/swmansion/rnscreens/ScreenContainerViewManager;

    .line 19
    .line 20
    invoke-direct {p1}, Lcom/swmansion/rnscreens/ScreenContainerViewManager;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/swmansion/rnscreens/ScreenViewManager;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/swmansion/rnscreens/ScreenViewManager;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v1, Lcom/swmansion/rnscreens/ModalScreenViewManager;

    .line 29
    .line 30
    invoke-direct {v1}, Lcom/swmansion/rnscreens/ModalScreenViewManager;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v2, Lcom/swmansion/rnscreens/ScreenStackViewManager;

    .line 34
    .line 35
    invoke-direct {v2}, Lcom/swmansion/rnscreens/ScreenStackViewManager;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v3, Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;

    .line 39
    .line 40
    invoke-direct {v3}, Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v4, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;

    .line 44
    .line 45
    invoke-direct {v4}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;-><init>()V

    .line 46
    .line 47
    .line 48
    new-instance v5, Lcom/swmansion/rnscreens/SearchBarManager;

    .line 49
    .line 50
    invoke-direct {v5}, Lcom/swmansion/rnscreens/SearchBarManager;-><init>()V

    .line 51
    .line 52
    .line 53
    new-instance v6, Lcom/swmansion/rnscreens/ScreenFooterManager;

    .line 54
    .line 55
    invoke-direct {v6}, Lcom/swmansion/rnscreens/ScreenFooterManager;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance v7, Lcom/swmansion/rnscreens/ScreenContentWrapperManager;

    .line 59
    .line 60
    invoke-direct {v7}, Lcom/swmansion/rnscreens/ScreenContentWrapperManager;-><init>()V

    .line 61
    .line 62
    .line 63
    new-instance v8, Lcom/swmansion/rnscreens/gamma/tabs/TabsHostViewManager;

    .line 64
    .line 65
    invoke-direct {v8}, Lcom/swmansion/rnscreens/gamma/tabs/TabsHostViewManager;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v9, Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager;

    .line 69
    .line 70
    invoke-direct {v9}, Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager;-><init>()V

    .line 71
    .line 72
    .line 73
    const/16 v10, 0xb

    .line 74
    .line 75
    new-array v10, v10, [Lcom/facebook/react/uimanager/ViewManager;

    .line 76
    .line 77
    const/4 v11, 0x0

    .line 78
    aput-object p1, v10, v11

    .line 79
    .line 80
    const/4 p1, 0x1

    .line 81
    aput-object v0, v10, p1

    .line 82
    .line 83
    const/4 p1, 0x2

    .line 84
    aput-object v1, v10, p1

    .line 85
    .line 86
    const/4 p1, 0x3

    .line 87
    aput-object v2, v10, p1

    .line 88
    .line 89
    const/4 p1, 0x4

    .line 90
    aput-object v3, v10, p1

    .line 91
    .line 92
    const/4 p1, 0x5

    .line 93
    aput-object v4, v10, p1

    .line 94
    .line 95
    const/4 p1, 0x6

    .line 96
    aput-object v5, v10, p1

    .line 97
    .line 98
    const/4 p1, 0x7

    .line 99
    aput-object v6, v10, p1

    .line 100
    .line 101
    const/16 p1, 0x8

    .line 102
    .line 103
    aput-object v7, v10, p1

    .line 104
    .line 105
    const/16 p1, 0x9

    .line 106
    .line 107
    aput-object v8, v10, p1

    .line 108
    .line 109
    const/16 p1, 0xa

    .line 110
    .line 111
    aput-object v9, v10, p1

    .line 112
    .line 113
    invoke-static {v10}, LNa/u;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method

.method public getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;
    .locals 1

    .line 1
    const-string v0, "s"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "reactApplicationContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "RNSModule"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    new-instance p1, Lcom/swmansion/rnscreens/ScreensModule;

    .line 20
    .line 21
    invoke-direct {p1, p2}, Lcom/swmansion/rnscreens/ScreensModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 22
    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public getReactModuleInfoProvider()LU5/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/swmansion/rnscreens/q;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/swmansion/rnscreens/q;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
