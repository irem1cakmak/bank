# Banka İç Sistemlerinde Müşteri ve Hesap Yönetimi / Bank Customer & Account Management

## Proje Açıklaması / Project Description

Bu proje, küçük bir bankanın dijital sistemini simüle etmek için tasarlanmıştır.  
Amaç: müşterileri kaydetmek, hesap açmak, işlemleri gerçekleştirmek ve geçmişi takip etmek.

This project simulates the digital system of a small bank.  
Goal: register customers, open accounts, perform transactions, and track history.

## Mimari Parçalar / Architecture Components

### Müşteri / Customer

- Bankaya kayıtlı kullanıcılar, birden fazla hesabı olabilir.  
- Registered users in the bank, can have multiple accounts.

### Hesap / Account

- Müşteri hesapları; IBAN, bakiye ve işlem geçmişi içerir.  
- Customer accounts containing IBAN, balance, and transaction history.

### İşlem / Transaction

- Para yatırma, çekme ve havale gibi aktiviteleri temsil eder.  
- Represents activities like deposit, withdraw, and transfer.

### Banka / Bank

- Tüm müşterileri ve hesapları yönetir, iş kurallarını uygular.  
- Manages all customers and accounts, enforces business rules.

## Veri Kalıcılığı / Data Persistence

Dosya tabanlı kalıcılık kullanılır:  
File-based persistence is used:

- `customers.txt`  
- `accounts.txt`  
- `transactions_{iban}.txt`  

## OOP Kararları / OOP Decisions

- Müşteri, Hesap ve İşlem sınıfları nesne yönelimli tasarım prensiplerine göre oluşturulmuştur.  
- Customer, Account, and Transaction classes are designed with OOP principles.  
- Hesap türleri (Standard, Credit) için kalıtım (Inheritance) ve çok biçimlilik (Polymorphism) kullanılmıştır.  
- Account types (Standard, Credit) use Inheritance and Polymorphism.  
- DTO ve Encapsulation prensipleri veri yönetiminde uygulanmıştır.  
- DTO and Encapsulation principles are applied in data management.  

## Uygulama Akışı / Application Flow

Konsol tabanlı menü ile kullanıcı etkileşimi sağlanır.  
Console-based menu for user interaction.  

Menü örnekleri / Menu examples:

- Yeni müşteri ekle / Add new customer  
- Mevcut müşteriye hesap aç / Open account for existing customer  
- Para yatır/çek / Deposit/Withdraw  
- Havale yap / Transfer  
- Hesap hareketlerini görüntüle / View account transactions  
- Çıkış / Exit
