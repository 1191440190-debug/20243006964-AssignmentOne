package nz.ac.waikato.campuslife;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Main screen of the CampusLife application.
 *
 * The four ImageButtons are wired to the methods below through their
 * {@code android:onClick} attributes in both the portrait and landscape
 * layouts. Each method shows a Toast to confirm the tap, then starts the
 * {@link DetailActivity} with an explicit Intent that carries the index of
 * the selected topic.
 */
public class MainActivity extends AppCompatActivity {

    /** Topic indices, matching the order of the arrays in arrays.xml. */
    private static final int TOPIC_FACILITIES = 0;
    private static final int TOPIC_EVENTS = 1;
    private static final int TOPIC_CLUBS = 2;
    private static final int TOPIC_SUPPORT = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /** Facilities button: confirm the tap and open its detail screen. */
    public void onFacilitiesClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_facilities), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, TOPIC_FACILITIES);
        startActivity(intent);
    }

    /** Events button: confirm the tap and open its detail screen. */
    public void onEventsClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_events), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, TOPIC_EVENTS);
        startActivity(intent);
    }

    /** Clubs button: confirm the tap and open its detail screen. */
    public void onClubsClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_clubs), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, TOPIC_CLUBS);
        startActivity(intent);
    }

    /** Support button: confirm the tap and open its detail screen. */
    public void onSupportClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_support), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, TOPIC_SUPPORT);
        startActivity(intent);
    }
}