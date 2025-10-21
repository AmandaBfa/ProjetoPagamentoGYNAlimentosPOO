package modelo;

public class Funcionario {
    // atributos
    private String matricula = "";
    private String nome = "";
    private int dependentes = 0;
    private float salario = 0;
    private float gratificacao = 0;
    
    public Funcionario(String matricula, String nome, int dependentes, float salario, float gratificacao) throws Exception {
        if (matricula == null) throw new Exception("Matricula deve ser maior que 0");
        if (dependentes < 0) throw new IllegalArgumentException("Número de dependentes esta invalido");
        if (salario < 1000) throw new IllegalArgumentException("Salário não pode ser menor que 1000");
        if (gratificacao < 10) throw new IllegalArgumentException("Gratificação não pode ser menor que 10");
        
        
        this.matricula = matricula;
        this.nome = nome;
        this.dependentes = dependentes;
        this.salario = salario;
        this.gratificacao = gratificacao;
    }

    // getters e setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if(matricula == null || matricula.trim().isEmpty()) 
            throw new IllegalArgumentException("A matrícula não pode ser vazia");
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome == null || nome.trim().isEmpty()) 
            throw new IllegalArgumentException("O nome não pode ser vazio");
        this.nome = nome;
    }

    public int getDependentes() {
        return dependentes;
    }

    public void setDependentes(int dependentes) {
        if(dependentes < 0) 
            throw new IllegalArgumentException("Número de dependentes deve ser maior que 0");
        this.dependentes = dependentes;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        if(salario < 1000) 
            throw new IllegalArgumentException("Salário não pode ser menor que 1000");
        this.salario = salario;
    }

    public float getGratificacao() {
        return gratificacao;
    }

    public void setGratificacao(float gratificacao) {
        if(gratificacao < 10) 
            throw new IllegalArgumentException("Gratificação não pode ser menor que 10");
        this.gratificacao = gratificacao;
    }

    // métodos
    public float calcularSalarioBruto() {
        return salario + gratificacao;
    }

    public float calcularDescontoINSS() {
        float bruto = calcularSalarioBruto();
        if(bruto <= 1412.00) return bruto * 0.075f;
        if(bruto <= 2666.68) return bruto * 0.09f;
        if(bruto <= 4000.03) return bruto * 0.12f;
        return bruto * 0.14f;
    }

    public float calcularDescontoIRPF() {
        float bruto = calcularSalarioBruto();
        float inss = calcularDescontoINSS();
        float descontoDependentes = dependentes * 123.00f;
        float baseCalculo = bruto - inss - descontoDependentes;

        if (baseCalculo <= 2259.20) return 0;
        if (baseCalculo <= 2826.21) return baseCalculo * 0.075f;
        if (baseCalculo <= 3751.05) return baseCalculo * 0.15f;
        if (baseCalculo <= 4664.68) return baseCalculo * 0.225f;
        return baseCalculo * 0.275f;
    }

    public float calcularSalarioLiquido() {
        return calcularSalarioBruto() - calcularDescontoINSS() - calcularDescontoIRPF();
    }

    public String gerarContraCheque() {
        return "Matricula: " + matricula + "\n" +
               "Nome: " + nome + "\n" +
               "Dependentes: " + dependentes + "\n" +
               "Salário Base: " + salario + "\n" +
               "Gratificação: " + gratificacao + "\n" +
               "*** CONTRACHEQUE ***\n" +
               "Salário Bruto: " + calcularSalarioBruto() + "\n" +
               "Desconto INSS: " + calcularDescontoINSS() + "\n" +
               "Desconto IRPF: " + calcularDescontoIRPF() + "\n" +
               "Desconto por dependentes: " + (dependentes * 123.00f) + "\n" +
               "Salário Líquido: " + calcularSalarioLiquido() + "\n";
    }
}
