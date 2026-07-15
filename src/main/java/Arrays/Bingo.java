package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Bingo {

    private static final int NUMERO_DE_BOLAS = 75;
    private static final int CARTELA_TAMANHO = 24;
    int count = 0;
    ArrayList<Integer> globo = new ArrayList<>();
    static ArrayList<Integer> sorteadas = new ArrayList<>();
    private static boolean[] jeito = new boolean[12];


    public void preencherGlobo(int numberOfBalls) {
        for (int i = 1; i <= NUMERO_DE_BOLAS; i++) {
            globo.add(i);
        }
        Collections.shuffle(globo);
    }


    public void sortearBola() {
        if (!globo.isEmpty()) {
            sorteadas.add(globo.removeLast());
            count++;
            System.out.println(sorteadas.toString());
        }
    }

    public ArrayList<Integer> gerarCartela() {
        ArrayList<Integer> cartela = new ArrayList<>();
        for (int i = 0; i < CARTELA_TAMANHO; i++) {
            Random rd = new Random();
            int bolaAleatoria;
            if (i < 5) {
                do {
                    bolaAleatoria = rd.nextInt(1, 16);
                    if (cartela.contains(bolaAleatoria)) {
                        bolaAleatoria = rd.nextInt(1, 16);
                    }

                } while (cartela.contains(bolaAleatoria));
                cartela.addLast(bolaAleatoria);
            } else if (i < 10) {
                do {
                    bolaAleatoria = rd.nextInt(16, 31);
                    if (cartela.contains(bolaAleatoria)) {
                        bolaAleatoria = rd.nextInt(16, 31);
                    }

                } while (cartela.contains(bolaAleatoria));
                cartela.addLast(bolaAleatoria);

            } else if (i < 14) {
                do {
                    bolaAleatoria = rd.nextInt(31, 46);
                    if (cartela.contains(bolaAleatoria)) {
                        bolaAleatoria = rd.nextInt(31, 46);
                    }

                } while (cartela.contains(bolaAleatoria));
                cartela.addLast(bolaAleatoria);


            } else if (i < 19) {
                do {
                    bolaAleatoria = rd.nextInt(46, 61);
                    if (cartela.contains(bolaAleatoria)) {
                        bolaAleatoria = rd.nextInt(46, 61);
                    }

                } while (cartela.contains(bolaAleatoria));
                cartela.addLast(bolaAleatoria);

            } else {
                do {
                    bolaAleatoria = rd.nextInt(61, 76);
                    if (cartela.contains(bolaAleatoria)) {
                        bolaAleatoria = rd.nextInt(61, 76);
                    }

                } while (cartela.contains(bolaAleatoria));
                cartela.addLast(bolaAleatoria);


            }
        }
        return cartela;
    }

    public void imprimirCartela(ArrayList<Integer> cartela) {

        for (int i = 0; i < 5; i++) {
            if (i == 2) {
                System.out.printf("%2d | %2d | XX | %2d | %2d\n", cartela.get(i), cartela.get(i + 5), cartela.get(i + 10), cartela.get(i + 14), cartela.get(i + 19));

            } else {
                System.out.printf("%2d | %2d | %2d | %2d | %2d\n", cartela.get(i), cartela.get(i + 5), cartela.get(i + 10), cartela.get(i + 14), cartela.get(i + 19));
            }
        }
    }

    public boolean ganhador(ArrayList<Integer> cartela) {
        //Diagonais
        if ((sorteadas.contains(cartela.get(0)) && (sorteadas.contains(cartela.get(6))) && (sorteadas.contains(cartela.get(17))) && (sorteadas.contains(cartela.get(23))))) {
            jeito[0] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(19)) && (sorteadas.contains(cartela.get(15))) && (sorteadas.contains(cartela.get(8))) && (sorteadas.contains(cartela.get(4))))) {
           jeito[1] = true;
           return true;
       }

        //colunas
        if ((sorteadas.contains(cartela.get(0)) && sorteadas.contains(cartela.get(1)) && sorteadas.contains(cartela.get(2)) && sorteadas.contains(cartela.get(3)) && sorteadas.contains(cartela.get(4)))) {
           jeito[2] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(5)) && sorteadas.contains(cartela.get(6)) && sorteadas.contains(cartela.get(7)) && sorteadas.contains(cartela.get(8)) && sorteadas.contains(cartela.get(9)))) {
            jeito[3] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(10)) && sorteadas.contains(cartela.get(11)) && sorteadas.contains(cartela.get(12)) && sorteadas.contains(cartela.get(13)))) {
            jeito[4] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(14)) && sorteadas.contains(cartela.get(15)) && sorteadas.contains(cartela.get(16)) && sorteadas.contains(cartela.get(17)) && sorteadas.contains(cartela.get(18)))) {
            jeito[5] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(19)) && sorteadas.contains(cartela.get(20)) && sorteadas.contains(cartela.get(21)) && sorteadas.contains(cartela.get(22)) && sorteadas.contains(cartela.get(23)))) {
            jeito[6] = true;
            return true;
        }

        //linhas
        if ((sorteadas.contains(cartela.get(0)) && sorteadas.contains(cartela.get(5)) && sorteadas.contains(cartela.get(10)) && sorteadas.contains(cartela.get(14)) && sorteadas.contains(cartela.get(19)))) {
            jeito[7] = true;
            return true;
        }if ((sorteadas.contains(cartela.get(1)) && sorteadas.contains(cartela.get(6)) && sorteadas.contains(cartela.get(11)) && sorteadas.contains(cartela.get(15)) && sorteadas.contains(cartela.get(20)))) {
            jeito[8] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(2)) && sorteadas.contains(cartela.get(7)) && sorteadas.contains(cartela.get(16)) && sorteadas.contains(cartela.get(21)))) {
            jeito[9] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(3)) && sorteadas.contains(cartela.get(8)) && sorteadas.contains(cartela.get(12)) && sorteadas.contains(cartela.get(17)) && sorteadas.contains(cartela.get(22)))) {
            jeito[10] = true;
            return true;
        }
        if ((sorteadas.contains(cartela.get(4)) && sorteadas.contains(cartela.get(9)) && sorteadas.contains(cartela.get(13)) && sorteadas.contains(cartela.get(18)) && sorteadas.contains(cartela.get(23)))) {
            jeito[11] = true;
            return true;
        }
        return false;
    }


    public static void main(String[] args) {
        Bingo b = new Bingo();
        String ganhouComo = "";
        b.preencherGlobo(NUMERO_DE_BOLAS);
        ArrayList<Integer> cartela = b.gerarCartela();
        for (int i = 0; i < jeito.length; i++) {
            System.out.printf("%b  |  ", jeito[i]);
        }
        System.out.println();

        while(!b.ganhador(cartela)){
            b.sortearBola();
            System.out.println();
            b.imprimirCartela(cartela);

            if(b.ganhador(cartela)){
                for (int i = 0; i < 12; i++) {
                    if(jeito[i]){
                        ganhouComo = switch (i) {
                            case 0, 1 -> "Diagonal";
                            case 2, 3, 4, 5, 6 -> "Linha";
                            case 7, 8, 9, 10, 11 -> "Coluna";
                            default -> "Roubou";
                        };
                        System.out.println("Ganhou: " + ganhouComo);
                    }
                }
            }

        }
        System.out.println();
        for (int i = 0; i < sorteadas.size(); i++) {
            System.out.printf("%d  |", sorteadas.get(i));
        }


    }
}
