-- Cadastro de Funcionários (Dentistas e Recepcionistas)
INSERT INTO funcionario (nome, cro, especialidade, cargo, telefone, email) VALUES ('Dr. Jardel Mota', 'CRO-12345', 'Implantodontia', 'DENTISTA', '67999999999', 'jardel@oralsys.com');
INSERT INTO funcionario (nome, cro, especialidade, cargo, telefone, email) VALUES ('Dra. Ana Silva', 'CRO-54321', 'Ortodontia', 'DENTISTA', '67888888888', 'ana@oralsys.com');

-- Cadastro de Pacientes
INSERT INTO paciente (nome, cpf, telefone, email) VALUES ('João da Silva', '01234567890', '67911112222', 'joao@email.com');
INSERT INTO paciente (nome, cpf, telefone, email) VALUES ('Maria Oliveira', '98765432109', '67933334444', 'maria@email.com');
INSERT INTO paciente (nome, cpf, telefone, email) VALUES ('Carlos Souza', '11122233344', '67955556666', 'carlos@email.com');

-- Cadastro de Produtos (Estoque)
INSERT INTO produto (nome, quantidade, preco_custo) VALUES ('Luva Nitrílica M', 50, 45.90);
INSERT INTO produto (nome, quantidade, preco_custo) VALUES ('Resina A2 3M', 3, 120.00); -- Ativa estoque baixo
INSERT INTO produto (nome, quantidade, preco_custo) VALUES ('Anestésico Lidocaína', 2, 85.00); -- Ativa estoque baixo
INSERT INTO produto (nome, quantidade, preco_custo) VALUES ('Máscara Descartável', 100, 25.00);

-- Cadastro de Consultas (Agenda para o dia da apresentação)
INSERT INTO consulta (data, status, paciente_id, dentista_id) VALUES ('2026-05-31T09:00:00', 'AGENDADO', 1, 1);
INSERT INTO consulta (data, status, paciente_id, dentista_id) VALUES ('2026-05-31T14:30:00', 'AGENDADO', 2, 1);

-- Cadastro de Faturamentos (Financeiro)
INSERT INTO faturamento (valor, data_pagamento, forma_pagamento, status, consulta_id) VALUES (450.00, '2026-05-11T10:00:00', 'PIX', 'PAGO', 1);
INSERT INTO faturamento (valor, data_pagamento, forma_pagamento, status, consulta_id) VALUES (320.00, '2026-05-11T11:00:00', 'CARTAO', 'PAGO', 2);