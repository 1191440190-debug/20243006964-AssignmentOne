package nz.ac.waikato.campuslife;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Detail screen opened after one of the main-screen buttons is tapped.
 *
 * The layout first holds placeholder text (Part F); in Part H the topic title,
 * body content and matching icon are read from arrays.xml using the index
 * passed in the Intent.
 */
public class DetailActivity extends AppCompatActivity {

    /** Intent extra carrying the index of the topic that was selected. */
    public static final String EXTRA_TOPIC_INDEX = "nz.ac.waikato.campuslife.extra.TOPIC_INDEX";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
    }
}