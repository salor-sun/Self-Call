.class public final synthetic Lcom/reactcommunity/rndatetimepicker/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/reactcommunity/rndatetimepicker/TimePickerModule;

.field public final synthetic r:Landroidx/fragment/app/q;

.field public final synthetic s:Lcom/facebook/react/bridge/ReadableMap;

.field public final synthetic t:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public synthetic constructor <init>(Lcom/reactcommunity/rndatetimepicker/TimePickerModule;Landroidx/fragment/app/q;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactcommunity/rndatetimepicker/w;->q:Lcom/reactcommunity/rndatetimepicker/TimePickerModule;

    iput-object p2, p0, Lcom/reactcommunity/rndatetimepicker/w;->r:Landroidx/fragment/app/q;

    iput-object p3, p0, Lcom/reactcommunity/rndatetimepicker/w;->s:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p4, p0, Lcom/reactcommunity/rndatetimepicker/w;->t:Lcom/facebook/react/bridge/Promise;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/w;->q:Lcom/reactcommunity/rndatetimepicker/TimePickerModule;

    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/w;->r:Landroidx/fragment/app/q;

    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/w;->s:Lcom/facebook/react/bridge/ReadableMap;

    iget-object v3, p0, Lcom/reactcommunity/rndatetimepicker/w;->t:Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1, v2, v3}, Lcom/reactcommunity/rndatetimepicker/TimePickerModule;->a(Lcom/reactcommunity/rndatetimepicker/TimePickerModule;Landroidx/fragment/app/q;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method
