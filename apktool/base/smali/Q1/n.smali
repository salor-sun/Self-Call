.class public final synthetic LQ1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LQ1/t$a;

.field public final synthetic r:LQ1/t;

.field public final synthetic s:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(LQ1/t$a;LQ1/t;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ1/n;->q:LQ1/t$a;

    iput-object p2, p0, LQ1/n;->r:LQ1/t;

    iput-object p3, p0, LQ1/n;->s:Ljava/lang/Exception;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LQ1/n;->q:LQ1/t$a;

    iget-object v1, p0, LQ1/n;->r:LQ1/t;

    iget-object v2, p0, LQ1/n;->s:Ljava/lang/Exception;

    invoke-static {v0, v1, v2}, LQ1/t$a;->e(LQ1/t$a;LQ1/t;Ljava/lang/Exception;)V

    return-void
.end method
