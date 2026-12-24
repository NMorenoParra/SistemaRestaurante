-- MySQL dump 10.13  Distrib 8.0.33, for Win64 (x86_64)
--
-- Host: localhost    Database: restaurante
-- ------------------------------------------------------
-- Server version	5.5.5-10.4.32-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `detallepedido`
--

DROP TABLE IF EXISTS `detallepedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detallepedido` (
  `IdDetalle` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Pedido` int(10) unsigned NOT NULL,
  `Plato` smallint(5) unsigned NOT NULL,
  `Cantidad` tinyint(3) unsigned NOT NULL,
  `Subtotal` double DEFAULT NULL,
  PRIMARY KEY (`IdDetalle`),
  KEY `Pedido` (`Pedido`),
  KEY `Plato` (`Plato`),
  CONSTRAINT `detallepedido_ibfk_1` FOREIGN KEY (`Pedido`) REFERENCES `pedido` (`IdPedido`),
  CONSTRAINT `detallepedido_ibfk_2` FOREIGN KEY (`Plato`) REFERENCES `plato` (`IdPlato`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detallepedido`
--

LOCK TABLES `detallepedido` WRITE;
/*!40000 ALTER TABLE `detallepedido` DISABLE KEYS */;
INSERT INTO `detallepedido` VALUES (1,1,1,1,12.5),(2,1,5,2,15),(3,1,6,1,5),(4,1,6,1,8),(5,2,8,1,14),(6,2,10,1,6.5),(7,3,2,1,18),(8,3,9,1,15.5),(9,3,5,1,7.5),(10,4,1,2,25),(11,4,3,1,13),(12,5,1,1,12.5);
/*!40000 ALTER TABLE `detallepedido` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ingredienteplato`
--

DROP TABLE IF EXISTS `ingredienteplato`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ingredienteplato` (
  `IdIngrediente` tinyint(3) unsigned NOT NULL AUTO_INCREMENT,
  `Producto` int(10) unsigned NOT NULL,
  `Plato` smallint(5) unsigned NOT NULL,
  `Cantidad` double NOT NULL,
  PRIMARY KEY (`IdIngrediente`),
  KEY `Producto` (`Producto`),
  KEY `Plato` (`Plato`),
  CONSTRAINT `ingredienteplato_ibfk_1` FOREIGN KEY (`Producto`) REFERENCES `producto` (`IdProducto`),
  CONSTRAINT `ingredienteplato_ibfk_2` FOREIGN KEY (`Plato`) REFERENCES `plato` (`IdPlato`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ingredienteplato`
--

LOCK TABLES `ingredienteplato` WRITE;
/*!40000 ALTER TABLE `ingredienteplato` DISABLE KEYS */;
INSERT INTO `ingredienteplato` VALUES (1,1,1,0.2),(2,3,1,0.25),(3,1,2,0.15),(4,2,2,0.2),(5,5,2,1),(6,8,2,0.1),(7,3,3,0.3),(8,10,3,0.25),(9,1,3,0.1),(10,5,4,2),(11,6,4,0.1),(12,14,4,0.05),(13,7,4,0.15),(14,7,5,0.2),(15,8,5,0.2),(16,15,5,0.15),(17,10,6,0.3),(18,9,6,0.2),(19,13,6,0.02),(20,11,6,0.05),(21,1,7,0.15),(22,8,7,0.2),(23,5,7,1),(24,1,8,0.1),(25,2,8,0.2),(26,10,8,0.1),(27,3,9,0.25),(28,10,9,0.3),(29,13,9,0.02),(30,15,10,0.15),(31,6,10,0.1),(32,14,10,0.05);
/*!40000 ALTER TABLE `ingredienteplato` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mesa`
--

DROP TABLE IF EXISTS `mesa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mesa` (
  `IdMesa` tinyint(3) unsigned NOT NULL AUTO_INCREMENT,
  `Capacidad` tinyint(3) unsigned NOT NULL,
  `Estado` enum('Disponible','No Disponible') DEFAULT 'Disponible',
  `EstadoMesa` enum('Activo','Inactivo') DEFAULT 'Activo',
  PRIMARY KEY (`IdMesa`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mesa`
--

LOCK TABLES `mesa` WRITE;
/*!40000 ALTER TABLE `mesa` DISABLE KEYS */;
INSERT INTO `mesa` VALUES (1,4,'Disponible','Activo'),(2,2,'No Disponible','Activo'),(3,6,'Disponible','Activo'),(4,8,'Disponible','Activo'),(5,4,'Disponible','Activo'),(6,2,'Disponible','Activo'),(7,10,'Disponible','Activo'),(8,4,'Disponible','Inactivo'),(9,6,'Disponible','Activo'),(10,2,'Disponible','Activo'),(11,4,'Disponible','Activo'),(12,8,'Disponible','Activo'),(13,2,'Disponible','Activo');
/*!40000 ALTER TABLE `mesa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movimientocontable`
--

DROP TABLE IF EXISTS `movimientocontable`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movimientocontable` (
  `IdMovimiento` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Tipo` enum('Ingreso','Egreso') NOT NULL,
  `Descripcion` varchar(255) NOT NULL,
  `Monto` double NOT NULL,
  `FechaHora` datetime NOT NULL,
  `EstadoMovimiento` enum('Activo','Inactivo') DEFAULT 'Activo',
  PRIMARY KEY (`IdMovimiento`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movimientocontable`
--

LOCK TABLES `movimientocontable` WRITE;
/*!40000 ALTER TABLE `movimientocontable` DISABLE KEYS */;
INSERT INTO `movimientocontable` VALUES (1,'Ingreso','Venta de almuerzo ejecutivo',35000,'2025-07-20 12:30:00','Activo'),(2,'Ingreso','Venta de combo familiar',58000,'2025-07-20 13:45:00','Activo'),(3,'Egreso','Compra de carne para inventario',150000,'2025-07-19 08:00:00','Activo'),(4,'Ingreso','Venta de bebidas',12000,'2025-07-20 14:15:00','Activo'),(5,'Egreso','Pago de nómina cocineros',2800000,'2025-07-15 17:00:00','Activo'),(6,'Ingreso','Servicio a domicilio',45000,'2025-07-19 19:00:00','Activo'),(7,'Egreso','Compra de verduras y frutas',90000,'2025-07-18 07:45:00','Activo'),(8,'Ingreso','Venta de plato especial del día',30000,'2025-07-20 13:10:00','Activo'),(9,'Egreso','Pago de factura eléctrica',350000,'2025-07-10 16:30:00','Activo'),(10,'Ingreso','Ingreso por reserva grupal',200000,'2025-07-20 20:00:00','Activo'),(11,'Egreso','Compra de utensilios de cocina',120000,'2025-07-12 10:30:00','Activo'),(12,'Ingreso','Venta de menú infantil',18000,'2025-07-20 12:50:00','Activo'),(13,'Egreso','Mantenimiento de equipos',75000,'2025-07-14 09:20:00','Activo'),(14,'Ingreso','Propina adicional',5000,'2025-07-20 14:40:00','Activo'),(15,'Egreso','Compra de empaques para domicilios',40000,'2025-07-18 11:00:00','Activo'),(16,'Ingreso','Venta de postres',10000,'2025-07-20 15:10:00','Activo'),(17,'Egreso','Publicidad en redes sociales',60000,'2025-07-13 18:00:00','Activo'),(18,'Ingreso','Venta en evento privado',450000,'2025-07-17 21:00:00','Activo'),(19,'Egreso','Pago de arriendo del local',1200000,'2025-07-01 09:00:00','Activo'),(20,'Ingreso','Venta desayuno ejecutivo',22000,'2025-07-20 09:30:00','Activo');
/*!40000 ALTER TABLE `movimientocontable` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pedido`
--

DROP TABLE IF EXISTS `pedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pedido` (
  `IdPedido` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Mesa` tinyint(3) unsigned NOT NULL,
  `Usuario` smallint(5) unsigned NOT NULL,
  `FechaHora` datetime NOT NULL,
  `Estado` enum('Pendiente','Entregado') DEFAULT 'Pendiente',
  `ValorTotal` double NOT NULL,
  PRIMARY KEY (`IdPedido`),
  KEY `Mesa` (`Mesa`),
  KEY `Usuario` (`Usuario`),
  CONSTRAINT `pedido_ibfk_1` FOREIGN KEY (`Mesa`) REFERENCES `mesa` (`IdMesa`),
  CONSTRAINT `pedido_ibfk_2` FOREIGN KEY (`Usuario`) REFERENCES `usuario` (`IdUsuario`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pedido`
--

LOCK TABLES `pedido` WRITE;
/*!40000 ALTER TABLE `pedido` DISABLE KEYS */;
INSERT INTO `pedido` VALUES (1,1,5,'2025-07-24 09:49:07','Pendiente',32.5),(2,2,5,'2025-07-24 09:49:07','Pendiente',21.5),(3,3,5,'2025-07-24 09:49:07','Entregado',39.5),(4,4,1,'2025-07-24 12:40:11','Pendiente',38),(5,1,1,'2025-07-24 12:40:47','Pendiente',12.5);
/*!40000 ALTER TABLE `pedido` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `plato`
--

DROP TABLE IF EXISTS `plato`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `plato` (
  `IdPlato` smallint(5) unsigned NOT NULL AUTO_INCREMENT,
  `Nombre` varchar(50) NOT NULL,
  `Descripcion` varchar(255) NOT NULL,
  `Precio` double NOT NULL,
  `Categoria` varchar(100) NOT NULL,
  `EstadoPlato` enum('Activo','Inactivo') DEFAULT 'Activo',
  PRIMARY KEY (`IdPlato`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `plato`
--

LOCK TABLES `plato` WRITE;
/*!40000 ALTER TABLE `plato` DISABLE KEYS */;
INSERT INTO `plato` VALUES (1,'Arroz con Pollo','Arroz blanco con pechuga de pollo y verduras',12.5,'Almuerzo','Activo'),(2,'Bandeja Paisa','Plato típico con arroz, carne molida, huevo, plátano',18,'Almuerzo','Activo'),(3,'Pollo Guisado','Pechuga de pollo en salsa con papas y arroz',13,'Almuerzo','Activo'),(4,'Desayuno Colombiano','Huevos, pan integral, café y fruta',9.5,'Desayuno','Activo'),(5,'Ensalada de Frutas','Manzanas, plátanos, yogurt y miel',7.5,'Postre','Activo'),(6,'Sopa de Verduras','Papas, tomate, sal y aceite vegetal',8,'Entrada','Activo'),(7,'Arroz a la Cubana','Arroz blanco con plátano maduro y huevo',10,'Almuerzo','Activo'),(8,'Tamal','Arroz, carne y verduras envueltas en hoja de plátano',14,'Desayuno','Activo'),(9,'Ajiaco Santafereño','Sopa de papas, pollo y mazorca',15.5,'Almuerzo','Activo'),(10,'Desayuno Ligero','Yogurt con pan integral y café',6.5,'Desayuno','Activo');
/*!40000 ALTER TABLE `plato` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producto`
--

DROP TABLE IF EXISTS `producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `IdProducto` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `Nombre` varchar(255) NOT NULL,
  `Stock` double NOT NULL,
  `PrecioUnitario` double NOT NULL,
  `EstadoProducto` enum('Activo','Inactivo') DEFAULT 'Activo',
  PRIMARY KEY (`IdProducto`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto`
--

LOCK TABLES `producto` WRITE;
/*!40000 ALTER TABLE `producto` DISABLE KEYS */;
INSERT INTO `producto` VALUES (1,'Arroz Blanco Grano Largo 5kg',300,8.5,'Activo'),(2,'Carne de Res Molida Premium 1kg',150,12,'Activo'),(3,'Pechuga de Pollo Fresca 500g',200,6.75,'Activo'),(4,'Leche Entera UHT 1 Litro',500,2.1,'Activo'),(5,'Huevos Grandes Docena',180,3.8,'Activo'),(6,'Pan Integral Rebanado 450g',100,2.5,'Activo'),(7,'Manzanas Rojas (Kg)',250,2.99,'Activo'),(8,'Plátanos Maduros (Kg)',220,1.5,'Activo'),(9,'Tomates Chonto (Kg)',190,2.2,'Activo'),(10,'Papas Sabaneras (Kg)',350,1.8,'Activo'),(11,'Aceite Vegetal 900ml',120,4.5,'Activo'),(12,'Azúcar Blanca 1kg',280,2,'Activo'),(13,'Sal Refinada 1kg',300,0.9,'Activo'),(14,'Café Molido Tostado 250g',90,5.75,'Activo'),(15,'Yogurt Natural Descremado 150g',160,1.2,'Activo');
/*!40000 ALTER TABLE `producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `IdUsuario` smallint(5) unsigned NOT NULL AUTO_INCREMENT,
  `Documento` bigint(20) unsigned NOT NULL,
  `NombreCompleto` varchar(50) NOT NULL,
  `Rol` enum('Administrador','Cajero','Mesero','Cocinero') NOT NULL,
  `Correo` varchar(50) NOT NULL,
  `Clave` varchar(50) NOT NULL,
  `Celular` varchar(255) NOT NULL,
  `FechaRegistro` date NOT NULL,
  `Especialidad` varchar(50) DEFAULT NULL,
  `EstadoUsuario` enum('Activo','Inactivo') DEFAULT 'Activo',
  PRIMARY KEY (`IdUsuario`),
  UNIQUE KEY `Documento` (`Documento`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,1001001021,'Administrador Demo','Administrador','admin.demo@example.com','claveDemoAdmin','3000000001','2025-07-24',NULL,'Activo'),(2,1001001022,'Cajero Demo','Cajero','cajero.demo@example.com','claveDemoCajero','3000000002','2025-07-24',NULL,'Activo'),(3,1001001001,'Ana García','Administrador','ana.garcia@example.com','claveAna123','3001234567','2023-01-15',NULL,'Activo'),(4,1001001002,'Luis Fernández','Cajero','luis.fernandez@example.com','claveLuis456','3012345678','2023-02-20',NULL,'Activo'),(5,1001001003,'Marta López','Mesero','marta.lopez@example.com','claveMarta789','3023456789','2023-03-10',NULL,'Activo'),(6,1001001004,'Carlos Ruiz','Cocinero','carlos.ruiz@example.com','claveCarlosABC','3034567891','2023-04-05','Cocina Mediterránea','Activo'),(7,1001001005,'Sofía Pérez','Cocinero','sofia.perez@example.com','claveSofiaDEF','3045678901','2023-05-12','Repostería','Activo'),(8,1001001006,'Diego Gómez','Mesero','diego.gomez@example.com','claveDiegoGHI','3056789012','2023-06-01',NULL,'Activo'),(9,1001001007,'Laura Díaz','Cajero','laura.diaz@example.com','claveLauraJKL','3067890123','2023-07-22',NULL,'Activo'),(10,1001001008,'Javier Torres','Administrador','javier.torres@example.com','claveJavierMNO','3078901234','2023-08-18',NULL,'Activo'),(11,1001001009,'Elena Sánchez','Cocinero','elena.sanchez@example.com','claveElenaPQR','3089012345','2023-09-03','Cocina Asiática','Activo'),(12,1001001010,'Pablo Morales','Mesero','pablo.morales@example.com','clavePabloSTU','3090123456','2023-10-14',NULL,'Activo'),(13,1001001011,'Carmen Romero','Cajero','carmen.romero@example.com','claveCarmenVWX','3101234567','2023-11-25',NULL,'Activo'),(14,1001001012,'Ricardo Vega','Cocinero','ricardo.vega@example.com','claveRicardoYZB','3112345678','2023-12-09','Cocina Francesa','Activo'),(15,1001001013,'Isabel Castro','Administrador','isabel.castro@example.com','claveIsabelCDE','3123456789','2024-01-02',NULL,'Activo'),(16,1001001014,'Sergio Gil','Mesero','sergio.gil@example.com','claveSergioFGH','3134567890','2024-02-17',NULL,'Activo'),(17,1001001015,'Natalia Ramos','Cocinero','natalia.ramos@example.com','claveNataliaIJK','3145678901','2024-03-21','Cocina Vegetariana','Activo'),(18,1001001016,'Fernando Soto','Cajero','fernando.soto@example.com','claveFernandoLMN','3156789012','2024-04-08',NULL,'Activo'),(19,1001001017,'Patricia Herrera','Mesero','patricia.herrera@example.com','clavePatriciaOPQ','3167890123','2024-05-30',NULL,'Activo'),(20,1001001018,'Alejandro Vargas','Cocinero','alejandro.vargas@example.com','claveAlejandroRST','3178901234','2024-06-19','Parrilla','Activo'),(21,1001001019,'Monica Nuñez','Administrador','monica.nunez@example.com','claveMonicaUVW','3189012345','2024-07-07',NULL,'Activo'),(22,1001001020,'Roberto Morales','Mesero','roberto.morales@example.com','claveRobertoXYZ','3190123456','2024-07-15',NULL,'Inactivo'),(23,1001001023,'Mateo Rincón','Administrador','mateo.rincon@example.com','claveMateoABC','3000000003','2024-07-24',NULL,'Activo');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-23 23:26:31
