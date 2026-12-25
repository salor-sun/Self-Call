.class public LSb/w;
.super Ljava/util/AbstractList;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;
.implements LSb/n;


# instance fields
.field private final q:LSb/n;


# direct methods
.method public constructor <init>(LSb/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/w;->q:LSb/n;

    .line 5
    .line 6
    return-void
.end method

.method static synthetic a(LSb/w;)LSb/n;
    .locals 0

    .line 1
    iget-object p0, p0, LSb/w;->q:LSb/n;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public K()LSb/n;
    .locals 0

    .line 1
    return-object p0
.end method

.method public b(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LSb/w;->q:LSb/n;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    return-object p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LSb/w;->b(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, LSb/w$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LSb/w$b;-><init>(LSb/w;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 1

    .line 1
    new-instance v0, LSb/w$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LSb/w$a;-><init>(LSb/w;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public m()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LSb/w;->q:LSb/n;

    .line 2
    .line 3
    invoke-interface {v0}, LSb/n;->m()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, LSb/w;->q:LSb/n;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t(LSb/d;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public v(I)LSb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LSb/w;->q:LSb/n;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LSb/n;->v(I)LSb/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
