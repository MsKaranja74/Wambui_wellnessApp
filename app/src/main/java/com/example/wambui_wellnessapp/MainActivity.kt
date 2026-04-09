package com.example.wambui_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    private var myInterstitialAds : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here

//        initialize mobile ads
        MobileAds.initialize(applicationContext)

//        call function to load interstitial ad
        loadInterstitialAd()


//        variables for the view to show ad
        val adView : AdView = findViewById(R.id.adview)

//        variable to start ad received from admob servers
        val adRequest = AdRequest.Builder().build()

//        show the ad in the UI
        adView.loadAd(adRequest)

        val heathy_recipe_btn : Button = findViewById(R.id.healthy_recipes)
        val nutrition_advice_btn : Button = findViewById(R.id.nutrition_advice)
        val contact_us_btn : Button = findViewById(R.id.contact_us)

        heathy_recipe_btn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)
//            show the interstitial ad
            showInterstitialAd()
        }
//      end of healthy_recipe_btn

        nutrition_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)
        }
//        end of nutrition_advice_btn

        contact_us_btn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
//        end of contact_us_btn

        val meditation_btn : Button = findViewById(R.id.meditation)
        meditation_btn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
        }
//        end of meditation_btn
        val hydration_alert_btn : Button = findViewById(R.id.hydration_alert)
        hydration_alert_btn.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)
        }
//        end of hydration_alert_btn

        val daily_motivation_btn : Button = findViewById(R.id.daily_motivation)
        daily_motivation_btn.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivationActivity::class.java)
            startActivity(intent)
        }
//        end of daily_motivation_btn

        val check_progress_btn : Button = findViewById(R.id.check_progress)
        check_progress_btn.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgressActivity::class.java)
            startActivity(intent)
        }
//        end of check_progress_btn

        val start_exercise_btn : Button = findViewById(R.id.start_exercise)
        start_exercise_btn.setOnClickListener {
            val intent = Intent(applicationContext, StartExerciseActivity::class.java)
            startActivity(intent)
        }
//        end of start_exercise

        val weekly_goals_btn : Button = findViewById(R.id.weekly_goals)
        weekly_goals_btn.setOnClickListener {
            val intent = Intent(applicationContext, WeeklyGoalsActivity::class.java)
            startActivity(intent)
        }
//        end of weekly_goals

        val about_us_btn : Button = findViewById(R.id.about)
        about_us_btn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }
//        end of about_us_btn

        val sign_in_btn : Button = findViewById(R.id.sign_in)
        sign_in_btn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
//        end of sign_in_activity

        val sign_up_btn : Button = findViewById(R.id.sign_up)
        sign_up_btn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }

    }

//    function to load interstitial ad
fun loadInterstitialAd(){
//    request ad from admob servers
    val adRequest = AdRequest.Builder().build()
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                myInterstitialAds = ad
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                myInterstitialAds = null
            }
        }
    )
}

//    function to show the ad
fun showInterstitialAd(){
    if (myInterstitialAds != null) {
        myInterstitialAds?.show(this)
    } else {
        Toast.makeText(this, "Ad not loaded", Toast.LENGTH_SHORT).show()
    }
}

}