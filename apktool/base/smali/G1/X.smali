.class public final synthetic LG1/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/google/common/util/concurrent/v;

.field public final synthetic r:Ljava/lang/Runnable;

.field public final synthetic s:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/v;Ljava/lang/Runnable;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/X;->q:Lcom/google/common/util/concurrent/v;

    iput-object p2, p0, LG1/X;->r:Ljava/lang/Runnable;

    iput-object p3, p0, LG1/X;->s:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LG1/X;->q:Lcom/google/common/util/concurrent/v;

    iget-object v1, p0, LG1/X;->r:Ljava/lang/Runnable;

    iget-object v2, p0, LG1/X;->s:Ljava/lang/Object;

    invoke-static {v0, v1, v2}, LG1/Y;->a(Lcom/google/common/util/concurrent/v;Ljava/lang/Runnable;Ljava/lang/Object;)V

    return-void
.end method
