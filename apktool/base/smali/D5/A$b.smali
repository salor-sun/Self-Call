.class final LD5/A$b;
.super LD5/A$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD5/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private c:D

.field final synthetic d:LD5/A;


# direct methods
.method public constructor <init>(LD5/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD5/A$b;->d:LD5/A;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LD5/A$c;-><init>(LD5/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()D
    .locals 2

    .line 1
    iget-wide v0, p0, LD5/A$b;->c:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LD5/A$b;->c:D

    .line 2
    .line 3
    return-void
.end method
