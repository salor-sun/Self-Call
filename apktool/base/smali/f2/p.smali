.class public final synthetic Lf2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic q:LG1/r;


# direct methods
.method public synthetic constructor <init>(LG1/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/p;->q:LG1/r;

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/p;->q:LG1/r;

    invoke-interface {v0, p1}, LG1/r;->i(Ljava/lang/Runnable;)Z

    return-void
.end method
