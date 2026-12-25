.class final LB2/b$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:J

.field private final b:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LB2/b$a;->a:J

    .line 5
    .line 6
    iput-wide p3, p0, LB2/b$a;->b:J

    .line 7
    .line 8
    return-void
.end method

.method static synthetic a(LB2/b$a;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LB2/b$a;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method static synthetic b(LB2/b$a;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LB2/b$a;->a:J

    .line 2
    .line 3
    return-wide v0
.end method
