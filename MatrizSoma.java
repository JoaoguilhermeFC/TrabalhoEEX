package exercicios;
public class MatrizSoma {

    public static void main(String[] args) {

        int [][] vendas={{91,39,20},{32,65,30},{143,40,99},{50,10,500}};
        int vend1=0,vend2=0,vend3=0,vend4=0,mes1=0,mes2 = 0,mes3=0;
        for(int i = 0;i<4;i++){
            for(int j=0;j<3;j++){
                if(i==0){
                    vend1=vend1+vendas[i][j];
                }else{
                    if(i==1){
                        vend2=vend2+vendas[i][j];
                    }else{
                        if(i==2){
                            vend3+=vendas[i][j];
                        }else{
                            if(i==3){
                                vend4+=vendas[i][j];
                            }
                        }
                    }
                }
                if(j==0){
                    mes1+=vendas[i][j];
                }else{
                    if(j==1){
                        mes2+=vendas[i][j];
                    }else{
                        if(j==2){
                            mes3+=vendas[i][j];
                        }
                    }
                }
            }
        }

        if((vend1>vend2)&&(vend1>vend3)&&(vend1>vend4)){
            System.out.println("O melhor vendedor foi o primeiro vendedor");
        }else{
            if((vend2>vend1)&&(vend2>vend3)&&(vend2>vend4)){
                System.out.println("O melhor vendedor foi o segundo vendedor");
            }else{
                if((vend3>vend2)&&(vend3>vend1)&&(vend3>vend4)){
                    System.out.println("O melhor vendedor foi o terceiro vendedor");
                }else{
                    System.out.println("O melhor vendedor foi o quarto vendedor");
                }
            }
        }

        System.out.println("O vendedor 1 vende um total de R$: "+vend1);

        System.out.println("O vendedor 2 vende um total de R$: "+vend2);

        System.out.println("O vendedor 3 vende um total de R$: "+vend3);

        System.out.println("O vendedor 4 vende um total de R$: "+vend4);

        System.out.println("No primeiro mes foi vendido um total de R$: "+mes1);

        System.out.println("No segundo mes foi vendido um total de R$: "+mes2);

        System.out.println("No terceiro mes foi vendido um total de R$: "+mes3);

    }
}
