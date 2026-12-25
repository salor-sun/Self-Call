.class final LN1/P$k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN1/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "k"
.end annotation


# instance fields
.field public final a:LD1/M;

.field public final b:J

.field public final c:J

.field public d:J


# direct methods
.method private constructor <init>(LD1/M;JJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LN1/P$k;->a:LD1/M;

    .line 4
    iput-wide p2, p0, LN1/P$k;->b:J

    .line 5
    iput-wide p4, p0, LN1/P$k;->c:J

    return-void
.end method

.method synthetic constructor <init>(LD1/M;JJLN1/P$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LN1/P$k;-><init>(LD1/M;JJ)V

    return-void
.end method
