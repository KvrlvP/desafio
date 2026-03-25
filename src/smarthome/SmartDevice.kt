package smarthome

open class SmartDevice(val name: String, val category: String) {

    var deviceStatus = "online"
        protected set

    open val deviceType = "unknown"

    open fun turnOn() {
        deviceStatus = "on"
    }

    open fun turnOff() {
        deviceStatus = "off"
    }

    // lo que agregué
    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}
