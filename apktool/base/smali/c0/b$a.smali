.class public final Lc0/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc0/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc0/b;->b(Lc0/d;)Lc0/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lc0/d;


# direct methods
.method constructor <init>(Lc0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc0/b$a;->a:Lc0/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(La0/o0;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/b$a;->a:Lc0/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lc0/d;->F()La0/S;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, La0/S;->a(La0/o0;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public b(FFFFI)V
    .locals 7

    .line 1
    iget-object v0, p0, Lc0/b$a;->a:Lc0/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lc0/d;->F()La0/S;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move v2, p1

    .line 8
    move v3, p2

    .line 9
    move v4, p3

    .line 10
    move v5, p4

    .line 11
    move v6, p5

    .line 12
    invoke-interface/range {v1 .. v6}, La0/S;->b(FFFFI)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
