.class public final Lic/s;
.super Lic/p0;
.source "SourceFile"


# instance fields
.field private final a:Lsb/h;


# direct methods
.method public constructor <init>(Lsb/h;)V
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lic/p0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lic/s;->a:Lsb/h;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lic/p0;)Lic/p0;
    .locals 0

    .line 1
    check-cast p1, Lic/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lic/s;->d(Lic/s;)Lic/s;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b()Lib/d;
    .locals 1

    .line 1
    const-class v0, Lic/s;

    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic c(Lic/p0;)Lic/p0;
    .locals 0

    .line 1
    check-cast p1, Lic/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lic/s;->f(Lic/s;)Lic/s;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Lic/s;)Lic/s;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    new-instance v0, Lic/s;

    .line 5
    .line 6
    iget-object v1, p0, Lic/s;->a:Lsb/h;

    .line 7
    .line 8
    iget-object p1, p1, Lic/s;->a:Lsb/h;

    .line 9
    .line 10
    invoke-static {v1, p1}, Lsb/j;->a(Lsb/h;Lsb/h;)Lsb/h;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, p1}, Lic/s;-><init>(Lsb/h;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final e()Lsb/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lic/s;->a:Lsb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lic/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Lic/s;

    .line 8
    .line 9
    iget-object p1, p1, Lic/s;->a:Lsb/h;

    .line 10
    .line 11
    iget-object v0, p0, Lic/s;->a:Lsb/h;

    .line 12
    .line 13
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public f(Lic/s;)Lic/s;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lic/s;->a:Lsb/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
