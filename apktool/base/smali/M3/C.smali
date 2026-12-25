.class public final LM3/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM3/C$a;
    }
.end annotation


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
.method public bridge synthetic a(Ljava/lang/Object;LD3/h;)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LM3/C;->d(Landroid/graphics/Bitmap;LD3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;IILD3/h;)LF3/v;
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LM3/C;->c(Landroid/graphics/Bitmap;IILD3/h;)LF3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Landroid/graphics/Bitmap;IILD3/h;)LF3/v;
    .locals 0

    .line 1
    new-instance p2, LM3/C$a;

    .line 2
    .line 3
    invoke-direct {p2, p1}, LM3/C$a;-><init>(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method

.method public d(Landroid/graphics/Bitmap;LD3/h;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
