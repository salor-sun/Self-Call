.class Lcom/facebook/react/u$a;
.super Lcom/facebook/react/y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/u;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic j:Lcom/facebook/react/u;


# direct methods
.method constructor <init>(Lcom/facebook/react/u;Landroid/app/Activity;Lcom/facebook/react/O;Ljava/lang/String;Landroid/os/Bundle;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/u$a;->j:Lcom/facebook/react/u;

    .line 2
    .line 3
    move-object p1, p0

    .line 4
    invoke-direct/range {p1 .. p6}, Lcom/facebook/react/y;-><init>(Landroid/app/Activity;Lcom/facebook/react/O;Ljava/lang/String;Landroid/os/Bundle;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method protected b()Lcom/facebook/react/Z;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/u$a;->j:Lcom/facebook/react/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/u;->createRootView()Lcom/facebook/react/Z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Lcom/facebook/react/y;->b()Lcom/facebook/react/Z;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method
