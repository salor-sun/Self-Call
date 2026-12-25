.class public final synthetic LR2/x4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/google/common/util/concurrent/o;

.field public final synthetic r:Landroid/os/ResultReceiver;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/o;Landroid/os/ResultReceiver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/x4;->q:Lcom/google/common/util/concurrent/o;

    iput-object p2, p0, LR2/x4;->r:Landroid/os/ResultReceiver;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/x4;->q:Lcom/google/common/util/concurrent/o;

    iget-object v1, p0, LR2/x4;->r:Landroid/os/ResultReceiver;

    invoke-static {v0, v1}, LR2/H4;->e0(Lcom/google/common/util/concurrent/o;Landroid/os/ResultReceiver;)V

    return-void
.end method
