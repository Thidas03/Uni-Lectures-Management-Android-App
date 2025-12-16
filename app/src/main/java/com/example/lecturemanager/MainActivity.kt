package com.example.lecturemanager

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    private lateinit var floatingHomeIcon: ImageView
    private lateinit var iconTimetable: ImageButton
    private lateinit var iconProfile: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        floatingHomeIcon = findViewById(R.id.floatingHomeIcon)
        iconTimetable = findViewById(R.id.iconTimetable)
        iconProfile = findViewById(R.id.iconProfile)

        floatingHomeIcon.setOnClickListener {
            selectTab(Tab.HOME)
        }

        iconTimetable.setOnClickListener {
            selectTab(Tab.TIMETABLE)
        }

        iconProfile.setOnClickListener {
            selectTab(Tab.PROFILE)
        }

        // Initialize default tab
        selectTab(Tab.HOME)
    }

    enum class Tab { HOME, TIMETABLE, PROFILE }

    private fun selectTab(tab: Tab) {
        // Reset all icons to default tint
        val defaultTint = getColor(android.R.color.darker_gray)
        floatingHomeIcon.setColorFilter(defaultTint)
        iconTimetable.setColorFilter(defaultTint)
        iconProfile.setColorFilter(defaultTint)

        when (tab) {
            Tab.HOME -> {
                floatingHomeIcon.setColorFilter(getColor(android.R.color.black))
                replaceFragment(HomeFragment())
            }
            Tab.TIMETABLE -> {
                iconTimetable.setColorFilter(getColor(android.R.color.black))
                replaceFragment(CalenderFragment())
            }
            Tab.PROFILE -> {
                iconProfile.setColorFilter(getColor(android.R.color.black))
                replaceFragment(ProfileFragment())
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
