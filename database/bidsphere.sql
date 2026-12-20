create database if not exists bidsphere;
use bidsphere;

create table if not exists users (
    id int primary key auto_increment,
    name varchar(100) not null,
    email varchar(150) not null unique,
    password_hash varchar(255) not null,
    role varchar(20) default 'USER',
    status varchar(20) default 'ACTIVE'
);

create table if not exists categories (
    id int primary key auto_increment,
    category_name varchar(50) not null unique
);

create table if not exists products (
    id int primary key auto_increment,
    name varchar(100) not null,
    description text,
    image varchar(255),
    seller_id int not null,
    category_id int not null,
    foreign key (seller_id) references users(id),
    foreign key (category_id) references categories(id)
);

create table if not exists auctions (
    id int primary key auto_increment,
    product_id int not null,
    starting_price decimal(10,2) not null,
    current_price decimal(10,2),
    min_increment decimal(10,2) not null,
    start_time datetime not null,
    end_time datetime not null,
    status varchar(20) default 'PENDING',
    winner_id INT NULL,
    winning_amount DECIMAL(10,2) NULL,
    foreign key (product_id) references products(id)
);

create table if not exists bids (
    id int primary key auto_increment,
    auction_id int not null,
    bidder_id int not null,
    bid_amount decimal(10,2) not null,
    bid_time timestamp default current_timestamp,
    foreign key (auction_id) references auctions(id),
    foreign key (bidder_id) references users(id)
);

create table if not exists watchlist (
    id int primary key auto_increment,
    user_id int not null,
    auction_id int not null,
    foreign key (user_id) references users(id),
    foreign key (auction_id) references auctions(id),
    unique (user_id, auction_id)
);

insert ignore into categories (category_name) values
('Electronics'),
('Vehicles'),
('Furniture'),
('Fashion'),
('Books'),
('Watches'),
('Sports'),
('Art'),
('Antiques'),
('Others');

show tables;
select * from categories order by id;
