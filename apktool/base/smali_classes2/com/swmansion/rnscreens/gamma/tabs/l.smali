.class public final synthetic Lcom/swmansion/rnscreens/gamma/tabs/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/swmansion/rnscreens/gamma/tabs/m;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/rnscreens/gamma/tabs/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/gamma/tabs/l;->q:Lcom/swmansion/rnscreens/gamma/tabs/m;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/gamma/tabs/l;->q:Lcom/swmansion/rnscreens/gamma/tabs/m;

    invoke-static {v0}, Lcom/swmansion/rnscreens/gamma/tabs/m;->j(Lcom/swmansion/rnscreens/gamma/tabs/m;)V

    return-void
.end method
