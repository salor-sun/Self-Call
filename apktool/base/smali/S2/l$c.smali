.class public final LS2/l$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/CharSequence;

.field private c:Ljava/lang/CharSequence;

.field private d:Ljava/lang/CharSequence;

.field private e:Landroid/graphics/Bitmap;

.field private f:Landroid/net/Uri;

.field private g:Landroid/os/Bundle;

.field private h:Landroid/net/Uri;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()LS2/l;
    .locals 9

    .line 1
    new-instance v0, LS2/l;

    .line 2
    .line 3
    iget-object v1, p0, LS2/l$c;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LS2/l$c;->b:Ljava/lang/CharSequence;

    .line 6
    .line 7
    iget-object v3, p0, LS2/l$c;->c:Ljava/lang/CharSequence;

    .line 8
    .line 9
    iget-object v4, p0, LS2/l$c;->d:Ljava/lang/CharSequence;

    .line 10
    .line 11
    iget-object v5, p0, LS2/l$c;->e:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    iget-object v6, p0, LS2/l$c;->f:Landroid/net/Uri;

    .line 14
    .line 15
    iget-object v7, p0, LS2/l$c;->g:Landroid/os/Bundle;

    .line 16
    .line 17
    iget-object v8, p0, LS2/l$c;->h:Landroid/net/Uri;

    .line 18
    .line 19
    invoke-direct/range {v0 .. v8}, LS2/l;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public b(Ljava/lang/CharSequence;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->d:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(Landroid/os/Bundle;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->g:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Landroid/graphics/Bitmap;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->e:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Landroid/net/Uri;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->f:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Ljava/lang/String;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Landroid/net/Uri;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->h:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/CharSequence;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->c:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(Ljava/lang/CharSequence;)LS2/l$c;
    .locals 0

    .line 1
    iput-object p1, p0, LS2/l$c;->b:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method
