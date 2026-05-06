package com.example.jsonextract;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/*
 * MAD Lab Program
 * ─────────────────────────────────────────────────────────────────
 * Aim  : Demonstrate extracting information from a JSON string
 *        using Android's built-in org.json library.
 *
 * Demonstrates:
 *   1. Parsing a JSONObject
 *   2. Extracting primitive fields (String, int, boolean)
 *   3. Parsing a nested JSONObject (address)
 *   4. Parsing a JSONArray (subjects)
 * ─────────────────────────────────────────────────────────────────
 */
public class MainActivity extends AppCompatActivity {

    // ── UI Views ──────────────────────────────────────────────────
    private EditText     etJsonInput;
    private Button       btnLoadSample, btnParseJson;
    private LinearLayout layoutResult;
    private TextView     tvName, tvAge, tvDept, tvEmail,
                         tvActive, tvSubjects, tvAddress, tvError;

    // ─────────────────────────────────────────────────────────────
    //  Sample JSON — demonstrates Object, Array, Nested Object,
    //  String, int, boolean field types
    // ─────────────────────────────────────────────────────────────
    private static final String SAMPLE_JSON =
        "{\n" +
        "  \"name\"       : \"Elangumaran\",\n" +
        "  \"age\"        : 21,\n" +
        "  \"department\" : \"Computer Science\",\n" +
        "  \"email\"      : \"elango@college.edu\",\n" +
        "  \"isActive\"   : true,\n" +
        "  \"subjects\"   : [\n" +
        "    \"Mobile Application Development\",\n" +
        "    \"Data Structures\",\n" +
        "    \"Operating Systems\",\n" +
        "    \"Database Management\"\n" +
        "  ],\n" +
        "  \"address\" : {\n" +
        "    \"street\" : \"123 Anna Nagar\",\n" +
        "    \"city\"   : \"Chennai\",\n" +
        "    \"state\"  : \"Tamil Nadu\",\n" +
        "    \"pincode\": \"600040\"\n" +
        "  }\n" +
        "}";

    // ─── onCreate ─────────────────────────────────────────────────
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ── Bind Views ─────────────────────────────────────────────
        etJsonInput  = findViewById(R.id.etJsonInput);
        btnLoadSample= findViewById(R.id.btnLoadSample);
        btnParseJson = findViewById(R.id.btnParseJson);
        layoutResult = findViewById(R.id.layoutResult);
        tvName       = findViewById(R.id.tvName);
        tvAge        = findViewById(R.id.tvAge);
        tvDept       = findViewById(R.id.tvDept);
        tvEmail      = findViewById(R.id.tvEmail);
        tvActive     = findViewById(R.id.tvActive);
        tvSubjects   = findViewById(R.id.tvSubjects);
        tvAddress    = findViewById(R.id.tvAddress);
        tvError      = findViewById(R.id.tvError);

        // ── Load Sample JSON into EditText ─────────────────────────
        btnLoadSample.setOnClickListener(v -> {
            etJsonInput.setText(SAMPLE_JSON);
            hideError();
            Toast.makeText(this, "Sample JSON loaded!", Toast.LENGTH_SHORT).show();
        });

        // ── Parse JSON and display extracted data ──────────────────
        btnParseJson.setOnClickListener(v -> {
            String jsonStr = etJsonInput.getText().toString().trim();
            if (jsonStr.isEmpty()) {
                showError("JSON input is empty! Tap LOAD SAMPLE or paste JSON.");
                return;
            }
            parseAndDisplay(jsonStr);
        });
    }

    // ══════════════════════════════════════════════════════════════
    //  Core Method — Parse JSON and extract all fields
    // ══════════════════════════════════════════════════════════════
    private void parseAndDisplay(String jsonStr) {
        hideError();
        layoutResult.setVisibility(View.GONE);

        try {
            // ── Step 1: Create JSONObject from raw JSON string ─────
            JSONObject jsonObject = new JSONObject(jsonStr);

            // ── Step 2: Extract primitive fields ──────────────────

            // getString() — extracts a String value
            String name = jsonObject.getString("name");

            // getInt() — extracts an integer value
            int age = jsonObject.getInt("age");

            // getString() — extracts String
            String dept = jsonObject.getString("department");

            // getString() — extracts email String
            String email = jsonObject.getString("email");

            // getBoolean() — extracts boolean value
            boolean isActive = jsonObject.getBoolean("isActive");

            // ── Step 3: Extract JSONArray ─────────────────────────
            JSONArray subjectsArray = jsonObject.getJSONArray("subjects");
            StringBuilder subjectsSb = new StringBuilder();
            for (int i = 0; i < subjectsArray.length(); i++) {
                // getString(index) extracts each element from array
                subjectsSb.append("  • ").append(subjectsArray.getString(i));
                if (i < subjectsArray.length() - 1) subjectsSb.append("\n");
            }

            // ── Step 4: Extract Nested JSONObject ─────────────────
            JSONObject addressObj = jsonObject.getJSONObject("address");
            String street  = addressObj.getString("street");
            String city    = addressObj.getString("city");
            String state   = addressObj.getString("state");
            String pincode = addressObj.getString("pincode");

            String addressFormatted =
                "  Street  : " + street  + "\n" +
                "  City    : " + city    + "\n" +
                "  State   : " + state   + "\n" +
                "  Pincode : " + pincode;

            // ── Step 5: Display extracted data in UI ───────────────
            tvName.setText(name);
            tvAge.setText(String.valueOf(age));
            tvDept.setText(dept);
            tvEmail.setText(email);
            tvActive.setText(isActive ? "Yes ✔" : "No ✘");
            tvActive.setTextColor(getResources().getColor(
                isActive ? android.R.color.holo_green_dark
                         : android.R.color.holo_red_dark, null));
            tvSubjects.setText(subjectsSb.toString());
            tvAddress.setText(addressFormatted);

            // Show result card
            layoutResult.setVisibility(View.VISIBLE);

            Toast.makeText(this, "JSON Parsed Successfully!", Toast.LENGTH_SHORT).show();

        } catch (JSONException e) {
            // Show error if JSON is malformed
            showError("JSON Parsing Error:\n" + e.getMessage());
        }
    }

    // ── Helper: Show error message ─────────────────────────────────
    private void showError(String msg) {
        tvError.setText("⚠ " + msg);
        tvError.setVisibility(View.VISIBLE);
        layoutResult.setVisibility(View.GONE);
    }

    // ── Helper: Hide error message ─────────────────────────────────
    private void hideError() {
        tvError.setVisibility(View.GONE);
    }
}
