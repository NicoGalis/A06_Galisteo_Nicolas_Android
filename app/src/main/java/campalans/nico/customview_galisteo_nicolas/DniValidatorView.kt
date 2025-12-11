package campalans.nico.customview_galisteo_nicolas

import android.content.Context
import android.graphics.PorterDuff
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern

class DniValidatorView (context: Context, attrs: AttributeSet) :
    RelativeLayout(context, attrs), TextWatcher {
    public val etDNI: EditText
    public val tvErrorCode: TextView

    var successColor: Int
    var errorColor: Int

    init {
        inflate(context, R.layout.dni_validator, this)

        etDNI = findViewById(R.id.etDNI)
        tvErrorCode = findViewById(R.id.tvErrorCode)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DniValidator)

        tvErrorCode.text = attributes.getString(R.styleable.DniValidator_dnitextError)
        errorColor = attributes.getColor(
            R.styleable.DniValidator_dniunderlineErrorColor,
            ContextCompat.getColor(context, R.color.colorAccent)
        )
        successColor = attributes.getColor(
            R.styleable.DniValidator_dniunderlineSuccessColor,
            ContextCompat.getColor(context, R.color.green)
        )

        attributes.recycle()

        etDNI.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) {}

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val pattern = Pattern.compile("^[0-9]{8}[A-Z]$")
        val matcher = pattern.matcher(s.toString())
        val valid = matcher.matches()

        if (valid) {
            tvErrorCode.visibility = View.INVISIBLE
            etDNI.background.setColorFilter(successColor, PorterDuff.Mode.SRC_IN)
        } else {
            tvErrorCode.visibility = View.VISIBLE
            etDNI.background.setColorFilter(errorColor, PorterDuff.Mode.SRC_IN)
        }
    }
}