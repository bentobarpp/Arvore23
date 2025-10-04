
class No23 {
    int[] chaves;   // pode ter até 2 chaves
    No23[] filhos;  // pode ter até 3 filhos
    int n;          // quantidade de chaves no nó
    boolean folha;

    public No23(boolean folha) {
        this.folha = folha;
        this.chaves = new int[2];  // nó pode ter até 2 chaves
        this.filhos = new No23[3]; // nó pode ter até 3 filhos
        this.n = 0; // começa vazio
    }
}

class Arvore23 {
    No23 raiz;

    public Arvore23() {
        raiz = new No23(true);
    }

    public void inserir(int chave) {
        if (raiz.n == 2) {
            No23 novaRaiz = new No23(false);
            novaRaiz.filhos[0] = raiz;
            dividir(novaRaiz, 0, raiz);
            raiz = novaRaiz;
        }
        inserirNaoCheio(raiz, chave);
    }

    private void inserirNaoCheio(No23 no, int chave) {
        int i = no.n - 1;

        if (no.folha) {

            while (i >= 0 && chave < no.chaves[i]) {
                no.chaves[i + 1] = no.chaves[i];
                i--;
            }
            no.chaves[i + 1] = chave;
            no.n++;
        } else {

            while (i >= 0 && chave < no.chaves[i]) {
                i--;
            }
            i++;

            if (no.filhos[i].n == 2) {
                dividir(no, i, no.filhos[i]);
                if (chave > no.chaves[i]) {
                    i++;
                }
            }
            inserirNaoCheio(no.filhos[i], chave);
        }
    }

    private void dividir(No23 pai, int i, No23 cheio) {
        No23 novo = new No23(cheio.folha);
        novo.n = 1;
        novo.chaves[0] = cheio.chaves[1]; // move a chave da direita

        if (!cheio.folha) {
            novo.filhos[0] = cheio.filhos[1];
            novo.filhos[1] = cheio.filhos[2];
        }

        cheio.n = 1;


        for (int j = pai.n; j >= i + 1; j--) {
            pai.filhos[j + 1] = pai.filhos[j];
        }
        pai.filhos[i + 1] = novo;

        for (int j = pai.n - 1; j >= i; j--) {
            pai.chaves[j + 1] = pai.chaves[j];
        }
        pai.chaves[i] = cheio.chaves[0];
        pai.n++;
    }


    public boolean busca(int chave) {
        return buscaInterna(raiz, chave);
    }

    private boolean buscaInterna(No23 no, int chave) {
        int i = 0;
        while (i < no.n && chave > no.chaves[i]) {
            i++;
        }
        if (i < no.n && chave == no.chaves[i]) {
            return true;
        }
        if (no.folha) {
            return false;
        } else {
            return buscaInterna(no.filhos[i], chave);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Arvore23 arvore = new Arvore23();

        // Inserindo elementos
        arvore.inserir(10);
        arvore.inserir(20);
        arvore.inserir(5);
        arvore.inserir(6);
        arvore.inserir(15);

        // Testando buscas
        System.out.println("Busca 19: " + arvore.busca(19));
        System.out.println("Busca 6: " + arvore.busca(6));

    }
}
