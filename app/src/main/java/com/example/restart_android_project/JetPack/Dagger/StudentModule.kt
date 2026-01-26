package com.example.restart_android_project.JetPack.Dagger

import dagger.Module
import dagger.Provides


@Module
class StudentModule {
    @Provides
    fun getStudent(): Student {
        return Student()
    }
}