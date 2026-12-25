.class public final Lh3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh3/h$a;
    }
.end annotation


# instance fields
.field private final a:Landroid/graphics/drawable/Drawable;

.field private final b:Lq3/o;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Lq3/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh3/h;->a:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    iput-object p2, p0, Lh3/h;->b:Lq3/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LQa/e;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object p1, p0, Lh3/h;->a:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-static {p1}, Lw3/F;->h(Landroid/graphics/drawable/Drawable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    new-instance v0, Lh3/l;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    sget-object v1, Lw3/g;->a:Lw3/g;

    .line 12
    .line 13
    iget-object v2, p0, Lh3/h;->a:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v3, p0, Lh3/h;->b:Lq3/o;

    .line 16
    .line 17
    invoke-static {v3}, Lq3/i;->g(Lq3/o;)Landroid/graphics/Bitmap$Config;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v4, p0, Lh3/h;->b:Lq3/o;

    .line 22
    .line 23
    invoke-virtual {v4}, Lq3/o;->k()Lr3/f;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v5, p0, Lh3/h;->b:Lq3/o;

    .line 28
    .line 29
    invoke-virtual {v5}, Lq3/o;->j()Lr3/e;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v6, p0, Lh3/h;->b:Lq3/o;

    .line 34
    .line 35
    invoke-virtual {v6}, Lq3/o;->i()Lr3/c;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    sget-object v7, Lr3/c;->r:Lr3/c;

    .line 40
    .line 41
    if-ne v6, v7, :cond_0

    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v6, 0x0

    .line 46
    :goto_0
    invoke-virtual/range {v1 .. v6}, Lw3/g;->a(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;Lr3/f;Lr3/e;Z)Landroid/graphics/Bitmap;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lh3/h;->b:Lq3/o;

    .line 51
    .line 52
    invoke-virtual {v2}, Lq3/o;->c()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    new-instance v3, Landroid/graphics/drawable/BitmapDrawable;

    .line 61
    .line 62
    invoke-direct {v3, v2, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    iget-object v3, p0, Lh3/h;->a:Landroid/graphics/drawable/Drawable;

    .line 67
    .line 68
    :goto_1
    invoke-static {v3}, Le3/u;->c(Landroid/graphics/drawable/Drawable;)Le3/n;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    sget-object v2, Lf3/j;->r:Lf3/j;

    .line 73
    .line 74
    invoke-direct {v0, v1, p1, v2}, Lh3/l;-><init>(Le3/n;ZLf3/j;)V

    .line 75
    .line 76
    .line 77
    return-object v0
.end method
