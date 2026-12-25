.class final LD5/A$a;
.super LD5/A$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD5/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private c:I

.field final synthetic d:LD5/A;


# direct methods
.method public constructor <init>(LD5/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD5/A$a;->d:LD5/A;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LD5/A$c;-><init>(LD5/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, LD5/A$a;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final d(I)V
    .locals 0

    .line 1
    iput p1, p0, LD5/A$a;->c:I

    .line 2
    .line 3
    return-void
.end method
