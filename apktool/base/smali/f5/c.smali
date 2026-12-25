.class public final synthetic Lf5/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LHc/e;


# direct methods
.method public synthetic constructor <init>(LHc/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf5/c;->q:LHc/e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf5/c;->q:LHc/e;

    invoke-static {v0}, Lf5/b$c;->e(LHc/e;)V

    return-void
.end method
