.class public final synthetic LR2/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/N1;

.field public final synthetic r:Lcom/google/common/util/concurrent/o;

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(LR2/N1;Lcom/google/common/util/concurrent/o;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/Q;->q:LR2/N1;

    iput-object p2, p0, LR2/Q;->r:Lcom/google/common/util/concurrent/o;

    iput p3, p0, LR2/Q;->s:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/Q;->q:LR2/N1;

    iget-object v1, p0, LR2/Q;->r:Lcom/google/common/util/concurrent/o;

    iget v2, p0, LR2/Q;->s:I

    invoke-static {v0, v1, v2}, LR2/N1;->v2(LR2/N1;Lcom/google/common/util/concurrent/o;I)V

    return-void
.end method
