.class public final synthetic LR2/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic q:LR2/D;


# direct methods
.method public synthetic constructor <init>(LR2/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/C;->q:LR2/D;

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/C;->q:LR2/D;

    invoke-static {v0, p1}, LR2/D;->I(LR2/D;Ljava/lang/Runnable;)V

    return-void
.end method
