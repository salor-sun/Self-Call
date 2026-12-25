.class public LU6/f;
.super LU6/e;
.source "SourceFile"


# static fields
.field static final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "EXIF"

    .line 2
    .line 3
    invoke-static {v0}, LU6/e;->a(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sput v0, LU6/f;->d:I

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LU6/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
