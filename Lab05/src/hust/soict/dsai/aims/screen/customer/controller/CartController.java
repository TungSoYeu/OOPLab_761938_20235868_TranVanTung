package hust.soict.dsai.aims.screen.customer.controller;

import java.io.IOException;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.store.Store;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class CartController {
    private static final String STORE_FXML = "/hust/soict/dsai/aims/screen/customer/view/Store.fxml";

    private final Store store;
    private final Cart cart;
    private FilteredList<Media> filteredMedia;

    @FXML
    private TableView<Media> tblMedia;

    @FXML
    private TableColumn<Media, Integer> colMediaId;

    @FXML
    private TableColumn<Media, String> colMediaTitle;

    @FXML
    private TableColumn<Media, String> colMediaCategory;

    @FXML
    private TableColumn<Media, Float> colMediaCost;

    @FXML
    private TextField tfFilter;

    @FXML
    private RadioButton radioBtnFilterId;

    @FXML
    private RadioButton radioBtnFilterTitle;

    @FXML
    private Button btnPlay;

    @FXML
    private Button btnRemove;

    @FXML
    private Label costLabel;

    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    private void initialize() {
        colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));

        filteredMedia = new FilteredList<Media>(cart.getItemsOrdered(), media -> true);
        tblMedia.setItems(filteredMedia);
        updateTotalCost();
        updateButtonBar(null);

        tblMedia.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Media>() {
            @Override
            public void changed(ObservableValue<? extends Media> observable, Media oldValue, Media newValue) {
                updateButtonBar(newValue);
            }
        });

        tfFilter.textProperty().addListener((observable, oldValue, newValue) -> showFilteredMedia());
        radioBtnFilterId.selectedProperty().addListener((observable, oldValue, newValue) -> showFilteredMedia());
        radioBtnFilterTitle.selectedProperty().addListener((observable, oldValue, newValue) -> showFilteredMedia());
    }

    private void updateButtonBar(Media media) {
        boolean selected = media != null;
        boolean playable = media instanceof Playable;
        btnRemove.setVisible(selected);
        btnRemove.setManaged(selected);
        btnPlay.setVisible(playable);
        btnPlay.setManaged(playable);
    }

    private void showFilteredMedia() {
        String filter = tfFilter.getText();
        if (filter == null || filter.trim().isEmpty()) {
            filteredMedia.setPredicate(media -> true);
            return;
        }

        String normalizedFilter = filter.trim().toLowerCase();
        filteredMedia.setPredicate(media -> {
            if (radioBtnFilterId.isSelected()) {
                return Integer.toString(media.getId()).contains(normalizedFilter);
            }
            return media.getTitle().toLowerCase().contains(normalizedFilter);
        });
    }

    @FXML
    private void btnPlayPressed(ActionEvent event) {
        Media selected = tblMedia.getSelectionModel().getSelectedItem();
        if (selected instanceof Playable) {
            try {
                ((Playable) selected).play();
            } catch (PlayerException exception) {
                showError(exception);
            }
        }
    }

    @FXML
    private void btnRemovePressed(ActionEvent event) {
        Media selected = tblMedia.getSelectionModel().getSelectedItem();
        if (selected != null) {
            cart.removeMedia(selected);
            updateTotalCost();
            updateButtonBar(tblMedia.getSelectionModel().getSelectedItem());
        }
    }

    @FXML
    private void btnPlaceOrderPressed(ActionEvent event) {
        cart.clear();
        updateTotalCost();
        updateButtonBar(null);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("AIMS");
        alert.setHeaderText("Order placed");
        alert.setContentText("Thank you for your order.");
        alert.showAndWait();
    }

    @FXML
    private void btnViewStorePressed(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(STORE_FXML));
            loader.setControllerFactory(controllerClass -> new ViewStoreController(store, cart));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot open store screen.", exception);
        }
    }

    private void updateTotalCost() {
        costLabel.setText(String.format("%.2f $", cart.totalCost()));
    }

    private void showError(PlayerException exception) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Player error");
        alert.setHeaderText("Cannot play media");
        alert.setContentText(exception.getMessage());
        alert.showAndWait();
    }
}
