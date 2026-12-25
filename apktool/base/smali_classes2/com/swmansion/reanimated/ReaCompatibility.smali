.class Lcom/swmansion/reanimated/ReaCompatibility;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private fabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    invoke-static {p1, v0}, Lcom/facebook/react/uimanager/q0;->g(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/facebook/react/fabric/FabricUIManager;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/swmansion/reanimated/ReaCompatibility;->fabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public registerFabricEventListener(Lcom/swmansion/reanimated/NodesManager;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/reanimated/ReaCompatibility;->fabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/facebook/react/fabric/FabricUIManager;->getEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->c(Lp6/i;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public unregisterFabricEventListener(Lcom/swmansion/reanimated/NodesManager;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/reanimated/ReaCompatibility;->fabricUIManager:Lcom/facebook/react/fabric/FabricUIManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/facebook/react/fabric/FabricUIManager;->getEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->a(Lp6/i;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
