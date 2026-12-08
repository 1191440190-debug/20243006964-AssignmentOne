package nz.ac.waikato.campuslife;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Main screen of the CampusLife application.
 *
 * At this stage the activity only loads the initial layout so that the project
 * can be built and run (Part A). The UI itself is built in Part B and the
 * navigation logic is added in the later parts.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
}