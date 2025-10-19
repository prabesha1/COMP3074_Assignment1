package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etHours, etRate, etTax;
    private TextView tvPay, tvOvertime, tvTotal, tvTax;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set up the AppCompat Toolbar as the support ActionBar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etHours = findViewById(R.id.etHours);
        etRate = findViewById(R.id.etRate);
        etTax = findViewById(R.id.etTax);

        tvPay = findViewById(R.id.tvPay);
        tvOvertime = findViewById(R.id.tvOvertime);
        tvTotal = findViewById(R.id.tvTotal);
        tvTax = findViewById(R.id.tvTax);

        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnClear = findViewById(R.id.btnClear);

        btnCalculate.setOnClickListener(v -> calculate());
        btnClear.setOnClickListener(v -> clearAll());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void calculate() {
        String hoursStr = etHours.getText().toString().trim();
        String rateStr = etRate.getText().toString().trim();
        String taxStr  = etTax.getText().toString().trim();

        if (TextUtils.isEmpty(hoursStr)) { etHours.setError(getString(R.string.please_enter_hours_rate)); return; }
        if (TextUtils.isEmpty(rateStr))  { etRate.setError(getString(R.string.please_enter_hours_rate));  return; }
        if (TextUtils.isEmpty(taxStr))   { etTax.setError(getString(R.string.please_enter_hours_rate));   return; }

        double hours, rate, taxRateInput;
        try {
            hours = Double.parseDouble(hoursStr);
            rate  = Double.parseDouble(rateStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.error_invalid_numbers), Toast.LENGTH_SHORT).show();
            return;
        }

        // tax can be entered as 0.2 or 20%
        taxStr = taxStr.replace("%", "");
        try {
            taxRateInput = Double.parseDouble(taxStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.error_invalid_tax), Toast.LENGTH_SHORT).show();
            return;
        }
        double taxRate = (taxRateInput > 1) ? taxRateInput / 100.0 : taxRateInput;

        if (hours < 0 || rate < 0 || taxRate < 0) {
            Toast.makeText(this, getString(R.string.error_negative_values), Toast.LENGTH_SHORT).show();
            return;
        }

        // Calculations (per spec)
        double pay, overtimePay = 0.0;
        if (hours <= 40.0) {
            pay = hours * rate;
        } else {
            pay = 40.0 * rate;
            overtimePay = (hours - 40.0) * rate * 1.5;
        }
        double totalPay = pay + overtimePay;

        // NOTE: spec says: tax = pay * tax_rate (not totalPay)
        double tax = pay * taxRate;

        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.CANADA);
        tvPay.setText(getString(R.string.pay_label, currency.format(pay)));
        tvOvertime.setText(getString(R.string.overtime_label, currency.format(overtimePay)));
        tvTotal.setText(getString(R.string.total_label, currency.format(totalPay)));
        tvTax.setText(getString(R.string.tax_label, currency.format(tax)));
    }

    private void clearAll() {
        etHours.setText("");
        etRate.setText("");
        etTax.setText("");
        tvPay.setText(getString(R.string.pay_placeholder));
        tvOvertime.setText(getString(R.string.overtime_placeholder));
        tvTotal.setText(getString(R.string.total_placeholder));
        tvTax.setText(getString(R.string.tax_placeholder));
        etHours.requestFocus();
    }
}
