import com.dge.universities.task.utils.NameSpace

plugins {
    id(libs.plugins.dge.android.library.get().pluginId)
}

android {
    namespace = NameSpace.Core.LOCALIZATION
}
