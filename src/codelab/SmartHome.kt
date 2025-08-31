package codelab

class SmartHome {
    private val tv = SmartTvDevice("LivingRoomTV", "Entretenimiento")
    private val light = SmartLightDevice("BedroomLight", "Iluminación")

    fun turnOnDevices() {
        tv.turnOn()
        light.turnOn()
    }

    fun decreaseTvVolume() = tv.decreaseVolume()
    fun changeTvChannelToPrevious() = tv.previousChannel()
    fun decreaseLightBrightness() = light.decreaseBrightness()

    fun printSmartTvInfo() {
        tv.printDeviceInfo()
        println("Status: ${tv.deviceStatus}, Volume: ${tv.volume}, Channel: ${tv.channel}, Turned on: ${tv.deviceTurnOnCount} times")
    }

    fun printSmartLightInfo() {
        light.printDeviceInfo()
        println("Status: ${light.deviceStatus}, Brightness: ${light.brightness}, Color: ${light.color}, Turned on: ${light.deviceTurnOnCount} times")
    }
}

// Demostración
fun demoSmartHome() {
    val home = SmartHome()
    home.turnOnDevices()
    home.printSmartTvInfo()
    home.printSmartLightInfo()
    home.decreaseTvVolume()
    home.changeTvChannelToPrevious()
    home.decreaseLightBrightness()
    println("=== Después de ajustes ===")
    home.printSmartTvInfo()
    home.printSmartLightInfo()
}
