-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost
-- Tiempo de generación: 13-12-2026 a las 03:31:53
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bodega_logistica`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `almacenajes`
--

CREATE TABLE `almacenajes` (
  `id` int(11) NOT NULL,
  `carga_id` int(11) NOT NULL,
  `cliente_rut` varchar(15) NOT NULL,
  `dias` int(11) NOT NULL,
  `estado` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `almacenajes`
--

INSERT INTO `almacenajes` (`id`, `carga_id`, `cliente_rut`, `dias`, `estado`) VALUES
(1, 1, '12345678-9', 5, 'Recibida'),
(2, 2, '19876543-2', 12, 'Almacenada'),
(3, 3, '15432198-K', 4, 'En despacho');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cargas`
--

CREATE TABLE `cargas` (
  `id` int(11) NOT NULL,
  `codigo` varchar(20) NOT NULL,
  `tipo` varchar(30) NOT NULL,
  `descripcion` varchar(255) NOT NULL,
  `pallets` int(11) NOT NULL,
  `peso_kg` int(11) DEFAULT NULL,
  `embalaje` varchar(30) DEFAULT NULL,
  `temperatura` int(11) DEFAULT NULL,
  `producto` varchar(50) DEFAULT NULL,
  `clase_riesgo` int(11) DEFAULT NULL,
  `ventilacion` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cargas`
--

INSERT INTO `cargas` (`id`, `codigo`, `tipo`, `descripcion`, `pallets`, `peso_kg`, `embalaje`, `temperatura`, `producto`, `clase_riesgo`, `ventilacion`) VALUES
(1, 'CG-0001', 'Carga general', 'cajas de repuesto automotrices', 10, 1200, 'Pallet', NULL, NULL, NULL, NULL),
(2, 'CR-0015', 'Carga refrigerada', 'filetes de salmón congelado', 15, NULL, NULL, -18, 'Alimentos', NULL, NULL),
(3, 'CP-0008', 'Carga peligrosa', 'acidos industriales inflamables', 6, NULL, NULL, NULL, NULL, 3, 'Obligatoria');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clientes`
--

CREATE TABLE `clientes` (
  `rut` varchar(15) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `telefono` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `clientes`
--

INSERT INTO `clientes` (`rut`, `nombre`, `telefono`) VALUES
('12345678-9', 'Distribuidora Automotriz.', 912345678),
('15432198-K', 'Química Spa', 956781234),
('19876543-2', 'Alimentos Del Sur', 987654321);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `almacenajes`
--
ALTER TABLE `almacenajes`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `carga_id` (`carga_id`),
  ADD KEY `cliente_rut` (`cliente_rut`);

--
-- Indices de la tabla `cargas`
--
ALTER TABLE `cargas`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `codigo` (`codigo`);

--
-- Indices de la tabla `clientes`
--
ALTER TABLE `clientes`
  ADD PRIMARY KEY (`rut`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `almacenajes`
--
ALTER TABLE `almacenajes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `cargas`
--
ALTER TABLE `cargas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `almacenajes`
--
ALTER TABLE `almacenajes`
  ADD CONSTRAINT `almacenajes_ibfk_1` FOREIGN KEY (`carga_id`) REFERENCES `cargas` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `almacenajes_ibfk_2` FOREIGN KEY (`cliente_rut`) REFERENCES `clientes` (`rut`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
