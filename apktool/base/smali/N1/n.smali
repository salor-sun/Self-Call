.class public final synthetic LN1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/y$a;

.field public final synthetic r:LN1/z$a;


# direct methods
.method public synthetic constructor <init>(LN1/y$a;LN1/z$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/n;->q:LN1/y$a;

    iput-object p2, p0, LN1/n;->r:LN1/z$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LN1/n;->q:LN1/y$a;

    iget-object v1, p0, LN1/n;->r:LN1/z$a;

    invoke-static {v0, v1}, LN1/y$a;->i(LN1/y$a;LN1/z$a;)V

    return-void
.end method
