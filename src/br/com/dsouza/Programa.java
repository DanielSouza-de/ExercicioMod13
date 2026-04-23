package br.com.dsouza;

public class Programa {

    public static void main(String args[]) {
        PessoaFisica pessoaFisica = new PessoaFisica();
        pessoaFisica.setNome("Daniel");
        pessoaFisica.setCpf(3232372837L);
        pessoaFisica.setIdade(18);
        imprimir(pessoaFisica);

        PessoaJuridica pessoaJuridica = new PessoaJuridica();
        pessoaJuridica.setNome("Mercado");
        pessoaJuridica.setCnpj(39439384933L);
        pessoaJuridica.setRazaoSocial("Comércio de alimentos LTDA");
        imprimir(pessoaJuridica);
    }

    public static void imprimir(Pessoa pessoa) {
        if (pessoa instanceof PessoaFisica) {
            PessoaFisica pf = (PessoaFisica) pessoa;
            System.out.println("Pessoa física com o nome: " + pf.getNome());
            System.out.println("Cpf: " + pf.getCpf());
            System.out.println("Idade: " + pf.getIdade());
        }

        System.out.println("==============");

        if (pessoa instanceof PessoaJuridica) {
            PessoaJuridica pj = (PessoaJuridica) pessoa;
            System.out.println("Pessoa jurídica com o nome: " + pj.getNome());
            System.out.println("Cnpj: " + pj.getCnpj());
            System.out.println("Razão Social: " + pj.getRazaoSocial());

        }
    }
}
