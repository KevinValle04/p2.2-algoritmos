package solitaire;

import DeckOfCards.CartaInglesa;
import DeckOfCards.Palo;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import javafx.scene.text.Font;

public class CartaVista {

    // --- CONSTANTES AÑADIDAS ---
    public static final int ANCHO_CARTA = 80;
    public static final int ALTO_CARTA = 120;

    public static Button crearBotonCarta(String texto) {
        Button boton = new Button(texto);
        // Usamos las constantes para asegurar que el tamaño sea el mismo
        boton.setMinSize(ANCHO_CARTA, ALTO_CARTA);
        boton.setFont(Font.font(14));
        boton.setBackground(Background.EMPTY);
        boton.setBorder(Border.EMPTY);
        return boton;
    }

    public static ImageView obtenerImagenCarta(CartaInglesa carta, boolean reverso, String rutaImagenes) {
        String ruta;
        if (reverso || carta == null) {
            ruta = rutaImagenes + "Back_Red.png"; // Asegúrate de tener esta imagen
        } else {
            String valor;
            int val = carta.getValor();
            switch (val) {
                case 1: valor = "A"; break; // Asumiendo que el As es 1
                case 11: valor = "J"; break;
                case 12: valor = "Q"; break;
                case 13: valor = "K"; break;
                default: valor = String.valueOf(val); break;
            }
            ruta = rutaImagenes + nombrePalo(carta) + "-" + valor + ".png";
        }

        Image img = new Image(ruta, ANCHO_CARTA, ALTO_CARTA, true, true);
        if (img.isError()) {
            // Si la imagen de la carta no se encuentra, muestra el reverso
            img = new Image(rutaImagenes + "Back_Red.png", ANCHO_CARTA, ALTO_CARTA, true, true);
        }
        return new ImageView(img);
    }

    private static String nombrePalo(CartaInglesa carta) {
        switch (carta.getPalo()) {
            case PICA: return "Picas";
            case CORAZON: return "Corazon";
            case TREBOL: return "Trebol";
            case DIAMANTE: return "Diamante";
            default: return carta.getPalo().toString();
        }
    }
}
