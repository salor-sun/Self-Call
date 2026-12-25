.class public final LR8/m$h$a;
.super Lcom/facebook/react/y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR8/m$h;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic j:LR8/m;


# direct methods
.method constructor <init>(Landroid/os/Bundle;LR8/m;Landroid/app/Activity;Lcom/facebook/react/O;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p2, p0, LR8/m$h$a;->j:LR8/m;

    .line 2
    .line 3
    move-object p2, p3

    .line 4
    move-object p3, p4

    .line 5
    move-object p4, p5

    .line 6
    move-object p5, p1

    .line 7
    move-object p1, p0

    .line 8
    invoke-direct/range {p1 .. p6}, Lcom/facebook/react/y;-><init>(Landroid/app/Activity;Lcom/facebook/react/O;Ljava/lang/String;Landroid/os/Bundle;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method protected b()Lcom/facebook/react/Z;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m$h$a;->j:LR8/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LR8/m;->createRootView()Lcom/facebook/react/Z;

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
