package com.example.chessapp

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import java.io.InputStream
import java.io.OutputStream
import java.util.UUID

class BluetoothManager {

    private val bluetoothAdapter =
        BluetoothAdapter.getDefaultAdapter()

    private var socket: BluetoothSocket? = null

    private var input: InputStream? = null
    private var output: OutputStream? = null

    private val uuid: UUID =
        UUID.fromString(
            "00001101-0000-1000-8000-00805F9B34FB"
        )

    fun connect(deviceName: String): Boolean {

        val device: BluetoothDevice? =
            bluetoothAdapter.bondedDevices.find {
                it.name == deviceName
            }

        if (device == null) {
            return false
        }

        socket =
            device.createRfcommSocketToServiceRecord(uuid)

        socket?.connect()

        input = socket?.inputStream
        output = socket?.outputStream

        return true
    }

    fun send(message: String) {

        output?.write("$message\n".toByteArray())
    }

    fun read(): String? {

        val buffer = ByteArray(1024)

        val bytes = input?.read(buffer) ?: return null

        return String(buffer, 0, bytes)
    }
}