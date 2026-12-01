USE master;
GO
IF EXISTS(SELECT * FROM sys.databases WHERE name = 'MyTunesDB_RSA')
    BEGIN
        ALTER DATABASE MyTunesDB_RSA SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
        DROP DATABASE MyTunesDB_RSA;
    END

CREATE DATABASE MyTunesDB_RSA;
GO
USE MyTunesDB_RSA;
GO
create table dbo.Song
(
    Id int not null IDENTITY (1,1)
        constraint Song_pk
            primary key,
    Title    nvarchar(100) not null,
    Artist   nvarchar(100) not null,
    Length int not null,
    Category nvarchar(100) not null,
    Filepath nvarchar(max) not null
)

    GO

create table dbo.Playlist
(
    Id int not null IDENTITY (1,1)
        constraint Playlist_pk
            primary key,
    Name nvarchar(100) not null
)
GO

CREATE TABLE SongsInPlaylist (
                        RecId INT NOT NULL IDENTITY(1,1) PRIMARY KEY,
                        PlaylistId INT NOT NULL FOREIGN KEY REFERENCES Playlist(Id),
                        SongId INT NOT NULL FOREIGN KEY REFERENCES Song(Id),
                        SortOrder INT NOT NULL
);



INSERT INTO Song (Title, Artist, Category, Length, FilePath)
VALUES
    ('Stand Tall', 'Lena Raine', 'Minecraft', '14', '\audio\song1.mp3'),
    ('Left to Bloom','Lena Raine','Minecraft','13','song2.mp3'),
    ('Infinite Amethyst','Lena Raina','Minecraft','12','song3.mp3'),
    ('Wending','Lena Raine','Minecraft','11','song4.mp3'),
    ('Ancestry','Lena Raine','Minecraft','10','song5.mp3')


