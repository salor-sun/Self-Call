.class public final synthetic Lg2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# instance fields
.field public final synthetic q:Lg2/i;


# direct methods
.method public synthetic constructor <init>(Lg2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg2/h;->q:Lg2/i;

    return-void
.end method


# virtual methods
.method public final onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/h;->q:Lg2/i;

    invoke-static {v0, p1}, Lg2/i;->a(Lg2/i;Landroid/graphics/SurfaceTexture;)V

    return-void
.end method
