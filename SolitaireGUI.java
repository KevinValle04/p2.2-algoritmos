package solitaire;

import DeckOfCards.CartaInglesa;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.ArrayList;

public class SolitaireGUI {

    private SolitaireGame juego = new SolitaireGame();
    private VBox[] columnasTabla = new VBox[7];
    private Button botonMazo, botonCementerio, botonUndo;
    private Button[] botonesFundacion = new Button[4];
    private static final String RUTA_IMAGENES = "file:/C:/Users/Usuario/IdeaProjects/SolitarioPilas/src/Imagenes/"; // ¡Verifica esta ruta!

    public void iniciar(Stage escenarioPrincipal) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));
        root.setBackground(new Background(new BackgroundFill(Color.DARKGREEN, CornerRadii.EMPTY, Insets.EMPTY)));

        HBox panelSuperior = new HBox(20);
        panelSuperior.setAlignment(Pos.CENTER_LEFT);
        panelSuperior.setPadding(new Insets(10));
        HBox mazoCementerio = new HBox(15);
        botonMazo = CartaVista.crearBotonCarta("");
        botonCementerio = CartaVista.crearBotonCarta("");
        botonUndo = new Button("Undo");

        botonMazo.setOnAction(e -> {
            juego.drawCards();
            actualizarUI();
        });
        botonUndo.setOnAction(e -> {
            if (juego.undo()) {
                actualizarUI();
            }
        });
        configurarArrastreCementerio(botonCementerio);
        mazoCementerio.getChildren().addAll(botonMazo, botonCementerio, botonUndo);

        HBox fundacionesBox = new HBox(15);
        fundacionesBox.setAlignment(Pos.CENTER_RIGHT);
        for (int i = 0; i < 4; i++) {
            botonesFundacion[i] = CartaVista.crearBotonCarta("");
            configurarSoltarFundacion(botonesFundacion[i], i);
            fundacionesBox.getChildren().add(botonesFundacion[i]);
        }

        Region separador = new Region();
        HBox.setHgrow(separador, Priority.ALWAYS);
        panelSuperior.getChildren().addAll(mazoCementerio, separador, fundacionesBox);

        HBox panelTabla = new HBox(20);
        panelTabla.setAlignment(Pos.TOP_CENTER);
        panelTabla.setPadding(new Insets(15, 0, 0, 0));
        for (int i = 0; i < 7; i++) {
            columnasTabla[i] = new VBox(-95);
            columnasTabla[i].setAlignment(Pos.TOP_CENTER);
            configurarSoltarTabla(columnasTabla[i], i);
            panelTabla.getChildren().add(columnasTabla[i]);
        }

        root.setTop(panelSuperior);
        root.setCenter(panelTabla);
        escenarioPrincipal.setTitle("Solitario");
        escenarioPrincipal.setScene(new Scene(root, 1000, 700));
        escenarioPrincipal.show();
        actualizarUI();
    }

    private void actualizarUI() {
        botonMazo.setGraphic(CartaVista.obtenerImagenCarta(null, !juego.getDrawPile().hayCartas(), RUTA_IMAGENES));
        botonCementerio.setGraphic(CartaVista.obtenerImagenCarta(juego.getWastePile().verCarta(), false, RUTA_IMAGENES));
        ArrayList<FoundationDeck> fundaciones = juego.getFoundation();
        for (int i = 0; i < fundaciones.size(); i++) {
            botonesFundacion[i].setGraphic(CartaVista.obtenerImagenCarta(fundaciones.get(i).getUltimaCarta(), false, RUTA_IMAGENES));
        }
        for (int i = 0; i < 7; i++) {
            VBox columna = columnasTabla[i];
            columna.getChildren().clear();
            ArrayList<CartaInglesa> cartas = juego.getTableau().get(i).getCards();
            if (cartas.isEmpty()) {
                Button placeholder = new Button();
                placeholder.setMinSize(CartaVista.ANCHO_CARTA, CartaVista.ALTO_CARTA);
                placeholder.setBackground(Background.EMPTY);
                columna.getChildren().add(placeholder);
            } else {
                for (int j = 0; j < cartas.size(); j++) {
                    CartaInglesa carta = cartas.get(j);
                    Button b = CartaVista.crearBotonCarta("");
                    b.setGraphic(CartaVista.obtenerImagenCarta(carta, !carta.isFaceUp(), RUTA_IMAGENES));
                    if (carta.isFaceUp()) {
                        configurarArrastreTabla(b, i, j);
                    }
                    columna.getChildren().add(b);
                }
            }
        }
    }

    private void configurarArrastreTabla(Button boton, int colIdx, int cardIdx) {
        boton.setOnDragDetected(event -> {
            Dragboard db = boton.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString("T," + colIdx + "," + cardIdx);
            db.setContent(content);
            db.setDragView(boton.snapshot(null, null));
            event.consume();
        });
    }

    private void configurarArrastreCementerio(Button boton) {
        boton.setOnDragDetected(event -> {
            if (juego.getWastePile().verCarta() == null) return;
            Dragboard db = boton.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString("W");
            db.setContent(content);
            db.setDragView(boton.snapshot(null, null));
            event.consume();
        });
    }

    // --- MÉTODO 'configurarSoltar' CORREGIDO ---
    private void configurarSoltar(Region region, Droppable onDrop) {
        region.setOnDragOver(event -> {
            if (event.getGestureSource() != region && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });

        region.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasString()) {
                success = onDrop.doDrop(db.getString());
            }
            event.setDropCompleted(success);
            event.consume();

            // LA CORRECCIÓN CLAVE: Se llama a actualizarUI() SIEMPRE.
            // Si el movimiento fue exitoso, dibuja el nuevo estado.
            // Si falló, redibuja el estado original, forzando a la carta a "reaparecer".
            actualizarUI();
        });
    }

    private void configurarSoltarTabla(Region columna, int destColIdx) {
        configurarSoltar(columna, (data) -> {
            String[] parts = data.split(",");
            if (parts[0].equals("W")) {
                return juego.moveWasteToTableau(destColIdx);
            } else if (parts[0].equals("T")) {
                int sourceColIdx = Integer.parseInt(parts[1]);
                int cardIdx = Integer.parseInt(parts[2]);
                return juego.moveTableauToTableau(sourceColIdx, destColIdx, cardIdx);
            }
            return false;
        });
    }

    private void configurarSoltarFundacion(Button boton, int foundationIdx) {
        configurarSoltar(boton, (data) -> {
            String[] parts = data.split(",");
            if (parts[0].equals("W")) {
                return juego.moveWasteToFoundation();
            } else if (parts[0].equals("T")) {
                int sourceColIdx = Integer.parseInt(parts[1]);
                return juego.moveTableauToFoundation(sourceColIdx);
            }
            return false;
        });
    }

    private interface Droppable {
        boolean doDrop(String data);
    }
}