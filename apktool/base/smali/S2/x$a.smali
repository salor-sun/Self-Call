.class LS2/x$a;
.super Landroid/media/VolumeProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/x;->a()Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LS2/x;


# direct methods
.method constructor <init>(LS2/x;IIILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/x$a;->a:LS2/x;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4, p5}, Landroid/media/VolumeProvider;-><init>(IIILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAdjustVolume(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LS2/x$a;->a:LS2/x;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS2/x;->b(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSetVolumeTo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LS2/x$a;->a:LS2/x;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS2/x;->c(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
