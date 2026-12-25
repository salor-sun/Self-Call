.class public final Lh3/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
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
.method public bridge synthetic a(Ljava/lang/Object;Lq3/o;Le3/r;)Lh3/j;
    .locals 0

    .line 1
    check-cast p1, Le3/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lh3/a$a;->b(Le3/C;Lq3/o;Le3/r;)Lh3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Le3/C;Lq3/o;Le3/r;)Lh3/j;
    .locals 0

    .line 1
    invoke-static {p1}, Lw3/F;->g(Le3/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance p3, Lh3/a;

    .line 10
    .line 11
    invoke-direct {p3, p1, p2}, Lh3/a;-><init>(Le3/C;Lq3/o;)V

    .line 12
    .line 13
    .line 14
    return-object p3
.end method
