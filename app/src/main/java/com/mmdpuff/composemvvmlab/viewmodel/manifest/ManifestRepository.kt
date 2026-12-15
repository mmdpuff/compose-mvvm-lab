package com.mmdpuff.composemvvmlab.viewmodel.manifest

import com.mmdpuff.composemvvmlab.api.retorfit.RetrifitClient
import com.mmdpuff.composemvvmlab.model.manifest.Manifest

class ManifestRepository {
    suspend fun getManifest(): Manifest {
        return RetrifitClient.api.getManifest()
    }
}