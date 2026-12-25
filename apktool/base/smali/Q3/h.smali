.class public final LQ3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD3/j;


# instance fields
.field private final a:LG3/d;


# direct methods
.method public constructor <init>(LG3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ3/h;->a:LG3/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;LD3/h;)Z
    .locals 0

    .line 1
    check-cast p1, LA3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LQ3/h;->d(LA3/a;LD3/h;)Z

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
    check-cast p1, LA3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LQ3/h;->c(LA3/a;IILD3/h;)LF3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(LA3/a;IILD3/h;)LF3/v;
    .locals 0

    .line 1
    invoke-interface {p1}, LA3/a;->d()Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LQ3/h;->a:LG3/d;

    .line 6
    .line 7
    invoke-static {p1, p2}, LM3/f;->d(Landroid/graphics/Bitmap;LG3/d;)LM3/f;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public d(LA3/a;LD3/h;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
