import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.OnLifecycleEvent
import com.nic.mparivahan.Dashboard.Adapter.RoundCornersTransform
import com.nic.mparivahan.Dashboard.ui.Home.HomeFragment
import com.nic.mparivahan.R
import com.squareup.picasso.Picasso
import com.squareup.picasso.LruCache
import java.lang.ref.WeakReference

class SliderAdapter/*(
    context: Context,
    private val sliderList: ArrayList<Int>,
    private val bannerClick: HomeFragment,lifecycleOwner: LifecycleOwner
) : SliderViewAdapter<SliderAdapter.SliderViewHolder>(), LifecycleObserver {

    // Use WeakReference to avoid memory leaks
    private val contextRef = WeakReference(context)

    init {
        //
        lifecycleOwner.lifecycle.addObserver(this)
    }

    // Example of handling lifecycle event to clear resources when the lifecycle owner is destroyed
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun onDestroy() {
        // Clean up resources here if needed
        Log.d("SliderAdapter", "Adapter is being destroyed")
    }

    override fun onCreateViewHolder(parent: ViewGroup?): SliderViewHolder {
        val itemView: View = LayoutInflater.from(contextRef.get())
            .inflate(R.layout.slider_item, parent, false)
        return SliderViewHolder(itemView)
    }

    override fun onBindViewHolder(viewHolder: SliderViewHolder?, position: Int) {
        try {
            // Cancel previous image request to avoid memory issues
            Picasso.get().cancelRequest(viewHolder!!.sliderIV)

            // Load image using Picasso
            contextRef.get()?.let { ctx ->
                val cacheSize = (Runtime.getRuntime().maxMemory() / 1024).toInt() / 8  // Use 1/8th of available memory

                Picasso.Builder(ctx).memoryCache(LruCache(cacheSize))
                    .build()
                    .load(sliderList[position])
                    .transform(RoundCornersTransform(32.0f)) // Assume you have this transform class
                    .into(viewHolder.sliderIV)
            }

            // Set click listener
            viewHolder.sliderIV.setOnClickListener {
                bannerClick.onBannerClick(position.toString())
            }
        } catch (e: Exception) {
            // Log exception to track any errors
            Log.e("SliderAdapter", "Error in onBindViewHolder", e)
        }
    }

    override fun getCount(): Int {
        return sliderList.size
    }

    class SliderViewHolder(itemView: View) : SliderViewAdapter.ViewHolder(itemView) {
        val sliderIV: ImageView = itemView.findViewById(R.id.idIVSliderItem)
    }
}


*/