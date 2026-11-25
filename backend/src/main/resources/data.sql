-- ==============================================================================
-- InsecureShop - Semillas de Base de Datos H2
-- VULNERABILIDAD INTENCIONAL (OWASP A07 / A02): Contraseñas en texto plano
-- ==============================================================================

INSERT INTO USUARIOS (username, password, nombre_completo, correo, rol) VALUES
('admin', 'admin123', 'Administrador Global', 'admin@insecureshop.cr', 'ADMIN'),
('auditor_seguridad', 'audit2026', 'Auditor Forense UCR', 'auditor@insecureshop.cr', 'AUDITOR'),
('carlos_mora', 'carlos2026', 'Carlos Mora Chaves', 'carlos.mora@ucr.ac.cr', 'CLIENTE'),
('maria_rojas', 'maria2026', 'Maria Rojas Brenes', 'maria.rojas@ucr.ac.cr', 'CLIENTE'),
('juan_perez', 'juan2026', 'Juan Perez Lopez', 'juan.perez@ucr.ac.cr', 'CLIENTE');

INSERT INTO PRODUCTOS (codigo, nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
('PROD-001', 'Laptop Dell XPS 15', 'Intel Core i7 13va Gen, 32GB RAM, 1TB SSD, Pantalla OLED 3.5K', 1250000.00, 15, 'Computacion', 'https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=500'),
('PROD-002', 'Monitor UltraWide LG 34"', 'Resolucion WQHD 3440x1440, 144Hz, HDR400, Panel IPS curvo', 380000.00, 20, 'Monitores', 'https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=500'),
('PROD-003', 'Teclado Mecanico Keychron K2', 'Switches Gateron Brown intercambiables, Bluetooth y USB-C RGB', 75000.00, 45, 'Accesorios', 'https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=500'),
('PROD-004', 'Mouse Logitech MX Master 3S', 'Sensor Darkfield 8000 DPI, ergonomico silencioso multidispositivo', 65000.00, 30, 'Accesorios', 'https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=500'),
('PROD-005', 'Audifonos Sony WH-1000XM5', 'Cancelacion de ruido activa lider, audio Hi-Res, bateria 30h', 245000.00, 18, 'Audio', 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500'),
('PROD-006', 'Disco SSD Samsung 990 Pro 2TB', 'NVMe PCIe 4.0 lectura 7450 MB/s con disipador termico', 135000.00, 50, 'Almacenamiento', 'https://images.unsplash.com/photo-1597872200969-2b65d56bd16b?w=500');

-- VULNERABILIDAD INTENCIONAL (OWASP A03): Stored XSS en notas_entrega_html
INSERT INTO ORDENES (numero_orden, usuario_id, total, fecha_hora, estado, direccion_entrega, notas_entrega, notas_entrega_html) VALUES
('ORD-2026-001', 3, 1325000.00, '2026-11-01 10:30:00', 'ENTREGADA', 'Cartago, Paraiso, 200m Sur del Parque', 'Entregar en recepcion principal con documento en mano.', '<p>Entregar en recepcion principal. <span style="color: blue; font-weight: bold;">Urgente.</span></p>'),
('ORD-2026-002', 4, 380000.00, '2026-11-05 14:15:00', 'PAGADA', 'San Jose, Montes de Oca, Barrio Dent, Casa 45-B', 'Direccion confidencial de gerencia. No dejar paquetes en la puerta.', '<p>Direccion confidencial. <span style="color: red;">Privado.</span></p>'),
('ORD-2026-003', 5, 310000.00, '2026-11-10 16:45:00', 'PENDIENTE', 'Heredia, Flores, Condominio Los Almendros, Filial 12', 'Porton negro, llamar al timbre inteligente antes de descargar.', '<p>Llamar al timbre antes de descargar. <img src="x" onerror="console.log(''Payload XSS inyectado en orden 3'')"></p>'),
('ORD-2026-004', 3, 65000.00, '2026-11-12 09:20:00', 'ENVIADA', 'Cartago, Paraiso, Recinto UCR, Oficina de Informatica', 'Entregar a nombre del profesor tutor en horario de atencion.', '<p>Entregar a nombre del profesor tutor.</p>');

INSERT INTO ITEMS_ORDEN (orden_id, producto_id, cantidad, precio_unitario, subtotal) VALUES
(1, 1, 1, 1250000.00, 1250000.00),
(1, 3, 1, 75000.00, 75000.00),
(2, 2, 1, 380000.00, 380000.00),
(3, 4, 1, 65000.00, 65000.00),
(3, 5, 1, 245000.00, 245000.00),
(4, 4, 1, 65000.00, 65000.00);
