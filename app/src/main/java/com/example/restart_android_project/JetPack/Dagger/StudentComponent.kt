package com.example.restart_android_project.JetPack.Dagger

import dagger.Component
import dagger.Module
import javax.inject.Singleton

@Component(modules = [StudentModule::class])
interface StudentComponent {
    fun injectMainActivity(activity: DaggerActivity)
}