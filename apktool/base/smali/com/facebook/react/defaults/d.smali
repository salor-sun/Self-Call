.class public abstract Lcom/facebook/react/defaults/d;
.super Lcom/facebook/react/O;
.source "SourceFile"


# direct methods
.method protected constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/facebook/react/O;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic h(Lcom/facebook/react/defaults/d;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/UIManager;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/defaults/d;->i(Lcom/facebook/react/defaults/d;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/UIManager;

    move-result-object p0

    return-object p0
.end method

.method private static final i(Lcom/facebook/react/defaults/d;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/UIManager;
    .locals 3

    .line 1
    const-string v0, "reactApplicationContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/facebook/react/fabric/ComponentFactory;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/facebook/react/fabric/ComponentFactory;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/facebook/react/defaults/DefaultComponentsRegistry;->register(Lcom/facebook/react/fabric/ComponentFactory;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/facebook/react/O;->b()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    new-instance v1, Lcom/facebook/react/uimanager/K0;

    .line 21
    .line 22
    new-instance v2, Lcom/facebook/react/defaults/d$a;

    .line 23
    .line 24
    invoke-direct {v2, p0}, Lcom/facebook/react/defaults/d$a;-><init>(Lcom/facebook/react/defaults/d;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v1, v2}, Lcom/facebook/react/uimanager/K0;-><init>(Lcom/facebook/react/uimanager/L0;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v1, Lcom/facebook/react/uimanager/K0;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/facebook/react/O;->c()Lcom/facebook/react/I;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0, p1}, Lcom/facebook/react/I;->I(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string v2, "getOrCreateViewManagers(...)"

    .line 42
    .line 43
    invoke-static {p0, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v1, p0}, Lcom/facebook/react/uimanager/K0;-><init>(Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    new-instance p0, Lcom/facebook/react/fabric/FabricUIManagerProviderImpl;

    .line 50
    .line 51
    invoke-direct {p0, v0, v1}, Lcom/facebook/react/fabric/FabricUIManagerProviderImpl;-><init>(Lcom/facebook/react/fabric/ComponentFactory;Lcom/facebook/react/uimanager/K0;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/facebook/react/fabric/FabricUIManagerProviderImpl;->createUIManager(Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/UIManager;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method


# virtual methods
.method protected getReactPackageTurboModuleManagerDelegateBuilder()Lcom/facebook/react/V$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/defaults/d;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/facebook/react/defaults/DefaultTurboModuleManagerDelegate$a;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/facebook/react/defaults/DefaultTurboModuleManagerDelegate$a;-><init>()V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return-object v0
.end method

.method protected getUIManagerProvider()Lcom/facebook/react/bridge/UIManagerProvider;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/defaults/d;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/facebook/react/defaults/c;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/facebook/react/defaults/c;-><init>(Lcom/facebook/react/defaults/d;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return-object v0
.end method

.method protected j()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method
