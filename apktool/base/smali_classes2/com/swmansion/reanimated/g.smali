.class public final synthetic Lcom/swmansion/reanimated/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/swmansion/reanimated/ReanimatedModule;

.field public final synthetic r:Lcom/facebook/react/bridge/UIManager;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/reanimated/ReanimatedModule;Lcom/facebook/react/bridge/UIManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/reanimated/g;->q:Lcom/swmansion/reanimated/ReanimatedModule;

    iput-object p2, p0, Lcom/swmansion/reanimated/g;->r:Lcom/facebook/react/bridge/UIManager;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/reanimated/g;->q:Lcom/swmansion/reanimated/ReanimatedModule;

    iget-object v1, p0, Lcom/swmansion/reanimated/g;->r:Lcom/facebook/react/bridge/UIManager;

    invoke-static {v0, v1}, Lcom/swmansion/reanimated/ReanimatedModule;->b(Lcom/swmansion/reanimated/ReanimatedModule;Lcom/facebook/react/bridge/UIManager;)V

    return-void
.end method
