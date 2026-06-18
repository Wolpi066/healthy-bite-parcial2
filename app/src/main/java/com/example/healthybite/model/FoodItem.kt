package com.example.healthybite.model

import android.os.Parcel
import android.os.Parcelable

/**
 * Modelo de un alimento registrado.
 * Implementa Parcelable para poder viajar de una activity a otra dentro del Intent.
 */
data class FoodItem(
    val name: String,
    val baseCalories: Int,
    val category: String,
    val isProcessed: Boolean,
    val totalCalories: Int = 0
) : Parcelable {

    // este constructor reconstruye el objeto a partir del parcel (lo lee en el mismo orden que lo escribimos)
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readByte() != 0.toByte(),
        parcel.readInt()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeInt(baseCalories)
        parcel.writeString(category)
        // no existe writeBoolean en todas las versiones asi que guardo el booleano como un byte
        parcel.writeByte(if (isProcessed) 1 else 0)
        parcel.writeInt(totalCalories)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<FoodItem> {
        override fun createFromParcel(parcel: Parcel): FoodItem = FoodItem(parcel)
        override fun newArray(size: Int): Array<FoodItem?> = arrayOfNulls(size)
    }
}
