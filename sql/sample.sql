-- Inserindo endereços
INSERT INTO endereco (cep, logradouro, bairro, cidade, estado) VALUES
('01001000', 'Praça da Sé', 'Sé', 'São Paulo', 'SP'),
('20040002', 'Av. Presidente Vargas', 'Centro', 'Rio de Janeiro', 'RJ'),
('30130010', 'Av. Afonso Pena', 'Centro', 'Belo Horizonte', 'MG'),
('80010000', 'Rua XV de Novembro', 'Centro', 'Curitiba', 'PR'),
('90010000', 'Rua dos Andradas', 'Centro Histórico', 'Porto Alegre', 'RS');

-- Inserindo empresas
INSERT INTO empresa (cnpj, nome_fantasia, endereco_id) VALUES
('12345678000199', 'Tech Solutions', 1),
('98765432000188', 'Mega Construções', 2),
('45678912000177', 'Alimentos Saúde', 3);

-- Inserindo fornecedores (pessoa física com CPF)
INSERT INTO fornecedor (cpf, cnpj, nome, email, endereco_id) VALUES
('12345678901', NULL, 'João Silva', 'joao.silva@email.com', 1),
('98765432100', NULL, 'Maria Oliveira', 'maria.oliveira@email.com', 2),
('11122233344', NULL, 'Pedro Santos', 'pedro.santos@email.com', 3);

-- Inserindo fornecedores (pessoa jurídica com CNPJ)
INSERT INTO fornecedor (cpf, cnpj, nome, email, endereco_id) VALUES
(NULL, '11222333000155', 'Distribuidora Rápida', 'contato@distribrapida.com', 4),
(NULL, '44556677000188', 'Transportes São Paulo', 'transporte@tsp.com', 5);

-- Inserindo fornecedores (híbrido - poderia ter ambos, mas a constraint exige pelo menos um)
INSERT INTO fornecedor (cpf, cnpj, nome, email, endereco_id) VALUES
('55566677788', '99988877000144', 'Carlos Alberto MEI', 'carlos@mei.com', 1);

SELECT * FROM empresa;