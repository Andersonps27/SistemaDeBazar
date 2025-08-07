-- Limpeza das tabelas
DROP TABLE IF EXISTS lote_produto;
DROP TABLE IF EXISTS produto;
DROP TABLE IF EXISTS lote;
DROP TABLE IF EXISTS orgao_donatario;
DROP TABLE IF EXISTS orgao_fiscalizador;

-- Criacao das tabelas
CREATE TABLE orgao_fiscalizador (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao TEXT
);

CREATE TABLE orgao_donatario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    endereco VARCHAR(255),
    telefone VARCHAR(20),
    horario_funcionamento VARCHAR(255),
    descricao TEXT
);

CREATE TABLE lote (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data_entrega DATE,
    observacao TEXT,
    orgao_fiscalizador_id INT,
    orgao_donatario_id INT,
    FOREIGN KEY (orgao_fiscalizador_id) REFERENCES orgao_fiscalizador(id),
    FOREIGN KEY (orgao_donatario_id) REFERENCES orgao_donatario(id)
);

CREATE TABLE produto (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao TEXT
);

-- Tabela de associacao muitos-para-muitos entre lote e produto
CREATE TABLE lote_produto (
    lote_id INT,
    produto_codigo INT,
    PRIMARY KEY (lote_id, produto_codigo),
    FOREIGN KEY (lote_id) REFERENCES lote(id) ON DELETE CASCADE,
    FOREIGN KEY (produto_codigo) REFERENCES produto(codigo) ON DELETE CASCADE
);

-- Orgaos fiscalizadores
INSERT INTO orgao_fiscalizador (nome, descricao) VALUES 
('Policia Federal', 'Orgao federal de seguranca publica responsavel por operacoes de combate ao crime'),
('Receita Federal', 'Orgao responsavel pela administracao tributaria e aduaneira do Brasil'),
('Policia Rodoviaria Federal', 'Policiamento especializado nas rodovias federais brasileiras'),
('Procon Recife', 'Orgao de defesa do consumidor da cidade do Recife');

-- Orgaos donatarios
INSERT INTO orgao_donatario (nome, endereco, telefone, horario_funcionamento, descricao) VALUES 
('IMIP', 'Rua dos Coelhos, 300 - Boa Vista, Recife/PE', '(81) 2122-4100', 'Segunda a Sexta das 8h as 17h', 'Instituto Materno Infantil Prof. Fernando Figueira'),
('APAE Recife', 'Rua Henrique Dias, 273 - Derby, Recife/PE', '(81) 3423-9600', 'Segunda a Sexta das 7h as 16h', 'Associacao de Pais e Amigos dos Excepcionais'),
('Creche Municipal Esperanca', 'Av. Norte, 150 - Dois Unidos, Recife/PE', '(81) 3355-7788', 'Segunda a Sexta das 6h as 18h', 'Creche municipal para criancas de 0 a 5 anos'),
('Casa de Apoio Vida Nova', 'Rua das Flores, 89 - Boa Viagem, Recife/PE', '(81) 3467-2100', 'Segunda a Sabado das 8h as 16h', 'Casa de apoio para familias carentes');

-- Categorias de produtos
INSERT INTO produto (nome, descricao) VALUES 
('Calcados Masculinos', 'Sapatos, tenis e sandálias masculinas de diversos tamanhos'),
('Calcados Femininos', 'Sapatos, sandálias e botas femininas variadas'),
('Roupas Masculinas', 'Camisas, calças, bermudas e roupas íntimas masculinas'),
('Roupas Femininas', 'Blusas, saias, vestidos e roupas íntimas femininas'),
('Roupas Infantis', 'Vestuário para crianças de 0 a 12 anos'),
('Equipamentos Eletronicos', 'Celulares, tablets, notebooks e acessórios eletrônicos'),
('Eletrodomesticos', 'Fogões, geladeiras, micro-ondas e pequenos eletrodomésticos'),
('Brinquedos', 'Brinquedos educativos e recreativos para diversas idades');

-- Lotes
INSERT INTO lote (data_entrega, observacao, orgao_fiscalizador_id, orgao_donatario_id) VALUES 
('2024-01-15', 'Produtos apreendidos em fiscalizacao na BR-101 por contrabando', 3, 1),
('2024-02-20', 'Equipamentos contrabandeados apreendidos no Aeroporto Internacional do Recife', 1, 2),
('2024-03-10', 'Produtos falsificados apreendidos em operacao no centro comercial', 2, 3),
('2024-03-25', 'Mercadorias abandonadas na alfandega por mais de 90 dias', 2, 4),
('2024-04-10', 'Produtos sem nota fiscal apreendidos em blitz urbana', 4, 1);

-- Associando produtos aos lotes
INSERT INTO lote_produto (lote_id, produto_codigo) VALUES 
(1, 1), (1, 3),   -- Lote 1: Calcados Masculinos + Roupas Masculinas
(2, 6),           -- Lote 2: Equipamentos Eletronicos  
(3, 4), (3, 2),   -- Lote 3: Roupas Femininas + Calcados Femininos
(4, 7),           -- Lote 4: Eletrodomesticos
(5, 1), (5, 2);   -- Lote 5: Calcados Masculinos + Femininos