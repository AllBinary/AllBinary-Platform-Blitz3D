; jpackage org.allbinary.input.gyro
; jclass SingleSensorGameUpdateProcessor extends SensorGameUpdateProcessor
; jfield SingleSensorGameUpdateProcessor accelerometerSensorUpdateProcessor gyroSensorUpdateProcessor
Global SingleSensorGameUpdateProcessor__sinit% = 0
Function SingleSensorGameUpdateProcessor__clinit%()
    If (SingleSensorGameUpdateProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SingleSensorGameUpdateProcessor__sinit = 1
    SensorGameUpdateProcessor__clinit()
    Return 0
    Return 0
End Function
Function SingleSensorGameUpdateProcessor__initFields%(this%)
    SingleSensorGameUpdateProcessor__uset_accelerometerSensorUpdateProcessor(this, AccelerometerSensorUpdateProcessor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SingleSensorGameUpdateProcessor__uset_gyroSensorUpdateProcessor(this, GyroSensorUpdateProcessor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SingleSensorGameUpdateProcessor__init_0%(this%)
    SensorGameUpdateProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SingleSensorGameUpdateProcessor__initFields(this)
    Return 0
End Function
Function SingleSensorGameUpdateProcessor__new_0%()
    Local this%
    SingleSensorGameUpdateProcessor__clinit()
    this = jnew(jcid_SingleSensorGameUpdateProcessor, jsize_SingleSensorGameUpdateProcessor)
    SingleSensorGameUpdateProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SingleSensorGameUpdateProcessor__m_process_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_setNoSensors_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SingleSensorGameUpdateProcessor__m_sendNotifications_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return 0
    Return 0
End Function

