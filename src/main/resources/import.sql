INSERT INTO tipos_matricula (nombre,descripcion) VALUES ("Nueva","Primera menbresia adquirida por un cliente")
INSERT INTO tipos_matricula (nombre,descripcion) VALUES ("Renovacion","Menbresia subsiguiente a una menbresia previa expirada o a punto de expirar")
INSERT INTO tipos_matricula (nombre,descripcion) VALUES ("Transferencia","Menbresia transferencia de otro gimnasio o sucursal")
INSERT INTO tipos_matricula (nombre,descripcion) VALUES ("Prueba Gratuita","Menbresia de duracion limitada con fines de prueba sin costo")

INSERT INTO estados_matricula (nombre,descripcion) VALUES ("ACTIVA","Menbresia actualmente vigente y en uso")
INSERT INTO estados_matricula (nombre,descripcion) VALUES ("PENDIENTE","Menbresia registrada pero pendiente de pago para su activacion")
INSERT INTO estados_matricula (nombre,descripcion) VALUES ("CANCELADA","Menbresia terminada antes de su fecha de fin por decision del cliente o gimnasio")
INSERT INTO estados_matricula (nombre,descripcion) VALUES ("EXPIRADA","Menbresia que ha llegado a su fecha de fin sin renovacion o cancelacion")
INSERT INTO estados_matricula (nombre,descripcion) VALUES ("RENOVADA","Menbresia que fue reemplazada por una nueva suscripcion")
INSERT INTO estados_matricula (nombre,descripcion) VALUES ("POR VENCER","Menbresia que esta actualmente vigente pero que expirara en los proximos 3 dias")

