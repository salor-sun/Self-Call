.class public final LS2/j$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field private final a:I

.field private final b:LS2/a;

.field private final c:I

.field private final d:I

.field private final e:I


# direct methods
.method constructor <init>(ILS2/a;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS2/j$e;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LS2/j$e;->b:LS2/a;

    .line 7
    .line 8
    iput p3, p0, LS2/j$e;->c:I

    .line 9
    .line 10
    iput p4, p0, LS2/j$e;->d:I

    .line 11
    .line 12
    iput p5, p0, LS2/j$e;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()LS2/a;
    .locals 1

    .line 1
    iget-object v0, p0, LS2/j$e;->b:LS2/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LS2/j$e;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LS2/j$e;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LS2/j$e;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, LS2/j$e;->c:I

    .line 2
    .line 3
    return v0
.end method
