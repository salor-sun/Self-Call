.class Lc2/n$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/Spatializer$OnSpatializerStateChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc2/n$g;-><init>(Landroid/content/Context;Lc2/n;Ljava/lang/Boolean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lc2/n;

.field final synthetic b:Lc2/n$g;


# direct methods
.method constructor <init>(Lc2/n$g;Lc2/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc2/n$g$a;->b:Lc2/n$g;

    .line 2
    .line 3
    iput-object p2, p0, Lc2/n$g$a;->a:Lc2/n;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onSpatializerAvailableChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lc2/n$g$a;->a:Lc2/n;

    .line 2
    .line 3
    invoke-static {p1}, Lc2/n;->D(Lc2/n;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSpatializerEnabledChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lc2/n$g$a;->a:Lc2/n;

    .line 2
    .line 3
    invoke-static {p1}, Lc2/n;->D(Lc2/n;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
