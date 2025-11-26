package EmojiConverterController;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// classe de controle que roda em http

@RestController
public class EmojiConverterController {

    //Dicionario

    private final Map<String, String> emojiMap;

    public EmojiConverterController() {
        emojiMap = new HashMap<>();
        emojiMap.put("sol", "☀️");
        emojiMap.put("festa", "🎉");
        emojiMap.put("alegria", "😀");
        emojiMap.put("triste", "😢");
        emojiMap.put("sorriso", "😊");
        emojiMap.put("coracao", "❤️");
        emojiMap.put("amor", "🥰");
        emojiMap.put("comida", "🍔");
        emojiMap.put("cafe", "☕");
        emojiMap.put("gato", "🐈");
        emojiMap.put("cachorro", "🐕");
        emojiMap.put("livro", "📚");
        emojiMap.put("ideia", "💡");
        emojiMap.put("parabens", "🥳");
        emojiMap.put("bravo", "😡");
        emojiMap.put("surpreso", "😮");
        emojiMap.put("chorando", "😭");
        emojiMap.put("piscando", "😉");
        emojiMap.put("chuva", "🌧️");
        emojiMap.put("frio", "🥶");
        emojiMap.put("quente", "🔥");
        emojiMap.put("neve", "❄️");
        emojiMap.put("cerveja", "🍺");
        emojiMap.put("pizza", "🍕");
        emojiMap.put("fruta", "🍎");
        emojiMap.put("agua", "💧");
        emojiMap.put("dormir", "😴");
        emojiMap.put("dinheiro", "💰");
        emojiMap.put("viagem", "✈️");
        emojiMap.put("praia", "🏖️");
        emojiMap.put("casa", "🏠");
        emojiMap.put ("carro", "🚗");
        emojiMap.put("java", "☕");
    }

    // Estrutura simples para receber o texto do front-end

    static class TextoInput {
        public String texto;
        public String getTexto() { return texto; }
        public void setTexto(String texto) { this.texto = texto; }
    }


     //* Endpoint que o front-end irá chamar.
     //* Recebe um POST em '/converter'.
     //* @param input Objeto contendo o texto a ser convertido.
     //* @return O texto com os emojis.


    @PostMapping("/converter")

    // O @CrossOrigin permite que o HTML (rodando em um domínio/porta diferente) acesse este serviço.

    @org.springframework.web.bind.annotation.CrossOrigin(origins = "http://127.0.0.1:5500") // Configure a porta do seu Live Server!
    public String converter(@RequestBody TextoInput input) {
        String textoConvertido = input.getTexto().toLowerCase();

        // Itera sobre o mapa para substituir as palavras por emojis
        for (Map.Entry<String, String> entry : emojiMap.entrySet()) {
            String palavraChave = entry.getKey();
            String emoji = entry.getValue();


            Pattern pattern = Pattern.compile("\\b" + Pattern.quote(palavraChave) + "\\b");
            Matcher matcher = pattern.matcher(textoConvertido);

            textoConvertido = matcher.replaceAll(emoji);
        }

        return textoConvertido;
    }
}