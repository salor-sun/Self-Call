.class public final synthetic LG1/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/google/common/util/concurrent/o;

.field public final synthetic r:Lcom/google/common/util/concurrent/v;

.field public final synthetic s:Lcom/google/common/util/concurrent/c;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/o;Lcom/google/common/util/concurrent/v;Lcom/google/common/util/concurrent/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/W;->q:Lcom/google/common/util/concurrent/o;

    iput-object p2, p0, LG1/W;->r:Lcom/google/common/util/concurrent/v;

    iput-object p3, p0, LG1/W;->s:Lcom/google/common/util/concurrent/c;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LG1/W;->q:Lcom/google/common/util/concurrent/o;

    iget-object v1, p0, LG1/W;->r:Lcom/google/common/util/concurrent/v;

    iget-object v2, p0, LG1/W;->s:Lcom/google/common/util/concurrent/c;

    invoke-static {v0, v1, v2}, LG1/Y;->c(Lcom/google/common/util/concurrent/o;Lcom/google/common/util/concurrent/v;Lcom/google/common/util/concurrent/c;)V

    return-void
.end method
