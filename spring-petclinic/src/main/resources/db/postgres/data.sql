INSERT INTO warehouses (name, allowed_type, size_limit) SELECT 'example_warehouse_1', 'Gold', 'small';
INSERT INTO warehouses (name, allowed_type, size_limit) SELECT 'example_warehouse_2', 'Diamond', 'huge';

INSERT INTO golems (name, summoned, type_id, warehouse_id, size) SELECT 'example_golem_1', '2026-01-01 10:00:11', '1', '1', 'small';
INSERT INTO golems (name, summoned, type_id, warehouse_id, size) SELECT 'example_golem_2', '2026-01-01 10:00:22', '1', '1', 'small';
INSERT INTO golems (name, summoned, type_id, warehouse_id, size) SELECT 'example_golem_3', '2026-01-01 10:00:33', '1', '1', 'small';
INSERT INTO golems (name, summoned, type_id, warehouse_id, size) SELECT 'example_golem_4', '2026-01-01 10:00:44', '1', '1', 'small';
