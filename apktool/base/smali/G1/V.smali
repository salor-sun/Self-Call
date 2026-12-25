.class public final synthetic LG1/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/google/common/util/concurrent/v;

.field public final synthetic r:Lcom/google/common/util/concurrent/o;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/v;Lcom/google/common/util/concurrent/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/V;->q:Lcom/google/common/util/concurrent/v;

    iput-object p2, p0, LG1/V;->r:Lcom/google/common/util/concurrent/o;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LG1/V;->q:Lcom/google/common/util/concurrent/v;

    iget-object v1, p0, LG1/V;->r:Lcom/google/common/util/concurrent/o;

    invoke-static {v0, v1}, LG1/Y;->b(Lcom/google/common/util/concurrent/v;Lcom/google/common/util/concurrent/o;)V

    return-void
.end method
