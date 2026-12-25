.class public final synthetic LQ1/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LQ1/t$a;

.field public final synthetic r:LQ1/t;


# direct methods
.method public synthetic constructor <init>(LQ1/t$a;LQ1/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ1/q;->q:LQ1/t$a;

    iput-object p2, p0, LQ1/q;->r:LQ1/t;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LQ1/q;->q:LQ1/t$a;

    iget-object v1, p0, LQ1/q;->r:LQ1/t;

    invoke-static {v0, v1}, LQ1/t$a;->f(LQ1/t$a;LQ1/t;)V

    return-void
.end method
