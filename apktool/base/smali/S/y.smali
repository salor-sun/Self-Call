.class public final LS/y;
.super LS/a;
.source "SourceFile"


# instance fields
.field private final b:LG/D1;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LG/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/y;->b:LG/D1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(LG/b;)I
    .locals 1

    .line 1
    iget-object v0, p0, LS/y;->b:LG/D1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/D1;->C(LG/b;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, LG/D1;->f0(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public g(LG/b;)LG/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LS/y;->b:LG/D1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/D1;->C(LG/b;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, LG/D1;->b1(I)LG/h0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
