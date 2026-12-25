.class public final synthetic Lcom/reactcommunity/rndatetimepicker/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnShowListener;


# instance fields
.field public final synthetic a:Landroid/app/AlertDialog;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroid/app/AlertDialog;Landroid/content/Context;Landroid/os/Bundle;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactcommunity/rndatetimepicker/a;->a:Landroid/app/AlertDialog;

    iput-object p2, p0, Lcom/reactcommunity/rndatetimepicker/a;->b:Landroid/content/Context;

    iput-object p3, p0, Lcom/reactcommunity/rndatetimepicker/a;->c:Landroid/os/Bundle;

    iput-boolean p4, p0, Lcom/reactcommunity/rndatetimepicker/a;->d:Z

    return-void
.end method


# virtual methods
.method public final onShow(Landroid/content/DialogInterface;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/a;->a:Landroid/app/AlertDialog;

    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/a;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/a;->c:Landroid/os/Bundle;

    iget-boolean v3, p0, Lcom/reactcommunity/rndatetimepicker/a;->d:Z

    invoke-static {v0, v1, v2, v3, p1}, Lcom/reactcommunity/rndatetimepicker/b;->a(Landroid/app/AlertDialog;Landroid/content/Context;Landroid/os/Bundle;ZLandroid/content/DialogInterface;)V

    return-void
.end method
