.class public final Lcom/bumptech/glide/integration/avif/AvifGlideModule;
.super LT3/b;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LT3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V
    .locals 3

    .line 1
    new-instance p1, LB3/a;

    .line 2
    .line 3
    invoke-virtual {p2}, Lcom/bumptech/glide/c;->g()LG3/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p1, v0}, LB3/a;-><init>(LG3/d;)V

    .line 8
    .line 9
    .line 10
    const-class v0, Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    const-class v1, Landroid/graphics/Bitmap;

    .line 13
    .line 14
    invoke-virtual {p3, v0, v1, p1}, Lcom/bumptech/glide/i;->o(Ljava/lang/Class;Ljava/lang/Class;LD3/j;)Lcom/bumptech/glide/i;

    .line 15
    .line 16
    .line 17
    new-instance v0, LB3/b;

    .line 18
    .line 19
    invoke-virtual {p3}, Lcom/bumptech/glide/i;->g()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p2}, Lcom/bumptech/glide/c;->f()LG3/b;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-direct {v0, v2, p1, p2}, LB3/b;-><init>(Ljava/util/List;LB3/a;LG3/b;)V

    .line 28
    .line 29
    .line 30
    const-class p1, Ljava/io/InputStream;

    .line 31
    .line 32
    invoke-virtual {p3, p1, v1, v0}, Lcom/bumptech/glide/i;->o(Ljava/lang/Class;Ljava/lang/Class;LD3/j;)Lcom/bumptech/glide/i;

    .line 33
    .line 34
    .line 35
    return-void
.end method
