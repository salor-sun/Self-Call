.class public final synthetic LR2/U4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/V4;

.field public final synthetic r:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic s:LR2/c3$g;

.field public final synthetic t:LG1/l;


# direct methods
.method public synthetic constructor <init>(LR2/V4;Ljava/util/concurrent/atomic/AtomicReference;LR2/c3$g;LG1/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/U4;->q:LR2/V4;

    iput-object p2, p0, LR2/U4;->r:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p3, p0, LR2/U4;->s:LR2/c3$g;

    iput-object p4, p0, LR2/U4;->t:LG1/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/U4;->q:LR2/V4;

    iget-object v1, p0, LR2/U4;->r:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, LR2/U4;->s:LR2/c3$g;

    iget-object v3, p0, LR2/U4;->t:LG1/l;

    invoke-static {v0, v1, v2, v3}, LR2/V4;->t(LR2/V4;Ljava/util/concurrent/atomic/AtomicReference;LR2/c3$g;LG1/l;)V

    return-void
.end method
