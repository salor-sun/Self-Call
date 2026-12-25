.class public LM3/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD3/j;


# instance fields
.field private final a:LO3/l;

.field private final b:LG3/d;


# direct methods
.method public constructor <init>(LO3/l;LG3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/z;->a:LO3/l;

    .line 5
    .line 6
    iput-object p2, p0, LM3/z;->b:LG3/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;LD3/h;)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LM3/z;->d(Landroid/net/Uri;LD3/h;)Z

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
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LM3/z;->c(Landroid/net/Uri;IILD3/h;)LF3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Landroid/net/Uri;IILD3/h;)LF3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/z;->a:LO3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, LO3/l;->c(Landroid/net/Uri;IILD3/h;)LF3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-interface {p1}, LF3/v;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    iget-object p4, p0, LM3/z;->b:LG3/d;

    .line 18
    .line 19
    invoke-static {p4, p1, p2, p3}, LM3/q;->a(LG3/d;Landroid/graphics/drawable/Drawable;II)LF3/v;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public d(Landroid/net/Uri;LD3/h;)Z
    .locals 0

    .line 1
    const-string p2, "android.resource"

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
