.class public final synthetic LR2/X2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic q:LR2/b3;


# direct methods
.method public synthetic constructor <init>(LR2/b3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/X2;->q:LR2/b3;

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/X2;->q:LR2/b3;

    invoke-static {v0, p1}, LR2/b3;->a(LR2/b3;Ljava/lang/Runnable;)V

    return-void
.end method
