.class public final synthetic LZ5/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/facebook/react/modules/core/JavaTimerManager;

.field public final synthetic r:Z


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/modules/core/JavaTimerManager;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ5/e;->q:Lcom/facebook/react/modules/core/JavaTimerManager;

    iput-boolean p2, p0, LZ5/e;->r:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ5/e;->q:Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-boolean v1, p0, LZ5/e;->r:Z

    invoke-static {v0, v1}, Lcom/facebook/react/modules/core/JavaTimerManager;->e(Lcom/facebook/react/modules/core/JavaTimerManager;Z)V

    return-void
.end method
