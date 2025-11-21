import java.util.ArrayList;
import java.util.List;

class ProfessorTudoEmUm {
    private String nome;
    private String tipo; // "HORISTA", "DE", "PESQUISADOR"

    // ATRIBUTOS MISTURADOS (Isso é ruim: desperdício de memória e confusão)
    private int horasTrabalhadas;  // Só serve para Horista
    private int numeroTitulacoes;  // Só serve para DE
    private int projetosAtivos;    // Só serve para Pesquisador

    // Construtor Monolítico (Gigante)
    public ProfessorTudoEmUm(String nome, String tipo, int horas, int titulacoes, int projetos) {
        this.nome = nome;
        this.tipo = tipo;
        this.horasTrabalhadas = horas;
        this.numeroTitulacoes = titulacoes;
        this.projetosAtivos = projetos;
    }

    public String getNome() {
        return nome;
    }

    // O PROBLEMA ESTÁ AQUI:
    public double calcularPagamento() {
        double salario = 0.0;

        // Uso excessivo de condicionais (Switch ou If/Else)
        // Se precisar criar um novo tipo de professor, você é OBRIGADO a editar esse método.
        switch (this.tipo) {
            case "HORISTA":
                int horas = Math.min(this.horasTrabalhadas, 160);
                salario = horas * 85.00;
                break;
            case "DE":
                salario = 8000.00 + (this.numeroTitulacoes * 1500.00);
                break;
            case "PESQUISADOR":
                salario = 5000.00 + (this.projetosAtivos * 2000.00);
                break;
            default:
                System.out.println("Erro: Tipo desconhecido");
        }
        return salario;
    }
}

public class SistemaNaoPolimorfico {
    public static void main(String[] args) {
        List<ProfessorTudoEmUm> folha = new ArrayList<>();

        // Instanciação confusa: temos que passar 0 para os campos que não usamos
        folha.add(new ProfessorTudoEmUm("Carlos (Horista)", "HORISTA", 170, 0, 0));
        folha.add(new ProfessorTudoEmUm("Amanda (D.E.)", "DE", 0, 2, 0));
        folha.add(new ProfessorTudoEmUm("Roberto (Pesq.)", "PESQUISADOR", 0, 0, 3));

        System.out.println("=== FOLHA DE PAGAMENTO (NÃO-POLIMÓRFICA) ===");

        for (ProfessorTudoEmUm p : folha) {
            System.out.printf("Professor: %-20s | Salário: R$ %.2f%n", p.getNome(), p.calcularPagamento());
        }
    }
}