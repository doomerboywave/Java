const Emojis = {

"sol": "☀️",
"festa": "🎉",
"feliz": "😀",
"triste": "😢",
"sorrir": "😊",
"coracao": "❤️",
"amor": "🥰",
"comida": "🍔",
"cafe": "☕",
"gato": "🐈",
"cachorro": "🐕",
"livro": "📚",
"ideia": "💡",
"parabens": "🥳",
"bravo": "😡",
"surpreso": "😮",
"chorando": "😭",
"piscando": "😉",
"chuva": "🌧️",
"frio": "🥶",
"quente": "🔥",
"neve": "❄️",
"cerveja": "🍺",
"pizza": "🍕",
"fruta": "🍎",
"agua": "💧",
"dormir": "😴",
"dinheiro": "💰",
"viagem": "✈️",
"praia": "🏖️",
"casa": "🏠",
"carro": "🚗",
"bicicleta": "🚲",
"trem": "🚂",
"navio": "🚢",
"computador": "💻",
"internet": "🌐",
"telefone": "📱",
"musica": "🎶",
"camera": "📸",
"bolo": "🎂",
"presente": "🎁",
"familia": "👨‍👩‍👧‍👦",
"bebe": "👶",
"homem": "👨",
"mulher": "👩",
"estudar": "📖",
"trabalho": "💼",
"ajuda": "🆘",
"duvida": "🤔",
"certo": "✅",
"errado": "❌",
"tempo": "⏰",
"sol": "☀️",
"lua": "🌙",
"estrelas": "⭐"

};

// -- url --
const urlJavaBackend = 'http://localhost:8080/converter';


//Função principal que será chamada pelo botão HTML

function converterParaEmoji() {
   const textoOriginal = document.querySelector("#textoEntrada").value;

    const palavras = textoOriginal
        .toLowerCase() // Converte tudo para minúsculas
        .replace(/[.,\/#!$%\^&\*;:{}=\-_`~()]/g,"") // Remove pontuações comuns
        .split(/\s+/); // Divide por espaços em branco (quebras de linha, tab, etc.)

    let textoConvertido = textoOriginal;

    for (const palavraChave in mapaEmojis) {
        if (mapaEmojis.hasOwnProperty(palavraChave)) {
            const emoji = mapaEmojis[palavraChave];

            const regex = new RegExp('\\b' + palavraChave + '\\b', 'gi'); // g=global, i=case-insensitive

            textoConvertido = textoConvertido.replace(regex, emoji);
        }
    }


    document.querySelector("#resultadoEmoji").textContent = textoConvertido;
}