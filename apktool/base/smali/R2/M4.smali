.class public final synthetic LR2/M4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/H4$g;

.field public final synthetic r:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic s:Ljava/util/List;

.field public final synthetic t:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LR2/H4$g;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/M4;->q:LR2/H4$g;

    iput-object p2, p0, LR2/M4;->r:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p3, p0, LR2/M4;->s:Ljava/util/List;

    iput-object p4, p0, LR2/M4;->t:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/M4;->q:LR2/H4$g;

    iget-object v1, p0, LR2/M4;->r:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v2, p0, LR2/M4;->s:Ljava/util/List;

    iget-object v3, p0, LR2/M4;->t:Ljava/util/List;

    invoke-static {v0, v1, v2, v3}, LR2/H4$g;->H(LR2/H4$g;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method
