package com.example.myapplication;// MainActivity.java
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity implements OnUserClickListener {

    RecyclerView verticalRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        verticalRecyclerView = findViewById(R.id.verticalRecyclerView);

        List<String> categories = new ArrayList<>();
        categories.add("Friends");
        categories.add("Family");
        categories.add("Colleagues");

        // Create user lists for each category
        List<List<User>> allUserLists = new ArrayList<>();

        for (int i = 0; i < categories.size(); i++) {
            List<User> users = new ArrayList<>();
            users.add(new User("User A" + i, R.drawable.ic_launcher_foreground));
            users.add(new User("User B" + i, R.drawable.ic_launcher_foreground));
            users.add(new User("User C" + i, R.drawable.ic_launcher_foreground));
            allUserLists.add(users);
        }

        VerticalAdapter adapter = new VerticalAdapter(this, categories, allUserLists, this);
        verticalRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        verticalRecyclerView.setAdapter(adapter);
    }

    @Override
    public void onUserClick(User user) {
        Toast.makeText(this, "Clicked: " + user.getName(), Toast.LENGTH_SHORT).show();
    }
}
