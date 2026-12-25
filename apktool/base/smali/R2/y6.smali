.class public final synthetic LR2/y6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D3;

.field public final synthetic r:Lcom/google/common/util/concurrent/v;

.field public final synthetic s:LG1/m;

.field public final synthetic t:Lcom/google/common/util/concurrent/o;


# direct methods
.method public synthetic constructor <init>(LR2/D3;Lcom/google/common/util/concurrent/v;LG1/m;Lcom/google/common/util/concurrent/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/y6;->q:LR2/D3;

    iput-object p2, p0, LR2/y6;->r:Lcom/google/common/util/concurrent/v;

    iput-object p3, p0, LR2/y6;->s:LG1/m;

    iput-object p4, p0, LR2/y6;->t:Lcom/google/common/util/concurrent/o;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/y6;->q:LR2/D3;

    iget-object v1, p0, LR2/y6;->r:Lcom/google/common/util/concurrent/v;

    iget-object v2, p0, LR2/y6;->s:LG1/m;

    iget-object v3, p0, LR2/y6;->t:Lcom/google/common/util/concurrent/o;

    invoke-static {v0, v1, v2, v3}, LR2/D6;->G3(LR2/D3;Lcom/google/common/util/concurrent/v;LG1/m;Lcom/google/common/util/concurrent/o;)V

    return-void
.end method
