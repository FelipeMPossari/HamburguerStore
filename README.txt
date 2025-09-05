Autor: Felipe Possari
O jdbc foi utilizado para conexão com o banco de dados.
Foi utilizado o JDK 1.8 e o mysql-connector-j-8.3.0 para conexão com o banco de dados.
O banco de dados utilizado foi mysql.
Para interface gráfica foi utilizado o javafx conjutamente ao scenebuilder.
O banco de dados é composto pelas seguintes tabelas:

usuario{
id INT AUTO_INCREMENT PRIMARY KEY,
nome VARCHAR(255),
endereco VARCHAR(255),
cpf VARCHAR(255),
telefone VARCHAR(255),
tipo VARCHAR(255),
senha VARCHAR(255),
usuario VARCHAR(255)
}

produto{
id INT AUTO_INCREMENT PRIMARY KEY,
nome VARCHAR(255),
preco DOUBLE,
descricao VARCHAR(255),
quantidade INT,
tipo VARCHAR(255)
}

pedido {
id INT AUTO_INCREMENT PRIMARY KEY,
preco DOUBLE,
avaliacao INT,
comentario VARCHAR(255),
estado VARCHAR(255),
data DATE,
FOREIGN KEY (idcliente) REFERENCES usuario(id)
}

produtopedido{
id INT AUTO_INCREMENT PRIMARY KEY,
quantidade INT,
FOREIGN KEY (idProduto) REFERENCES produto(id),
FOREIGN KEY (idPedido) REFERENCES pedido(id)
}
