.class public final LR8/m$f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/A;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR8/m$f;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LR8/m;

.field final synthetic b:I

.field final synthetic c:I

.field final synthetic d:Landroid/content/Intent;


# direct methods
.method constructor <init>(LR8/m;IILandroid/content/Intent;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR8/m$f$a;->a:LR8/m;

    .line 2
    .line 3
    iput p2, p0, LR8/m$f$a;->b:I

    .line 4
    .line 5
    iput p3, p0, LR8/m$f$a;->c:I

    .line 6
    .line 7
    iput-object p4, p0, LR8/m$f$a;->d:Landroid/content/Intent;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LR8/m$f$a;->a:LR8/m;

    .line 7
    .line 8
    invoke-virtual {p1}, LR8/m;->A()Lcom/facebook/react/u;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/facebook/react/u;->getReactInstanceManager()Lcom/facebook/react/I;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p0}, Lcom/facebook/react/I;->p0(Lcom/facebook/react/A;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LR8/m$f$a;->a:LR8/m;

    .line 20
    .line 21
    invoke-virtual {p1}, LR8/m;->A()Lcom/facebook/react/u;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget v0, p0, LR8/m$f$a;->b:I

    .line 26
    .line 27
    iget v1, p0, LR8/m$f$a;->c:I

    .line 28
    .line 29
    iget-object v2, p0, LR8/m$f$a;->d:Landroid/content/Intent;

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1, v2}, Lcom/facebook/react/u;->onActivityResult(IILandroid/content/Intent;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
