import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Imobiliaria {

    public static Scanner leitor = new Scanner(System.in);
    public static Sistema sistema = new Sistema();
    public static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {

        System.out.println("Cadastre o primeiro funcionário para acessar o sistema: ");
        cadastrarFuncionario();

        System.out.println("LOGIN");
        System.out.print("Login: ");
        String loginDigitado = leitor.nextLine();
        System.out.print("Senha: ");
        String senhaDigitada = leitor.nextLine();

        Funcionario funcionarioLogado = null;
        for (Funcionario f : sistema.getFuncionarios()) {
            if (f.validarAcesso(loginDigitado) && f.validarSenha(senhaDigitada)) {
                funcionarioLogado = f;
                break;
            }
        }

        if (funcionarioLogado == null) {
            System.out.println("Login ou senha incorretos. Encerrando o sistema.");
            return;
        }
        System.out.println("Bem vindo, " + funcionarioLogado.getNome() + "!");

        System.out.println("SISTEMA DE IMOBILIÁRIA");

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("MENU PRINCIPAL");
            System.out.println("1 - Gerenciar Imóveis");
            System.out.println("2 - Gerenciar Proprietários");
            System.out.println("3 - Gerenciar Clientes");
            System.out.println("4 - Gerenciar Funcionários");
            System.out.println("5 - Realizar Venda");
            System.out.println("6 - Realizar Aluguel");
            System.out.println("7 - Consultas");
            System.out.println("0 - Sair");
            System.out.print("Digite sua opção: ");
            opcao = leitor.nextInt();
            leitor.nextLine();

            if (opcao == 1) {
                menuImoveis();
            } else if (opcao == 2) {
                menuProprietarios();
            } else if (opcao == 3) {
                menuUsuarios();
            } else if (opcao == 4) {
                menuFuncionarios();
            } else if (opcao == 5) {
                realizarVenda();
            } else if (opcao == 6) {
                realizarAluguel();
            } else if (opcao == 7) {
                menuConsultas();
            } else if (opcao == 0) {
                System.out.println("Saindo do sistema");
            } else {
                System.out.println("Opção inválida, tente novamente.");
            }
        }
    }

    public static void menuImoveis() {
        int op = -1;

        while (op != 0) {
            System.out.println("IMÓVEIS");
            System.out.println("1 - Cadastrar imóvel");
            System.out.println("2 - Listar imóveis");
            System.out.println("3 - Associar proprietário a imóvel");
            System.out.println("0 - Voltar");
            System.out.print("Digite sua opção: ");
            op = leitor.nextInt();
            leitor.nextLine();

            if (op == 1) {
                cadastrarImovel();
            } else if (op == 2) {
                listarImoveis(sistema.getImoveis());
            } else if (op == 3) {
                associarProprietario();
            }
        }
    }

    public static void cadastrarImovel() {
        System.out.println("Qual o tipo do imóvel?");
        System.out.println("1 - Casa");
        System.out.println("2 - Apartamento");
        System.out.println("3 - Terreno");
        System.out.println("4 - Sala Comercial");
        System.out.print("Tipo: ");
        int tipo = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Qual o status do imóvel?");
        System.out.println("1 - Disponível para Venda");
        System.out.println("2 - Disponível para Locação");
        System.out.print("Status: ");
        int st = leitor.nextInt();
        leitor.nextLine();

        Status status;
        if (st == 1) {
            status = Status.DISPONIVEL_VENDA;
        } else {
            status = Status.DISPONIVEL_LOCACAO;
        }

        System.out.print("Data de construção (dd/MM/yyyy): ");
        String dataStr = leitor.next();
        leitor.nextLine();
        LocalDate dataConstrucao = LocalDate.parse(dataStr, formato);

        Endereco endereco = lerEndereco();

        System.out.print("Valor sugerido: ");
        double valor = leitor.nextDouble();
        leitor.nextLine();

        Imovel imovel = null;

        if (tipo == 1) {
            System.out.print("Número de quartos: ");
            int quartos = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Número de suítes: ");
            int suites = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Salas de estar: ");
            int salaEstar = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Salas de jantar: ");
            int salaJantar = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Vagas na garagem: ");
            int garagem = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Área total (m2): ");
            double area = leitor.nextDouble();
            leitor.nextLine();
            System.out.print("É mobiliado? (s/n): ");
            boolean mobiliado = leitor.next().equalsIgnoreCase("s");
            leitor.nextLine();
            System.out.print("Descrição: ");
            String descricao = leitor.nextLine();

            imovel = new Casa(dataConstrucao, status, endereco, valor, quartos, suites, salaEstar, salaJantar, garagem, area, mobiliado, descricao);

        } else if (tipo == 2) {
            System.out.print("Número de quartos: ");
            int quartos = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Número de suítes: ");
            int suites = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Salas de estar: ");
            int salaEstar = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Salas de jantar: ");
            int salaJantar = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Vagas na garagem: ");
            int garagem = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Área total (m²): ");
            double area = leitor.nextDouble();
            leitor.nextLine();
            System.out.print("É mobiliado? (s/n): ");
            boolean mobiliado = leitor.next().equalsIgnoreCase("s");
            leitor.nextLine();
            System.out.print("Andar: ");
            int andar = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Valor do condomínio (R$): ");
            double condominio = leitor.nextDouble();
            leitor.nextLine();
            System.out.print("Tem portaria 24h? (s/n): ");
            boolean portaria = leitor.next().equalsIgnoreCase("s");
            leitor.nextLine();
            System.out.print("Descrição: ");
            String descricao = leitor.nextLine();

            imovel = new Apartamento(dataConstrucao, status, endereco, valor, quartos, suites, salaEstar, salaJantar, garagem, area, mobiliado, andar, condominio, portaria, descricao);

        } else if (tipo == 3) {
            System.out.print("Área total (m2): ");
            double area = leitor.nextDouble();
            leitor.nextLine();
            System.out.print("Largura (m): ");
            double largura = leitor.nextDouble();
            leitor.nextLine();
            System.out.print("Comprimento (m): ");
            double comprimento = leitor.nextDouble();
            leitor.nextLine();
            System.out.print("Tem aclive ou declive? (s/n): ");
            boolean aclive = leitor.next().equalsIgnoreCase("s");
            leitor.nextLine();

            imovel = new Terreno(dataConstrucao, status, endereco, valor, valor, area, largura, comprimento, aclive);

        } else if (tipo == 4) {
            System.out.print("Área total (m²): ");
            double area = leitor.nextDouble();
            leitor.nextLine();
            System.out.print("Número de banheiros: ");
            int banheiros = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Número de cômodos: ");
            int comodos = leitor.nextInt();
            leitor.nextLine();

            imovel = new SalaComercial(dataConstrucao, status, endereco, valor, area, banheiros, comodos);

        } else {
            System.out.println("Tipo de imóvel inválido.");
            return;
        }

        sistema.cadastroImovel(imovel);
        System.out.println("Imóvel cadastrado com sucesso!");
    }

    public static void listarImoveis(List<Imovel> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum imóvel encontrado.");
            return;
        }

        for (Imovel i : lista) {
            System.out.println(i);
            System.out.println(i.detalhes());
            System.out.println("Endereço: " + i.getEndereco());
        }
    }

    public static void associarProprietario() {
        if (sistema.getImoveis().isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
            return;
        }

        if (sistema.getPropietarios().isEmpty()) {
            System.out.println("Nenhum proprietário cadastrado.");
            return;
        }

        System.out.println("Imóveis disponíveis:");
        for (Imovel i : sistema.getImoveis()) {
            System.out.println("  [" + i.getId() + "] " + i.categoria() + " - " + i.getEndereco());
        }

        System.out.print("Digite o ID do imóvel: ");
        int idImovel = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Proprietários cadastrados:");
        for (int i = 0; i < sistema.getPropietarios().size(); i++) {
            System.out.println("  [" + i + "] " + sistema.getPropietarios().get(i).getNome());
        }

        System.out.print("Digite o índice do proprietário: ");
        int indiceProprietario = leitor.nextInt();
        leitor.nextLine();

        Imovel imovelEscolhido = null;
        for (Imovel i : sistema.getImoveis()) {
            if (i.getId() == idImovel) {
                imovelEscolhido = i;
                break;
            }
        }

        if (imovelEscolhido == null || indiceProprietario < 0 || indiceProprietario >= sistema.getPropietarios().size()) {
            System.out.println("Dados inválidos, verifique e tente novamente.");
            return;
        }

        sistema.imovelDoPropietario(sistema.getPropietarios().get(indiceProprietario), imovelEscolhido);
        System.out.println("Proprietário associado com sucesso!");
    }

    public static void menuProprietarios() {
        int op = -1;

        while (op != 0) {
            System.out.println("PROPRIETÁRIOS");
            System.out.println("1 - Cadastrar proprietário");
            System.out.println("2 - Listar proprietários");
            System.out.println("0 - Voltar");
            System.out.print("Digite sua opção: ");
            op = leitor.nextInt();
            leitor.nextLine();

            if (op == 1) {
                ClientePropietario p = lerDadosProprietario();
                sistema.cadastroProprietario(p);
                System.out.println("Proprietário cadastrado com sucesso!");
            } else if (op == 2) {
                if (sistema.getPropietarios().isEmpty()) {
                    System.out.println("Nenhum proprietário cadastrado.");
                } else {
                    for (ClientePropietario p : sistema.getPropietarios()) {
                        System.out.println(p);
                    }
                }
            }
        }
    }

    public static ClientePropietario lerDadosProprietario() {
        System.out.println("Dados do Proprietário");
        System.out.print("Nome: ");
        String nome = leitor.nextLine();
        System.out.print("CPF: ");
        String cpf = leitor.nextLine();
        System.out.print("Email: ");
        String email = leitor.nextLine();
        System.out.print("Sexo (M/F): ");
        String sexo = leitor.nextLine();
        System.out.print("Estado civil: ");
        String estadoCivil = leitor.nextLine();
        System.out.print("Profissão: ");
        String profissao = leitor.nextLine();
        Endereco endereco = lerEndereco();

        return new ClientePropietario(nome, endereco, cpf, sexo, estadoCivil, profissao, email, null);
    }

    public static void menuUsuarios() {
        int op = -1;

        while (op != 0) {
            System.out.println("CLIENTES USUÁRIOS");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Adicionar fiador ou indicação");
            System.out.println("0 - Voltar");
            System.out.print("Digite sua opção: ");
            op = leitor.nextInt();
            leitor.nextLine();

            if (op == 1) {
                ClienteUsuario u = lerDadosUsuario();
                sistema.cadastroUsuario(u);
                System.out.println("Cliente cadastrado com sucesso!");
            } else if (op == 2) {
                if (sistema.getUsuarios().isEmpty()) {
                    System.out.println("Nenhum cliente cadastrado.");
                } else {
                    for (ClienteUsuario u : sistema.getUsuarios()) {
                        System.out.println(u);
                        System.out.println("   Fiadores: " + u.getFiador());
                        System.out.println("   Indicações: " + u.getIndicacao());
                    }
                }
            } else if (op == 3) {
                adicionarFiadorIndicacao();
            }
        }
    }

    public static ClienteUsuario lerDadosUsuario() {
        System.out.println("\nDados do Cliente");
        System.out.print("Nome: ");
        String nome = leitor.nextLine();
        System.out.print("CPF: ");
        String cpf = leitor.nextLine();
        System.out.print("Email: ");
        String email = leitor.nextLine();
        System.out.print("Sexo (M/F): ");
        String sexo = leitor.nextLine();
        System.out.print("Estado civil: ");
        String estadoCivil = leitor.nextLine();
        System.out.print("Profissão: ");
        String profissao = leitor.nextLine();
        Endereco endereco = lerEndereco();

        return new ClienteUsuario(nome, endereco, cpf, sexo, estadoCivil, profissao, email);
    }

    public static void adicionarFiadorIndicacao() {
        if (sistema.getUsuarios().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("Clientes cadastrados:");
        for (int i = 0; i < sistema.getUsuarios().size(); i++) {
            System.out.println("  [" + i + "] " + sistema.getUsuarios().get(i).getNome());
        }

        System.out.print("Digite o índice do cliente: ");
        int indice = leitor.nextInt();
        leitor.nextLine();

        if (indice < 0 || indice >= sistema.getUsuarios().size()) {
            System.out.println("Índice inválido.");
            return;
        }

        ClienteUsuario usuario = sistema.getUsuarios().get(indice);

        System.out.println("O que deseja adicionar?");
        System.out.println("1 - Fiador");
        System.out.println("2 - Indicação");
        System.out.print("Escolha: ");
        int op = leitor.nextInt();
        leitor.nextLine();

        if (op == 1) {
            System.out.print("Nome do fiador: ");
            usuario.adicionarFiador(leitor.nextLine());
            System.out.println("Fiador adicionado com sucesso!");
        } else if (op == 2) {
            System.out.print("Nome da indicação: ");
            usuario.adicionarIndicacao(leitor.nextLine());
            System.out.println("Indicação adicionada com sucesso!");
        } else {
            System.out.println("Opção inválida.");
        }
    }

    public static void menuFuncionarios() {
        int op = -1;

        while (op != 0) {
            System.out.println("FUNCIONÁRIOS");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("0 - Voltar");
            System.out.print("Digite sua opção: ");
            op = leitor.nextInt();
            leitor.nextLine();

            if (op == 1) {
                cadastrarFuncionario();
            } else if (op == 2) {
                if (sistema.getFuncionarios().isEmpty()) {
                    System.out.println("Nenhum funcionário cadastrado.");
                } else {
                    for (Funcionario f : sistema.getFuncionarios()) {
                        System.out.println("Nome: " + f.getNome());
                        System.out.println("Cargo: " + f.getCargo());
                        System.out.println("Salário: R$ " + String.format("%.2f", f.calculaSalario()));
                        System.out.println("------------------------");
                    }
                }
            }
        }
    }

    public static void cadastrarFuncionario() {
        System.out.println("Cadastrar Funcionário");
        System.out.print("Nome: ");
        String nome = leitor.nextLine();
        System.out.print("CPF: ");
        String cpf = leitor.nextLine();
        System.out.print("Email: ");
        String email = leitor.nextLine();
        System.out.print("Sexo (M/F): ");
        String sexo = leitor.nextLine();
        System.out.print("Estado civil: ");
        String estadoCivil = leitor.nextLine();
        System.out.print("Profissão: ");
        String profissao = leitor.nextLine();
        System.out.print("Data de ingresso (dd/MM/yyyy): ");
        String dataStr = leitor.next();
        leitor.nextLine();
        LocalDate dataIngresso = LocalDate.parse(dataStr, formato);
        System.out.print("Cargo: ");
        String cargo = leitor.nextLine();
        System.out.print("Salário base (R$): ");
        double salario = leitor.nextDouble();
        leitor.nextLine();
        System.out.print("Login: ");
        String login = leitor.nextLine();
        System.out.print("Senha: ");
        String senha = leitor.nextLine();
        Endereco endereco = lerEndereco();

        Funcionario novoFuncionario = new Funcionario(nome, endereco, cpf, sexo, estadoCivil, profissao, email, dataIngresso, cargo, salario, login, senha);
        sistema.cadastrarFuncionario(novoFuncionario);
        System.out.println("Funcionário cadastrado com sucesso!");
    }

    public static void realizarVenda() {
        System.out.println("Realizar Venda");

        List<Imovel> disponiveis = sistema.imoveisDisponiveisVenda();

        if (disponiveis.isEmpty()) {
            System.out.println("Não há imóveis disponíveis para venda.");
            return;
        }
        if (sistema.getUsuarios().isEmpty()) {
            System.out.println("Não há clientes cadastrados.");
            return;
        }
        if (sistema.getFuncionarios().isEmpty()) {
            System.out.println("Não há funcionários cadastrados.");
            return;
        }

        System.out.println("Imóveis disponíveis para venda:");
        for (Imovel i : disponiveis) {
            System.out.println("  [" + i.getId() + "] " + i.categoria() + " - R$ " + i.getValorSugerido());
        }
        System.out.print("ID do imóvel: ");
        int idImovel = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Clientes:");
        for (int i = 0; i < sistema.getUsuarios().size(); i++) {
            System.out.println("  [" + i + "] " + sistema.getUsuarios().get(i).getNome());
        }
        System.out.print("Índice do comprador: ");
        int indiceUsuario = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Funcionários:");
        for (int i = 0; i < sistema.getFuncionarios().size(); i++) {
            System.out.println("  [" + i + "] " + sistema.getFuncionarios().get(i).getNome());
        }
        System.out.print("Índice do funcionário responsável: ");
        int indiceFuncionario = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Forma de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - Cartão de Crédito");
        System.out.println("3 - Boleto");
        System.out.println("4 - Dinheiro");
        System.out.println("5 - Cheque");
        System.out.print("Escolha: ");
        int fpOp = leitor.nextInt();
        leitor.nextLine();

        TipoTransacao formaPagamento;
        if (fpOp == 1) {
            formaPagamento = TipoTransacao.PIX;
        } else if (fpOp == 2) {
            formaPagamento = TipoTransacao.CARTADECREDITO;
        } else if (fpOp == 3) {
            formaPagamento = TipoTransacao.BOLETO;
        } else if (fpOp == 4) {
            formaPagamento = TipoTransacao.DINHEIRO;
        } else {
            formaPagamento = TipoTransacao.CHEQUE;
        }

        System.out.print("Valor de venda (R$): ");
        double valorVenda = leitor.nextDouble();
        leitor.nextLine();
        System.out.print("Porcentagem de comissão da imobiliária (%): ");
        double comissaoImobiliaria = leitor.nextDouble();
        leitor.nextLine();
        System.out.print("Porcentagem de comissão do funcionário (%): ");
        double comissaoFuncionario = leitor.nextDouble();
        leitor.nextLine();

        Imovel imovelEscolhido = null;
        for (Imovel i : disponiveis) {
            if (i.getId() == idImovel) {
                imovelEscolhido = i;
                break;
            }
        }

        if (imovelEscolhido == null || indiceUsuario < 0 || indiceUsuario >= sistema.getUsuarios().size()
                || indiceFuncionario < 0 || indiceFuncionario >= sistema.getFuncionarios().size()) {
            System.out.println("Dados inválidos, verifique e tente novamente.");
            return;
        }

        try {
            Venda venda = sistema.fazerVenda(
                    comissaoFuncionario,
                    comissaoImobiliaria,
                    LocalDate.now(),
                    formaPagamento,
                    sistema.getFuncionarios().get(indiceFuncionario),
                    sistema.getUsuarios().get(indiceUsuario),
                    imovelEscolhido,
                    valorVenda
            );
            System.out.println("Venda realizada com sucesso! Contrato nº " + venda.getNumeroContrato());
        } catch (Exception e) {
            System.out.println("Erro ao realizar venda: " + e.getMessage());
        }
    }

    static void realizarAluguel() {
        System.out.println("Realizar Aluguel");

        List<Imovel> disponiveis = sistema.imoveisDisponiveisAluguel();

        if (disponiveis.isEmpty()) {
            System.out.println("Não há imóveis disponíveis para locação.");
            return;
        }
        if (sistema.getUsuarios().isEmpty()) {
            System.out.println("Não há clientes cadastrados.");
            return;
        }
        if (sistema.getFuncionarios().isEmpty()) {
            System.out.println("Não há funcionários cadastrados.");
            return;
        }

        System.out.println("Imóveis disponíveis para locação:");
        for (Imovel i : disponiveis) {
            System.out.println("  [" + i.getId() + "] " + i.categoria() + " - R$ " + i.getValorSugerido() + "/mês");
        }
        System.out.print("ID do imóvel: ");
        int idImovel = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Clientes:");
        for (int i = 0; i < sistema.getUsuarios().size(); i++) {
            ClienteUsuario u = sistema.getUsuarios().get(i);
            String situacao = u.aptoAlugar() ? "(apto)" : "(sem fiador/indicação suficientes)";
            System.out.println("  [" + i + "] " + u.getNome() + " " + situacao);
        }
        System.out.print("Índice do usuário: ");
        int indiceUsuario = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Funcionários:");
        for (int i = 0; i < sistema.getFuncionarios().size(); i++) {
            System.out.println("  [" + i + "] " + sistema.getFuncionarios().get(i).getNome());
        }
        System.out.print("Índice do funcionário responsável: ");
        int indiceFuncionario = leitor.nextInt();
        leitor.nextLine();

        System.out.println("Forma de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - Cartão de Crédito");
        System.out.println("3 - Boleto");
        System.out.println("4 - Dinheiro");
        System.out.println("5 - Cheque");
        System.out.print("Escolha: ");
        int fpOp = leitor.nextInt();
        leitor.nextLine();

        TipoTransacao formaPagamento;
        if (fpOp == 1) {
            formaPagamento = TipoTransacao.PIX;
        } else if (fpOp == 2) {
            formaPagamento = TipoTransacao.CARTADECREDITO;
        } else if (fpOp == 3) {
            formaPagamento = TipoTransacao.BOLETO;
        } else if (fpOp == 4) {
            formaPagamento = TipoTransacao.DINHEIRO;
        } else {
            formaPagamento = TipoTransacao.CHEQUE;
        }

        System.out.print("Valor do aluguel mensal (R$): ");
        double valorAluguel = leitor.nextDouble();
        leitor.nextLine();
        System.out.print("Duração do contrato (meses): ");
        int duracaoMeses = leitor.nextInt();
        leitor.nextLine();
        System.out.print("Porcentagem de comissão da imobiliária (%): ");
        double comissaoImobiliaria = leitor.nextDouble();
        leitor.nextLine();
        System.out.print("Porcentagem de comissão do funcionário (%): ");
        double comissaoFuncionario = leitor.nextDouble();
        leitor.nextLine();

        Imovel imovelEscolhido = null;
        for (Imovel i : disponiveis) {
            if (i.getId() == idImovel) {
                imovelEscolhido = i;
                break;
            }
        }

        if (imovelEscolhido == null || indiceUsuario < 0 || indiceUsuario >= sistema.getUsuarios().size()
                || indiceFuncionario < 0 || indiceFuncionario >= sistema.getFuncionarios().size()) {
            System.out.println("Dados inválidos, verifique e tente novamente.");
            return;
        }

        try {
            Aluguel aluguel = sistema.fazerAluguel(
                    comissaoFuncionario,
                    comissaoImobiliaria,
                    formaPagamento,
                    sistema.getFuncionarios().get(indiceFuncionario),
                    sistema.getUsuarios().get(indiceUsuario),
                    imovelEscolhido,
                    valorAluguel,
                    duracaoMeses
            );
            System.out.println("Aluguel realizado com sucesso!");
            System.out.println("Contrato nº " + aluguel.getNumeroContrato());
            System.out.println("Data de vencimento: " + aluguel.getDataVencimento().format(formato));
        } catch (Exception e) {
            System.out.println("Erro ao realizar aluguel: " + e.getMessage());
        }
    }

    public static void menuConsultas() {
        int op = -1;

        while (op != 0) {
            System.out.println("CONSULTAS");
            System.out.println("1 - Imóveis disponíveis para venda");
            System.out.println("2 - Imóveis disponíveis para locação");
            System.out.println("3 - Imóveis por categoria");
            System.out.println("4 - Todas as transações");
            System.out.println("5 - Transações por funcionário");
            System.out.println("6 - Todos os imóveis");
            System.out.println("0 - Voltar");
            System.out.print("Digite sua opção: ");
            op = leitor.nextInt();
            leitor.nextLine();

            if (op == 1) {
                listarImoveis(sistema.imoveisDisponiveisVenda());
            } else if (op == 2) {
                listarImoveis(sistema.imoveisDisponiveisAluguel());
            } else if (op == 3) {
                System.out.println("Qual categoria?");
                System.out.println("1 - Casa");
                System.out.println("2 - Apartamento");
                System.out.println("3 - Terreno");
                System.out.println("4 - Sala Comercial");
                System.out.print("Tipo: ");
                int t = leitor.nextInt();
                leitor.nextLine();

                if (t == 1) {
                    listarImoveis(sistema.imoveisCategoria("Casa"));
                } else if (t == 2) {
                    listarImoveis(sistema.imoveisCategoria("Apartamento"));
                } else if (t == 3) {
                    listarImoveis(sistema.imoveisCategoria("Terreno"));
                } else if (t == 4) {
                    listarImoveis(sistema.imoveisCategoria("Sala Comercial"));
                } else {
                    System.out.println("Opção inválida.");
                }
            } else if (op == 4) {
                sistema.todasTransacoes();
            } else if (op == 5) {
                if (sistema.getFuncionarios().isEmpty()) {
                    System.out.println("Nenhum funcionário cadastrado.");
                } else {
                    for (int i = 0; i < sistema.getFuncionarios().size(); i++) {
                        System.out.println("  [" + i + "] " + sistema.getFuncionarios().get(i).getNome());
                    }
                    System.out.print("Índice do funcionário: ");
                    int indice = leitor.nextInt();
                    leitor.nextLine();

                    if (indice >= 0 && indice < sistema.getFuncionarios().size()) {
                        List<Transacao> transacoes = sistema.transacoesFuncionario(sistema.getFuncionarios().get(indice));
                        for (Transacao t : transacoes) {
                            System.out.println(t);
                        }
                    } else {
                        System.out.println("Índice inválido.");
                    }
                }
            } else if (op == 6) {
                listarImoveis(sistema.getImoveis());
            }
        }
    }

    public static Endereco lerEndereco() {
        System.out.println("Endereço");
        System.out.print("Rua: ");
        String rua = leitor.nextLine();
        System.out.print("Número: ");
        String numero = leitor.nextLine();
        System.out.print("Complemento: ");
        String complemento = leitor.nextLine();
        System.out.print("Bairro: ");
        String bairro = leitor.nextLine();
        System.out.print("Cidade: ");
        String cidade = leitor.nextLine();
        System.out.print("Estado: ");
        String estado = leitor.nextLine();

        return new Endereco(rua, complemento, estado, cidade, bairro, numero);
    }
}