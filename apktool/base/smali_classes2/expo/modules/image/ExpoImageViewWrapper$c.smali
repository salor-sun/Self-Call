.class final Lexpo/modules/image/ExpoImageViewWrapper$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/image/ExpoImageViewWrapper;->onResourceReady(Lv9/r;Landroid/graphics/drawable/Drawable;Z)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lv9/h;

.field final synthetic r:Lv9/r;

.field final synthetic s:Lexpo/modules/image/ExpoImageViewWrapper;


# direct methods
.method constructor <init>(Lv9/h;Lv9/r;Lexpo/modules/image/ExpoImageViewWrapper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/image/ExpoImageViewWrapper$c;->q:Lv9/h;

    .line 2
    .line 3
    iput-object p2, p0, Lexpo/modules/image/ExpoImageViewWrapper$c;->r:Lv9/r;

    .line 4
    .line 5
    iput-object p3, p0, Lexpo/modules/image/ExpoImageViewWrapper$c;->s:Lexpo/modules/image/ExpoImageViewWrapper;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lv9/r;
    .locals 3

    .line 1
    iget-object v0, p0, Lexpo/modules/image/ExpoImageViewWrapper$c;->q:Lv9/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv9/h;->g()Lv9/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lexpo/modules/image/ExpoImageViewWrapper$c;->r:Lv9/r;

    .line 10
    .line 11
    iget-object v2, p0, Lexpo/modules/image/ExpoImageViewWrapper$c;->s:Lexpo/modules/image/ExpoImageViewWrapper;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, Lexpo/modules/image/ExpoImageViewWrapper;->getRequestManager$expo_image_release()Lcom/bumptech/glide/l;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lv9/r;->i(Lcom/bumptech/glide/l;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object v0

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/image/ExpoImageViewWrapper$c;->a()Lv9/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
