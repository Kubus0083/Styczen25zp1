package com.example.styczen25zp1;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int CATEGORY_FLOWERS = 1;
    private static final int CATEGORY_ANIMALS = 2;
    private static final int CATEGORY_CARS = 3;
    private static final int COLUMNS_PER_ROW = 2;

    private SwitchCompat flowersSwitch;
    private SwitchCompat animalsSwitch;
    private SwitchCompat carsSwitch;
    private Button sortByDownloadsButton;
    private LinearLayout photosGridContainer;

    private PhotoItem[] photoItems;
    private boolean sortDescending = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        initializePhotoArray();
        setupListeners();
        renderPhotos();
    }

    private void initializeViews() {
        flowersSwitch = findViewById(R.id.flowersSwitch);
        animalsSwitch = findViewById(R.id.animalsSwitch);
        carsSwitch = findViewById(R.id.carsSwitch);
        sortByDownloadsButton = findViewById(R.id.sortByDownloadsButton);
        photosGridContainer = findViewById(R.id.photosGridContainer);
    }

    private void initializePhotoArray() {
        photoItems = new PhotoItem[]{
                new PhotoItem(0, "Mak", "obraz1.jpg", CATEGORY_FLOWERS, 35),
                new PhotoItem(1, "Bukiet", "obraz2.jpg", CATEGORY_FLOWERS, 43),
                new PhotoItem(2, "Dalmatyńczyk", "obraz3.jpg", CATEGORY_ANIMALS, 2),
                new PhotoItem(3, "Świnka morska", "obraz4.jpg", CATEGORY_ANIMALS, 53),
                new PhotoItem(4, "Rotwailer", "obraz5.jpg", CATEGORY_ANIMALS, 43),
                new PhotoItem(5, "Audi", "obraz6.jpg", CATEGORY_CARS, 11),
                new PhotoItem(6, "kotki", "obraz7.jpg", CATEGORY_ANIMALS, 22),
                new PhotoItem(7, "Róża", "obraz8.jpg", CATEGORY_FLOWERS, 33),
                new PhotoItem(8, "Świnka morska", "obraz9.jpg", CATEGORY_ANIMALS, 123),
                new PhotoItem(9, "Foksterier", "obraz10.jpg", CATEGORY_ANIMALS, 22),
                new PhotoItem(10, "Szczeniak", "obraz11.jpg", CATEGORY_ANIMALS, 12),
                new PhotoItem(11, "Garbus", "obraz12.jpg", CATEGORY_CARS, 321)
        };
    }

    private void setupListeners() {
        View.OnClickListener filterOrSortListener = view -> renderPhotos();
        flowersSwitch.setOnClickListener(filterOrSortListener);
        animalsSwitch.setOnClickListener(filterOrSortListener);
        carsSwitch.setOnClickListener(filterOrSortListener);

        sortByDownloadsButton.setOnClickListener(view -> {
            sortDescending = !sortDescending;
            sortByDownloadsButton.setText(sortDescending ? "Sortuj: malejąco" : "Sortuj: rosnąco");
            sortPhotoArray();
            renderPhotos();
        });
    }

    private void sortPhotoArray() {
        List<PhotoItem> tempList = new ArrayList<>();
        for (PhotoItem item : photoItems) {
            tempList.add(item);
        }
        tempList.sort((first, second) -> sortDescending
                ? Integer.compare(second.getDownloads(), first.getDownloads())
                : Integer.compare(first.getDownloads(), second.getDownloads()));

        for (int i = 0; i < photoItems.length; i++) {
            photoItems[i] = tempList.get(i);
        }
    }

    private List<PhotoItem> getFilteredPhotos() {
        List<PhotoItem> filtered = new ArrayList<>();
        for (PhotoItem item : photoItems) {
            if (isCategoryEnabled(item.getCategory())) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    private boolean isCategoryEnabled(int category) {
        if (category == CATEGORY_FLOWERS) {
            return flowersSwitch.isChecked();
        }
        if (category == CATEGORY_ANIMALS) {
            return animalsSwitch.isChecked();
        }
        if (category == CATEGORY_CARS) {
            return carsSwitch.isChecked();
        }
        return false;
    }

    private void renderPhotos() {
        photosGridContainer.removeAllViews();
        List<PhotoItem> visiblePhotos = getFilteredPhotos();

        LinearLayout currentRow = null;
        for (int index = 0; index < visiblePhotos.size(); index++) {
            if (index % COLUMNS_PER_ROW == 0) {
                currentRow = createRowLayout();
                photosGridContainer.addView(currentRow);
            }
            View photoBlock = createPhotoBlock(visiblePhotos.get(index));
            currentRow.addView(photoBlock);
        }

        if (currentRow != null && visiblePhotos.size() % COLUMNS_PER_ROW != 0) {
            View spacer = new View(this);
            LinearLayout.LayoutParams spacerParams = new LinearLayout.LayoutParams(
                    0,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    1f
            );
            spacerParams.setMargins(5, 5, 5, 5);
            spacer.setLayoutParams(spacerParams);
            currentRow.addView(spacer);
        }
    }

    private LinearLayout createRowLayout() {
        LinearLayout row = new LinearLayout(this);
        row.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        row.setOrientation(LinearLayout.HORIZONTAL);
        return row;
    }

    private View createPhotoBlock(PhotoItem item) {
        LinearLayout blockLayout = new LinearLayout(this);
        LinearLayout.LayoutParams blockParams = new LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                1f
        );
        blockParams.setMargins(5, 5, 5, 5);
        blockLayout.setLayoutParams(blockParams);
        blockLayout.setOrientation(LinearLayout.VERTICAL);

        ImageView imageView = new ImageView(this);
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dpToPx(130)
        );
        imageParams.setMargins(5, 5, 5, 5);
        imageView.setLayoutParams(imageParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setClipToOutline(true);
        imageView.setBackgroundResource(R.drawable.rounded_image_bg);
        imageView.setContentDescription(item.getAlt());

        Drawable drawable = loadDrawableFromAssets(item.getFilename());
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }

        imageView.setOnClickListener(view -> showPhotoDetailsDialog(item, drawable));

        TextView downloadsTextView = new TextView(this);
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        textParams.setMargins(5, 4, 5, 6);
        downloadsTextView.setLayoutParams(textParams);
        downloadsTextView.setText("Pobrań: " + item.getDownloads());
        downloadsTextView.setTextColor(Color.BLACK);
        downloadsTextView.setTextSize(16);

        Button downloadButton = new Button(this);
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        buttonParams.setMargins(5, 0, 5, 8);
        downloadButton.setLayoutParams(buttonParams);
        downloadButton.setText("Pobierz");

        downloadButton.setTextColor(Color.WHITE);
        downloadButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                getResources().getColor(R.color.green_button, getTheme())
        ));

        downloadButton.setOnClickListener(view -> {
            item.incrementDownloads();
            downloadsTextView.setText("Pobrań: " + item.getDownloads());
        });

        blockLayout.addView(imageView);
        blockLayout.addView(downloadsTextView);
        blockLayout.addView(downloadButton);
        return blockLayout;
    }

    private Drawable loadDrawableFromAssets(String filename) {
        try (InputStream inputStream = getAssets().open(filename)) {
            return Drawable.createFromStream(inputStream, null);
        } catch (IOException e) {
            return null;
        }
    }

    private void showPhotoDetailsDialog(PhotoItem item, Drawable drawable) {
        LinearLayout dialogContent = new LinearLayout(this);
        dialogContent.setOrientation(LinearLayout.VERTICAL);
        dialogContent.setPadding(32, 24, 32, 16);

        if (drawable != null) {
            ImageView previewView = new ImageView(this);
            previewView.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    dpToPx(220)
            ));
            previewView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            previewView.setImageDrawable(drawable);
            dialogContent.addView(previewView);
        }

        TextView altView = new TextView(this);
        altView.setText("Opis: " + item.getAlt());
        altView.setTextColor(Color.BLACK);
        altView.setTextSize(16);
        altView.setPadding(0, 16, 0, 8);
        altView.setGravity(Gravity.START);
        dialogContent.addView(altView);

        TextView statsView = new TextView(this);
        statsView.setText("Liczba pobrań: " + item.getDownloads());
        statsView.setTextColor(Color.DKGRAY);
        statsView.setTextSize(14);
        dialogContent.addView(statsView);

        new AlertDialog.Builder(this)
                .setTitle("Podgląd zdjęcia #" + item.getId())
                .setView(dialogContent)
                .setPositiveButton("Zamknij", null)
                .show();
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}