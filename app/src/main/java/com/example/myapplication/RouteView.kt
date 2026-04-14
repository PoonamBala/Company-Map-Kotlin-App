import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class RouteView(context: Context) : View(context) {
    private val paint = Paint()

    private var startX: Float = 0F
    private var startY: Float = 0F
    private var endX: Float = 0F
    private var endY: Float = 0F

    init {
        paint.color = Color.BLUE
        paint.strokeWidth = 5F
    }

    fun setCoordinates(startX: Float, startY: Float, endX: Float, endY: Float) {
        this.startX = startX
        this.startY = startY
        this.endX = endX
        this.endY = endY
        invalidate() // Request a redraw
    }

    override fun onDraw(canvas: Canvas?) {
        super.onDraw(canvas)
        canvas?.drawLine(startX, startY, endX, endY, paint)
    }
}
