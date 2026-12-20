-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 20-12-2026 a las 22:08:21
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
-- Base de datos: `instituto2`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `asignaturas`
--

CREATE TABLE `asignaturas` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `creditos` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `asignaturas`
--

INSERT INTO `asignaturas` (`id`, `nombre`, `creditos`) VALUES
(1, 'Programacion Orientada a Objetos', 4),
(2, 'Sistemas Operativos', 3),
(3, 'Base de Datos', 4),
(4, 'Desarrollo de Software', 3),
(5, 'Redes', 3),
(6, 'Ingenieria de Requisitos', 3);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estudiantes`
--

CREATE TABLE `estudiantes` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `carrera` varchar(100) NOT NULL,
  `edad` int(11) NOT NULL,
  `promedio` decimal(5,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `estudiantes`
--

INSERT INTO `estudiantes` (`id`, `nombre`, `apellido`, `carrera`, `edad`, `promedio`) VALUES
(1, 'Ana', 'Lopez', 'Software', 20, 9.20),
(2, 'Luis', 'Perez', 'Redes', 21, 8.00),
(3, 'Maria', 'Torres', 'Software', 19, 9.25),
(4, 'Diego', 'Vera', 'Redes', 22, 8.50),
(5, 'Sofia', 'Ruiz', 'Software', 20, 9.00),
(6, 'Carlos', 'Mena', 'Redes', 21, 7.50),
(7, 'Elena', 'Castro', 'Software', 20, 9.25),
(8, 'Jorge', 'Salazar', 'Software', 23, 8.75);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `notas`
--

CREATE TABLE `notas` (
  `id` int(11) NOT NULL,
  `estudiante_id` int(11) NOT NULL,
  `asignatura_id` int(11) NOT NULL,
  `profesor_id` int(11) NOT NULL,
  `calificacion` decimal(4,2) NOT NULL
) ;

--
-- Volcado de datos para la tabla `notas`
--

INSERT INTO `notas` (`id`, `estudiante_id`, `asignatura_id`, `profesor_id`, `calificacion`) VALUES
(1, 1, 1, 4, 9.50),
(2, 2, 1, 4, 8.00),
(3, 3, 2, 5, 9.25),
(4, 1, 3, 5, 9.20),
(5, 2, 2, 5, 8.75),
(6, 3, 1, 4, 9.00),
(7, 4, 1, 4, 8.50),
(8, 5, 1, 5, 9.00),
(9, 4, 2, 5, 7.50),
(10, 5, 2, 4, 8.25),
(11, 6, 1, 4, 7.00),
(12, 6, 3, 5, 8.00),
(13, 7, 3, 4, 9.50),
(14, 8, 4, 5, 8.75),
(15, 7, 5, 4, 9.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `usuario` varchar(50) NOT NULL,
  `contrasena` varchar(255) NOT NULL,
  `perfil` enum('ESTUDIANTE','PROFESOR') NOT NULL,
  `estudiante_id` int(11) DEFAULT NULL
) ;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `usuario`, `contrasena`, `perfil`, `estudiante_id`) VALUES
(1, 'ana', 'e82827b00b2ca8620beb37f879778c082b292a52270390cff35b6fe3157f4e8b', 'ESTUDIANTE', 1),
(2, 'luis', 'ec7908dc8241f0e4340266990dfe6001b1757084d891c6758bfaac826750009a', 'ESTUDIANTE', 2),
(3, 'maria', '626e3c805e77eeb472c42c6be607be2af7ac5c08fd7050f278e0330fe81abf57', 'ESTUDIANTE', 3),
(4, 'profesor', '25da2ece06d8767eccaff139d4ba7490dd1b9aeeb51f413de23bce797cc47e68', 'PROFESOR', NULL),
(5, 'profesor2', '73c70b003d864302ce568833b2ed88a6f0fcecbcdace013b8ec6ee921095f90b', 'PROFESOR', NULL),
(6, 'diego', 'd68089c77e65ee87eb9504f68212289f6dcb758fae1955a824018a67c5cb2e2f', 'ESTUDIANTE', 4),
(7, 'sofia', 'a3e1a8a3ccd08f006f9df0b36f7a83809aff603bcd0ad5504821592c85ed3b22', 'ESTUDIANTE', 5),
(8, 'carlos', 'ac9c2c34c9f7ad52528c3422af40a66e2e24aaf2a727831255413c9470158984', 'ESTUDIANTE', 6),
(9, 'elena', '0a1cb0e3ad6162abccee7638f45b15a63f8acbbb86285ea487bf6248720f58cc', 'ESTUDIANTE', 7),
(10, 'jorge', 'f69ed3a744195d7d1429b167f449ed9a76f36ba6a74f997a7bfe179649de32c4', 'ESTUDIANTE', 8);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `asignaturas`
--
ALTER TABLE `asignaturas`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `estudiantes`
--
ALTER TABLE `estudiantes`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `notas`
--
ALTER TABLE `notas`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `estudiante_id` (`estudiante_id`,`asignatura_id`),
  ADD KEY `asignatura_id` (`asignatura_id`),
  ADD KEY `profesor_id` (`profesor_id`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `usuario` (`usuario`),
  ADD UNIQUE KEY `estudiante_id` (`estudiante_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `asignaturas`
--
ALTER TABLE `asignaturas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `estudiantes`
--
ALTER TABLE `estudiantes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `notas`
--
ALTER TABLE `notas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `notas`
--
ALTER TABLE `notas`
  ADD CONSTRAINT `notas_ibfk_1` FOREIGN KEY (`estudiante_id`) REFERENCES `estudiantes` (`id`),
  ADD CONSTRAINT `notas_ibfk_2` FOREIGN KEY (`asignatura_id`) REFERENCES `asignaturas` (`id`),
  ADD CONSTRAINT `notas_ibfk_3` FOREIGN KEY (`profesor_id`) REFERENCES `usuarios` (`id`);

--
-- Filtros para la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD CONSTRAINT `usuarios_ibfk_1` FOREIGN KEY (`estudiante_id`) REFERENCES `estudiantes` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
