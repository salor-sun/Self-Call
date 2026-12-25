.class public final synthetic Lcom/reactcommunity/rndatetimepicker/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/facebook/react/bridge/ReadableMap;

.field public final synthetic r:Lcom/facebook/react/bridge/Promise;

.field public final synthetic s:Landroidx/fragment/app/q;

.field public final synthetic t:Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;Landroidx/fragment/app/q;Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactcommunity/rndatetimepicker/d;->q:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p2, p0, Lcom/reactcommunity/rndatetimepicker/d;->r:Lcom/facebook/react/bridge/Promise;

    iput-object p3, p0, Lcom/reactcommunity/rndatetimepicker/d;->s:Landroidx/fragment/app/q;

    iput-object p4, p0, Lcom/reactcommunity/rndatetimepicker/d;->t:Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/d;->q:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/d;->r:Lcom/facebook/react/bridge/Promise;

    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/d;->s:Landroidx/fragment/app/q;

    iget-object v3, p0, Lcom/reactcommunity/rndatetimepicker/d;->t:Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;

    invoke-static {v0, v1, v2, v3}, Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;->a(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;Landroidx/fragment/app/q;Lcom/reactcommunity/rndatetimepicker/MaterialDatePickerModule;)V

    return-void
.end method
