.class public final synthetic LN1/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/y$a;

.field public final synthetic r:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(LN1/y$a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/s;->q:LN1/y$a;

    iput-object p2, p0, LN1/s;->r:Ljava/lang/Exception;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LN1/s;->q:LN1/y$a;

    iget-object v1, p0, LN1/s;->r:Ljava/lang/Exception;

    invoke-static {v0, v1}, LN1/y$a;->k(LN1/y$a;Ljava/lang/Exception;)V

    return-void
.end method
