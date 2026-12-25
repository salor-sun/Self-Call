.class final Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;
.super Lcom/bumptech/glide/GeneratedAppGlideModule;
.source "SourceFile"


# instance fields
.field private final a:Lexpo/modules/image/ExpoImageAppGlideModule;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/GeneratedAppGlideModule;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lexpo/modules/image/ExpoImageAppGlideModule;

    .line 5
    .line 6
    invoke-direct {p1}, Lexpo/modules/image/ExpoImageAppGlideModule;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lexpo/modules/image/ExpoImageAppGlideModule;

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    const-string v0, "Glide"

    .line 13
    .line 14
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const-string p1, "Discovered AppGlideModule from annotation: expo.modules.image.ExpoImageAppGlideModule"

    .line 21
    .line 22
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    const-string p1, "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.avif.AvifGlideModule"

    .line 26
    .line 27
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    const-string p1, "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.okhttp3.OkHttpLibraryGlideModule"

    .line 31
    .line 32
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    const-string p1, "Discovered LibraryGlideModule from annotation: com.github.penfeizhou.animation.glide.GlideAnimationModule"

    .line 36
    .line 37
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    const-string p1, "Discovered LibraryGlideModule from annotation: expo.modules.image.blurhash.BlurhashModule"

    .line 41
    .line 42
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    const-string p1, "Discovered LibraryGlideModule from annotation: expo.modules.image.dataurls.Base64Module"

    .line 46
    .line 47
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    const-string p1, "Discovered LibraryGlideModule from annotation: expo.modules.image.decodedsource.DecodedModule"

    .line 51
    .line 52
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    const-string p1, "Discovered LibraryGlideModule from annotation: expo.modules.image.okhttp.ExpoImageOkHttpClientGlideModule"

    .line 56
    .line 57
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    const-string p1, "Discovered LibraryGlideModule from annotation: expo.modules.image.svg.SVGModule"

    .line 61
    .line 62
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    const-string p1, "Discovered LibraryGlideModule from annotation: expo.modules.image.thumbhash.ThumbhashModule"

    .line 66
    .line 67
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/bumptech/glide/integration/avif/AvifGlideModule;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/integration/avif/AvifGlideModule;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lcom/bumptech/glide/integration/avif/AvifGlideModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/bumptech/glide/integration/okhttp3/OkHttpLibraryGlideModule;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/bumptech/glide/integration/okhttp3/OkHttpLibraryGlideModule;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1, p2, p3}, Lcom/bumptech/glide/integration/okhttp3/OkHttpLibraryGlideModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/github/penfeizhou/animation/glide/GlideAnimationModule;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/github/penfeizhou/animation/glide/GlideAnimationModule;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1, p2, p3}, Lcom/github/penfeizhou/animation/glide/GlideAnimationModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Lexpo/modules/image/blurhash/BlurhashModule;

    .line 26
    .line 27
    invoke-direct {v0}, Lexpo/modules/image/blurhash/BlurhashModule;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1, p2, p3}, Lexpo/modules/image/blurhash/BlurhashModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Lexpo/modules/image/dataurls/Base64Module;

    .line 34
    .line 35
    invoke-direct {v0}, Lexpo/modules/image/dataurls/Base64Module;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1, p2, p3}, Lexpo/modules/image/dataurls/Base64Module;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lexpo/modules/image/decodedsource/DecodedModule;

    .line 42
    .line 43
    invoke-direct {v0}, Lexpo/modules/image/decodedsource/DecodedModule;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1, p2, p3}, Lexpo/modules/image/decodedsource/DecodedModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Lexpo/modules/image/okhttp/ExpoImageOkHttpClientGlideModule;

    .line 50
    .line 51
    invoke-direct {v0}, Lexpo/modules/image/okhttp/ExpoImageOkHttpClientGlideModule;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p1, p2, p3}, Lexpo/modules/image/okhttp/ExpoImageOkHttpClientGlideModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Lexpo/modules/image/svg/SVGModule;

    .line 58
    .line 59
    invoke-direct {v0}, Lexpo/modules/image/svg/SVGModule;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1, p2, p3}, Lexpo/modules/image/svg/SVGModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lexpo/modules/image/thumbhash/ThumbhashModule;

    .line 66
    .line 67
    invoke-direct {v0}, Lexpo/modules/image/thumbhash/ThumbhashModule;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p1, p2, p3}, Lexpo/modules/image/thumbhash/ThumbhashModule;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lexpo/modules/image/ExpoImageAppGlideModule;

    .line 74
    .line 75
    invoke-virtual {v0, p1, p2, p3}, LT3/b;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public b(Landroid/content/Context;Lcom/bumptech/glide/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lexpo/modules/image/ExpoImageAppGlideModule;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lexpo/modules/image/ExpoImageAppGlideModule;->b(Landroid/content/Context;Lcom/bumptech/glide/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->a:Lexpo/modules/image/ExpoImageAppGlideModule;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/bumptech/glide/module/AppGlideModule;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method bridge synthetic e()LS3/o$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->f()Lcom/bumptech/glide/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method f()Lcom/bumptech/glide/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/bumptech/glide/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
