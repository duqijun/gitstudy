drop table duqijun1.user;
CREATE TABLE user(
                     id INT PRIMARY KEY AUTO_INCREMENT,
                     username VARCHAR(30) NOT NULL UNIQUE,
                     password VARCHAR(30) NOT NULL,
                     name varchar(30) not null ,
                     email varchar(255) not null,
                     gender varchar(30) not null ,
                     birthdata

);
insert into user( username, password, name, email) value ('admin','123456','admin','2233@sxu.edu.cn');
select *from user;
-- 创建 book 表
CREATE TABLE IF NOT EXISTS book (
                                    id INT AUTO_INCREMENT PRIMARY KEY,
                                    name VARCHAR(100) NOT NULL,
                                    author VARCHAR(100),
                                    publisher VARCHAR(100),
                                    publish_time VARCHAR(50),
                                    description TEXT,
                                    image VARCHAR(200),
                                    stock INT DEFAULT 1
);

-- 创建 borrow 表
CREATE TABLE IF NOT EXISTS borrow (
                                      id INT AUTO_INCREMENT PRIMARY KEY,
                                      user_id INT NOT NULL,
                                      book_id INT NOT NULL,
                                      borrow_time DATETIME,
                                      return_time DATETIME,
                                      status INT DEFAULT 0
);

- 创建 book 表
CREATE TABLE IF NOT EXISTS book (
                                    id INT AUTO_INCREMENT PRIMARY KEY,
                                    name VARCHAR(100) NOT NULL,
                                    author VARCHAR(100),
                                    publisher VARCHAR(100),
                                    publish_time VARCHAR(50),
                                    description TEXT,
                                    image VARCHAR(200),
                                    stock INT DEFAULT 1
);
-- 创建 borrow 表
CREATE TABLE IF NOT EXISTS borrow (
                                      id INT AUTO_INCREMENT PRIMARY KEY,
                                      user_id INT NOT NULL,
                                      book_id INT NOT NULL,
                                      borrow_time DATETIME,
                                      return_time DATETIME,
                                      status INT DEFAULT 0
);

-- 插入图书数据（对应浏览列表中的6本书）
INSERT INTO book (name, author, publisher, publish_time, description, image) VALUES
                                                                                 ('百年孤独', '加西亚·马尔克斯', '南美出版社', '1967年', '拉丁美洲魔幻现实主义文学代表作', '百年孤独.jpg'),
                                                                                 ('活着', '余华', '作家出版社', '1993年', '中国当代文学经典', '活着.jpg'),
                                                                                 ('哈利波特', 'J.K. 罗琳', '布鲁姆斯伯里出版社', '1997年', '奇幻文学系列', '哈利波特.jpg'),
                                                                                 ('平凡的世界', '路遥', '中国文联出版公司', '1986年', '茅盾文学奖作品', '平凡的世界.jpg'),
                                                                                 ('朝花夕拾', '鲁迅', '北京未名社', '1928年', '鲁迅回忆性散文集', '朝花夕拾.jpg'),
                                                                                 ('小王子', '安托万·德·圣-埃克苏佩里', 'Reynal & Hitchcock', '1943年', '经典儿童文学短篇小说', '小王子.jpg');
select *from book;
select  *from borrow
