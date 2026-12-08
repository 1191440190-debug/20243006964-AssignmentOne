package nz.ac.waikato.campuslife;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Detail screen opened after one of the main-screen buttons is tapped.
 *
 * The selected topic index arrives through the Intent. The matching title,
 * body content, label and button icon are read straight from the arrays in
 * arrays.xml using that index, so no branching (if/switch) is required.
 */
public class DetailActivity extends AppCompatActivity {

    /** Intent extra carrying the index of the topic that was selected. */
    public static final String EXTRA_TOPIC_INDEX = "nz.ac.waikato.campuslife.extra.TOPIC_INDEX";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Index of the topic passed from MainActivity.
        int topicIndex = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);

        Resources resources = getResources();
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] contents = resources.getStringArray(R.array.string_array_content);
        String[] imageNames = resources.getStringArray(R.array.string_array_images);
        String[] labels = resources.getStringArray(R.array.string_array_labels);

        // Find the views that will be populated.
        TextView titleView = findViewById(R.id.tv_detail_title);
        TextView contentView = findViewById(R.id.tv_detail_content);
        TextView bannerTitleView = findViewById(R.id.tv_detail_banner_title);
        TextView statusView = findViewById(R.id.tv_detail_status);
        ImageView iconView = findViewById(R.id.img_detail_icon);

        // Fill every view from the matching array entry.
        titleView.setText(titles[topicIndex]);
        contentView.setText(contents[topicIndex]);
        bannerTitleView.setText(labels[topicIndex]);
        statusView.setText(getString(R.string.detail_checked, labels[topicIndex]));

        // The image name in the array may contain surrounding spaces; trim it
        // before resolving it to a drawable resource id.
        String imageName = imageNames[topicIndex].trim();
        int imageResId = resources.getIdentifier(imageName, "drawable", getPackageName());
        iconView.setImageResource(imageResId);
    }
}