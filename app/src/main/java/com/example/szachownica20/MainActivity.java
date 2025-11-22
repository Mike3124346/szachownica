package com.example.szachownica20;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Panel panel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        panel = new Panel(this);
        setContentView(panel);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.tworca) {
            Toast toast = Toast.makeText(this, "Twórca: Marek Genç", Toast.LENGTH_SHORT);
            toast.setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL, 0, 0);
            toast.show();
            return true;
        } else if (id == R.id.wyjscie) {
            finish();
            return true;
        } else if (id == R.id.kolor1) {
            if (panel != null) {
                panel.setSquareColors(Color.BLACK, Color.WHITE);
                panel.invalidate();
            }
            return true;
        } else if (id == R.id.kolor2) {
            if (panel != null) {
                panel.setSquareColors(Color.RED, Color.YELLOW);
                panel.invalidate();
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
