.class public Lh5/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh5/a;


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
.method public a(Lj4/n;Lm4/d;Lh5/x$a;ZZLh5/n$b;)Lh5/n;
    .locals 7

    .line 1
    new-instance v1, Lh5/l$a;

    .line 2
    .line 3
    invoke-direct {v1, p0}, Lh5/l$a;-><init>(Lh5/l;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh5/w;

    .line 7
    .line 8
    move-object v3, p1

    .line 9
    move-object v2, p3

    .line 10
    move v5, p4

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-direct/range {v0 .. v6}, Lh5/w;-><init>(Lh5/D;Lh5/x$a;Lj4/n;Lh5/n$b;ZZ)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Lm4/d;->a(Lm4/c;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
