.class public final synthetic LL1/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic q:LG1/f;


# direct methods
.method public synthetic constructor <init>(LG1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL1/w;->q:LG1/f;

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LL1/w;->q:LG1/f;

    invoke-virtual {v0, p1}, LG1/f;->e(Ljava/lang/Runnable;)V

    return-void
.end method
