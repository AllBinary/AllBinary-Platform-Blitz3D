; jpackage org.allbinary.input.gyro
; jclass GyroSensorFactory extends Object
Global GyroSensorFactory__sinit% = 0
Global GyroSensorFactory__sv_allBinaryGyroSensor% = 0
Function GyroSensorFactory__sget_allBinaryGyroSensor%()
    GyroSensorFactory__clinit()
    Return GyroSensorFactory__sv_allBinaryGyroSensor
    Return 0
End Function
Function GyroSensorFactory__sset_allBinaryGyroSensor%(v%)
    GyroSensorFactory__clinit()
    GyroSensorFactory__sv_allBinaryGyroSensor = v
    Return v
    Return 0
End Function
Function GyroSensorFactory__clinit%()
    If (GyroSensorFactory__sinit <> 0) Then
        Return 0
    EndIf
    GyroSensorFactory__sinit = 1
    Object__clinit()
    GyroSensorFactory__sv_allBinaryGyroSensor = AllBinaryOrientationSensor__sget_NULL_ALLBINARY_ORIENTATION_SENSOR()
    Return 0
    Return 0
End Function
Function GyroSensorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GyroSensorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GyroSensorFactory__initFields(this)
    Return 0
End Function
Function GyroSensorFactory__new_0%()
    Local this%
    GyroSensorFactory__clinit()
    this = jnew(jcid_GyroSensorFactory, jsize_GyroSensorFactory)
    GyroSensorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GyroSensorFactory__s_init_0%()
    GyroSensorFactory__clinit()
    GyroSensorFactory__sset_allBinaryGyroSensor(NoGyroSensor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GyroSensorFactory__s_getInstance_0%()
    GyroSensorFactory__clinit()
    Return GyroSensorFactory__sget_allBinaryGyroSensor()
    Return 0
    Return 0
End Function

