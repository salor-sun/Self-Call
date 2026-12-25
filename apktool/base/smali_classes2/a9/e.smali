.class public final La9/e;
.super La9/a;
.source "SourceFile"


# instance fields
.field private final g:Ljava/lang/String;

.field private final h:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, La9/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "vnd.android.cursor.item/nickname"

    .line 5
    .line 6
    iput-object v0, p0, La9/e;->g:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "value"

    .line 9
    .line 10
    iput-object v0, p0, La9/e;->h:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La9/e;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La9/e;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method protected m(Landroid/database/Cursor;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "cursor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, La9/a;->m(Landroid/database/Cursor;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_5

    .line 11
    .line 12
    const-string v0, "data2"

    .line 13
    .line 14
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/4 v0, 0x1

    .line 23
    if-eq p1, v0, :cond_4

    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    if-eq p1, v0, :cond_3

    .line 27
    .line 28
    const/4 v0, 0x3

    .line 29
    if-eq p1, v0, :cond_2

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    if-eq p1, v0, :cond_1

    .line 33
    .line 34
    const/4 v0, 0x5

    .line 35
    if-eq p1, v0, :cond_0

    .line 36
    .line 37
    const-string p1, "unknown"

    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_0
    const-string p1, "initials"

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_1
    const-string p1, "shortName"

    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_2
    const-string p1, "maidenName"

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_3
    const-string p1, "otherName"

    .line 50
    .line 51
    return-object p1

    .line 52
    :cond_4
    const-string p1, "nickname"

    .line 53
    .line 54
    return-object p1

    .line 55
    :cond_5
    return-object v0
.end method

.method public s(Ljava/lang/String;)I
    .locals 1

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sparse-switch v0, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :sswitch_0
    const-string v0, "default"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :sswitch_1
    const-string v0, "maidenName"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x3

    .line 32
    return p1

    .line 33
    :sswitch_2
    const-string v0, "initials"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/4 p1, 0x5

    .line 43
    return p1

    .line 44
    :sswitch_3
    const-string v0, "otherName"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const/4 p1, 0x2

    .line 54
    return p1

    .line 55
    :sswitch_4
    const-string v0, "shortName"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    const/4 p1, 0x4

    .line 65
    return p1

    .line 66
    :cond_5
    :goto_0
    const/4 p1, 0x0

    .line 67
    return p1

    .line 68
    nop

    .line 69
    :sswitch_data_0
    .sparse-switch
        -0x78e42ad9 -> :sswitch_4
        -0x73fe9a45 -> :sswitch_3
        0x100991af -> :sswitch_2
        0x290a4543 -> :sswitch_1
        0x5c13d641 -> :sswitch_0
    .end sparse-switch
.end method
