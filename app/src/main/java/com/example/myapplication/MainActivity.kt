package com.example.myapplication

import android.annotation.SuppressLint
import android.app.Dialog
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity

import android.widget.ImageView
import android.graphics.Color
import android.graphics.Paint
import android.view.View
import android.view.ViewGroup.LayoutParams
import android.widget.AdapterView
import android.widget.LinearLayout
import android.widget.TextView

import android.widget.FrameLayout
import java.lang.Math.round
import kotlin.math.pow

import android.text.Spannable
import android.text.SpannableStringBuilder
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan


class MainActivity : AppCompatActivity() {

    private var fromsLocation: String? = null
    private var tosLocation: String? = null

    private var fromsLocation2: String? = null
    private var tosLocation2: String? = null

    private val markerData = listOf(
        MarkerData(25F, 425F, "Ram", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(55F, 425F, "Bhas", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(80F, 425F, "Sat", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(105F, 430F, "Openbay1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(105F, 590F, "Openbay2", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(180F, 490F, "Common", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(250F, 385F, "Cafe", 0.5f,"Has carrom board, table tennis","Access: Yes", "Currently closed"),
        MarkerData(250F, 555F, "Mens", 0.5f,"Has carrom board, table tennis","Access: Yes", "Currently closed"),
        MarkerData(250F, 615F, "Womens", 0.5f,"Has carrom board, table tennis","Access: Yes", "Currently closed"),
        MarkerData(30F, 670F, "Conf1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(75F, 670F, "Conf2", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(110F, 670F, "Sud", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(140F, 670F, "AK", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),

        MarkerData(95F, 225F, "O3", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(95F, 145F, "O2", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(90F, 85F, "O1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(120F, 65F, "O0", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),

        MarkerData(120F, 120F, "M1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(120F, 150F, "M2", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(120F, 220F, "M3", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(120F, 250F, "C1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(120F, 270F, "C2", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),

        MarkerData(135F, 360F, "O7", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(155F, 348F, "O8", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(175F, 340F, "O9", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),

        MarkerData(250F, 200F, "Mens", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(250F, 260F, "Womens", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(200F, 120F, "Reception", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(240F, 130F, "E1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(390F, 120F, "E2", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(210F, 220F, "IT", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(210F, 270F, "Train", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),

        MarkerData(205F, 670F, "LnD", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
        MarkerData(165F, 670F, "Office", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),

//        MarkerData(35F, 320F, "O3C0", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
//        MarkerData(65F, 320F, "O3C1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
//        MarkerData(35F, 170F, "O2C0", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
//        MarkerData(65F, 170F, "O2C1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
//        MarkerData(85F, 35F, "O1C0", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
//        MarkerData(85F, 60F, "O1C1", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
//        MarkerData(190F, 65F, "O0C0", 0.5f, "Cafe is a place where you can eat", "Access: Yes", "Food: Available"),
    )
    // Define a map to store coordinates for each location
    private val locationCoordinates = mapOf(
        "Ram" to Pair(25F, 425F),
        "Bhas" to Pair(55F, 425F),
        "Sat" to Pair(80F, 425F),
        "Openbay1" to Pair(105F, 430F),
        "Openbay2" to Pair(105F, 590F),
        "Common" to Pair(180F, 490F),
        "Cafe" to Pair(250F, 385F),
        "Mens2" to Pair(250F, 555F),
        "Womens2" to Pair(250F, 615F),
        "Conf1" to Pair(30F, 670F),
        "Conf2" to Pair(75F, 670F),
        "Sud" to Pair(110F, 670F),
        "AK" to Pair(140F, 670F),
        "O3" to Pair(95F, 225F),
        "O2" to Pair(95F, 145F),
        "O1" to Pair(90F, 85F),
        "O0" to Pair(120F, 65F),
        "M1" to Pair(120F, 120F),
        "M2" to Pair(120F, 150F),
        "M3" to Pair(120F, 220F),
        "C1" to Pair(120F, 250F),
        "C2" to Pair(120F, 270F),
        "O7" to Pair(135F, 360F),
        "O8" to Pair(155F, 348F),
        "O9" to Pair(175F, 340F),
        "Mens1" to Pair(250F, 200F),
        "Womens1" to Pair(250F, 260F),
        "Reception" to Pair(200F, 120F),
        "E1" to Pair(240F, 130F),
        "E2" to Pair(390F, 120F),
        "IT" to Pair(210F, 220F),
        "Train" to Pair(210F, 270F),
        "LnD" to Pair(205F, 670F),
        "Office" to Pair(165F, 670F)

        // Add more locations and coordinates here
//        "O3C0" to Pair(35F, 320F),
//        "O3C1" to Pair(65F, 320F),
//        "O2C0" to Pair(35F, 170F),
//        "O2C1" to Pair(65F, 170F),
//        "O1C0" to Pair(85F, 35F),
//        "O1C1" to Pair(85F, 60F),
//        "O0C0" to Pair(190F, 65F),
    )

    private val locationCoordinates2 = mapOf(
        "Ram" to Pair(25F, 440F),
        "Bhas" to Pair(55F, 440F),
        "Sat" to Pair(80F, 440F),
        "Openbay1" to Pair(105F, 430F),
        "Openbay2" to Pair(105F, 590F),
        "Common" to Pair(225F, 490F),
        "Cafe" to Pair(225F, 385F),
        "Mens2" to Pair(225F, 555F),
        "Womens2" to Pair(225F, 615F),
        "Conf1" to Pair(30F, 655F),
        "Conf2" to Pair(75F, 655F),
        "Sud" to Pair(110F, 655F),
        "AK" to Pair(140F, 655F),
        "O3" to Pair(105F, 225F),
        "O2" to Pair(105F, 145F),
        "O1" to Pair(105F, 85F),
        "O0" to Pair(110F, 65F),
        "M1" to Pair(110F, 120F),
        "M2" to Pair(110F, 150F),
        "M3" to Pair(110F, 220F),
        "C1" to Pair(110F, 250F),
        "C2" to Pair(110F, 270F),
        "O7" to Pair(135F, 375F),
        "O8" to Pair(155F, 362F),
        "O9" to Pair(175F, 355F),
        "Mens1" to Pair(230F, 200F),
        "Womens1" to Pair(230F, 260F),
        "Reception" to Pair(220F, 120F),
        "E1" to Pair(220F, 120F),
        "E2" to Pair(220F, 120F),
        "IT" to Pair(215F, 220F),
        "Train" to Pair(215F, 270F),
        "LnD" to Pair(205F, 665F),
        "Office" to Pair(165F, 665F)

        // Add more locations and coordinates here
//        "O3C0" to Pair(35F, 310F),
//        "O3C1" to Pair(65F, 310F),
//        "O2C0" to Pair(35F, 160F),
//        "O2C1" to Pair(65F, 160F),
//        "O1C0" to Pair(75F, 35F),
//        "O1C1" to Pair(75F, 60F),
//        "O0C0" to Pair(190F, 65F),
    )

    private val locationCoordinates3 = mapOf(
        "O3C0" to Pair(110F, 225F),
        "O3C1" to Pair(110F, 225F),
        "O2C0" to Pair(110F, 145F),
        "O2C1" to Pair(110F, 145F),
        "O1C0" to Pair(110F, 85F),
        "O1C1" to Pair(110F, 85F),
        "O0C0" to Pair(110F, 65F),
    )

    private val mBitmap = Bitmap.createBitmap(375, 800, Bitmap.Config.ARGB_8888)
    private val mCanvas = Canvas(mBitmap)
    private val mImageView: ImageView by lazy { findViewById(R.id.companypicture1) }
    private val mPaint: Paint by lazy {
        val paint = Paint()
        paint.color = Color.MAGENTA
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 4F
        paint.isAntiAlias = false
        paint
    }

    private val mBitmap2 = Bitmap.createBitmap(375, 800, Bitmap.Config.ARGB_8888)
    private val mCanvas2 = Canvas(mBitmap2)
    private val mImageView2: ImageView by lazy { findViewById(R.id.companypicture2) }
    private val mPaint2: Paint by lazy {
        val paint = Paint()
        paint.color = Color.MAGENTA
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 4F
        paint.isAntiAlias = false
        paint
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val container = findViewById<FrameLayout>(R.id.container)

        for (data in markerData) {
            val markerXdp = data.x
            val markerYdp = data.y
            val markerTitle = data.title
            val markerDescription = data.description
            val markerAccess = data.access
            val markerStatus = data.statuscomment

            val density = resources.displayMetrics.density
            val markerX = (markerXdp * density).toInt()
            val markerY = (markerYdp * density).toInt()

            val marker = ImageView(this)
            marker.setImageResource(R.drawable.ic_red_circle)
            val markerSize = 32
            val params = LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT)
            params.leftMargin = markerX
            params.topMargin = markerY
            marker.layoutParams = params

            val markerTitleView = TextView(this)
            markerTitleView.text = markerTitle
            markerTitleView.setTextColor(Color.BLACK)
            val textParams = LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT)
            textParams.leftMargin = markerX - 20
            textParams.topMargin = markerY + markerSize + 5
            markerTitleView.layoutParams = textParams



            container.addView(marker)
            container.addView(markerTitleView)
        }


        val spinnerFromLocation: Spinner = findViewById(R.id.spinnerFromLocation)
        val spinnerToLocation: Spinner = findViewById(R.id.spinnerToLocation)

        val fromLocations = resources.getStringArray(R.array.from_locations)
        val toLocations = resources.getStringArray(R.array.to_locations)

        val fromAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, fromLocations)
        fromAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFromLocation.adapter = fromAdapter

        val toAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, toLocations)
        toAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerToLocation.adapter = toAdapter

        // Set listeners to track the selected locations
        spinnerFromLocation.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                fromsLocation = fromLocations[position]
                fromsLocation2 = fromLocations[position]
                mBitmap.eraseColor(Color.TRANSPARENT)

                if ((fromsLocation=="Ram" || fromsLocation=="Bhas" || fromsLocation=="Sat")
                    && (tosLocation=="Conf1" || tosLocation=="Conf2" || tosLocation=="Sud" || tosLocation=="AK" || tosLocation=="Office" || tosLocation=="LnD" || tosLocation=="Openbay1"))
                    updateLineCoordinates1()
                else if ((fromsLocation=="Ram" || fromsLocation=="Bhas" || fromsLocation=="Sat")
                    && (tosLocation=="Ram" || tosLocation=="Bhas" || tosLocation=="Sat"))
                    updateLineCoordinates2()
                else if ((fromsLocation=="Conf1" || fromsLocation=="Conf2" || fromsLocation=="Sud" || fromsLocation=="AK" || fromsLocation=="Office" || fromsLocation=="LnD" || fromsLocation=="Openbay1")
                    && (tosLocation=="Conf1" || tosLocation=="Conf2" || tosLocation=="Sud" || tosLocation=="AK" || tosLocation=="Office" || tosLocation=="LnD" || tosLocation=="Openbay1"))
                    updateLineCoordinates3()
                else if ((fromsLocation=="Conf1" || fromsLocation=="Conf2" || fromsLocation=="Sud" || fromsLocation=="AK" || fromsLocation=="Office" || fromsLocation=="LnD" || fromsLocation=="Openbay1")
                    && (tosLocation=="Mens2" || tosLocation=="Womens2" || tosLocation=="Cafe" || tosLocation=="Common" || tosLocation=="Train" || tosLocation=="IT" || tosLocation=="Mens1" || tosLocation=="Womens1" || tosLocation=="Reception" || tosLocation=="E1" || tosLocation=="E2"  ))
                    updateLineCoordinates4()
                else if ((fromsLocation=="Ram" || fromsLocation=="Bhas" || fromsLocation=="Sat")
                    && (tosLocation=="Mens2" || tosLocation=="Womens2" || tosLocation=="Cafe" || tosLocation=="Common" || tosLocation=="Train" || tosLocation=="IT" || tosLocation=="Mens1" || tosLocation=="Womens1" || tosLocation=="Reception" || tosLocation=="E1" || tosLocation=="E2" ))
                    updateLineCoordinates5()
                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Train" || tosLocation=="IT" || tosLocation=="Mens1" || tosLocation=="Womens1" || tosLocation=="Reception" || tosLocation=="E1" || tosLocation=="E2"  ))
                    updateLineCoordinates6()
                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Mens2" || tosLocation=="Womens2" || tosLocation=="Cafe" || tosLocation=="Common"))
                    updateLineCoordinates7()

                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Ram" || tosLocation=="Bhas" || tosLocation=="Sat"))
                    updateLineCoordinates8()
                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Conf1" || tosLocation=="Conf2" || tosLocation=="Sud" || tosLocation=="AK" || tosLocation=="Office" || tosLocation=="LnD" || tosLocation=="Openbay1"))
                    updateLineCoordinates9()

                else if(fromsLocation=="Managers room" && tosLocation!="Managers room" )
                    updateLineCoordinatesMans1()
                else if(fromsLocation!="Managers room" && tosLocation=="Managers room" )
                    updateLineCoordinates1()

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Empty implementation
            }
        })

        spinnerToLocation.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                tosLocation = toLocations[position]
                tosLocation2 = toLocations[position]
                mBitmap.eraseColor(Color.TRANSPARENT)

                if ((fromsLocation=="Ram" || fromsLocation=="Bhas" || fromsLocation=="Sat")
                    && (tosLocation=="Conf1" || tosLocation=="Conf2" || tosLocation=="Sud" || tosLocation=="AK" || tosLocation=="Office" || tosLocation=="LnD" || tosLocation=="Openbay1"))
                    updateLineCoordinates1()
                else if ((fromsLocation=="Ram" || fromsLocation=="Bhas" || fromsLocation=="Sat")
                    && (tosLocation=="Ram" || tosLocation=="Bhas" || tosLocation=="Sat"))
                    updateLineCoordinates2()
                else if ((fromsLocation=="Conf1" || fromsLocation=="Conf2" || fromsLocation=="Sud" || fromsLocation=="AK" || fromsLocation=="Office" || fromsLocation=="LnD" || fromsLocation=="Openbay1")
                    && (tosLocation=="Conf1" || tosLocation=="Conf2" || tosLocation=="Sud" || tosLocation=="AK" || tosLocation=="Office" || tosLocation=="LnD" || tosLocation=="Openbay1"))
                    updateLineCoordinates3()
                else if ((fromsLocation=="Conf1" || fromsLocation=="Conf2" || fromsLocation=="Sud" || fromsLocation=="AK" || fromsLocation=="Office" || fromsLocation=="LnD" || fromsLocation=="Openbay1")
                    && (tosLocation=="Mens2" || tosLocation=="Womens2" || tosLocation=="Cafe" || tosLocation=="Common" || tosLocation=="Train" || tosLocation=="IT" || tosLocation=="Mens1" || tosLocation=="Womens1" || tosLocation=="Reception" ))
                    updateLineCoordinates4()
                else if ((fromsLocation=="Ram" || fromsLocation=="Bhas" || fromsLocation=="Sat")
                    && (tosLocation=="Mens2" || tosLocation=="Womens2" || tosLocation=="Cafe" || tosLocation=="Common" || tosLocation=="Train" || tosLocation=="IT" || tosLocation=="Mens1" || tosLocation=="Womens1" || tosLocation=="Reception" ))
                    updateLineCoordinates5()
                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Mens2" || tosLocation=="Womens2" || tosLocation=="Cafe" || tosLocation=="Common" || tosLocation=="Train" || tosLocation=="IT" || tosLocation=="Mens1" || tosLocation=="Womens1" || tosLocation=="Reception" ))
                    updateLineCoordinates6()
                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Mens2" || tosLocation=="Womens2" || tosLocation=="Cafe" || tosLocation=="Common"))
                    updateLineCoordinates7()

                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Ram" || tosLocation=="Bhas" || tosLocation=="Sat"))
                    updateLineCoordinates8()
                else if ((fromsLocation=="O0" || fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3"|| fromsLocation=="M1" ||fromsLocation=="M2" || fromsLocation=="M3" || fromsLocation=="C1" || fromsLocation=="C2")
                    && (tosLocation=="Conf1" || tosLocation=="Conf2" || tosLocation=="Sud" || tosLocation=="AK" || tosLocation=="Office" || tosLocation=="LnD" || tosLocation=="Openbay1"))
                    updateLineCoordinates9()
                else if(fromsLocation=="Managers room" && tosLocation!="Managers room" )
                    updateLineCoordinatesMans1()
                else if(fromsLocation!="Managers room" && tosLocation=="Managers room" )
                    updateLineCoordinates1()

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Empty implementation
            }
        })

        // Initialize the canvas and image view
        mCanvas.drawColor(Color.TRANSPARENT)
        mImageView.setImageBitmap(mBitmap)
        mBitmap.eraseColor(Color.TRANSPARENT)
//        mPath.reset()
//        invalidate()
    }

    private fun updateLineCoordinates1() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {
            // Draw the line based on the fetched coordinates
//            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
//            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, toCoordinates2.first, toCoordinates2.second, mPaint)
//            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

//            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, toCoordinates.first, toCoordinates.second, mPaint)

            val openbaycommonX1 = 105F
            val openbaycommonY1 = 450F
            val openbaycommonX2 = 105F
            val openbaycommonY2 = 620F

            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, openbaycommonX1, openbaycommonY1, mPaint)
            mCanvas.drawLine(openbaycommonX1, openbaycommonY1, openbaycommonX2, openbaycommonY2, mPaint)
            mCanvas.drawLine(openbaycommonX2, openbaycommonY2, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
            distanceTextView2.text = "Left -> Right -> Right -> location to the Left"

            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinates2() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {
            // Draw the line based on the fetched coordinates
            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
            distanceTextView2.text = "Left"

            mImageView.invalidate()
        }
    }

    fun calculateAngle(referencePoint: Pair<Float, Float>, point1: Pair<Float, Float>, point2: Pair<Float, Float>) {
        val vector1 = Pair(point1.first - referencePoint.first, point1.second - referencePoint.second)
        val vector2 = Pair(point2.first - referencePoint.first, point2.second - referencePoint.second)

        val dotProduct = vector1.first * vector2.first + vector1.second * vector2.second

        val magnitude1 = Math.sqrt((vector1.first * vector1.first + vector1.second * vector1.second).toDouble())
        val magnitude2 = Math.sqrt((vector2.first * vector2.first + vector2.second * vector2.second).toDouble())

        val cosTheta = dotProduct / (magnitude1 * magnitude2)
        val angleRadians = Math.acos(cosTheta)
        var angleDegrees = Math.toDegrees(angleRadians)

        if (angleDegrees > 180) {
            angleDegrees = 360 - angleDegrees
        }

        if(angleDegrees>70&&angleDegrees<110) {
            val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
            distanceTextView2.text = "Right"
        }
        else if(angleDegrees>0&&angleDegrees<30)
        {
            val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
            distanceTextView2.text = "Right"
        }


        val distanceTextView3 = findViewById<TextView>(R.id.messageTextView3)
        distanceTextView3.text = "Right"

        println("Angle between the lines: $angleDegrees degrees")
    }

    private fun updateLineCoordinates3() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {
            // Draw the line based on the fetched coordinates
            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            val distanceTextView1 = findViewById<TextView>(R.id.messageTextView1)
            distanceTextView1.text = "Straight"

            println("Direction: Go straight")
            // Define the coordinates of the reference point and two other points
            val referencePoint = Pair(fromCoordinates.first, fromCoordinates.second)  // Your reference point
            val point1 = Pair(fromCoordinates2.first, fromCoordinates2.second)
            val point2 = Pair(toCoordinates2.first, toCoordinates2.second)

            calculateAngle(referencePoint, point1, point2)

            val referencePoint2 = Pair(fromCoordinates2.first, fromCoordinates2.second)  // Your reference point
            val point12 = Pair(toCoordinates2.first, toCoordinates2.second)
            val point22 = Pair(toCoordinates.first, toCoordinates.second)

            calculateAngle(referencePoint2, point12, point22)


            println("Direction: Take a Right")

            val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
            distanceTextView2.text = "Right"


            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinates4() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {

            val openbaycommonX1 = 105F
            val openbaycommonY1 = 600F
            val openbaycommonX2 = 220F
            val openbaycommonY2 = 620F

            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, openbaycommonX1, openbaycommonY1, mPaint)
            mCanvas.drawLine(openbaycommonX1, openbaycommonY1, openbaycommonX2, openbaycommonY2, mPaint)
            mCanvas.drawLine(openbaycommonX2, openbaycommonY2, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            if(tosLocation=="Common")
            {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                distanceTextView2.text = "Right -> Right -> location to the Left"}
            else
            {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                distanceTextView2.text = "Right -> Right -> location to the Right"}

            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinates5() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {

            val openbaycommonX1 = 110F
            val openbaycommonY1 = 450F
            val openbaycommonX2 = 220F
            val openbaycommonY2 = 350F

            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, openbaycommonX1, openbaycommonY1, mPaint)
            mCanvas.drawLine(openbaycommonX1, openbaycommonY1, openbaycommonX2, openbaycommonY2, mPaint)
            mCanvas.drawLine(openbaycommonX2, openbaycommonY2, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            if(tosLocation=="Common")
            {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
            distanceTextView2.text = "Left -> Left -> Right -> location to the Right"}
            else
            {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                distanceTextView2.text = "Left -> Left -> Right -> location to the Left"}

            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinates6() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {

            val openbaycommonX1 = 115F
            val openbaycommonY1 = 195F
            val openbaycommonX2 = 220F
            val openbaycommonY2 = 180F

            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, openbaycommonX1, openbaycommonY1, mPaint)
            mCanvas.drawLine(openbaycommonX1, openbaycommonY1, openbaycommonX2, openbaycommonY2, mPaint)
            mCanvas.drawLine(openbaycommonX2, openbaycommonY2, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
            distanceTextView2.text = "Left -> Left -> Right"

            if(fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3")
            {
                if(tosLocation=="Common")
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Right -> Left -> Right -> location to the Right"}
                else
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Right -> Left -> Right -> location to the Left"}
                }
            else
            {
                if(tosLocation=="Common")
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Left -> Left -> Right -> location to the Right"}
                else
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Left -> Left -> Right -> location to the Left"}
            }


            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinates7() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {

            val openbaycommonX1 = 115F
            val openbaycommonY1 = 195F
            val openbaycommonX2 = 220F
            val openbaycommonY2 = 180F

            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, openbaycommonX1, openbaycommonY1, mPaint)
            mCanvas.drawLine(openbaycommonX1, openbaycommonY1, openbaycommonX2, openbaycommonY2, mPaint)
            mCanvas.drawLine(openbaycommonX2, openbaycommonY2, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            if(fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3")
            {
                if(tosLocation=="Common")
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Left -> Right -> Right -> location to the Right"}
                else
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Left -> Right -> Right -> location to the Left"}
            }
            else
            {
                if(tosLocation=="Common")
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Right -> Left -> Right -> location to the Right"}
                else
                {val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                    distanceTextView2.text = "Right -> Left -> Right -> location to the Left"}
            }

            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinates8() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {

            val openbaycommonX1 = 110F
            val openbaycommonY1 = 450F

            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, openbaycommonX1, openbaycommonY1, mPaint)
            mCanvas.drawLine(openbaycommonX1, openbaycommonY1, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            if(fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3")
            {
                val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                distanceTextView2.text = "Right -> Right -> location to the Right"
            }
            else
            {
                val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                distanceTextView2.text = "Left -> Right -> location to the Right"
            }

            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinates9() {
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]
        val fromCoordinates2 = locationCoordinates2[fromsLocation2]
        val toCoordinates2 = locationCoordinates2[tosLocation2]

        if (fromCoordinates != null && toCoordinates != null && fromCoordinates2 != null && toCoordinates2 != null ) {

            val openbaycommonX1 = 110F
            val openbaycommonY1 = 620F

            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, fromCoordinates2.first, fromCoordinates2.second, mPaint)
            mCanvas.drawLine(fromCoordinates2.first, fromCoordinates2.second, openbaycommonX1, openbaycommonY1, mPaint)
            mCanvas.drawLine(openbaycommonX1, openbaycommonY1, toCoordinates2.first, toCoordinates2.second, mPaint)
            mCanvas.drawLine(toCoordinates2.first, toCoordinates2.second, toCoordinates.first, toCoordinates.second, mPaint)

            if(fromsLocation=="O1" || fromsLocation=="O2" || fromsLocation=="O3")
            {
                val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                distanceTextView2.text = "Right -> Right -> location to the Right"
            }
            else
            {
                val distanceTextView2 = findViewById<TextView>(R.id.messageTextView2)
                distanceTextView2.text = "Left -> Right -> location to the Right"
            }

            mImageView.invalidate()
        }
    }

    private fun updateLineCoordinatesMans1() {
        // Clear the canvas
        // Fetch coordinates based on selected locations from the map
        val fromCoordinates = locationCoordinates[fromsLocation]
        val toCoordinates = locationCoordinates[tosLocation]

        if (fromCoordinates != null && toCoordinates != null) {
            val openbaycommonX = 260F
            val openbaycommonY = 340F
            val openmancommonX = 260F
            val openmancommonY = 100F

            // Draw the lines based on the fetched coordinates
            mCanvas.drawLine(fromCoordinates.first, fromCoordinates.second, openmancommonX, openmancommonY, mPaint)
            mCanvas.drawLine(openmancommonX, openmancommonY, openbaycommonX, openbaycommonY, mPaint)
            mCanvas.drawLine(openbaycommonX, openbaycommonY, toCoordinates.first, toCoordinates.second, mPaint)

            val fromX1 = fromCoordinates.first
            val fromY1 = fromCoordinates.second
            val toX1 = openmancommonX
            val toY1 = openmancommonY
            val distance1 = kotlin.math.sqrt((toX1 - fromX1).pow(2) + (toY1 - fromY1).pow(2))
            val fromX2 = openmancommonX
            val fromY2 = openmancommonY
            val toX2 = openbaycommonX
            val toY2 = openbaycommonY
            val distance2 = kotlin.math.sqrt((toX2 - fromX2).pow(2) + (toY2 - fromY2).pow(2))
            val fromX3 = openbaycommonX
            val fromY3 = openbaycommonY
            val toX3 = toCoordinates.first
            val toY3 = toCoordinates.second
            val distance3 = kotlin.math.sqrt((toX3 - fromX3).pow(2) + (toY3 - fromY3).pow(2))

            val distance = distance1 + distance2 + distance3
            val time = distance / 12
            val timerounded = round(time)
            val distanceTextView2 = findViewById<TextView>(R.id.distanceTextView2)
            distanceTextView2.text = "$timerounded seconds"

            // Update the image view
            mImageView.invalidate()
        }
    }

}

data class MarkerData(val x: Float, val y: Float, val title: String, val textSize: Float = 0.5f, val description: String, val access: String, val statuscomment: String)
data class MarkerData2(val x: Float, val y: Float, val title: String, val textSize: Float = 0.5f, val description: String, val access: String, val statuscomment: String)
