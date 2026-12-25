.class public final synthetic LR2/l2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/w2;

.field public final synthetic r:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic s:Ljava/util/List;

.field public final synthetic t:Ljava/util/List;

.field public final synthetic u:I


# direct methods
.method public synthetic constructor <init>(LR2/w2;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/List;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/l2;->q:LR2/w2;

    iput-object p2, p0, LR2/l2;->r:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p3, p0, LR2/l2;->s:Ljava/util/List;

    iput-object p4, p0, LR2/l2;->t:Ljava/util/List;

    iput p5, p0, LR2/l2;->u:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/l2;->q:LR2/w2;

    iget-object v1, p0, LR2/l2;->r:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v2, p0, LR2/l2;->s:Ljava/util/List;

    iget-object v3, p0, LR2/l2;->t:Ljava/util/List;

    iget v4, p0, LR2/l2;->u:I

    invoke-static {v0, v1, v2, v3, v4}, LR2/w2;->h1(LR2/w2;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/List;I)V

    return-void
.end method
