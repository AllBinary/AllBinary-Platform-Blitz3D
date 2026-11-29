; jpackage org.allbinary.input.accelerometer
; jclass NoAccelerometerSensor extends AllBinaryOrientationSensor
Global NoAccelerometerSensor__sinit% = 0
Function NoAccelerometerSensor__clinit%()
    If (NoAccelerometerSensor__sinit <> 0) Then
        Return 0
    EndIf
    NoAccelerometerSensor__sinit = 1
    AllBinaryOrientationSensor__clinit()
    Return 0
    Return 0
End Function
Function NoAccelerometerSensor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoAccelerometerSensor__init_0%(this%)
    AllBinaryOrientationSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoAccelerometerSensor__initFields(this)
    Return 0
    Return 0
End Function
Function NoAccelerometerSensor__new_0%()
    Local this%
    NoAccelerometerSensor__clinit()
    this = jnew(jcid_NoAccelerometerSensor, jsize_NoAccelerometerSensor)
    NoAccelerometerSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoAccelerometerSensor__m_getOrientation_0%(this%)
    Return Orientation__sget_NONE()
    Return 0
    Return 0
End Function
Function NoAccelerometerSensor__m_onSensorChange_0%(this%)
    Return 0
    Return 0
End Function

