import java.util.Arrays;
public class vetores {
    public static void main(String[] args) {
        
        String[] cidades = {
            "Itajai",
            "Balneario Camburiu",
            "navegantes",
            "Blumenau",
            "Itapema",
        };

        Arrays.sort(cidades);

        for(String cidade : cidades){
            System.out.println(cidade);
        }

    }
}
