void main() {
    Scanner terminal = new Scanner(System.in);
    IO.println("Digite o primeiro parâmetro");
    int parametroUm = terminal.nextInt();
    IO.println("Digite o segundo parâmetro");
    int parametroDois = terminal.nextInt();

    try {
        //chamando o metodo contendo a lógica de contagem
        contar(parametroUm, parametroDois);

    } catch (Exception e) {
        //imprimir a mensagem: O segundo parâmetro deve ser maior que o primeiro
        IO.println(e);
    }

}

static void contar(int parametroUm, int parametroDois) throws Exception {
    //validar se parametroUm é MAIOR que parametroDois e lançar a exceção
    if (parametroUm > parametroDois) {
        throw new Exception("O segundo parâmetro deve ser maior que o primeiro");
    }
    int contagem = parametroDois - parametroUm;
    for (int i = 0; i < contagem; i++) {
        IO.println("Imprimindo o número " + i);
    }
    //realizar o for para imprimir os números com base na variável contagem
}