CREATE TABLE IF NOT EXISTS `product` (
    `pid` VARCHAR(45) NOT NULL,
    `pname` VARCHAR(100) NULL DEFAULT NULL,
    `ptype` VARCHAR(200) NULL DEFAULT NULL,
    `pinfo` VARCHAR(350) NULL DEFAULT NULL,
    `pprice` DECIMAL(12,2) NULL DEFAULT NULL,
    `pquantity` INT NULL DEFAULT NULL,
    `image` LONGBLOB NULL DEFAULT NULL,
    PRIMARY KEY (`pid`)
);

CREATE TABLE IF NOT EXISTS `orders` (
    `orderid` VARCHAR(45) NOT NULL,
    `prodid` VARCHAR(45) NOT NULL,
    `quantity` INT NULL DEFAULT NULL,
    `amount` DECIMAL(10,2) NULL DEFAULT NULL,
    `shipped` INT NOT NULL DEFAULT 0,
    `order_date` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`orderid`, `prodid`),
    UNIQUE KEY `orderid_unique` (`orderid`),
    INDEX `productid_idx` (`prodid`),
    CONSTRAINT `productid`
        FOREIGN KEY (`prodid`)
        REFERENCES `product` (`pid`)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS `user` (
    `email` VARCHAR(60) NOT NULL,
    `name` VARCHAR(30) NULL DEFAULT NULL,
    `mobile` BIGINT NULL DEFAULT NULL,
    `address` VARCHAR(250) NULL DEFAULT NULL,
    `pincode` INT NULL DEFAULT NULL,
    `password` VARCHAR(20) NULL DEFAULT NULL,
    `userimage` LONGBLOB NULL DEFAULT NULL,
    `is_active` BOOLEAN DEFAULT TRUE,
    PRIMARY KEY (`email`)
);

CREATE TABLE IF NOT EXISTS `transactions` (
    `transid` VARCHAR(45) NOT NULL,
    `username` VARCHAR(60) NULL DEFAULT NULL,
    `time` DATETIME NULL DEFAULT NULL,
    `amount` DECIMAL(10,2) NULL DEFAULT NULL,
    `status` VARCHAR(20) NULL DEFAULT 'paid',
    PRIMARY KEY (`transid`),
    INDEX `truserid_idx` (`username` ASC),
    CONSTRAINT `truserid`
        FOREIGN KEY (`username`)
        REFERENCES `user` (`email`)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS `user_demand` (
    `username` VARCHAR(60) NOT NULL,
    `prodid` VARCHAR(45) NOT NULL,
    `quantity` INT NULL DEFAULT NULL,
    PRIMARY KEY (`username`, `prodid`),
    INDEX `prodid_idx` (`prodid`),
    CONSTRAINT `userdemailemail`
        FOREIGN KEY (`username`)
        REFERENCES `user` (`email`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT `prodid_fk`
        FOREIGN KEY (`prodid`)
        REFERENCES `product` (`pid`)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS `usercart` (
    `username` VARCHAR(60) NULL DEFAULT NULL,
    `prodid` VARCHAR(45) NULL DEFAULT NULL,
    `quantity` INT NULL DEFAULT NULL,
    INDEX `useremail_idx` (`username`),
    INDEX `prodidcart_idx` (`prodid`),
    CONSTRAINT `useremail`
        FOREIGN KEY (`username`)
        REFERENCES `user` (`email`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT `prodidcart`
        FOREIGN KEY (`prodid`)
        REFERENCES `product` (`pid`)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);


