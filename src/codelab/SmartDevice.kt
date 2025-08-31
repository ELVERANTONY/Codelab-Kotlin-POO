package codelab

// Clase base
open class SmartDevice(val name: String, val category: String) {
    var deviceStatus: String = "off"
    var deviceTurnOnCount: Int = 0
    open val deviceType: String = "unknown"

    open fun turnOn() {
        deviceStatus = "on"
        deviceTurnOnCount++
    }

    open fun turnOff() {
        deviceStatus = "off"
    }

    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

// Subclase TV
class SmartTvDevice(name: String, category: String) : SmartDevice(name, category) {
    override val deviceType = "SmartTvDevice"
    var volume = 20
    var channel = 1

    override fun turnOn() {
        super.turnOn()
        println("TV encendida en canal $channel con volumen $volume")
    }

    fun increaseVolume() {
        if (deviceStatus == "on") volume++
    }

    fun decreaseVolume() {
        if (deviceStatus == "on") volume--
    }

    fun nextChannel() {
        if (deviceStatus == "on") channel++
    }

    fun previousChannel() {
        if (deviceStatus == "on" && channel > 1) channel--
    }
}

// Subclase Luz
class SmartLightDevice(name: String, category: String) : SmartDevice(name, category) {
    override val deviceType = "SmartLightDevice"
    var brightness = 50
    var color: String = "Blanco"

    fun increaseBrightness() {
        if (deviceStatus == "on" && brightness < 100) brightness++
    }

    fun decreaseBrightness() {
        if (deviceStatus == "on" && brightness > 0) brightness--
    }
}
