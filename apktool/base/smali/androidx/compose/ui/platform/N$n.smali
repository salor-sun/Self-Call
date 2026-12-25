.class public final Landroidx/compose/ui/platform/N$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/N;->k(Landroid/content/Context;LG/m;I)Lt0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lt0/b;


# direct methods
.method constructor <init>(Lt0/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/N$n;->q:Lt0/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/N$n;->q:Lt0/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lt0/b;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLowMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/N$n;->q:Lt0/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lt0/b;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onTrimMemory(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/N$n;->q:Lt0/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lt0/b;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
