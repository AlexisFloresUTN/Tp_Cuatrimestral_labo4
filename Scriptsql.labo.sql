create schema HomeBanking;

use HomeBanking;

CREATE TABLE TiposDeCuenta
(

ID_TipoCuenta INT PRIMARY KEY AUTO_INCREMENT,
Descripcion VARCHAR(50) NOT NULL

);

CREATE TABLE TiposDeMovimiento
(

ID_TipoMovimiento  INT PRIMARY KEY AUTO_INCREMENT,
Descripcion VARCHAR(50) NOT NULL

);

CREATE TABLE Nacionalidades
(

ID_Nacionalidad INT PRIMARY KEY AUTO_INCREMENT,
Descripcion VARCHAR(50) NOT NULL

);

CREATE TABLE Provincias
(

ID_Provincia INT PRIMARY KEY AUTO_INCREMENT,
Descripcion VARCHAR(50) NOT NULL

);

CREATE TABLE Generos
(

ID_Genero INT PRIMARY KEY AUTO_INCREMENT,
Descripcion VARCHAR(50) NOT NULL

);

CREATE TABLE Localidades
(

ID_Localidad INT PRIMARY KEY AUTO_INCREMENT,
ID_Provincia INT NOT NULL, 
Descripcion VARCHAR(50) NOT NULL,

FOREIGN KEY (ID_Provincia) REFERENCES Provincias (ID_Provincia)

);

CREATE TABLE TiposDeUsuario
(

ID_TipoUsuario INT PRIMARY KEY,
Descripcion VARCHAR(50) NOT NULL

);

create table usuarios
(

ID_Usuario INT PRIMARY KEY AUTO_INCREMENT,
NombreUsuario VARCHAR(25) NOT NULL UNIQUE,
Pass VARCHAR(25) NOT NULL,
ID_TipoUsuario INT NOT NULL,
Estado BIT NOT NULL DEFAULT 1, 

FOREIGN KEY (ID_TipoUsuario) REFERENCES TiposDeUsuario (ID_TipoUsuario)

);

CREATE TABLE Clientes
(

ID_Cliente INT PRIMARY KEY AUTO_INCREMENT,
ID_Usuario INT NOT NULL UNIQUE,
DNI VARCHAR(10) NOT NULL UNIQUE,
CUIL VARCHAR(13) NOT NULL UNIQUE,
Nombre VARCHAR(100) NOT NULL,
Apellido VARCHAR(100) NOT NULL,
ID_Genero INT NOT NULL,
ID_Nacionalidad INT NOT NULL,
FechaNac DATE NOT NULL,
ID_Localidad INT NOT NULL,
ID_Provincia INT NOT NULL,
Correo VARCHAR(50) NOT NULL,
Telefono VARCHAR (15) NOT NULL,
Estado BIT NOT NULL DEFAULT 1, 

FOREIGN KEY (ID_Usuario) REFERENCES Usuarios(ID_Usuario),
FOREIGN KEY (ID_Genero) REFERENCES Generos(ID_Genero),
FOREIGN KEY (ID_Nacionalidad) REFERENCES Nacionalidades(ID_Nacionalidad),
FOREIGN KEY (ID_Localidad) REFERENCES Localidades(ID_Localidad),
FOREIGN KEY (ID_Provincia) REFERENCES Provincias(ID_Provincia)

);

CREATE TABLE Cuentas
(

ID_Cuenta INT PRIMARY KEY AUTO_INCREMENT,
ID_Cliente INT NOT NULL,
ID_TipoCuenta INT NOT NULL,
CBU VARCHAR(50) NOT NULL,
NumeroCuenta VARCHAR(50) NOT NULL,
FechaCreacion DATETIME NOT NULL,
Saldo DECIMAL(10, 2) NOT NULL,
Estado BIT NOT NULL DEFAULT 1, 

FOREIGN KEY (ID_Cliente) REFERENCES Clientes(ID_Cliente),
FOREIGN KEY (ID_TipoCuenta) REFERENCES TiposDeCuenta(ID_TipoCuenta)

);

CREATE TABLE Movimientos
(

ID_Movimiento INT PRIMARY KEY AUTO_INCREMENT,
ID_Cuenta INT NOT NULL ,
Fecha DATETIME NOT NULL,
Detalle VARCHAR(50) NOT NULL,
Importe DECIMAL(10, 2) NOT NULL,
ID_TipoMovimiento INT NOT NULL,

FOREIGN KEY (ID_Cuenta) REFERENCES Cuentas(ID_Cuenta),
FOREIGN KEY (ID_TipoMovimiento) REFERENCES TiposDeMovimiento(ID_TipoMovimiento)

);

CREATE TABLE Prestamos (

    ID_Prestamo INT PRIMARY KEY AUTO_INCREMENT,
    ID_Cliente INT NOT NULL,
    ID_Cuenta INT NOT NULL,
    FechaSolicitud DATETIME NOT NULL,
    ImportePedido DECIMAL(10, 2) NOT NULL,
    ImporteAPagar DECIMAL(10, 2) NOT NULL,
    PlazoMeses INT NOT NULL,
    MontoPorCuota DECIMAL(10, 2) NOT NULL,
    CantidadCuotas INT NOT NULL,
    cuotasPagadas INT NOT NULL,
    EstadoAutorizacion VARCHAR(20) NOT NULL DEFAULT 'Pendiente', 
    Estado BIT NOT NULL DEFAULT 1, 
    
    FOREIGN KEY (ID_Cliente) REFERENCES Clientes(ID_Cliente),
    FOREIGN KEY (ID_Cuenta) REFERENCES Cuentas(ID_Cuenta)
);

CREATE TABLE Cuotas (

    ID_Cuota INT PRIMARY KEY AUTO_INCREMENT,
    ID_Prestamo INT NOT NULL,
    NumeroCuota INT NOT NULL,
    MontoCuota DECIMAL(10, 2) NOT NULL,
    FechaPago DATETIME NULL,
    EstadoPago BIT(1) NOT NULL DEFAULT 0,
    
    FOREIGN KEY (ID_Prestamo) REFERENCES Prestamos(ID_Prestamo)
    
);

CREATE TABLE Transferencias (
    ID_Transferencia INT PRIMARY KEY AUTO_INCREMENT,
    ID_Cuenta_Origen INT NOT NULL,
    ID_Cuenta_Destino INT NOT NULL,
    Importe DECIMAL(10, 2) NOT NULL,
    Fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    Concepto VARCHAR(255),
    ID_Movimiento_Debito INT NOT NULL,
    ID_Movimiento_Credito INT NOT NULL,

    FOREIGN KEY (ID_Cuenta_Origen) REFERENCES Cuentas(ID_Cuenta),
    FOREIGN KEY (ID_Cuenta_Destino) REFERENCES Cuentas(ID_Cuenta),
    FOREIGN KEY (ID_Movimiento_Debito) REFERENCES Movimientos(ID_Movimiento),
    FOREIGN KEY (ID_Movimiento_Credito) REFERENCES Movimientos(ID_Movimiento)
);



INSERT INTO TiposDeUsuario (ID_TipoUsuario, Descripcion) VALUES
(1, 'Cliente'),
(2, 'Administrador');

INSERT INTO Generos (Descripcion) VALUES
('Masculino'),
('Femenino'),
('Prefiero no decirlo');

INSERT INTO Nacionalidades (Descripcion) VALUES
('Argentina'),
('Uruguaya'),
('Brasileña'),
('Chilena'),
('Peruana'),
('Paraguaya'), 
('Boliviana'), 
('Venezolana'), 
('Colombiana'), 
('Ecuatoriana'),
('Mexicana'), 
('Española'), 
('Italiana'), 
('Francesa'), 
('Alemana');

INSERT INTO Provincias (Descripcion) VALUES
('Buenos Aires'),
('Córdoba'),
('Santa Fe'),
('Mendoza'),
('Salta'),
('Tucumán'), 
('Entre Ríos'), 
('Corrientes'), 
('Chaco'), 
('Misiones'),
('Jujuy'), 
('San Juan'), 
('San Luis'), 
('La Pampa'), 
('Río Negro');

INSERT INTO Localidades (ID_Provincia, Descripcion) VALUES
(1, 'La Plata'),  
(1, 'Tandil'),     
(2, 'Córdoba Capital'), 
(3, 'Rosario'),    
(4, 'Mendoza Capital'),
(6, 'San Miguel de Tucumán'), 
(7, 'Paraná'), 
(8, 'Corrientes Capital'),
(9, 'Resistencia'), 
(10, 'Posadas'), 
(11, 'San Salvador de Jujuy'),
(1, 'Mar del Plata'), 
(2, 'Villa Carlos Paz'), 
(3, 'Santa Fe Capital'), 
(5, 'Cafayate');

INSERT INTO TiposDeCuenta (Descripcion) VALUES
('Caja de Ahorro en Pesos'),
('Cuenta corriente en pesos');


INSERT INTO TiposDeMovimiento (Descripcion) VALUES
('Transferencia Enviada'),
('Transferencia Recibida'),
('Depósito por Cajero'),
('Extracción por Ventanilla'),
('Pago de Préstamo'),
('Acreditacion en cuenta'),
('Débito Automático'), 
('Pago de Servicios'), 
('Inversión'), 
('Plazo Fijo');


INSERT INTO Usuarios (NombreUsuario, Pass, ID_TipoUsuario) VALUES
('juanperez', 'pass123', 1),
('mariagarcia', 'pass456', 2),
('cgonzalez', 'pass789', 1),
('lmartinez', 'pass101', 1),
('arogriguez', 'pass112', 1),
('alexisf', 'alexis', 1),
('lauragomez', 'lgpass1', 1), 
('pedrorossi', 'prpass2', 1), 
('sofiadiaz', 'sdpass3', 1),
('diegolopez', 'dlpass4', 1), 
('valeriasosa', 'vspass5', 1), 
('martinrey', 'mrpass6', 1),
('camilatorres', 'ctpass7', 1), 
('jorgevega', 'jvpass8', 1), 
('admin2', 'adminpass', 2);



INSERT INTO Clientes (ID_Usuario, DNI, CUIL, Nombre, Apellido, ID_Genero, ID_Nacionalidad, FechaNac, ID_Localidad, ID_Provincia, Correo, Telefono) VALUES
(1, '30123456', '20-30123456-1', 'Juan', 'Perez', 1, 1, '1983-05-10', 1, 1, 'juan.perez@email.com', '1122334455'),
(2, '32987654', '27-32987654-2', 'María', 'García', 2, 1, '1987-11-22', 3, 2, 'maria.garcia@email.com', '3513445566'),
(3, '31555444', '20-31555444-3', 'Carlos', 'González', 1, 2, '1985-02-15', 4, 3, 'carlos.gonzalez@email.com', '3414556677'),
(4, '34111222', '27-34111222-4', 'Luciana', 'Martínez', 2, 1, '1990-08-30', 5, 4, 'luciana.martinez@email.com', '2615667788'),
(5, '28765432', '27-28765432-5', 'Ana', 'Rodríguez', 2, 3, '1980-07-12', 2, 1, 'ana.rodriguez@email.com', '2496778899'),
(6, '43184508', '20-43184804-4', 'Alexis', 'Flores', 1, 1, '2001-02-01', 1, 1, 'alexisflorres@gmail.com', '1123157260'),
(7, '35123123', '27-35123123-6', 'Laura', 'Gomez', 2, 1, '1991-03-14', 6, 6, 'laura.gomez@email.com', '3815550101'),
(8, '36987987', '20-36987987-7', 'Pedro', 'Rossi', 1, 1, '1993-07-20', 7, 7, 'pedro.rossi@email.com', '3435550202'),
(9, '37555666', '27-37555666-8', 'Sofia', 'Diaz', 2, 4, '1994-01-05', 8, 8, 'sofia.diaz@email.com', '3795550303'),
(10, '38111222', '20-38111222-9', 'Diego', 'Lopez', 1, 1, '1995-09-18', 9, 9, 'diego.lopez@email.com', '3625550404'),
(11, '39888777', '27-39888777-0', 'Valeria', 'Sosa', 2, 5, '1997-04-25', 10, 10, 'valeria.sosa@email.com', '3765550505'),
(12, '40123456', '20-40123456-1', 'Martin', 'Rey', 1, 1, '1998-02-11', 11, 11, 'martin.rey@email.com', '3885550606'),
(13, '41765432', '27-41765432-2', 'Camila', 'Torres', 2, 6, '1999-12-01', 12, 1, 'camila.torres@email.com', '2235550707'),
(14, '42333444', '20-42333444-3', 'Jorge', 'Vega', 1, 1, '2000-06-08', 13, 2, 'jorge.vega@email.com', '3541550808');

INSERT INTO Cuentas (ID_Cliente, ID_TipoCuenta, CBU, NumeroCuenta, FechaCreacion, Saldo) VALUES
(1, 1, '0170012340000001234567', 'CA-PESOS-001', NOW(), 50000.00),
(2, 2, '0170012340000001234568', 'CA-DOLARES-001', NOW(), 1500.00),
(3, 1, '0170012340000001234569', 'CA-PESOS-002', NOW(), 120000.00),
(4, 1, '0170012340000001234570', 'CA-PESOS-003', NOW(), 75000.00),
(5, 1, '0170012340000001234571', 'CA-PESOS-004', NOW(), 98000.00),
(6, 2, '0170012340000002000001', 'CC-PESOS-001', '2023-01-20 10:00:00', 250000.00),
(7, 1, '0170012340000002000002', 'CA-PESOS-005', '2023-03-15 11:30:00', 85000.00),
(8, 1, '0170012340000002000003', 'CA-PESOS-006', '2023-05-22 14:00:00', 42000.00),
(9, 2, '0170012340000002000004', 'CC-PESOS-002', '2023-08-10 09:45:00', 310000.00),
(10, 1, '0170012340000002000005', 'CA-PESOS-007', '2024-02-01 16:20:00', 15000.00),
(11, 1, '0170012340000002000006', 'CA-PESOS-008', '2024-04-11 12:10:00', 62000.00),
(12, 1, '0170012340000002000007', 'CA-PESOS-009', '2024-06-05 18:00:00', 110000.00),
(13, 1, '0170012340000002000008', 'CA-PESOS-010', '2024-09-30 13:00:00', 23000.00),
(14, 2, '0170012340000002000009', 'CC-PESOS-003', '2025-01-15 10:30:00', 500000.00),
(1, 2, '0170012340000002000010', 'CC-PESOS-004', '2025-03-25 11:00:00', 180000.00);

INSERT INTO Movimientos (ID_Cuenta, Fecha, Detalle, Importe, ID_TipoMovimiento) VALUES
(1, NOW(), 'Depósito inicial', 50000.00, 3),
(2, NOW(), 'Compra de Dólares', 1500.00, 2),
(3, NOW(), 'Transferencia a Cta. Propia', 10000.00, 1),
(4, NOW(), 'Acreditación de Haberes', 75000.00, 2),
(5, NOW(), 'Extracción en cajero', -5000.00, 4),
(6, '2024-05-10 08:30:00', 'Pago de servicio LUZ', -8500.00, 8),
(7, '2024-06-20 15:00:00', 'Depósito inicial', 85000.00, 6),
(8, '2024-07-01 11:00:00', 'Transferencia recibida de Juan Perez', 12000.00, 2),
(9, '2024-08-15 09:00:00', 'Pago de servicio GAS', -4200.00, 8),
(10, '2024-10-05 19:00:00', 'Extracción por cajero', -5000.00, 4),
(11, '2024-11-12 14:30:00', 'Depósito por ventanilla', 20000.00, 3),
(12, '2025-01-20 17:00:00', 'Transferencia enviada a Ana Rodriguez', -15000.00, 1),
(13, '2025-02-18 10:00:00', 'Acreditacion en cuenta', 23000.00, 6),
(14, '2025-04-30 16:45:00', 'Inversión en FCI', -100000.00, 9),
(1, '2025-05-25 12:00:00', 'Pago de Tarjeta de Crédito', -35000.00, 8);

INSERT INTO Prestamos (ID_Cliente, ID_Cuenta, FechaSolicitud, ImportePedido, ImporteAPagar, PlazoMeses, MontoPorCuota, CantidadCuotas, cuotasPagadas, EstadoAutorizacion) VALUES
(1, 1, NOW(), 100000.00, 150000.00, 12, 12500.00, 12, 0, 'Pendiente'),
(3, 3, NOW(), 200000.00, 280000.00, 24, 11666.67, 24, 0, 'Pendiente'),
(4, 4, NOW(), 50000.00, 65000.00, 6, 10833.33, 6, 0, 'Pendiente'),
(5, 5, NOW(), 300000.00, 420000.00, 36, 11666.67, 36, 0, 'Pendiente'),
(1, 1, NOW(), 25000.00, 35000.00, 12, 2916.67, 12, 0, 'Pendiente'),
(2, 2, '2024-01-10 12:00:00', 75000.00, 95000.00, 12, 7916.67, 12, 0, 'Pendiente'),
(6, 6, '2024-02-20 13:00:00', 120000.00, 180000.00, 24, 7500.00, 24, 0, 'Pendiente'),
(7, 7, '2024-03-05 10:00:00', 30000.00, 40000.00, 6, 6666.67, 6, 0, 'Pendiente'),
(8, 8, '2024-05-15 11:30:00', 500000.00, 750000.00, 36, 20833.33, 36, 0, 'Pendiente'),
(9, 9, '2024-07-22 09:00:00', 80000.00, 110000.00, 18, 6111.11, 18, 0, 'Pendiente'),
(10, 10, '2024-09-01 14:00:00', 10000.00, 13000.00, 6, 2166.67, 6, 0, 'Pendiente'),
(11, 11, '2024-11-18 16:00:00', 95000.00, 135000.00, 24, 5625.00, 24, 0, 'Pendiente'),
(12, 12, '2025-01-25 18:00:00', 150000.00, 220000.00, 36, 6111.11, 36, 0, 'Pendiente'),
(13, 13, '2025-03-10 12:30:00', 40000.00, 55000.00, 12, 4583.33, 12, 0, 'Pendiente'),
(14, 14, '2025-05-02 09:30:00', 250000.00, 380000.00, 36, 10555.56, 36, 0, 'Pendiente');

DELIMITER //

CREATE PROCEDURE InsertarUsuarioYCliente(
    IN p_nombreUsuario VARCHAR(25),
    IN p_pass VARCHAR(25),
    IN p_idTipoUsuario INT,
    IN p_estadoUsuario BIT,
    IN p_dni VARCHAR(20),
    IN p_cuil VARCHAR(20),
    IN p_nombre VARCHAR(50),
    IN p_apellido VARCHAR(50),
    IN p_fechaNac DATE,
    IN p_idGenero INT,
    IN p_idNacionalidad INT,
    IN p_idProvincia INT,
    IN p_idLocalidad INT,
    IN p_mail VARCHAR(50),
    IN p_telefono VARCHAR(30),
    IN p_estadoCliente BIT
)
BEGIN
    DECLARE lastUserId INT;

    START TRANSACTION;

    INSERT INTO Usuarios (NombreUsuario, Pass, ID_TipoUsuario, Estado)
    VALUES (p_nombreUsuario, p_pass, p_idTipoUsuario, p_estadoUsuario);

    SET lastUserId = LAST_INSERT_ID();

    INSERT INTO Clientes (DNI, CUIL, Nombre, Apellido, FechaNac, ID_Genero, ID_Nacionalidad,
                          ID_Provincia, ID_Localidad, Correo, Telefono, Estado, ID_Usuario)
    VALUES (p_dni, p_cuil, p_nombre, p_apellido, p_fechaNac, p_idGenero, p_idNacionalidad,
            p_idProvincia, p_idLocalidad, p_mail, p_telefono, p_estadoCliente, lastUserId);

    COMMIT;
END //

DELIMITER ;

DELIMITER //

CREATE PROCEDURE Realizar_Transferencia (
    IN p_idCuentaOrigen INT,
    IN p_idCuentaDestino INT,
    IN p_monto DECIMAL(10,2),
    IN p_concepto VARCHAR(255)
)
BEGIN
    DECLARE v_saldo_actual DECIMAL(10,2);
    DECLARE v_idMovimientoDebito INT;
    DECLARE v_idMovimientoCredito INT;

    START TRANSACTION;


    IF p_idCuentaOrigen = p_idCuentaDestino THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Las cuentas no pueden ser iguales';
    END IF;

    SELECT Saldo INTO v_saldo_actual FROM Cuentas WHERE ID_Cuenta = p_idCuentaOrigen FOR UPDATE;

    IF v_saldo_actual IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Cuenta origen no existe';
    END IF;

    IF v_saldo_actual < p_monto THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Saldo insuficiente';
    END IF;

   
    IF NOT EXISTS (SELECT 1 FROM Cuentas WHERE ID_Cuenta = p_idCuentaDestino) THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Cuenta destino no existe';
    END IF;

  
    UPDATE Cuentas SET Saldo = Saldo - p_monto WHERE ID_Cuenta = p_idCuentaOrigen;
    UPDATE Cuentas SET Saldo = Saldo + p_monto WHERE ID_Cuenta = p_idCuentaDestino;

  
    INSERT INTO Movimientos (ID_Cuenta, Fecha, Detalle, Importe, ID_TipoMovimiento)
    VALUES (p_idCuentaOrigen, NOW(), p_concepto, -p_monto, 1); 

    SET v_idMovimientoDebito = LAST_INSERT_ID();

   
    INSERT INTO Movimientos (ID_Cuenta, Fecha, Detalle, Importe, ID_TipoMovimiento)
    VALUES (p_idCuentaDestino, NOW(), p_concepto, p_monto, 2); 

    SET v_idMovimientoCredito = LAST_INSERT_ID();

    INSERT INTO Transferencias (
        ID_Cuenta_Origen,
        ID_Cuenta_Destino,
        Importe,
        Fecha,
        Concepto,
        ID_Movimiento_Debito,
        ID_Movimiento_Credito
    ) VALUES (
        p_idCuentaOrigen,
        p_idCuentaDestino,
        p_monto,
        NOW(),
        p_concepto,
        v_idMovimientoDebito,
        v_idMovimientoCredito
    );

    COMMIT;

END //

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_GenerarCuotas(IN prestamo_id INT)
BEGIN
    DECLARE v_cantidad_cuotas INT;
    DECLARE v_monto_por_cuota DECIMAL(10, 2);
    DECLARE v_importe_pedido DECIMAL(10, 2);
    DECLARE v_id_cuenta INT;
    DECLARE v_contador INT DEFAULT 1;
    
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
    END;

    START TRANSACTION;

    SELECT 
        CantidadCuotas, MontoPorCuota, ImportePedido, ID_Cuenta
    INTO 
        v_cantidad_cuotas, v_monto_por_cuota, v_importe_pedido, v_id_cuenta
    FROM 
        Prestamos
    WHERE 
        ID_Prestamo = prestamo_id;

    UPDATE Cuentas 
    SET Saldo = Saldo + v_importe_pedido 
    WHERE ID_Cuenta = v_id_cuenta;

    INSERT INTO Movimientos (ID_Cuenta, Fecha, Detalle, Importe, ID_TipoMovimiento)
    VALUES (v_id_cuenta, NOW(), CONCAT('Acreditación de préstamo #', prestamo_id), v_importe_pedido, 6); 

    WHILE v_contador <= v_cantidad_cuotas DO
    
        INSERT INTO Cuotas (ID_Prestamo, NumeroCuota, MontoCuota, EstadoPago, FechaPago) 
        VALUES (prestamo_id, v_contador, v_monto_por_cuota, 0, NULL);
        
        SET v_contador = v_contador + 1;
        
    END WHILE;
    
    COMMIT;

END$$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_CancelarPrestamo(IN p_idPrestamo INT, IN p_idCuentaDebito INT)
BEGIN
    DECLARE v_montoTotal DECIMAL(10, 2);
    DECLARE v_saldoCuenta DECIMAL(10, 2);
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
    END;

    START TRANSACTION;

    SELECT SUM(MontoCuota) INTO v_montoTotal FROM Cuotas 
    WHERE ID_Prestamo = p_idPrestamo AND EstadoPago = 0;

    SELECT Saldo INTO v_saldoCuenta FROM Cuentas WHERE ID_Cuenta = p_idCuentaDebito;
    IF v_saldoCuenta < v_montoTotal THEN
        ROLLBACK;
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Saldo insuficiente para cancelar el préstamo.';
    ELSE
        UPDATE Cuentas SET Saldo = Saldo - v_montoTotal WHERE ID_Cuenta = p_idCuentaDebito;

        INSERT INTO Movimientos (ID_Cuenta, Fecha, Detalle, Importe, ID_TipoMovimiento)
        VALUES (p_idCuentaDebito, NOW(), CONCAT('Cancelación total del préstamo #', p_idPrestamo), v_montoTotal * -1, 5); 

        UPDATE Cuotas SET EstadoPago = 1, FechaPago = NOW() WHERE ID_Prestamo = p_idPrestamo AND EstadoPago = 0;

        UPDATE Prestamos SET CuotasPagadas = CantidadCuotas WHERE ID_Prestamo = p_idPrestamo;

        COMMIT;
    END IF;
END$$

DELIMITER ;

DELIMITER $$
CREATE PROCEDURE sp_PagarCuota(IN p_idCuota INT, IN p_idCuentaDebito INT)
BEGIN
    DECLARE v_montoCuota DECIMAL(10, 2);
    DECLARE v_saldoCuenta DECIMAL(10, 2);
    DECLARE v_idPrestamo INT;
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
    END;

    START TRANSACTION;

    SELECT MontoCuota, ID_Prestamo INTO v_montoCuota, v_idPrestamo FROM Cuotas 
    WHERE ID_Cuota = p_idCuota AND EstadoPago = 0;

    SELECT Saldo INTO v_saldoCuenta FROM Cuentas WHERE ID_Cuenta = p_idCuentaDebito;
    IF v_saldoCuenta < v_montoCuota THEN
        ROLLBACK;
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Saldo insuficiente para pagar la cuota.';
    ELSE
        UPDATE Cuentas SET Saldo = Saldo - v_montoCuota WHERE ID_Cuenta = p_idCuentaDebito;

        INSERT INTO Movimientos (ID_Cuenta, Fecha, Detalle, Importe, ID_TipoMovimiento)
        VALUES (p_idCuentaDebito, NOW(), CONCAT('Pago de cuota para préstamo #', v_idPrestamo), v_montoCuota * - 1, 5);

        UPDATE Cuotas SET EstadoPago = 1, FechaPago = NOW() WHERE ID_Cuota = p_idCuota;

        UPDATE Prestamos SET cuotasPagadas = cuotasPagadas + 1 WHERE ID_Prestamo = v_idPrestamo;

        COMMIT;
    END IF;
END$$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_aprobarPrestamo(IN p_idPrestamo INT)
BEGIN
    UPDATE Prestamos
    SET EstadoAutorizacion = 'Aprobado'
    WHERE ID_Prestamo = p_idPrestamo;
END $$

DELIMITER ;



DELIMITER $$

CREATE PROCEDURE sp_rechazarPrestamo (
    IN p_ID_Prestamo INT
)
BEGIN
    UPDATE Prestamos
    SET EstadoAutorizacion = 'Rechazado'
    WHERE ID_Prestamo = p_ID_Prestamo;
END$$

DELIMITER ;











