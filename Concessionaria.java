// equipe: ESTELA DE SLVA TORRES, RENALDO TENORIO
//KESSIO BARTOLOMEU PAZ FERRO, ALICE ARAUJO DE ALMEIDA
import java.util.ArrayList;

// Classe base Veiculo
class Veiculo {
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double valor;

    // Construtor
    public Veiculo(String placa, String marca, String modelo, int ano, double valor) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valor = valor;
    }

    // Getters e Setters
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    // Método para calcular IPVA
    public double calcularIpva() {
        return valor * 0.04;
    }
}

// Classe Carro que herda de Veiculo
class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String placa, String marca, String modelo, int ano, double valor, int numeroPortas) {
        super(placa, marca, modelo, ano, valor);
        this.numeroPortas = numeroPortas;
    }

    public int getNumeroPortas() { return numeroPortas; }
    public void setNumeroPortas(int numeroPortas) { this.numeroPortas = numeroPortas; }

    @Override
    public double calcularIpva() {
        return getValor() * 0.035;
    }
}

// Classe Moto que herda de Veiculo
class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String placa, String marca, String modelo, int ano, double valor, int cilindradas) {
        super(placa, marca, modelo, ano, valor);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() { return cilindradas; }
    public void setCilindradas(int cilindradas) { this.cilindradas = cilindradas; }

    @Override
    public double calcularIpva() {
        return getValor() * 0.025;
    }
}

// Classe Caminhao que herda de Veiculo
class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String placa, String marca, String modelo, int ano, double valor, double capacidadeCarga) {
        super(placa, marca, modelo, ano, valor);
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getCapacidadeCarga() { return capacidadeCarga; }
    public void setCapacidadeCarga(double capacidadeCarga) { this.capacidadeCarga = capacidadeCarga; }

    @Override
    public double calcularIpva() {
        if (capacidadeCarga <= 5) {
            return getValor() * 0.02;
        } else {
            return getValor() * 0.03;
        }
    }
}

// Classe principal com método main
public class Concessionaria {
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        // Adicionando carros
        veiculos.add(new Carro("ABC1D23", "Ford", "Fiesta", 2022, 45000.0, 4));
        veiculos.add(new Carro("EFG4H56", "Honda", "Civic", 2023, 120000.0, 4));
        veiculos.add(new Carro("IJK7L89", "Toyota", "Corolla", 2021, 90000.0, 4));

        // Adicionando motos
        veiculos.add(new Moto("MNO1P23", "Honda", "CG 160", 2023, 12000.0, 160));
        veiculos.add(new Moto("QRS4T56", "Yamaha", "MT-03", 2022, 28000.0, 321));

        // Adicionando caminhões
        veiculos.add(new Caminhao("TUV7W89", "Volvo", "FH", 2020, 300000.0, 8.5));
        veiculos.add(new Caminhao("XYZ1A23", "Mercedes", "Actros", 2021, 250000.0, 4.0));

        // Exibindo informações de todos os veículos
        System.out.println("=== SISTEMA DE GESTÃO DE VEÍCULOS ===\n");
        
        for (Veiculo veiculo : veiculos) {
            System.out.println("Placa: " + veiculo.getPlaca());
            System.out.println("Marca: " + veiculo.getMarca());
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Ano: " + veiculo.getAno());
            System.out.println("Valor: R$ " + String.format("%.2f", veiculo.getValor()));

            // Informações específicas de cada tipo
            if (veiculo instanceof Carro) {
                Carro carro = (Carro) veiculo;
                System.out.println("Número de Portas: " + carro.getNumeroPortas());
                System.out.println("Tipo: Carro");
            } else if (veiculo instanceof Moto) {
                Moto moto = (Moto) veiculo;
                System.out.println("Cilindradas: " + moto.getCilindradas() + "cc");
                System.out.println("Tipo: Moto");
            } else if (veiculo instanceof Caminhao) {
                Caminhao caminhao = (Caminhao) veiculo;
                System.out.println("Capacidade de Carga: " + caminhao.getCapacidadeCarga() + " toneladas");
                System.out.println("Tipo: Caminhão");
            }

            // Cálculo do IPVA
            System.out.println("IPVA: R$ " + String.format("%.2f", veiculo.calcularIpva()));
            System.out.println("------------------------");
        }

        // Estatísticas
        System.out.println("\n=== ESTATÍSTICAS ===");
        System.out.println("Total de veículos: " + veiculos.size());
        
        int carros = 0, motos = 0, caminhoes = 0;
        double totalIPVA = 0;
        
        for (Veiculo veiculo : veiculos) {
            totalIPVA += veiculo.calcularIpva();
            if (veiculo instanceof Carro) carros++;
            else if (veiculo instanceof Moto) motos++;
            else if (veiculo instanceof Caminhao) caminhoes++;
        }
        
        System.out.println("Carros: " + carros);
        System.out.println("Motos: " + motos);
        System.out.println("Caminhões: " + caminhoes);
        System.out.println("Total de IPVA a ser arrecadado: R$ " + String.format("%.2f", totalIPVA));
    }
}