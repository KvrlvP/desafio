package smarthome

class SmartHome(
    val smartTvDevice: SmartTvDevice,
    val smartLightDevice: SmartLightDevice
) {

    var deviceTurnOnCount = 0
        private set

    //TV

    fun turnOnTv() {
        if (smartTvDevice.deviceStatus != "on") {
            deviceTurnOnCount++
            smartTvDevice.turnOn()
        } else {
            println("${smartTvDevice.name} is already on.")
        }
    }

    fun turnOffTv() {
        if (smartTvDevice.deviceStatus == "on") {
            deviceTurnOnCount--
            smartTvDevice.turnOff()
        } else {
            println("${smartTvDevice.name} is already off.")
        }
    }

    fun increaseTvVolume() = smartTvDevice.increaseSpeakerVolume()
    fun decreaseTvVolume() = smartTvDevice.decreaseVolume()          // Nuevo

    fun changeTvChannelToNext() = smartTvDevice.nextChannel()
    fun changeTvChannelToPrevious() = smartTvDevice.previousChannel() // Nuevo

    fun printSmartTvInfo() = smartTvDevice.printDeviceInfo()          // Nuevo

    //LUZ

    fun turnOnLight() {
        if (smartLightDevice.deviceStatus != "on") {
            deviceTurnOnCount++
            smartLightDevice.turnOn()
        } else {
            println("${smartLightDevice.name} is already on.")
        }
    }

    fun turnOffLight() {
        if (smartLightDevice.deviceStatus == "on") {
            deviceTurnOnCount--
            smartLightDevice.turnOff()
        } else {
            println("${smartLightDevice.name} is already off.")
        }
    }

    fun increaseLightBrightness() = smartLightDevice.increaseBrightness()
    fun decreaseLightBrightness() = smartLightDevice.decreaseBrightness() // Nuevo

    fun printSmartLightInfo() = smartLightDevice.printDeviceInfo()         // Nuevo

    //GENERAL

    fun turnOffAllDevices() {
        turnOffTv()
        turnOffLight()
    }
}