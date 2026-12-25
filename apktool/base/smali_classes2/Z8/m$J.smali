.class public final LZ8/m$J;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ8/m;->g0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LZ8/m;


# direct methods
.method constructor <init>(LZ8/m;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/m$J;->a:LZ8/m;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChange(ZLandroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/database/ContentObserver;->onChange(ZLandroid/net/Uri;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LZ8/m$J;->a:LZ8/m;

    .line 5
    .line 6
    invoke-static {p1}, LZ8/m;->C(LZ8/m;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
