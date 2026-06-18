import javax.swing.JOptionPane;

public class Evento {

    // Atributos
    private int codigo;
    private String nome;
    private String local;
    private double valorInscricao;
    private int vagasDisponiveis;
    private int cargaHoraria;

    // Construtores
    public Evento(int codigo, String nome, String local, double valorInscricao,
                  int vagasDisponiveis, int cargaHoraria) {

        this.codigo = codigo;
        this.nome = nome;
        this.local = local;
        this.valorInscricao = valorInscricao;
        this.vagasDisponiveis = vagasDisponiveis;
        this.cargaHoraria = cargaHoraria;
    }

    // Exibe os dados do evento
    public void exibirInformacoes() {
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Local: " + local);
        System.out.println("Valor da inscrição: R$ " + valorInscricao);
        System.out.println("Vagas disponíveis: " + vagasDisponiveis);
        System.out.println("Carga horária: " + cargaHoraria);
    }

    // Verificação das vagas
    public boolean verificarVagas() {
        return vagasDisponiveis > 0;
    }

    // Mostra a situação das vagas
    public String situacaoVagas() {

    if (vagasDisponiveis < 10) {
        return "Últimas vagas";
    } 
    else if (vagasDisponiveis <= 30) {
        return "Vagas moderadas";
    } 
    else {
        return "Muitas vagas disponíveis";
    }
}

    // Calcula o desconto
    public double calcularDesconto() {
        if (valorInscricao > 300) {
            return valorInscricao * 0.90;
        }
        return valorInscricao;
    }

    // Exibe alerta quando há poucas vagas
    public void alertaVagas() {
        if (vagasDisponiveis < 10) {
            JOptionPane.showMessageDialog(
                    null,
                    "ATENÇÃO! O evento está com as últimas vagas disponíveis.",
                    "Alerta",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}