package nz.ac.waikato.campuslife;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Main screen of the CampusLife application.
 *
 * The four ImageButtons are wired to the methods below through their
 * {@code android:onClick} attributes in both the portrait and landscape
 * layouts. Each method currently shows a Toast to confirm that the click is
 * registered; navigation to the detail screen is added in Part G.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /** Facilities button: confirm the tap with a Toast. */
    public void onFacilitiesClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_facilities), Toast.LENGTH_SHORT).show();
    }

    /** Events button: confirm the tap with a Toast. */
    public void onEventsClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_events), Toast.LENGTH_SHORT).show();
    }

    /** Clubs button: confirm the tap with a Toast. */
    public void onClubsClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_clubs), Toast.LENGTH_SHORT).show();
    }

    /** Support button: confirm the tap with a Toast. */
    public void onSupportClicked(View view) {
        Toast.makeText(this, getString(R.string.toast_support), Toast.LENGTH_SHORT).show();
    }
}