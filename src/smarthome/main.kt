package smarthome

fun main() {
    val smartHome = SmartHome(
        smartTvDevice    = SmartTvDevice("Android TV", "Entertainment"),
        smartLightDevice = SmartLightDevice("Google Light", "Utility")
    )

    // Encender dispositivos
    smartHome.turnOnTv()
    smartHome.turnOnLight()
    println("Devices on: ${smartHome.deviceTurnOnCount}")

    // Intentar encender algo que ya está on
    smartHome.turnOnTv()

    // TV volumen
    smartHome.increaseTvVolume()
    smartHome.increaseTvVolume()
    smartHome.decreaseTvVolume()

    // TV canales
    smartHome.changeTvChannelToNext()
    smartHome.changeTvChannelToNext()
    smartHome.changeTvChannelToPrevious()

    // Info TV
    smartHome.printSmartTvInfo()

    // Luz: brillo
    smartHome.increaseLightBrightness()
    smartHome.increaseLightBrightness()
    smartHome.decreaseLightBrightness()

    // Info luz
    smartHome.printSmartLightInfo()

    // Apagar todos
    smartHome.turnOffAllDevices()
    println("Devices on: ${smartHome.deviceTurnOnCount}")

    // Intentar usar dispositivos apagados
    smartHome.increaseTvVolume()
    smartHome.decreaseLightBrightness()
}