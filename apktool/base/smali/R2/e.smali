.class public final synthetic LR2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/g;

.field public final synthetic r:LR2/g$a;

.field public final synthetic s:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic t:LR2/g$b;

.field public final synthetic u:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public synthetic constructor <init>(LR2/g;LR2/g$a;Ljava/util/concurrent/atomic/AtomicBoolean;LR2/g$b;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/e;->q:LR2/g;

    iput-object p2, p0, LR2/e;->r:LR2/g$a;

    iput-object p3, p0, LR2/e;->s:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p4, p0, LR2/e;->t:LR2/g$b;

    iput-object p5, p0, LR2/e;->u:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/e;->q:LR2/g;

    iget-object v1, p0, LR2/e;->r:LR2/g$a;

    iget-object v2, p0, LR2/e;->s:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v3, p0, LR2/e;->t:LR2/g$b;

    iget-object v4, p0, LR2/e;->u:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-static {v0, v1, v2, v3, v4}, LR2/g;->b(LR2/g;LR2/g$a;Ljava/util/concurrent/atomic/AtomicBoolean;LR2/g$b;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    return-void
.end method
