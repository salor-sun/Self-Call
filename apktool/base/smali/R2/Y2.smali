.class public final synthetic LR2/Y2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/b3;

.field public final synthetic r:Lcom/google/common/util/concurrent/o;

.field public final synthetic s:LR2/b3$c;

.field public final synthetic t:LR2/c3;


# direct methods
.method public synthetic constructor <init>(LR2/b3;Lcom/google/common/util/concurrent/o;LR2/b3$c;LR2/c3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/Y2;->q:LR2/b3;

    iput-object p2, p0, LR2/Y2;->r:Lcom/google/common/util/concurrent/o;

    iput-object p3, p0, LR2/Y2;->s:LR2/b3$c;

    iput-object p4, p0, LR2/Y2;->t:LR2/c3;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/Y2;->q:LR2/b3;

    iget-object v1, p0, LR2/Y2;->r:Lcom/google/common/util/concurrent/o;

    iget-object v2, p0, LR2/Y2;->s:LR2/b3$c;

    iget-object v3, p0, LR2/Y2;->t:LR2/c3;

    invoke-static {v0, v1, v2, v3}, LR2/b3;->d(LR2/b3;Lcom/google/common/util/concurrent/o;LR2/b3$c;LR2/c3;)V

    return-void
.end method
