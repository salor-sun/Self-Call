.class public final synthetic Lcom/reactcommunity/rndatetimepicker/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/facebook/react/bridge/ReadableMap;

.field public final synthetic r:Lcom/facebook/react/bridge/Promise;

.field public final synthetic s:Landroidx/fragment/app/q;

.field public final synthetic t:Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;Landroidx/fragment/app/q;Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactcommunity/rndatetimepicker/e;->q:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p2, p0, Lcom/reactcommunity/rndatetimepicker/e;->r:Lcom/facebook/react/bridge/Promise;

    iput-object p3, p0, Lcom/reactcommunity/rndatetimepicker/e;->s:Landroidx/fragment/app/q;

    iput-object p4, p0, Lcom/reactcommunity/rndatetimepicker/e;->t:Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/e;->q:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/e;->r:Lcom/facebook/react/bridge/Promise;

    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/e;->s:Landroidx/fragment/app/q;

    iget-object v3, p0, Lcom/reactcommunity/rndatetimepicker/e;->t:Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;

    invoke-static {v0, v1, v2, v3}, Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;->a(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;Landroidx/fragment/app/q;Lcom/reactcommunity/rndatetimepicker/MaterialTimePickerModule;)V

    return-void
.end method
