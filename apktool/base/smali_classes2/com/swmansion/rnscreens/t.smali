.class public final synthetic Lcom/swmansion/rnscreens/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/swmansion/rnscreens/u;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/rnscreens/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/t;->q:Lcom/swmansion/rnscreens/u;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/t;->q:Lcom/swmansion/rnscreens/u;

    invoke-static {v0}, Lcom/swmansion/rnscreens/u;->a(Lcom/swmansion/rnscreens/u;)V

    return-void
.end method
