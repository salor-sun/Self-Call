.class LR2/w2$a;
.super Landroid/os/ResultReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR2/w2;->L0(LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:Lcom/google/common/util/concurrent/v;

.field final synthetic r:LR2/w2;


# direct methods
.method constructor <init>(LR2/w2;Landroid/os/Handler;Lcom/google/common/util/concurrent/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/w2$a;->r:LR2/w2;

    .line 2
    .line 3
    iput-object p3, p0, LR2/w2$a;->q:Lcom/google/common/util/concurrent/v;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method protected onReceiveResult(ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/w2$a;->q:Lcom/google/common/util/concurrent/v;

    .line 2
    .line 3
    new-instance v1, LR2/S6;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    sget-object p2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 8
    .line 9
    :cond_0
    invoke-direct {v1, p1, p2}, LR2/S6;-><init>(ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/google/common/util/concurrent/v;->E(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
