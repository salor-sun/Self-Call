.class public final synthetic Landroidx/compose/ui/platform/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW2/f$b;


# instance fields
.field public final synthetic a:LP/e;


# direct methods
.method public synthetic constructor <init>(LP/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/platform/u0;->a:LP/e;

    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/u0;->a:LP/e;

    invoke-static {v0}, Landroidx/compose/ui/platform/v0;->a(LP/e;)Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
